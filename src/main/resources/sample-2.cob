       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01  EMPLOYEE-RECORD.
           05  EMPLOYEE-ID        PIC 9(5).
           05  EMPLOYEE-NAME.
               10  FIRST-NAME     PIC X(20).
               10  LAST-NAME      PIC X(30).
           05  ADDRESS.
               10  STREET         PIC X(50).
               10  CITY           PIC X(30).
               10  ZIP-CODE       PIC 9(5).
           05  PHONE-NUMBERS OCCURS 3 TIMES.
               10  PHONE-TYPE     PIC X(4).
               10  PHONE-NUMBER   PIC X(15).
           05  FILLER            PIC X(100).
           05  EMPLOYMENT-STATUS.
               10  STATUS-CODE   PIC X(1).
                   88 ACTIVE     VALUE 'A'.
                   88 INACTIVE   VALUE 'I'.