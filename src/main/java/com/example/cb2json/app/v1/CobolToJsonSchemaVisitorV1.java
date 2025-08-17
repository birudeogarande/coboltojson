package com.example.cb2json.app.v1;

import com.example.cb2json.antlr4.CobolDataBaseVisitor;
import com.example.cb2json.antlr4.CobolDataParser;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeProperty;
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
 * and correctly handles Level 88 conditional names.
 */
public class CobolToJsonSchemaVisitorV1 extends CobolDataBaseVisitor<JSONObject> {

    private JSONObject rootSchema;
    private ParseTreeProperty<JSONObject> groupProperties = new ParseTreeProperty<>();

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
        super.visitCobolProgram(ctx);
        return rootSchema;
    }

    @Override
    public JSONObject visitOccursClause(CobolDataParser.OccursClauseContext ctx) {


        // The parent context is the data description entry (e.g., `05 PHONE-NUMBERS`).
        ParseTree parentDataEntry = ctx.getParent();
        String arrayName = parentDataEntry.getChild(1).getText(); // Assumes dataName is the second child

        // Create the JSON Schema for the array.
        JSONObject arraySchema = new JSONObject();
        arraySchema.put("type", "array");

        // This is a placeholder for the items within the array.
        // We will fill this in after visiting the child data items.
        JSONObject itemsSchema = new JSONObject();
        itemsSchema.put("type", "object");
        itemsSchema.put("properties", new JSONObject());
        arraySchema.put("items", itemsSchema);

        // Store the items' properties object in our map so that child visitors can add to it.
        groupProperties.put(parentDataEntry, itemsSchema.getJSONObject("properties"));

        // Put the array schema into the top-level properties object.
        this.rootSchema.put(arrayName, arraySchema);

        return null;
    }
    @Override
    public JSONObject visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        // This is the key change: we now visit level88Entry, but it doesn't return a schema.
        // Instead, it modifies the `lastElementaryItemSchema`.
        if (ctx.level88Entry() != null) {
            visitLevel88Entry(ctx.level88Entry());
            return null; // Level 88s don't create their own schema entry.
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
            // A FILLER item cannot be a parent to a Level 88, so we clear the reference.
            lastElementaryItemSchema = null;
            return null;
        }

        JSONObject currentPropertySchema = new JSONObject();

        if (ctx.pictureClause() != null) {
            processElementaryItem(currentPropertySchema, ctx.pictureClause());
            // This is an elementary item, so it can be a parent for a Level 88.
            lastElementaryItemSchema = currentPropertySchema;
        } else {
            currentPropertySchema.put("type", "object");
            currentPropertySchema.put("properties", new JSONObject());
            currentPropertySchema.put("title", name);
            // This is a group item, it cannot be a parent for a Level 88.
            lastElementaryItemSchema = null;
        }
        // Get the VALUE clause (if it exists)
        if (ctx.valueClause() != null) {
            String valueClause = ctx.valueClause().getText();
       //     System.out.println("  - VALUE clause: " + valueClause);
            currentPropertySchema.put("default", valueClause.replaceAll("VALUE", "").trim());
        }
        
        if (ctx.occursClause() != null) {
            JSONObject arraySchema = new JSONObject();
            arraySchema.put("type", "array");
            arraySchema.put("items", currentPropertySchema);

           if (ctx.occursClause().children.size() > 1) {
                // If there are multiple children, it means we have a range or a specific count.
                List<ParseTree> occursText = ctx.occursClause().children;

               List<String> list = occursText.stream().map(ParseTree::getText).toList();
                String[] parts = list.toArray(String[]::new);
                if (parts.length == 5) { // e.g., "OCCURS 1 TO 10 TIMES"
                    int minOccurs = Integer.parseInt(parts[1]);
                    int maxOccurs = Integer.parseInt(parts[3]);
                    arraySchema.put("minItems", minOccurs);
                    arraySchema.put("maxItems", maxOccurs);
                } else if (parts.length == 3) { // e.g., "OCCURS 5 TIMES"
                    int occursCount = Integer.parseInt(parts[1]);
                    arraySchema.put("minItems", occursCount);
                    arraySchema.put("maxItems", occursCount);
                }
            }
            
            currentPropertySchema = arraySchema;
        }
        
        if (ctx.redefinesClause() != null) {
            String redefinesName = ctx.redefinesClause().IDENTIFIER().getText();
            currentPropertySchema.put("redefines", redefinesName);

            currentPropertySchema.put("description", "Redefines " + ctx.redefinesClause().IDENTIFIER().getText());
        }

        if (level == 1) {
            rootSchema = currentPropertySchema;
            rootSchema.put("$schema", "http://json-schema.org/draft-07/schema#");
            rootSchema.put("title", name);
            if (!rootSchema.has("type")) {
                 rootSchema.put("type", "object");
            }
            if (!rootSchema.has("properties")) {
                 rootSchema.put("properties", new JSONObject());
            }
            
            propertiesStack.clear();
            levelStack.clear();
            
            propertiesStack.push(rootSchema.getJSONObject("properties"));
            levelStack.push(level);
        } else {
            while (!levelStack.isEmpty() && level <= levelStack.peek()) {
                propertiesStack.pop();
                levelStack.pop();
            }

            if (!propertiesStack.isEmpty()) {
                JSONObject parentProperties = propertiesStack.peek();
                parentProperties.put(name, currentPropertySchema);
            }

            if ("object".equals(currentPropertySchema.optString("type"))) {
                propertiesStack.push(currentPropertySchema.getJSONObject("properties"));
                levelStack.push(level);
            }
        }

        // Get the parent group item to handle nesting.
        ParseTree parent = ctx.getParent();
        if (groupProperties.get(parent) != null) {
            groupProperties.get(parent).put(name, rootSchema);
        } else {
            this.rootSchema.put(name, rootSchema);
        }
        
        return currentPropertySchema;
    }

    @Override
    public JSONObject visitRedefinesClause(CobolDataParser.RedefinesClauseContext ctx) {
        return super.visitRedefinesClause(ctx);
    }



    /**
     * This method is called when a level 88 entry is found. It modifies the schema
     * of the previously processed elementary item.
     */
    @Override
    public JSONObject visitLevel88Entry(CobolDataParser.Level88EntryContext ctx) {
        if (lastElementaryItemSchema == null) {
            // This indicates an orphaned Level 88, which is a syntax error in COBOL.
            // We'll just ignore it.
            System.err.println("Warning: Found an orphaned Level 88 condition named '" + ctx.identifier().getText() + "'. Skipping.");
            return null;
        }

        String conditionName = ctx.identifier().getText();
        
        // Append the condition name to the parent's description for documentation.
        String description = lastElementaryItemSchema.optString("description", "");
        if (description.isEmpty()) {
            description = "Conditional values: " + conditionName;
        } else {
            description += ", " + conditionName;
        }
        lastElementaryItemSchema.put("description", description);

        // Get the list of literal values for this condition.
//        CobolDataParser.LiteralsListContext ctxLiterals = ctx.literalsList().getFirst();
        List<Object> literalValues = getLiterals(ctx.literalsList().get(0));

        // Add the values to the parent's `enum` list.
        JSONArray enumArray = lastElementaryItemSchema.optJSONArray("enum");
        if (enumArray == null) {
            enumArray = new JSONArray();
            lastElementaryItemSchema.put("enum", enumArray);
        }

        for (Object value : literalValues) {
            enumArray.put(value);
        }
        
        return null; // This visit does not return a new schema object.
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
                // Remove the surrounding quotes
                values.add(text.substring(1, text.length() - 1));
            } else if (literalCtx.NUMERIC_LITERAL() != null) {
                String text = literalCtx.NUMERIC_LITERAL().getText();
                // Try to parse as Integer, fall back to Double if it has a decimal.
                try {
                    if (text.contains(".")) {
                        values.add(Double.parseDouble(text));
                    } else {
                        values.add(Integer.parseInt(text));
                    }
                } catch (NumberFormatException e) {
                    // If parsing fails, add as string.
                    values.add(text);
                }
            }
            // Note: FIGURATIVE_CONSTANT and THROUGH_THRU clauses are not implemented here for simplicity.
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