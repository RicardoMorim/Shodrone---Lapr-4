grammar drone;

// Parser rules
start: script EOF;

script: version declaration* instructions;

version: DRONETYPE 'programming' 'language' 'version' (NUMBER | NEGATIVE);

declaration: TYPE VARNAME '=' value ';';

value
    : NUMBER
    | NEGATIVE
    | position
    | arrayOfPositions
    | vectorOp
    | VARNAME
    | mathExpr
    ;

position: '(' (NUMBER|NEGATIVE) ',' (NUMBER|NEGATIVE) ',' (NUMBER|NEGATIVE) ')';
arrayOfPositions: '(' position (',' position)* ')';
vectorOp: position ('-'|'+') position;

mathExpr
    : mathTerm (('+'|'-') mathTerm)*
    ;

mathTerm
    : mathFactor (('*'|'/'|'%') mathFactor)*
    ;

mathFactor
    : NUMBER
    | NEGATIVE
    | VARNAME
    | CONST
    | '(' mathExpr ')'
    ;

// Enhanced error recovery
instructions: (instruction | errorRecovery)*?;
instruction: functionCall ';';
errorRecovery: ~';'* ';';  // Consume everything until semicolon

functionCall: FNAME '(' args? ')';
args: arg (',' arg)*;

arg
    : position
    | NUMBER
    | NEGATIVE
    | VARNAME
    | mathExpr
    | COLOR
    | arrayOfPositions
    ;

// Lexer rules (same as above)
DRONETYPE: 'DroneOne' | 'DroneTwo';
TYPE: 'Position' | 'Point' | 'Vector' | 'LinearVelocity' | 'AngularVelocity' | 'Distance' | 'Time';
FNAME: 'takeOff' | 'land' | 'move' | 'movePath' | 'moveCircle' | 'hoover' | 'lightsOn' | 'lightsOff' | 'blink';
CONST: 'PI';
COLOR: 'RED' | 'GREEN' | 'YELLOW' | 'BLUE' | 'WHITE' | 'BLACK' | 'GRAY' |
       'ORANGE' | 'PURPLE' | 'PINK' | 'BROWN' | 'CYAN' | 'MAGENTA';
VARNAME: [a-z][a-zA-Z0-9_]*;
NEGATIVE: '-' [0-9]+ ('.' [0-9]+)?;
NUMBER: [0-9]+ ('.' [0-9]+)?;
WS: [ \t\r\n]+ -> skip;