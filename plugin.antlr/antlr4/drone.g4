grammar drone;

/*
* Parser Rules
*/

start: code EOF;

code: version declarations instructions;

//BLOCO VERSION
version: 'DSL' 'version' VERSION';';
// não faz sentido
versionNumber: NUM
| versionNumber '.' versionNumber
;

//BLOCO DECLARAÇÕES
declarations: declaration+;
declaration: CLASS VARNAME (('='expression)|constructor)? ';';

constructor: '('param')';
param: paramValues (',' paramValues)*;

paramValues: VARNAME|CONST|vector3|STRING|NUM|mathExpr;

expression: NUM //intExpr
| STRING //stringExpr
| BOOL //boolExpr
| vector3
| CONST
| VARNAME
| '('mathExpr')'|mathExpr
| arrayExpr
;

//intExpr:NUM;

mathExpr: mathExprValue (('+'|'-'|'*'|'/'|'%') mathExprValue)+
//| '('mathExpr')'
//| mathExprValue
;

mathExprValue: NUM //intExpr
| CONST
| VARNAME
;

//stringExpr: STRING;
//boolExpr: BOOL;
arrayExpr: '{' (expression',')* expression '}';
vector3: '('NUM','NUM','NUM')';


//BLOCO INSTRUCTIONS
instructions: (instruction|division)*;
instruction: ((objFunctionCall | dslfunction)';');

objFunctionCall: VARNAME '.' function;
dslfunction: function;
function:FNAME ('('param')')?;

/*objFunctionCall: VARNAME '.' function ';';
dslFunctionCall: function ';';*/

division: GROUP instructions ENDGROUP
| BEFORE instructions ENDBEFORE
| AFTER instructions ENDAFTER
;

//group: 'group'instructions'endgroup';


/*
* Lexer Rules
*/

LETTER: [a-zA-Z];
STRING: '"'(LETTER|NUM)*'"'; //adicionar o resto dos caracteres
BOOL: (('t'|'T')('r'|'R')('u'|'U')('e'|'E')) | (('f'|'F')('a'|'A')('l'|'L')('s'|'S')('e'|'E'));
NUM: '-'? [0-9]+ ('.' [0-9]+)?;
//VECTOR3: '('NUM','NUM','NUM')';
WS: [ \t\r\n]+ -> skip;

//CLASS: [A-Z]+LETTER*;
CLASS: 'DroneType'|'Position'|'Velocity'|'Distance'|'Line'|'Rectangle'|'Circle'|'Circumference';
FNAME: 'lightsOn'|'lightsOff'|'move'|'rotate'|'pause'|'movePos';

GROUP: 'group';
ENDGROUP: 'endgroup';
BEFORE: 'before';
ENDBEFORE: 'endbefore';
AFTER: 'after';
ENDAFTER: 'endafter';

CONST: [A-Z]([A-Z]|NUM)*;
VARNAME: ([a-z](NUM|LETTER)*);
//FUNCTION: ('.')?LETTER+ '('((VARNAME|CONST|VECTOR3|STRING)|',')*')';
//FUNCITON_NP: '.'LETTER+;

VERSION: [0-9]+('.'[0-9]+)*;