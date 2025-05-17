grammar figure;

start: script EOF;

script: version declaration+ commands;

version: 'DSL' 'version' VERSION';';

declaration: TYPE VARNAME (( '=' valueExpr)|constructor)? ';';

valueExpr
    : NUMBER
    | STRING
    | POSITION
    | VARNAME
    | mathExpr
    ;

mathExpr: (NUMBER|WORD) (('+'|'-'|'*'|'/'|'%') (NUMBER|WORD))+;

constructor: '('args')';
args: arg (',' arg )*;

arg
    : VARNAME
    |POSITION
    |STRING
    |NUMBER
    |mathExpr
    ;

commands: (command|separation)*;
command: ((objFunctionCall | dslfunction)';');

objFunctionCall: VARNAME '.' callExpr;
dslfunction: callExpr;
callExpr:FUNC_NAME ('('args')')?;


separation: GROUP commands E_GROUP
| BEFORE commands E_BEFORE
| AFTER commands E_AFTER
;



LETTER: [a-zA-Z] ;
WORD: [a-zA-Z]+ ;
POSITION: '('NUMBER ( ',' NUMBER){2}')' ;
STRING : '"' ( ~["] )* '"' ;
BOOLEAN: (('t'|'T')('r'|'R')('u'|'U')('e'|'E')) | (('f'|'F')('a'|'A')('l'|'L')('s'|'S')('e'|'E'));
NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;
WS: [ \t\r\n]+ -> skip;

TYPE: 'DroneType'|'Position'|'Velocity'|'Distance'|'Line'|'Rectangle'|'Circle'|'Circumference';
FUNC_NAME: 'lightsOn'|'lightsOff'|'move'|'rotate'|'pause'|'movePos';
GROUP: 'group';
E_GROUP: 'endgroup';
BEFORE: 'before';
E_BEFORE: 'endbefore';
AFTER: 'after';
E_AFTER: 'endafter';

VARNAME: ([a-z](NUMBER|LETTER)*);

VERSION: [0-9]+ ('.'[0-9]+)*;