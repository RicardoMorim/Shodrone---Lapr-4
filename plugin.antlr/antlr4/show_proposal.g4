grammar show_proposal;

// Regras do Parser
start: proposal EOF;

proposal: header reference mainBody pageBreak annex;

header: salutation clientNames address vatNumber;

salutation: 'Exmos. Senhores' NL;
clientNames: TEXT NL;  // Aceita nomes separados por vírgula: "João, Rita, Manuel"
address: streetAddress postalCode country;
streetAddress: STREETADDRESS ;  // Aceita qualquer texto até encontrar o código postal
postalCode: POSTALCODE;
country: TEXT NL;  // Captura o endereço completo incluindo código postal e país
vatNumber: VAT NL;


reference: 'Referência' proposalNumber '/' date NL 'Proposta de Show' NL;
proposalNumber: VALUE;
date: VALUE;

mainBody: introText insuranceInfo signature;

introText: paragraph+ linkInfo paragraph+;
paragraph: TEXT NL;
linkInfo: 'No link' linkValue 'encontra-se um vídeo com a simulação do show proposto.' NL;
linkValue: LINK;

insuranceInfo: TEXT insuranceAmount TEXT NL;
insuranceAmount: VALUE;

signature: closingText managerInfo;
closingText: TEXT NL TEXT NL 'Melhores cumprimentos,' NL;
managerInfo: managerName NL 'CRM Manager' NL;
managerName: TEXT;

pageBreak: '[page break]' NL;

annex: annexHeader eventDetails dronesList figuresList;

annexHeader: 'Anexo – Detalhes do Show' annexNumber NL;
annexNumber: VALUE;

eventDetails: locationInfo dateInfo timeInfo durationInfo;
locationInfo: 'Local de realização –' gpsCoordinates NL;
dateInfo: 'Data –' VALUE NL;
timeInfo: 'Hora –' VALUE NL;
durationInfo: 'Duração –' duration 'minutos' NL;

gpsCoordinates: VALUE;
duration: VALUE;

dronesList: '#Lista de drones utilizados' NL drone+;
drone: droneModel '–' droneQuantity 'unidades.' NL;
droneModel: VALUE;
droneQuantity: NUMBER;

figuresList: '#Lista de figuras' NL figure+;
figure: figurePosition '–' figureName NL;
figurePosition: VALUE;
figureName: VALUE;

// Regras do Lexer
VAT : [0-9]{9};
POSTALCODE:  [0-9]{4}'-'[0-9]{3};
NAME : [A-Z][a-z]*;
STREETADDRESS: ~[\r\n]+ {!getText().matches(".*\\d{4}-\\d{3}.*")}?;
TEXT: ~[\r\n]+;
WS: [ \t]+ -> skip;
NL: '\r'? '\n';