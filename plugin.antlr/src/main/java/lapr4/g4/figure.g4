grammar figure;

// Regras do Parser
start: script EOF;

script: version declaration+ commands;

version: 'DSL' 'version' VERSION';';

declaration: TYPE VARNAME (('=' value) | constructor)? ';';

value
    : NUMBER
    | STRING
    | position
    | VARNAME
    | mathExpr
    | BOOLEAN
    ;

position: '(' NUMBER ',' NUMBER ',' NUMBER ')';

mathExpr
    : mathTerm (('+'|'-') mathTerm)*
    ;

mathTerm
    : mathFactor (('*'|'/'|'%') mathFactor)*
    ;

mathFactor
    : NUMBER
    | VARNAME
    | CONST
    | '(' mathExpr ')'
    ;

constructor: '(' args ')';
args: arg (',' arg)*;

arg
    : VARNAME
    | position
    | STRING
    | NUMBER
    | mathExpr
    | COLOR
    | BOOLEAN
    ;

commands: (command | block)*;

command: ((objFunctionCall | dslFunction) ';');

objFunctionCall: VARNAME '.' functionCall;
dslFunction: functionCall;

functionCall: FNAME ('(' args ')')?;

block
    : 'before' commands 'endbefore'
    | 'group' commands 'endgroup'
    | 'after' commands 'endafter'
    ;

// Regras do Lexer
TYPE: 'DroneType'|'Position'|'Velocity'|'Distance'|'Line'|'Rectangle'|'Circle'|'Circumference';
FNAME: 'lightsOn'|'lightsOff'|'move'|'rotate'|'pause'|'movePos';
CONST: 'PI';
COLOR: 'RED' | 'GREEN' | 'YELLOW' | 'BLUE' | 'WHITE' | 'BLACK' | 'GRAY' |
       'ORANGE' | 'PURPLE' | 'PINK' | 'BROWN' | 'CYAN' | 'MAGENTA';
VARNAME: [a-z][a-zA-Z0-9_]*;
STRING: '"' (~["])* '"';
NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;
BOOLEAN: ('TRUE'|'true') | ('FALSE'|'false');
VERSION: [0-9]+ ('.' [0-9]+)*;
WS: [ \t\r\n]+ -> skip;