package com.example.cb2json.app;

import com.example.cb2json.antlr4.CobolDataBaseListener;
import com.example.cb2json.antlr4.CobolDataParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.*;

public class SchemaBuildingListener extends CobolDataBaseListener {
    private final ObjectMapper mapper;
    private final ObjectNode properties;
    private final Deque<ObjectNode> stack = new ArrayDeque<>();

    // Track redefines groups by parent field
    private final Map<String, ArrayNode> redefinesGroups = new HashMap<>();

    SchemaBuildingListener(ObjectMapper mapper, ObjectNode rootProperties) {
        this.mapper = mapper;
        this.properties = rootProperties;
        this.stack.push(rootProperties);
    }

    @Override
    public void enterDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        if (ctx.identifier() == null) return;

        String name = ctx.identifier().getText();

        ObjectNode field = mapper.createObjectNode();
        field.put("type", inferType(ctx));

        // OCCURS → array
        if (ctx.occursClause() != null) {
            ObjectNode arrayNode = mapper.createObjectNode();
            arrayNode.put("type", "array");
            ObjectNode items = mapper.createObjectNode();
            items.put("type", field.get("type").asText());
            arrayNode.set("items", items);
            field = arrayNode;
        }

        // VALUE clause → const, enum, or default
        if (ctx.valueClause() != null) {
            List<String> values = extractValues(ctx.valueClause());
            if (values.size() == 1) {
                field.put("const", values.get(0)); // single fixed value
                field.put("default", values.get(0));
            } else if (!values.isEmpty()) {
                ArrayNode enumVals = mapper.createArrayNode();
                values.forEach(enumVals::add);
                field.set("enum", enumVals);
                field.put("default", values.get(0));
            }
        }

        // REDEFINES → oneOf
        if (ctx.redefinesClause() != null) {
            String target = ctx.redefinesClause().IDENTIFIER().getText();

            // if group not already present, create oneOf array
            ArrayNode oneOfArray = redefinesGroups.computeIfAbsent(target, k -> {
                ObjectNode redefinedNode = (ObjectNode) stack.peek().get(target);
                if (redefinedNode == null) {
                    redefinedNode = mapper.createObjectNode();
                    redefinedNode.put("type", "string");
                    stack.peek().set(target, redefinedNode);
                }
                ArrayNode arr = mapper.createArrayNode();
                ObjectNode wrapper = mapper.createObjectNode();
                wrapper.set("oneOf", arr);
                stack.peek().set(target, wrapper);
                return arr;
            });

            oneOfArray.add(field);
        } else {
            stack.peek().set(name, field);
        }
    }

    @Override
    public void enterLevel88Entry(CobolDataParser.Level88EntryContext ctx) {
        String name = ctx.identifier().getText();
        ArrayNode enumValues = mapper.createArrayNode();

        ctx.literalsList().forEach(lit ->
            enumValues.add(lit.getText().replace("'", "").replace("\"", ""))
        );

        ObjectNode field = mapper.createObjectNode();
        field.put("type", "string");
        field.set("enum", enumValues);

        stack.peek().set(name, field);
    }

    private String inferType(CobolDataParser.DataDescriptionEntryContext ctx) {
        if (ctx.pictureClause() != null) {
            String pic = ctx.pictureClause().PICTURE().getText();
            if (pic.startsWith("X") || pic.startsWith("A")) return "string";
            if (pic.startsWith("9") || pic.startsWith("S")) return "integer";
        }
        if (ctx.usageClause() != null) {
            if (ctx.usageClause().COMP() != null || ctx.usageClause().COMP_3() != null)
                return "number";
        }
        return "string";
    }

    private List<String> extractValues(CobolDataParser.ValueClauseContext ctx) {
        List<String> values = new ArrayList<>();
        if (ctx.literalsList() != null) {
            for (var lit : ctx.literalsList()) {
                String val = lit.getText().replace("'", "").replace("\"", "");
                values.add(val);
            }
        }
        return values;
    }
}
