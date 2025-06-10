# US341 - Validate Figure Description

## 1. Context

This feature enables a Show Designer to validate the syntax of a figure description written in a DSL (Domain-Specific Language). The validation ensures that the figure description adheres to predefined rules and syntax before it can be registered in the system. This guarantees that all figures stored in the system are syntactically correct and ready for use in show proposals.

## 2. Requirements

_As a Show Designer, I want to validate the syntax of the figure description (DSL), so that I can register the figure in the system._

**From the client clarifications:**

> **Question:** Boa noite, como seria a introdução da figure description para a sua respetiva validação? O utilizador escrever o texto todo ou por meio de um ficheiro? Além disso gostaria de perceber se essa validação é feita no momento de registo da figura, ou haverá uma funcionalidade só para a validação sem envolver necessariamente o registo da figura.
>
> **Answer:** 1. Como quiser. Mas o ficheiro parece bem mais simpático para o utilizador. 2. Não existe nenhum caso de uso "validar figura em estado não validado". 

**Acceptance Criteria:**

- **US341.1**: The Show Designer can validate a figure description written in DSL syntax.
- **US341.2**: If validation fails, the figure description cannot be registered, and appropriate feedback must be provided.
- **US341.3**: Successfully validated figure descriptions are persisted in the system.

**Dependencies/References:**

- **US255 - Define an ANTLR grammar to validate templates**:  This User Story (US341) utilizes the grammar of US255 and validation mechanism during the registration of any figure.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-us341.svg "Domain Model for US341")

## 4. Design

![Sequence Diagram](4.design/svg/sequence-diagram-us341.svg "Sequence Diagram")

![Class Diagram](4.design/svg/class-diagram-us341.svg "Class Diagram")

### 4.2. Applied Patterns



### 4.3. Acceptance Tests

*Test 1:* 

## 5. Implementation

Main components:

## 6. Integration
   
Integration Points:

- The UI allows the Show Designer to validate and register a figure description.
- The controller validates the description's syntax, saves the figure, and provides feedback.
   
Demonstration Instructions:
   
1. Start the application and select the option to register a figure. 
2. Fill in the required fields, including the figure description. 
3. Confirm that the description syntax is valid. 
4. Verify that the figure is successfully saved and a confirmation message is displayed.

## 7. Observations

- N/A