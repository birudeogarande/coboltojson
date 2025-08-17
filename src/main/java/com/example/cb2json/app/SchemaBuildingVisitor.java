package com.example.cb2json.app;

import com.example.cb2json.antlr4.CobolDataBaseVisitor;
import com.example.cb2json.antlr4.CobolDataParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SchemaBuildingVisitor extends CobolDataBaseVisitor<ObjectNode> {
    private final ObjectMapper mapper;
    private final Map<String, ArrayNode> redefinesGroups = new HashMap<>();

    public SchemaBuildingVisitor(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public ObjectNode visitCobolProgram(CobolDataParser.CobolProgramContext ctx) {
        return visit(ctx.dataDivision());
    }

    @Override
    public ObjectNode visitDataDivision(CobolDataParser.DataDivisionContext ctx) {
        ObjectNode root = mapper.createObjectNode();
        root.put("type", "object");
        ObjectNode properties = mapper.createObjectNode();

        for (CobolDataParser.WorkingStorageSectionContext ws : ctx.workingStorageSection()) {
            ObjectNode wsProps = visit(ws);
            if (wsProps != null) {
                // Merge properties from working storage section into root properties
                wsProps.fields().forEachRemaining(entry ->
                        properties.set(entry.getKey(), entry.getValue())
                );
            }
        }

        root.set("properties", properties);
        return root;
    }

    @Override
    public ObjectNode visitDataDescriptionEntry(CobolDataParser.DataDescriptionEntryContext ctx) {
        String name = "";
        if (ctx.identifier()!=null){
            name = ctx.identifier().getText();
        }
        ObjectNode field = mapper.createObjectNode();

        // Infer type from PIC
        if (ctx.pictureClause() != null) {
            String pic = ctx.pictureClause().getText();
            if (pic.matches("9.*")) field.put("type", "integer");
            else field.put("type", "string");
        } else {
            field.put("type", "string");
        }

        // Handle OCCURS
        if (ctx.occursClause() != null) {
            ObjectNode array = mapper.createObjectNode();
            array.put("type", "array");
            ObjectNode items = mapper.createObjectNode();
            items.put("type", field.get("type").asText());
            array.set("items", items);
            field = array;
        }

        // Handle 88-level condition names
//        ctx.level88Entry().literalsList().forEach(lit -> {
//            String enumValue = lit.getText().replace("'", "").replace("\"", "");
//            if (!field.has("enum")) {
//                ArrayNode enums = mapper.createArrayNode();
//                enums.add(enumValue);
//                field.set("enum", enums);
//            } else {
//                field.get("enum").add(enumValue);
//            }
//        });

        if (ctx.level88Entry() !=null && !ctx.level88Entry().literalsList().isEmpty()) {
            ArrayNode enums = mapper.createArrayNode();
            List<CobolDataParser.LiteralsListContext> literalsList = ctx.level88Entry().literalsList();
            for (CobolDataParser.LiteralsListContext lit : literalsList) {
                for (CobolDataParser.LiteralContext literal : lit.literal()) {
                    enums.add(literal.getText().replace("'", "").replace("\"", ""));
                }
            }

            field.put("type", "string");
            field.set("enum", enums);
        }

        ObjectNode wrapper = mapper.createObjectNode();

        wrapper.set(name, field);
        return wrapper;
    }

    @Override
    public ObjectNode visitLevel88Entry(CobolDataParser.Level88EntryContext ctx) {
        ObjectNode props = mapper.createObjectNode();
        String name = ctx.identifier().getText();

        ArrayNode enumValues = mapper.createArrayNode();
        ctx.literalsList().forEach(lit ->
            enumValues.add(lit.getText().replace("'", "").replace("\"", ""))
        );

        ObjectNode field = mapper.createObjectNode();
        field.put("type", "string");
        field.set("enum", enumValues);

        props.set(name, field);
        return props;
    }

    // ------------------ helpers -------------------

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
// com.example.cb2json.antlr4.CobolDataParser.LiteralsListContext.literal()
    private List<String> extractValues(CobolDataParser.ValueClauseContext ctx) {
        List<String> values = new ArrayList<>();
        if (ctx.literalsList() != null) {

            ctx.literalsList().forEach(
                lit -> values.add(lit.getText().replace("'", "").replace("\"", ""))
            );

//            for (CobolDataParser.LiteralContext lit : ctx.literalsList().literal()) {
//                values.add(lit.getText().replace("'", "").replace("\"", ""));
//            }
        }
        return values;
    }

    @Override
    public ObjectNode visitWorkingStorageSection(CobolDataParser.WorkingStorageSectionContext ctx) {
        ObjectNode props = mapper.createObjectNode();
        for (CobolDataParser.DataDescriptionEntryContext entry : ctx.dataDescriptionEntry()) {
            ObjectNode field = visit(entry);
            if (field != null) {
                field.fields().forEachRemaining(e -> props.set(e.getKey(), e.getValue()));
            }
        }
        return props;
    }
}