grammar show_proposal;

options {
    caseInsensitive = true;
}


start: (CONTENT | att)+;
att: ATTRIBUTE;


ATTRIBUTE:
    '[' 'customer representative name' ']'
    | '[' 'company name' ']'
    | '[' 'address with postal code and country' ']'
    | '[' 'VAT Number' ']'
    | '[' 'proposal number' ']'
    | '[' 'date' ']'
    | '[' 'link to show video' ']'
    | '[' 'link to show\'s simulation video' ']'
    | '[' 'insurance amount' ']'
    | '[' 'valor do seguro' ']'
    | '[' 'CRM Manager Name' ']'
    | '[' 'show proposal number' ']'
    | '[' 'GPS coordinates of the location' ']'
    | '[' 'date of the event' ']'
    | '[' 'time of the event' ']'
    | '[' 'duration' ']'
    | '[' 'model' ']'
    | '[' 'quantity' ']'
    | '[' 'position in show' ']'
    | '[' 'figure name' ']'
    | '[' 'page break' ']'
    ;

fragment NOT_BRACKETS : ~('['|']');
CONTENT : (NOT_BRACKETS)+;

WS: [ \t\r\n] -> skip;