grammar CobolData;

// ======================================================================
// Parser Rules (start with lowercase)
// ======================================================================

// The top-level rule for a COBOL Data Division program
cobolProgram : dataDivision EOF;

dataDivision : 'DATA' 'DIVISION' '.' (workingStorageSection | fileSection | linkageSection)*;

// WORKING-STORAGE SECTION requires at least one data description entry
workingStorageSection : 'WORKING-STORAGE' 'SECTION' '.' (dataDescriptionEntry)+;

fileSection : 'FILE' 'SECTION' '.' (fileDescriptionEntry)*; // Adjust to + if always expecting entries

linkageSection : 'LINKAGE' 'SECTION' '.' (dataDescriptionEntry)+; // Requires at least one entry

fileDescriptionEntry : level_number identifier '.' (recordDescriptionEntry)*;

recordDescriptionEntry : level_number identifier '.' (dataDescriptionEntry)*;

level_number : LEVEL_01 | LEVEL_02_49;

pictureClause : 'PIC' ('IS')? PICTURE; // Uses the refined PICTURE lexer rule

usageClause : 'USAGE' ('IS')? (DISPLAY | COMP | COMP_3 | COMP_5);

//occursClause : 'OCCURS' INTEGER ('TO' INTEGER 'DEPENDING' 'ON' IDENTIFIER)? ('TIMES')? ;
//occursClause : OCCURS (INTEGER TIMES)? TIMES;
occursClause : 'OCCURS' (INTEGER ('TO' INTEGER 'DEPENDING' 'ON' identifier)?)? 'TIMES';

//redefinesClause : 'REDEFINES' IDENTIFIER;
redefinesClause : 'REDEFINES' IDENTIFIER (pictureClause)?; // Added (pictureClause)?

identifier : IDENTIFIER; // Defined as a lexer rule

// Literal definitions for VALUE clauses
//literal : NUMERIC_LITERAL | NON_NUMERIC_LITERAL | FIGURATIVE_CONSTANT;
//literalsList : literal (WS+ literal)*; // For cases like VALUES "A" "B" "C"

// For 01-49 level items
//valueClause : 'VALUE' ('IS' | 'ARE')? literalsList (THROUGH_THRU literalsList)? ;

// For 88 level items (mandatory VALUE, no PIC/REDEFINES/USAGE allowed directly within its definition)
level88Entry : LEVEL_88 identifier 'VALUE' ('IS' | 'ARE')? literalsList (THROUGH_THRU literalsList)? ;

//valueClause : 'VALUE' ('IS' | 'ARE')? literalsList (THROUGH_THRU literalsList)? ;
//literalsList : literal (WS+ literal)*;
literal : NUMERIC_LITERAL | NON_NUMERIC_LITERAL | FIGURATIVE_CONSTANT;


valueClause : 'VALUE' (WS+)? ('IS' (WS+)? | 'ARE' (WS+)?)? literalsList (WS+ THROUGH_THRU (WS+)? literalsList)? (WS+)? ;

literalsList : literal (WS+ literal)* (WS+)? ; // (WS+)? at end

dataDescriptionEntry
    : (LEVEL_01 | LEVEL_02_49) (WS+)? identifier (WS+)?
        (pictureClause (WS+)?)?
        (usageClause (WS+)?)?
        (occursClause (WS+)?)?
        (valueClause (WS+)?)? // Optional for standard items
        (redefinesClause (WS+)?)? '.' // The period is expected here
| level88Entry (WS+)? '.' // Level 88 is a distinct type of entry, must have its own dot
;
// ======================================================================
// Lexer Rules (start with uppercase) - Order is CRITICAL for precedence
// ======================================================================

// Keywords and specific tokens first to ensure they are not matched as IDENTIFIER

LEVEL_01 : '01';
LEVEL_02_49 : '0' [2-9] | [1-4] [0-9];
LEVEL_88 : '88'; // Must be before IDENTIFIER

DISPLAY : 'DISPLAY';
COMP : 'COMP';
COMP_3 : 'COMP-3';
COMP_5 : 'COMP-5';
INTEGER : [0-9]+; // Used by PICTURE and NUMERIC_LITERAL

THROUGH_THRU : 'THROUGH' | 'THRU'; // Must be before IDENTIFIER

FIGURATIVE_CONSTANT : 'ZERO' | 'ZEROS' | 'ZEROES' | 'SPACE' | 'SPACES' | 'QUOTE' | 'QUOTES' | 'HIGH-VALUE' | 'HIGH-VALUES' | 'LOW-VALUE' | 'LOW-VALUES'; // Must be before IDENTIFIER

PICTURE :
    (  'X' | 'A' | '9' | 'S' | 'V' | 'Z' | '$' | '*' | '+' | '-' | ',' | '0' | '/' | 'B' /*| 'CR' | 'DB' */ )+ // Basic chars
    ( '(' INTEGER ')' )? // Optional repeat count
    ( 'V' ( '9' | 'Z' )+ ( '(' INTEGER ')' )? )? // Handles implied decimal (V99)
    ;


// IMPORTANT: If your COBOL uses 'CR' or 'DB' within the PICTURE string (e.g., PIC $9(5)CR),
// you'll need to add 'CR' | 'DB' as alternatives in the PICTURE rule's character set.
// For example: ( 'X' | ... | 'CR' | 'DB' )+
NUMERIC_LITERAL : ('+' | '-')? INTEGER ('.' INTEGER)?;

NON_NUMERIC_LITERAL : '"' (~'"')* '"' | '\'' (~'\'')* '\'';

// Specific rules that might be single digits or overlap with identifiers, first.


// Generic Identifier (must come after all specific keywords)
// This rule allows for identifiers like EMPLOYEE-FILE-RECORD, COMPANY-CODE
IDENTIFIER
    : [A-Z] ( LETTER | DIGIT | '-' )* ( LETTER | DIGIT )? // Starts with letter, allows internal hyphens, ideally ends with letter/digit
    | [A-Z] // Handles single-letter identifiers like 'A', 'I', 'M', 'F'
    ;

// Fragments for reusability within lexer rules
fragment LETTER : [A-Z] ;
fragment DIGIT  : [0-9] ;


WS : [ \t\r\n]+ -> skip; // Skips spaces, tabs, carriage returns, and newlines

COMMENT_LINE : '*' ~[\r\n]* -> skip; // Skips comment lines (lines starting with *)
// Note: COBOL comments can also be `*` in column 7. This rule catches a general `*` anywhere.
// For strict column-7 comments, you'd need more complex lexer modes or semantic predicates.

