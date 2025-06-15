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

![Domain Model](3.analysis/svg/domain-model-excerpt-us341.svg "Domain Model for US341")

## 4. Design

![Sequence Diagram](4.design/svg/sequence_diagram_us341.svg "Sequence Diagram")

![Class Diagram](4.design/svg/class-diagram-us341.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The DSLAnalyzerFacade is the information expert for validating and parsing DSL code. It encapsulates the logic and knowledge required to perform these operations, ensuring that the validation process is centralized and reusable.
- **Controller**: The AddFigureController acts as the controller for coordinating the validation and registration of figure descriptions. It handles the interaction between the UI and the domain logic, ensuring that the validation process is properly executed.
- **Low Coupling**: The use of interfaces like DSLAnalyzerFacade and DTOs ensures low coupling between components, making the system easier to maintain and extend.
- **High Cohesion**: Each class in the system has a focused responsibility, such as DSLAnalyzerFacade for validation, AddFigureController for coordination, and FigureDTOMapper for data transformation. This promotes high cohesion within the system.
- **Creator**: The FigureBuilder is responsible for creating Figure objects, ensuring that all required properties are set before the object is instantiated. This aligns with the Creator pattern.

#### GoF Patterns

- **Builder**: The FigureBuilder is used to construct Figure objects step-by-step, ensuring that all required properties are set before the object is created.
- **Facade**: The DSLAnalyzerFacade provides a simplified interface for validating and parsing DSL code, hiding the complexity of ANTLR-generated classes and visitor/listener implementations.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is organized into distinct layers (UI, application, domain, and infrastructure), promoting separation of concerns and maintainability.

### 4.3. Acceptance Tests

*Test 1:* Ensure description cannot be empty.

    @Test
    void ensureFigureDescriptionCannotBeEmpty() {
    assertThrows(IllegalArgumentException.class, () -> new FigureDescription(""));
    }

*Test 2:* Ensure valid description is accepted.

    @Test
    void ensureValidFigureDescriptionIsAccepted() {
        String validDesc = "A valid description";
        FigureDescription description = new FigureDescription(validDesc);
        assertEquals(validDesc, description.getValue());
    }

*Test 3:* Change description valid new description updates description.

    @Test
    void changeDescription_ValidNewDescription_UpdatesDescription() {
        Figure figure = createDefaultFigure();
        FigureDescription newDescription = FigureDescription.valueOf("New description");
        figure.changeDescription(newDescription);
        assertEquals(newDescription, figure.description());
    }

## 5. Implementation

Main components:

- **AddFigureController**
    - Interface defining the validation contract (e.g., `validateFigureDescription(String dslCode)`).

- **AddFigureControllerImpl**
    - Implements `AddFigureController` and uses the `DSLAnalyzerFacade` to validate figure descriptions.

- **DSLAnalyzerFacade**
    - Provides methods for syntax validation (`validateSyntax(String dslCode)`) and parsing (`parseFigure(String dslCode)`) of DSL code.

- **DSLAnalyzerFacadeImpl**
    - Implements `DSLAnalyzerFacade` and uses ANTLR-generated parser and lexer to validate and parse DSL code.

- **DSLValidationResult & Mapper**
    - Represents the validation result, including errors and warnings. The mapper converts the result into a DTO for UI communication.

- **AddFigureUI**
    - Console interface allowing Show Designers to input and validate figure descriptions written in DSL syntax.

- **ANTLR Grammar (DSL)**
    - A `.g4` file defining the syntax of the figure description DSL. ANTLR generates Java parser classes from this grammar.

Persistence Setup

- **JpaFigureRepository**
    - Stores validated figures and their descriptions in the system.

- **Repository Factory & Context**
    - Creates and manages access to repositories. Ensures proper transaction management for figure-related operations.

## 6. Integration
   
Integration Points:

- The UI allows the Show Designer to validate and register a figure description.
- The controller validates the description's syntax, saves the figure, and provides feedback.
   
Demonstration Instructions:
   
1. Start the application and select the option to register a figure. 
2. Fill in the required fields, including the figure description. 
3. Confirm that the description syntax is valid. 
4. Verify that the figure is successfully saved and a confirmation message is displayed.

## 7. Thought Process

The first step was to understand the user story requirements:
- The development team identified a critical need in the drone show management system: ensure that choreographic figures written in DSL are syntactically valid before being persisted.
- The main goal was to prevent invalid figure descriptions from causing runtime errors, drone collision risks, or system crashes.
- Although the system already had a DSL infrastructure based on ANTLR, it lacked a proper validation step during figure creation.

Implementation:

- **Initial Focus**:
  - Developed the FigureDSLValidationService to analyze the DSL content using the ANTLR-generated parser.
  - Added a custom error listener (ValidationErrorListener) to capture multiple syntax errors and provide clear, structured feedback.
  - Ensured that invalid figures were blocked from being created, with user-friendly error messages explaining the issues.

- **Refinements**:
  - Enhanced the error listener to collect all syntax issues in a single pass, enabling users to fix multiple problems at once.
  - Improved the clarity of error messages by converting technical ANTLR messages into meaningful, human-readable suggestions.
  - Created automated tests to cover both valid and invalid DSL examples, including edge cases like empty input, incomplete commands, and large figures.

- **Finalization**:

   - Integrated the validation logic into the figure creation flow within ShowDesignerService, ensuring that only validated figures are persisted. 
   - Reinforced the layered architecture with a clear separation of concerns: infrastructure (ANTLR parser), domain (validation logic), and application (orchestration). 
   - Validated the complete flow through integration and performance tests using complex figure inputs. 
   - Prepared the UI integration for real-time feedback, enabling features like error highlighting and inline suggestions for designers.

## 8. Observations

- N/A