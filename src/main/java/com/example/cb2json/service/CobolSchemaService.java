package com.example.cb2json.service;

import com.example.cb2json.antlr4.CobolDataLexer;
import com.example.cb2json.antlr4.CobolDataParser;
import com.example.cb2json.app.v1.MyCobolVisitor;
import com.example.cb2json.app.v1.MyCobolVisitorV1;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class CobolSchemaService {
    private final ObjectMapper mapper = new ObjectMapper();

    public JSONObject generateSchema(String cobolCode) {
        CharStream input = CharStreams.fromString(cobolCode);
        CobolDataLexer lexer = new CobolDataLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CobolDataParser parser = new CobolDataParser(tokens);
        parser.setTrace(true);

        ParseTree tree = parser.cobolProgram();

//        CobolSchemaGenerator schemaGenerator = new CobolSchemaGenerator();
//        CobolToJsonSchemaVisitorV1 visitor = new CobolToJsonSchemaVisitorV1();
        MyCobolVisitorV1 visitor = new MyCobolVisitorV1();
        JSONObject schema = visitor.visit(tree);

        return schema;
//        ObjectNode schema = mapper.createObjectNode();
//        schema.put("type", "object");
//        schema.set("properties", mapper.createObjectNode());
//
//        SchemaBuildingVisitor visitor = new SchemaBuildingVisitor(mapper);
//        ObjectNode visited = visitor.visit(tree);
//
//        schema.withObject("properties").setAll(visited);
//
//        return new JSONObject(schema.toString());
    }
}