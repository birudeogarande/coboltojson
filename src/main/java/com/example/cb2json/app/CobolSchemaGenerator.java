package com.example.cb2json.app;

import com.example.cb2json.antlr4.CobolDataBaseVisitor;
import com.example.cb2json.antlr4.CobolDataParser;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class CobolSchemaGenerator extends CobolDataBaseVisitor<Void> {

    private JSONObject schema;
    private JSONObject currentProperties;
    private JSONArray currentRequired;
    private Stack<JSONObject> propertyStack;

    public CobolSchemaGenerator() {
        this.schema = new JSONObject();
        schema.put("type", "object");
        schema.put("properties", new JSONObject());
        schema.put("required", new JSONArray());
        this.currentProperties = schema.getJSONObject("properties");
        this.currentRequired = schema.getJSONArray("required");
        this.propertyStack = new Stack<>();
    }

    public JSONObject getSchema() {
        return schema;
    }

    @Override
    public Void visitDataDivision(CobolDataParser.DataDivisionContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public Void visitWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public Void visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        int level;
        String identifier = null;
        if (ctx.LEVEL_01() != null) {
            level = Integer.parseInt(ctx.LEVEL_01().getText());
        } else if (ctx.LEVEL_02_49() != null) {
            level = Integer.parseInt(ctx.LEVEL_02_49().getText());
        } else if (ctx.level88Entry() != null && ctx.level88Entry().LEVEL_88()!=null) { // Handling 88 level explicitly, if level_number is only for 01-49
            level = Integer.parseInt(ctx.level88Entry().LEVEL_88().getText());
            CobolDataParser.Level88EntryContext level88Ctx = ctx.level88Entry();
             identifier = level88Ctx.identifier().getText(); // Get 'ACTIVE', 'INACTIVE', etc.

        } else {
            // This case should ideally not happen if your grammar is correct
            // but it's good for robustness or debugging
            level = -1; // Or throw an exception, or log an error
            System.err.println("Warning: Could not determine level number for entry: " + ctx.getText());
        }

        // For level 88 entries, we handle them differently
        if (identifier==null)
         identifier = ctx.identifier().getText();

//        int level = Integer.parseInt(ctx.LEVEL_02_49().getText());
//        String identifier = ctx.identifier().getText();

        // Handle hierarchy
        while (!propertyStack.isEmpty() && getLevelFromStack(propertyStack.peek()) >= level) {
            propertyStack.pop();
            if (!propertyStack.isEmpty()) {
                currentProperties = propertyStack.peek().getJSONObject("properties");
                currentRequired = propertyStack.peek().getJSONArray("required");
            } else {
                currentProperties = schema.getJSONObject("properties");
                currentRequired = schema.getJSONArray("required");
            }
        }

        JSONObject propertyData = new JSONObject();
       // propertyData.put("type", "string"); // Default type

        // Handle PICTURE clause
        if (ctx.pictureClause() != null) {
            String pictureString = ctx.pictureClause().PICTURE().getText();
            if (pictureString.contains("X")) {
                propertyData.put("type", "string");
                Integer length = getPicLength(pictureString);
                if (length != null) {
                    propertyData.put("maxLength", length);
                }
            } else if (pictureString.contains("9")) {
                if (pictureString.contains("V")) {
                    propertyData.put("type", "number");
                } else {
                    propertyData.put("type", "integer");
                }
                if (pictureString.contains("S")) {
                    // For signed numbers, range can be represented by minimum/maximum
                    propertyData.put("minimum", -Double.MAX_VALUE); // Example value
                    propertyData.put("maximum", Double.MAX_VALUE);  // Example value
                }
                Integer length = getPicLength(pictureString);
                if (length != null) {
                    propertyData.put("maxLength", length); // Represents character length
                }
            }
        }

        // Handle OCCURS clause
        if (ctx.occursClause() != null) {
            int minOccurs = Integer.parseInt(ctx.occursClause().INTEGER(0).getText());
            JSONObject arrayItems = propertyData; // Current property becomes the item definition
            propertyData = new JSONObject();
            propertyData.put("type", "array");
            propertyData.put("items", arrayItems);
            propertyData.put("minItems", minOccurs);

            if (ctx.occursClause().INTEGER().size() > 1) {
                int maxOccurs = Integer.parseInt(ctx.occursClause().INTEGER(1).getText());
                propertyData.put("maxItems", maxOccurs);
                // For "OCCURS DEPENDING ON", a more elaborate schema is needed
            } else {
                propertyData.put("maxItems", minOccurs);
            }
        }

        // Handle REDEFINES clause (simplified for this example)
        if (ctx.redefinesClause() != null) {
            // For simplicity, we'll ignore REDEFINES here.
            // A full implementation would need to consider creating multiple schemas or using 'oneOf'.
            System.err.println("Ignoring REDEFINES clause for: " + identifier);
        }

        // Map COBOL names to JSON names (e.g., replace hyphens with underscores)
        String jsonIdentifier = identifier.replace('-', '_').toLowerCase();

        // Add to schema
        currentProperties.put(jsonIdentifier, propertyData);
        currentRequired.put(jsonIdentifier);

        // Update stack for nested structures
        if (propertyData.has("properties")) { // Check if it's a group item
            propertyStack.push(propertyData);
            currentProperties = propertyData.getJSONObject("properties");
            currentRequired = propertyData.getJSONArray("required");
        }

        return visitChildren(ctx);
    }

    private Integer getPicLength(String pictureString) {
        Pattern pattern = Pattern.compile("\\((\\d+)\\)");
        Matcher matcher = pattern.matcher(pictureString);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return null;
    }

    // Helper to get level from a JSONObject in the stack (assuming it's a group item)
    private int getLevelFromStack(JSONObject obj) {
        // This is a simplification. A real implementation might store the level explicitly
        // as a custom attribute or deduce it based on the identifier within the schema.
        // For this example, we assume we want to pop up the stack if the next level is less than or equal to the current.
        // It's a pragmatic approach for handling hierarchy in the absence of explicit level info in the JSON object itself.
        return 99; // Assume highest level for stack elements for simplicity, forcing pops.
    }
}