package com.example.cb2json.app.v1;

import com.example.cb2json.antlr4.CobolDataBaseVisitor;
import com.example.cb2json.antlr4.CobolDataParser;
import org.antlr.v4.runtime.tree.ParseTree;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;

/**
 * This visitor class walks the ANTLR parse tree and builds a JSON schema.
 * It uses a stack to manage the hierarchy of the COBOL data structure
 * and correctly handles Level 88 conditional names and OCCURS clauses.
 */
public class MyCobolVisitorV1 extends CobolDataBaseVisitor<JSONObject> {

    private JSONObject rootSchema;

    private final Stack<JSONObject> propertiesStack = new Stack<>();
    private final Stack<Integer> levelStack = new Stack<>();

    // Keep a reference to the schema of the last elementary item encountered.
    // This is the parent for any subsequent Level 88 entries.
    private JSONObject lastElementaryItemSchema;

    /**
     * The main entry point for the visitor traversal.
     * It ensures the whole tree is visited and then returns the final schema.
     */
    @Override
    public JSONObject visitCobolProgram(CobolDataParser.CobolProgramContext ctx) {
        // Initialize the root schema here.
        rootSchema = new JSONObject();
        rootSchema.put("$schema", "http://json-schema.org/draft-07/schema#");
        rootSchema.put("type", "object");
        rootSchema.put("properties", new JSONObject());

        // Manually traverse the children of the COBOL program.
        for (ParseTree child : ctx.children) {
            visit(child);
        }

        return rootSchema;
    }

    /**
     * This method handles the top-level DATA DIVISION. It explicitly iterates
     * through its children to ensure all sections (WORKING-STORAGE, LINKAGE)
     * are visited.
     */
    @Override
    public JSONObject visitDataDivision(CobolDataParser.DataDivisionContext ctx) {
        for (ParseTree child : ctx.children) {
            if (child instanceof CobolDataParser.WorkingStorageSectionContext || child instanceof CobolDataParser.LinkageSectionContext) {
                visit(child);
            }
        }
        return null;
    }

    /**
     * This method handles the WORKING-STORAGE SECTION. It acts as the root of
     * a sub-schema and manually iterates through its children.
     */
    @Override
    public JSONObject visitWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx) {
        // Create the working-storage schema and add it to the root.
        JSONObject workingStorageSchema = new JSONObject();
        workingStorageSchema.put("type", "object");
        JSONObject workingStorageProperties = new JSONObject();
        workingStorageSchema.put("properties", workingStorageProperties);
        rootSchema.getJSONObject("properties").put("WORKING-STORAGE-SECTION", workingStorageSchema);

        // Push the properties object for the working-storage section onto the stack.
        propertiesStack.push(workingStorageProperties);
        levelStack.push(0); // A dummy level for the section root.

        // Manually visit each data entry to handle the flat parse tree.
        for (CobolDataParser.DataDescriptionEntryContext dataEntry : ctx.dataDescriptionEntry()) {
            visit(dataEntry);
        }

        // Pop the working-storage section properties from the stack.
        propertiesStack.pop();
        levelStack.pop();

        return null;
    }

    /**
     * This method handles the LINKAGE SECTION. It acts as the root of a
     * sub-schema and manually iterates through its children.
     */
    @Override
    public JSONObject visitLinkageSection(CobolDataParser.LinkageSectionContext ctx) {
        // Create the linkage-section schema and add it to the root.
        JSONObject linkageStorageSchema = new JSONObject();
        linkageStorageSchema.put("type", "object");
        JSONObject linkageStorageProperties = new JSONObject();
        linkageStorageSchema.put("properties", linkageStorageProperties);
        rootSchema.getJSONObject("properties").put("LINKAGE-SECTION", linkageStorageSchema);

        // Push the properties object for the linkage-storage section onto the stack.
        propertiesStack.push(linkageStorageProperties);
        levelStack.push(0); // A dummy level for the section root.

        // Manually visit each data entry to handle the flat parse tree.
        for (CobolDataParser.DataDescriptionEntryContext dataEntry : ctx.dataDescriptionEntry()) {
            visit(dataEntry);
        }

        // Pop the linkage-storage section properties from the stack.
        propertiesStack.pop();
        levelStack.pop();

        return null;
    }

    /**
     * This is the core method that handles all data description entries.
     * It correctly identifies and processes elementary items, group items,
     * and items with an OCCURS clause using the properties stack.
     */
    @Override
    public JSONObject visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        // Process Level 88 entries, which don't create their own schema objects.
        if (ctx.level88Entry() != null) {
            visitLevel88Entry(ctx.level88Entry());
            return null;
        }

        int level;
        if (ctx.LEVEL_01() != null) {
            level = Integer.parseInt(ctx.LEVEL_01().getText());
        } else if (ctx.LEVEL_02_49() != null) {
            level = Integer.parseInt(ctx.LEVEL_02_49().getText());
        } else {
            return null;
        }

        String name = ctx.identifier().getText();

        if ("FILLER".equalsIgnoreCase(name)) {
            lastElementaryItemSchema = null;
            return null;
        }

        // Pop from the stacks if the current level is less than or equal to the top of the level stack.
        while (levelStack.size() > 1 && level <= levelStack.peek()) {
            propertiesStack.pop();
            levelStack.pop();
        }

        JSONObject currentPropertySchema = new JSONObject();

        if (ctx.occursClause() != null) {
            currentPropertySchema.put("type", "array");
            currentPropertySchema.put("title", name);

            JSONObject itemsSchema = new JSONObject();
            itemsSchema.put("type", "object");
            itemsSchema.put("properties", new JSONObject());
            currentPropertySchema.put("items", itemsSchema);

            if (ctx.occursClause().INTEGER().size() > 0) {
                int occursCount = Integer.parseInt(ctx.occursClause().INTEGER(0).getText());
                currentPropertySchema.put("minItems", occursCount);
                if (ctx.occursClause().INTEGER().size() > 1) {
                    int maxOccurs = Integer.parseInt(ctx.occursClause().INTEGER(1).getText());
                    currentPropertySchema.put("maxItems", maxOccurs);
                } else {
                    currentPropertySchema.put("maxItems", occursCount);
                }
            }

            propertiesStack.peek().put(name, currentPropertySchema);
            propertiesStack.push(itemsSchema.getJSONObject("properties"));
            levelStack.push(level);
            lastElementaryItemSchema = null;

        } else if (ctx.pictureClause() != null) {
            processElementaryItem(currentPropertySchema, ctx.pictureClause());
            currentPropertySchema.put("title", name);
            propertiesStack.peek().put(name, currentPropertySchema);
            lastElementaryItemSchema = currentPropertySchema;

        } else {
            currentPropertySchema.put("type", "object");
            currentPropertySchema.put("properties", new JSONObject());
            currentPropertySchema.put("title", name);
            lastElementaryItemSchema = null;

            propertiesStack.peek().put(name, currentPropertySchema);
            propertiesStack.push(currentPropertySchema.getJSONObject("properties"));
            levelStack.push(level);
        }

        if (ctx.valueClause() != null) {
            String valueClause = ctx.valueClause().getText();
            currentPropertySchema.put("default", valueClause.replaceAll("VALUE", "").trim());
        }

        if (ctx.redefinesClause() != null) {
            String redefinesName = ctx.redefinesClause().IDENTIFIER().getText();
            currentPropertySchema.put("redefines", redefinesName);
            currentPropertySchema.put("description", "Redefines " + ctx.redefinesClause().IDENTIFIER().getText());
        }

        return null;
    }

    /**
     * This method is called when a level 88 entry is found. It modifies the schema
     * of the previously processed elementary item.
     */
    @Override
    public JSONObject visitLevel88Entry(CobolDataParser.Level88EntryContext ctx) {
        if (lastElementaryItemSchema == null) {
            System.err.println("Warning: Found an orphaned Level 88 condition named '" + ctx.identifier().getText() + "'. Skipping.");
            return null;
        }

        String conditionName = ctx.identifier().getText();

        String description = lastElementaryItemSchema.optString("description", "");
        if (description.isEmpty()) {
            description = "Conditional values: " + conditionName;
        } else {
            description += ", " + conditionName;
        }
        lastElementaryItemSchema.put("description", description);

        List<Object> literalValues = getLiterals(ctx.literalsList().get(0));

        JSONArray enumArray = lastElementaryItemSchema.optJSONArray("enum");
        if (enumArray == null) {
            enumArray = new JSONArray();
            lastElementaryItemSchema.put("enum", enumArray);
        }

        for (Object value : literalValues) {
            enumArray.put(value);
        }

        return null;
    }

    /**
     * Helper method to extract values from a literalsList context.
     * It handles both numeric and non-numeric (string) literals.
     */
    private List<Object> getLiterals(CobolDataParser.LiteralsListContext ctx) {
        List<Object> values = new ArrayList<>();
        for (CobolDataParser.LiteralContext literalCtx : ctx.literal()) {
            if (literalCtx.NON_NUMERIC_LITERAL() != null) {
                String text = literalCtx.NON_NUMERIC_LITERAL().getText();
                values.add(text.substring(1, text.length() - 1));
            } else if (literalCtx.NUMERIC_LITERAL() != null) {
                String text = literalCtx.NUMERIC_LITERAL().getText();
                try {
                    if (text.contains(".")) {
                        values.add(Double.parseDouble(text));
                    } else {
                        values.add(Integer.parseInt(text));
                    }
                } catch (NumberFormatException e) {
                    values.add(text);
                }
            }
        }
        return values;
    }

    private void processElementaryItem(JSONObject propertySchema, CobolDataParser.PictureClauseContext picCtx) {
        String picString = picCtx.PICTURE().getText().toUpperCase();
        propertySchema.put("cobol_pic", picString);

        Pattern pattern = Pattern.compile("\\((\\d+)\\)");
        Matcher matcher = pattern.matcher(picString);
        int length = 0;
        if (matcher.find()) {
            length = Integer.parseInt(matcher.group(1));
        } else {
            length = picString.replaceAll("[VS]", "").length();
        }

        if (picString.startsWith("X") || picString.startsWith("A")) {
            propertySchema.put("type", "string");
            propertySchema.put("maxLength", length);
        } else if (picString.startsWith("9") || picString.startsWith("S")) {
            if (picString.contains("V")) {
                propertySchema.put("type", "number");
                int decimalPlaces = picCtx.PICTURE().getText().substring(picCtx.PICTURE().getText().indexOf('V') + 1).length();
                if (decimalPlaces > 0) {
                    propertySchema.put("format", "decimal");
                    propertySchema.put("multipleOf", Math.pow(10, -decimalPlaces));
                }
            } else {
                propertySchema.put("type", "integer");
            }
        }
    }
}