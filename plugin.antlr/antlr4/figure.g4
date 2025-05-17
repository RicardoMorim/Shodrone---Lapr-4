grammar figure;

start: script EOF;

script: version declaration+ commands;

version: 'DSL' 'version' VERSION';';

declaration: TYPE VARNAME (( '=' valueExpr)|constructor)? ';';

valueExpr
    : NUMBER
    | STRING
    | position
    | VARNAME
    | mathExpr
    | WORD
    | BOOLEAN
    ;

mathExpr: (NUMBER|WORD) (('+'|'-'|'*'|'/'|'%') (NUMBER|WORD))+;

position: '(' NUMBER ',' NUMBER ',' NUMBER ')';

constructor: '('args')';
args: arg (',' arg )*;

arg
    : VARNAME
    |position
    |STRING
    |NUMBER
    |mathExpr
    |WORD
    |BOOLEAN
    ;

commands: (command|separation)*;

command: ((objFunctionCall | dslfunction)';');

objFunctionCall: VARNAME '.' callExpr;
callExpr:FNAME ('('args')')?;

dslfunction: callExpr;



separation
    : 'group' commands 'endgroup'
    | 'before' commands 'endbefore'
    | 'after' commands 'endafter'
    ;


TYPE: 'DroneType'|'Position'|'Velocity'|'Distance'|'Line'|'Rectangle'|'Circle'|'Circumference';
FNAME: 'lightsOn'|'lightsOff'|'move'|'rotate'|'pause'|'movePos';
LETTER: [a-zA-Z] ;
VARNAME: [a-z](LETTER)*;
WORD: [a-zA-Z]+ ;
STRING : '"' ( ~["] )* '"' ;
NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;
BOOLEAN: (('t'|'T')('r'|'R')('u'|'U')('e'|'E')) | (('f'|'F')('a'|'A')('l'|'L')('s'|'S')('e'|'E'));
VERSION: [0-9]+ ('.'[0-9]+)*;
WS: [ \t\r\n]+ -> skip;