
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01  CUSTOMER-PROFILE.
           05  CUSTOMER-INFO.
               10  CUSTOMER-ID            PIC 9(10).
               10  CUSTOMER-NAME          PIC X(50).
           05  CONTACT-INFO.
               10  EMAIL-ADDRESS          PIC X(50).
               10  PHONE-NUMBER           PIC 9(10).
                   88 MOBILE-NUMBER       VALUE '7777777777'.
                   88 WORK-NUMBER         VALUE '1111111111' THRU '1111111119'.
           05  ACCOUNT-STATUS             PIC X(1).
                   88 STATUS-ACTIVE       VALUE 'A'.
                   88 STATUS-INACTIVE     VALUE 'I'.
           05  STATUS-CODE REDEFINES ACCOUNT-STATUS PIC 9.
           05  ORDER-HISTORY OCCURS 5 TIMES.
               10  ORDER-ID               PIC 9(5).
               10  ORDER-DATE             PIC 9(8).
               10  ORDER-TOTAL            PIC 9(5)V99.