grammar show;

// Parser rules
start: script EOF;

script: version showDefinitions variableDeclarations showBlock finishConfiguration?;

version: 'DSL' 'version' VERSION ';';

showDefinitions
    : showDefinition+
    ;

showDefinition
    : 'ShowDescription' STRING ';'
    | 'ShowTime' STRING ';'
    | 'Duration' POSITIVENUMBER ';'
    | 'DroneCount' POSITIVENUMBER ';'
    | 'ExclusivityContract' STRING ';'
    ;

variableDeclarations
    : variableDeclaration+
    ;

variableDeclaration
    : TYPE IDENTIFIER (('=' value) | constructor)? ';'
    ;

value
    : POSITIVENUMBER
    | NUMBER
    | STRING
    | position
    | IDENTIFIER
    | mathExpr
    | BOOLEAN
    ;

position: '(' (POSITIVENUMBER|NUMBER) ',' (POSITIVENUMBER|NUMBER) ',' (POSITIVENUMBER|NUMBER) ')';

mathExpr
    : mathTerm (('+'|'-') mathTerm)*
    ;

mathTerm
    : mathFactor (('*'|'/'|'%') mathFactor)*
    ;

mathFactor
    : POSITIVENUMBER
    | NUMBER
    | IDENTIFIER
    | CONSTANT
    | '(' mathExpr ')'
    ;

constructor: '(' args ')';
args: arg (',' arg)*;

arg
    : IDENTIFIER
    | position
    | STRING
    | POSITIVENUMBER
    | NUMBER
    | mathExpr
    | COLOR
    | BOOLEAN
    | IDENTIFIER '=' value
    ;

showBlock: 'Show' '{' showElement* '}';

showElement
    : figureBlock
    | transitionBlock
    ;

figureBlock
    : 'Figure' STRING '{' figureContent '}'
    ;

figureContent
    : figureProperty* figureElement* (block | command)*
    ;

figureProperty
    : 'Duration' POSITIVENUMBER ';'
    | 'Type' FIGURE_TYPE ';'
    ;

figureElement
    : FIGURE_ELEMENT_TYPE IDENTIFIER constructor ';'
    ;

transitionBlock
    : 'Transition' '{' transitionContent '}'
    ;

transitionContent
    : ('Duration' POSITIVENUMBER ';')? (block | command)*
    ;

finishConfiguration
    : 'FinishConfiguration' '{' commands '}'
    ;

commands: (command | block)*;

command: ((objectMethod | function) ';');

objectMethod: IDENTIFIER '.' function;
function: FUNCTION_NAME ('(' args ')')?;

block
    : 'before' commands 'endbefore'
    | 'group' commands 'endgroup'
    | 'after' commands 'endafter'
    ;

// Lexer rules
TYPE: 'DroneType' | 'Position' | 'Velocity' | 'Distance';
FIGURE_ELEMENT_TYPE: 'Line' | 'Rectangle' | 'Circle' | 'Circumference';
FIGURE_TYPE: 'STATIC' | 'DYNAMIC';
FUNCTION_NAME: 'lightsOn' | 'lightsOff' | 'move' | 'rotate' | 'pause' | 'wave' | 'returnToBase';
CONSTANT: 'PI';
COLOR: 'RED' | 'GREEN' | 'YELLOW' | 'BLUE' | 'WHITE' | 'BLACK' | 'GRAY'
      | 'ORANGE' | 'PURPLE' | 'PINK' | 'BROWN' | 'CYAN' | 'MAGENTA';
IDENTIFIER: [a-zA-Z][a-zA-Z0-9_]*;
STRING: '"' (~["\r\n])* '"';
POSITIVENUMBER: [0-9] [0-9]*;
NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;
BOOLEAN: ('TRUE'|'true') | ('FALSE'|'false');
VERSION: [0-9]+ ('.' [0-9]+)*;
COMMENT: '//' ~[\r\n]* -> skip;
WS: [ \t\r\n]+ -> skip;