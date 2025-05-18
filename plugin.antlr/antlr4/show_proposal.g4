grammar show_proposal;

document
    : (placeholder | breakPage | LINE_END  | listStart | contentText)* EOF ;

contentText
    : TEXT_CONTENT ;

segment
    : TEXT_CONTENT ;

listStart
    : '#' segment ;

placeholder
    : '{' segment '}' ;

breakPage
    : '{break}' ;

TEXT_CONTENT
    : ~[\r\n{}#0-9]+ ;

WS
    : [ \t]+ ;

LINE_END
    : '\r'?'\n'->skip;