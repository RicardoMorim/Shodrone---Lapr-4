grammar show_proposal;

document
    : header
      body
      closing
      signature
      page_break
      attachment
      EOF
    ;

header
    : greeting
      client_info
      reference_line
    ;

greeting
    : ('Dear,' | 'Dear Sirs,' | 'Exmos. Senhores') NL
    ;

client_info
    : client_name
      client_address
      client_vat
    ;

client_name: company_placeholder NL;
client_address: address_placeholder NL;
client_vat: vat_placeholder NL;

reference_line
    : ('Reference' | 'Referência') WS reference_placeholder (WS '/' WS date_placeholder)? NL
    ;

body
    : title
      content
    ;

title
    : ('Show Proposal' | 'Proposta de Show') NL NL
    ;

content
    : paragraph+
    ;

paragraph
    : text_line+ NL
    ;

text_line
    : (TEXT | placeholder | special_text | WS | PUNCTUATION)+ NL?
    ;

special_text
    : 'AI-Test©'
    | 'Shodrone'
    ;

closing
    : (closing_text NL)+
    ;

closing_text
    : 'Looking forward to hearing from you soon.'
    | 'Being certain that we will be the target of your preference.'
    | 'We subscribe at your disposal.'
    | 'Estando certos que seremos alvo da V/ preferência.'
    | 'Subscrevemo-nos ao dispor.'
    | TEXT (WS TEXT)*
    ;

signature
    : ('Best regards,' | 'Melhores cumprimentos,') NL NL
      name_placeholder NL
      'CRM Manager' NL
    ;

page_break
    : '[page break]' NL
    ;

attachment
    : attachment_header
      event_details
      NL
      drone_list
      figure_list
    ;

attachment_header
    : (('Attachment' | 'Anexo') DASH ('Show Details' | 'Detalhes do Show')) WS reference_placeholder NL NL
    ;

event_details
    : location_line
      date_line
      time_line
      duration_line
    ;

location_line
    : ('Location' | 'Local de realização') DASH gps_placeholder NL
    ;

date_line
    : ('Date' | 'Data') DASH date_placeholder NL
    ;

time_line
    : ('Time' | 'Hora') DASH time_placeholder NL
    ;

duration_line
    : ('Duration' | 'Duração') DASH number_placeholder WS ('minutes' | 'minutos') NL
    ;

drone_list
    : drone_list_header
      drone_list_item+
    ;

drone_list_header
    : '#' ('List of used drones' | 'Lista de drones utilizados') NL
    ;

drone_list_item
    : model_placeholder DASH quantity_placeholder WS (('units' | 'unidades') DOT?) NL
    ;

figure_list
    : figure_list_header
      figure_list_item+
    ;

figure_list_header
    : '#' ('List of figures' | 'Lista de figuras') NL
    ;

figure_list_item
    : position_placeholder DASH name_placeholder NL
    ;

// Placeholders específicos para diferentes tipos de dados
company_placeholder: '[' (~[\[\]\r\n])+ ']';
address_placeholder: '[' (~[\[\]\r\n])+ ']';
vat_placeholder: '[' ('PT' WS?)? [0-9 ]+ ']';
reference_placeholder: '[' (~[\[\]\r\n])+ ']';
date_placeholder: '[' (~[\[\]\r\n])+ ']';
gps_placeholder: '[' (~[\[\]\r\n])+ ']';
time_placeholder: '[' (~[\[\]\r\n])+ ']';
number_placeholder: '[' [0-9]+ ']';
model_placeholder: '[' (~[\[\]\r\n])+ ']';
quantity_placeholder: '[' [0-9]+ ']';
position_placeholder: '[' [0-9]+ ']';
name_placeholder: '[' (~[\[\]\r\n])+ ']';
url_placeholder: '[' (~[\[\]\r\n])+ ']';
value_placeholder: '[' ('€'|'$')? [0-9,.]+ ']';
placeholder: '[' (~[\[\]\r\n])+ ']';

// Lexer rules
TEXT: ~[\[\]\r\n \t,.;:–-?!©$€]+;
DASH: (WS? ('–'|'-') WS?);
DOT: '.';
PUNCTUATION: [,.;:?!©$€'"()];
WS: [ \t]+;
NL: '\r'? '\n';