package com.example.cb2json.app;

import com.example.cb2json.antlr4.CobolDataBaseVisitor;
import com.example.cb2json.antlr4.CobolDataParser;
import org.json.JSONObject;

import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This visitor class walks the ANTLR parse tree and builds a JSON schema.
 * It uses a stack to manage the hierarchy of the COBOL data structure.
 * It extends the generated CobolDataBaseVisitor.
 */
public class CobolToJsonSchemaVisitor extends CobolDataBaseVisitor<JSONObject> {

    private JSONObject rootSchema;
    private final Stack<JSONObject> propertiesStack = new Stack<>();
    private final Stack<Integer> levelStack = new Stack<>();

    /**
     * The main entry point for the visitor traversal.
     * It ensures the whole tree is visited and then returns the final schema.
     */
    @Override
    public JSONObject visitCobolProgram(CobolDataParser.CobolProgramContext ctx) {
        // This will trigger visits to children (like workingStorageSection)
        super.visitCobolProgram(ctx);
        // After all children have been visited, the rootSchema instance variable will be populated.
        return rootSchema;
    }

    @Override
    public JSONObject visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        // Skip level 88 entries as they define conditions, not data structures.
        if (ctx.level88Entry() != null) {
            return null;
        }

        // Determine the level number (01 or 02-49)
        int level;
        if (ctx.LEVEL_01() != null) {
            level = Integer.parseInt(ctx.LEVEL_01().getText());
        } else if (ctx.LEVEL_02_49() != null) {
            level = Integer.parseInt(ctx.LEVEL_02_49().getText());
        } else {
            return null; // Should not happen with a valid grammar match
        }

        String name = ctx.identifier().getText();

        // Ignore FILLER fields as they are unnamed placeholders.
        if ("FILLER".equalsIgnoreCase(name)) {
            return null;
        }

        JSONObject currentPropertySchema = new JSONObject();

        // Determine if it's a group item (no PIC clause) or an elementary item (has PIC clause)
        if (ctx.pictureClause() != null) {
            processElementaryItem(currentPropertySchema, ctx.pictureClause());
        } else {
            // This is a group item, so it's a JSON object with its own properties.
            currentPropertySchema.put("type", "object");
            currentPropertySchema.put("properties", new JSONObject());
            currentPropertySchema.put("title", name);
        }

        // If there's an OCCURS clause, wrap the current schema definition in an array schema.
        if (ctx.occursClause() != null) {
            JSONObject arraySchema = new JSONObject();
            arraySchema.put("type", "array");
            arraySchema.put("items", currentPropertySchema);

            // Your grammar supports more complex OCCURS, here we handle the simple `OCCURS N TIMES` case.
            if (ctx.occursClause().INTEGER(0) != null) {
                int occursCount = Integer.parseInt(ctx.occursClause().INTEGER(0).getText());
                arraySchema.put("minItems", occursCount);
                arraySchema.put("maxItems", occursCount);
            }

            // The property itself is now the array, which contains items of the original type.
            currentPropertySchema = arraySchema;
        }

        // Add a note for REDEFINES. A full implementation would likely use `oneOf` or `anyOf`.
        if (ctx.redefinesClause() != null) {
            currentPropertySchema.put("description", "Redefines " + ctx.redefinesClause().IDENTIFIER().getText());
        }

        // --- Hierarchy Management ---

        if (level == 1) {
            // This is the root 01-level item of our schema.
            rootSchema = currentPropertySchema;
            rootSchema.put("$schema", "http://json-schema.org/draft-07/schema#");
            rootSchema.put("title", name);
            if (!rootSchema.has("type")) {
                rootSchema.put("type", "object");
            }
            if (!rootSchema.has("properties")) {
                rootSchema.put("properties", new JSONObject());
            }

            // Clear stacks to start fresh for this record definition.
            propertiesStack.clear();
            levelStack.clear();

            propertiesStack.push(rootSchema.getJSONObject("properties"));
            levelStack.push(level);
        } else {
            // This is a nested item. Find its parent in the stack.
            // Pop the stack until we find a level number less than the current level.
            while (!levelStack.isEmpty() && level <= levelStack.peek()) {
                propertiesStack.pop();
                levelStack.pop();
            }

            // Add the new property to its parent's 'properties' object.
            if (!propertiesStack.isEmpty()) {
                JSONObject parentProperties = propertiesStack.peek();
                parentProperties.put(name, currentPropertySchema);
            }

            // If this new item is a group item, push its 'properties' object onto the stack
            // so that subsequent, deeper-nested items can be added to it.
            if ("object".equals(currentPropertySchema.optString("type"))) {
                propertiesStack.push(currentPropertySchema.getJSONObject("properties"));
                levelStack.push(level);
            }
        }

        // We return the created schema for this specific node, though the main result
        // is managed via the `rootSchema` instance variable.
        return currentPropertySchema;
    }

    /**
     * Analyzes a PIC clause to determine the corresponding JSON Schema type and constraints.
     */
    private void processElementaryItem(JSONObject propertySchema, CobolDataParser.PictureClauseContext picCtx) {
        String picString = picCtx.PICTURE().getText().toUpperCase();
        propertySchema.put("cobol_pic", picString);

        // Regex to find the repeat count like (10)
        Pattern pattern = Pattern.compile("\\((\\d+)\\)");
        Matcher matcher = pattern.matcher(picString);
        int length = 0;
        if (matcher.find()) {
            length = Integer.parseInt(matcher.group(1));
        } else {
            // If no repeat count, calculate length from characters (excluding V, S)
            length = picString.replaceAll("[VS]", "").length();
        }

        if (picString.startsWith("X") || picString.startsWith("A")) {
            propertySchema.put("type", "string");
            propertySchema.put("maxLength", length);
        } else if (picString.startsWith("9") || picString.startsWith("S")) {
            if (picString.contains("V")) {
                propertySchema.put("type", "number");
                // More detailed format validation could be added here.
            } else {
                propertySchema.put("type", "integer");
            }
        }
    }
}