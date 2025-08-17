package com.example.cb2json.controller;

import com.example.cb2json.service.CobolSchemaService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cobol-to-json-schema")
public class CobolSchemaController {

    @Autowired
    private CobolSchemaService cobolSchemaService;

    @PostMapping(consumes = MediaType.TEXT_PLAIN_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public String generateJsonSchema(@RequestBody String cobolCode) {
        JSONObject jsonSchema = cobolSchemaService.generateSchema(cobolCode);

        return jsonSchema.toString(4); // Pretty print JSON with indent 2
    }
}