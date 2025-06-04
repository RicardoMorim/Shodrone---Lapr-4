grammar show_proposal;

// Regras do Parser
start
  : proposal EOF
  ;
proposal
  : header (NL)*
    reference (NL)*
    mainBody  (NL)*
    pageBreak (NL)*
    annex
  ;
// --- Header ---
header
  : salutation
    clientNames
    address
    vatNumberRule
  ;

salutation: (KW_SALUTATION_PT | KW_SALUTATION_EN1 | KW_SALUTATION_EN2) NL;

clientNames
  : PLACEHOLDER NL
    (PLACEHOLDER NL)?    // optional second line for “Dear,” style
  ;

address
  : PLACEHOLDER NL
  ;

vatNumberRule
  : (VAT | PLACEHOLDER) NL
  ;

// --- Reference ---
reference: (KW_REFERENCE_PT | KW_REFERENCE_EN) proposalNumber SLASH date NL
           (KW_PROPOSAL_PT | KW_PROPOSAL_EN) NL;

proposalNumber: PLACEHOLDER;
date: PLACEHOLDER;

// --- Main Body ---
mainBody
  : introText   (NL)*
    insuranceInfo (NL)*
    signature
  ;

introText: paragraph+ linkInfo paragraph*; // Link info is a specific paragraph identified by context

paragraph: fullLineOfText+;

linkInfo: fullLineOfText; // A line expected to contain link information (e.g., "No link [link_url] ...")

insuranceInfo: fullLineOfText; // A line expected to contain insurance amount (e.g., "... no valor de [amount] ...")

// --- Signature ---
 signature
   : closingText
     (NL)*         // ← skip any blank lines
     managerInfo
   ;

closingText: (fullLineOfText | NL)* // Allows for preceding text lines or empty lines
             (KW_CLOSING_PT | KW_CLOSING_EN) NL;

managerInfo: managerNameLine KW_CRM_MANAGER NL;
managerNameLine: PLACEHOLDER NL; // Manager's name is a placeholder

// --- Page Break ---
pageBreak: KW_PAGE_BREAK NL;

// --- Annex ---
annex
  : annexHeader (NL)*
    eventDetails (NL)*
    dronesList   (NL)*
    figuresList
  ;

annexHeader: (KW_ANNEX_PT | KW_ANNEX_EN) annexNumber NL;
annexNumber: PLACEHOLDER;

eventDetails: locationInfo dateInfo timeInfo durationInfo;

locationInfo: (KW_LOCATION_PT | KW_LOCATION_EN) gpsCoordinates NL;
gpsCoordinates: PLACEHOLDER;

dateInfo: (KW_DATE_PT | KW_DATE_EN) eventDate NL;
eventDate: PLACEHOLDER;

timeInfo: (KW_TIME_PT | KW_TIME_EN) eventTime NL;
eventTime: PLACEHOLDER;

durationInfo: (KW_DURATION_PT | KW_DURATION_EN) durationValue (KW_MINUTES_PT | KW_MINUTES_EN) NL;
durationValue: PLACEHOLDER; // e.g., [duration]

dronesList: (KW_DRONES_LIST_PT | KW_DRONES_LIST_EN) NL droneEntry+;
droneEntry: droneModel DASH_SEPARATOR droneQuantity (KW_UNITS_PT | KW_UNITS_EN) NL;
droneModel: PLACEHOLDER;
droneQuantity: PLACEHOLDER; // e.g., [quantity]

figuresList: (KW_FIGURES_LIST_PT | KW_FIGURES_LIST_EN) NL figureEntry+;
figureEntry: figurePosition DASH_SEPARATOR figureName NL*;
figurePosition: PLACEHOLDER;
figureName: PLACEHOLDER;

// --- General Parser Rule for a line of text ---
fullLineOfText: (LINE_FRAGMENT | PLACEHOLDER)+ NL;


// Regras do Lexer (Order is important)
NL: '\r'? '\n';
WS: [ \t]+ -> skip;

// Specific Keywords (must come before LINE_FRAGMENT if they could be matched by it)
KW_SALUTATION_PT: 'Exmos. Senhores';
KW_SALUTATION_EN1: 'Dear Sirs,';
KW_SALUTATION_EN2: 'Dear,';

KW_REFERENCE_PT: 'Referência ';
KW_REFERENCE_EN: 'Reference ';
KW_PROPOSAL_PT: 'Proposta de Show';
KW_PROPOSAL_EN: 'Show Proposal';

KW_CLOSING_PT: 'Melhores cumprimentos,';
KW_CLOSING_EN: 'Best regards,';
KW_CRM_MANAGER: 'CRM Manager';
KW_PAGE_BREAK: '[page break]';

KW_ANNEX_PT: 'Anexo – Detalhes do Show ';
KW_ANNEX_EN: 'Attachment – Show Details ';

// Keywords that might be embedded in text - parser rules will use fullLineOfText
// and semantic checks (in listener/visitor) would confirm their presence.
// For simplicity, we don't define KW_LINK_CONTAINS or KW_INSURANCE_VALUE here
// as they are part of a larger LINE_FRAGMENT.


// ← new trailing spaces here ↓
KW_LOCATION_PT: 'Local de realização – ';
KW_LOCATION_EN: 'Location – ';
KW_DATE_PT:     'Data – ';
KW_DATE_EN:     'Date – ';
KW_TIME_PT:     'Hora – ';
KW_TIME_EN:     'Time – ';
KW_DURATION_PT: 'Duração – ';
KW_DURATION_EN: 'Duration – ';

KW_MINUTES_PT: ' minutos';
KW_MINUTES_EN: ' minutes';
KW_UNITS_PT:   ' unidades.';
KW_UNITS_EN:   ' units.';

KW_DRONES_LIST_PT: '#Lista de drones utilizados';
KW_DRONES_LIST_EN: '#List of used drones';
KW_FIGURES_LIST_PT: '#Lista de figuras';
KW_FIGURES_LIST_EN: '#List of figures';

// Placeholders and specific data formats
PLACEHOLDER: '[' ~']'* ']';
VAT: [0-9]{9};
POSTALCODE_LEX: [0-9]{4}'-'[0-9]{3};

// Symbols
SLASH: ' / ';
DASH_SEPARATOR: ' – ';

// General text content (must come after more specific tokens like keywords and PLACEHOLDER)
LINE_FRAGMENT: ~[\r\n[\]]+; // Matches any sequence of characters not being a newline or brackets
                               // This allows PLACEHOLDER to be recognized separately.
// NUMBER_LITERAL : [0-9]+; // If you need to recognize plain numbers not in placeholders

// NAME : [A-Z][a-z]*; // Original NAME, can be part of LINE_FRAGMENT
// STREETADDRESS: ~[\r\n]+ {!getText().matches(".*\\d{4}-\\d{3}.*")}?; // Original, complex logic, handled by general text parsing now
// TEXT: ~[\r\n]+; // Original generic text, replaced by LINE_FRAGMENT and PLACEHOLDER