package com.example.cb2json.service;

import org.json.JSONObject;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CobolSchemaServiceTest {

    @Autowired
    private CobolSchemaService cobolSchemaService;

    @Test
    @Disabled // Disable this test if you want to run it manually
    void generateSchema() {
        String cobol = getCobolString();
        JSONObject jsonObject = cobolSchemaService.generateSchema(cobol);
        System.out.println(jsonObject.toString(2)); // Pretty print JSON with indent 2
        assertNotNull(jsonObject);
    }

    private static String getCobolStringWithData() {
        return """
                IDENTIFICATION DIVISION.
                PROGRAM-ID. SampleProgram.
                DATA DIVISION.
                WORKING-STORAGE SECTION.
                01 EMPLOYEE-RECORD.
                    05 EMPLOYEE-ID         PIC 9(5).
                    05 EMPLOYEE-NAME.
                       10 FIRST-NAME       PIC X(20).
                       10 LAST-NAME        PIC X(30).
                    05 ADDRESS.
                       10 STREET          PIC X(50).
                       10 CITY            PIC X(30).
                       10 ZIP-CODE        PIC 9(5).
                    05 PHONE-NUMBERS      OCCURS 3 TIMES.
                       10 PHONE-TYPE      PIC X(4).
                       10 PHONE-NUMBER    PIC X(15).
                    05 FILLER             PIC X(100).
                """;
    }
    private static String getStr(){
        return """
                DATA DIVISION.
                WORKING-STORAGE SECTION.
                01 CUSTOMER-RECORD.
                    05 CUSTOMER-ID         PIC 9(10).
                    05 CUSTOMER-NAME.
                       10 FIRST-NAME       PIC X(20).
                       10 LAST-NAME        PIC X(30).
                    05 ADDRESS.
                       10 STREET          PIC X(50).
                       10 CITY            PIC X(30).
                       10 ZIP-CODE        PIC 9(5).
                    05 PHONE-NUMBERS      OCCURS 3 TIMES.
                       10 PHONE-TYPE      PIC X(4).
                       10 PHONE-NUMBER    PIC X(15).
                    05 FILLER             PIC X(100).
                """;
    }

    private static String getCobolString() {
        return  """
                       DATA DIVISION.
                       WORKING-STORAGE SECTION.
                       01  EMPLOYEE-FILE-RECORD.
                           05  EMPLOYEE-HEADER.
                               10  COMPANY-CODE          PIC X(3)     VALUE "ABC".
                               10  RUN-DATE              PIC 9(8)     VALUE ZEROS.
                           05  EMPLOYEE-DETAIL.
                               10  EMP-ID                PIC 9(6).
                               10  EMP-NAME              PIC X(30).
                               10  EMP-STATUS            PIC X.
                                   88  ACTIVE            VALUE 'A'.
                                   88  INACTIVE          VALUE 'I'.
                               10  EMP-GENDER            PIC X.
                                   88  MALE              VALUE 'M'.
                                   88  FEMALE            VALUE 'F'.
                               10  EMP-SALARY            PIC 9(7)V99  VALUE 0000000.00.
                               10  EMP-DEPARTMENT        PIC X(10).
                               10  EMP-POSITION          PIC X(20).
                               10  EMP-ADDRESS.
                                   15  ADDRESS-LINE-1    PIC X(40).
                                   15  ADDRESS-LINE-2    PIC X(40).
                                   15  CITY              PIC X(20).
                                   15  STATE             PIC X(2).
                                   15  ZIP-CODE          PIC 9(5).
                           05  PAYROLL-INFO.
                               10  BASIC-PAY             PIC 9(7)V99.
                               10  BONUS-PAY             PIC 9(5)V99.
                               10  TOTAL-PAY REDEFINES BONUS-PAY
                                                       PIC 9(7)V99.
                           05  EMPLOYEE-HISTORY.
                               10  HISTORY-YEAR          PIC 9(4).
                               10  HISTORY-DEPT          PIC X(10).
                               10  HISTORY-POSITION      PIC X(20).
                               10  HISTORY-SALARY        PIC 9(7)V99.
                           05  RECORD-FOOTER.
                               10  RECORD-TYPE           PIC X(1) VALUE "F".
                               
                   """;

    }

}