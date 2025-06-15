# US312 - Add figures to a proposal

## 1. Context

In this user story, the CRM Collaborator adds figures to a show proposal.  These figures will be part of the drone show the customer requested. For each figure, the user must choose which drone models will be used. This step happens after creating the proposal and choosing the available drones. The functionality described here is being developed for the first time.

### 1.1 List of issues

Analysis: Understand the rules for adding figures (e.g., no repeats in a row, valid drone mappings).

Design: Define how figures are added to the proposal and how to validate their placement.

Implement: Add logic for placing figures and saving mappings.

Test: Check that the same figure cannot be added twice in a row, and that all drone types are correctly mapped.

## 2. Requirements

**US 312** As a CRM Collaborator, I want to add one of the available figures to a show proposal.

**Customer Specifications and Clarifications**

**From the client clarifications:**

> **Question:** Um dos requisitos desta US é "For each figure, it must be established the relation between each drone type in the figure and the drone models in the show." Inicialmente interpretei como se só pudesse adicionar uma figura a um show, se os tipos de drones da figura forem iguais aos tipos dos drones do show. Mas como cada show proposal tem mais de uma figura, também terá diferentes modelos de drones. Ao que certo se refere esta relação pedida ?

> **Answer:** O Google Translate traduziu assim: "Para cada figura, deve ser estabelecida a relação entre cada tipo de drone da figura e os modelos de drones do espetáculo." Olhando para os ficheiros de exemplo das figuras, verifica-se que estão lá definidos "Drone Types". E cada Show Proposal terá um conjunto de modelos. É preciso fazer essa associação para cada figura.

> **Question:** Podemos considerar que uma figura tem associada um conjunto de drone Models, sendo estes capazes de representar essa figura no show, ou pode ser representada por qualquer drone Model? É nos dito que temos de associar o drone type de uma figura aos Drone Models utilizados no show. A minha dúvida é se podemos considerar que, para uma figura, esta pode ter os seus drone types serem representados por qualquer Drone Model ou existe um conjunto de Drone Models específicos que podem ser utilizados para uma dada figura.

> **Answer:** A associação é feita pelo CRM Collaborator. Não vejo nada escrito sobre restrições a modelos específicos. Acho que está a inventar.

> **Question:** Temos uma dúvida em relação ao requisito sobre a adição de figuras ao show proposal (US312). Gostaríamos de confirmar se alguma das opções seguintes se enquadra nos objetivos deste requisito:

    Cada figura precisa obrigatoriamente utilizar todos os drone models definidos no show proposal (ou seja, cada drone type da figura poderia estar associado a mais de um drone model)?
    O conjunto completo das figuras no show proposal é que, no final, devem cobrir todos os drone models?
    Ou então isto nem sequer se aplica no contexto do show...

> **Answer:** Os requisitos são claros: qualquer figura do show usa TODOS os drones desse mesmo show. Não podem ficar drones de fora.
Quanto à relação entre tipo de drone numa figura e o modelo de drone, não parece sensato que um tipo de drone numa figura possa ser implementado por mais do que um modelo de drone. Era uma confusão...


**Acceptance Criteria:**

- US312.1: Only active, non-decommissioned figures may be added.

- US312.2: A figure may be added multiple times to the same proposal, but not in two consecutive positions.

- US312.3: For each figure, it must be established the relation between each drone type in the figure and the drone models in the show.

**Dependencies/References:**

- There is a dependency on US310 - requires a show proposal to exist.

- There is a dependency on US311 - requires drones (models and counts) to be defined in the proposal.

- There is a dependency on US233 - Requires access to active figures.

- There is a reference of US248 - inactivated categories restrict figure eligibility.


## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us312.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us312.svg "Class Diagram")

![Sequence Diagram](4.design/svg/sequence-diagram-us312.svg "Sequence Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**:The `ShowProposal` aggregate is responsible for managing its own figures and enforcing business rules (e.g., no consecutive duplicates), as it has the necessary information.

- **Controller**: The `AddFigureToProposalControllerImpl` class acts as the application controller, coordinating the process of adding a figure to a proposal and enforcing business logic.

- **Low Coupling**:The controller interacts with repositories and DTO mappers via interfaces, minimizing dependencies between layers.

- **High Cohesion**:Each class has a focused responsibility: `ShowProposal` manages proposal state, `ShowProposalFigure` encapsulates the figure-to-proposal relation, and the controller coordinates the use case.

- **Creator**:`ShowProposal` creates and manages its own `ShowProposalFigure` instances, as it aggregates them.

#### GoF Patterns

- **Factory Method**:The static `valueOf` method in `ShowProposalFigure` is a factory method for creating new instances.

- **Builder**:The `ShowProposalDTO` and `DroneModelDTO` classes use constructors to build DTOs, and the `ShowProposalDTOMapper` acts as a builder/adapter for DTO creation.

- **Facade**: The controller (`AddFigureToProposalController`) provides a simplified interface for the UI to interact with the domain logic.


#### Architecture & Other Patterns

- **Layered Architecture**: The solution is structured in layers: Presentation (UI), Application (Controller), Domain (Entities/Aggregates), and Persistence (Repositories).

- **Ports and Adapters**: Repositories and DTO mappers act as adapters between the domain and infrastructure/application layers, supporting decoupling and testability.
 

### 4.4. Acceptance Tests

*Test 1:* Verifies that the system allows adding a valid figure to a proposal when the mapping is complete and no consecutive repetition occurs.

*Refers to Acceptance Criteria:* US312.1, US312.2, US312.3

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 1, validMapping);
        assertNotNull(spf);
        assertEquals(activeFigure, spf.getFigure());
        assertEquals(1, spf.getPosition());
        assertEquals(validMapping, spf.getDroneTypeToModelMapping());
    }

*(ShowProposalFigureTest)*

*Test 2:* Verifies that the system prevents adding a figure to a proposal if the figure is decommissioned or inactive.

*Refers to Acceptance Criteria:* US312.1

    @Test
    void addFigure_withInactiveFigure_throwsException() {
        ShowProposal proposal = createValidShowProposal();
        assertThrows(IllegalArgumentException.class, () -> {
            ShowProposalFigure fig = createInactiveFigure("F2");
            proposal.addFigure(fig); // This line will not be reached
        });
    }

*(ShowProposalTest)*


*Test 3:* Verifies that the system prevents adding the same figure in two consecutive positions within the same proposal.

*Refers to Acceptance Criteria:* US312.2

    @Test
    void addFigure_withConsecutiveDuplicate_throwsException() {
        ShowProposal proposal = createValidShowProposal();
        ShowProposalFigure fig1 = createActiveFigure("F3");
        ShowProposalFigure fig2 = createActiveFigure("F3");
        proposal.addFigure(fig1);
        assertThrows(IllegalArgumentException.class, () -> proposal.addFigure(fig2));
    }


*(ShowProposalTest)*

*Test 4:* Verifies that the system requires a complete mapping of drone types to models for each figure added to the proposal.

*Refers to Acceptance Criteria:* US312.3

    @Test
    void constructor_nullMapping_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, null));
    }

    @Test
    void constructor_emptyMapping_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, Map.of()));
    }

*(ShowProposalFigureTest)*


## 5. Implementation

Main components:

- ShowProposal
    - The core domain entity representing a show proposal. Maintains an ordered list of ShowProposalFigure objects, each with its position and a mapping from required drone types to selected drone models. Enforces business rules: only active figures can be added, and the same figure cannot be added in consecutive positions.
  
- Figure
    - Represents a figure available in the catalogue. Only figures with FigureStatus.ACTIVE can be added to proposals. Each figure specifies the set of required DroneType instances.
  
- ShowProposalFigure
    - Value object that associates a Figure with its position in the proposal and a mapping from each required drone type (as a string) to a selected drone model (as a string). Ensures the mapping is complete for all required drone types.
  
- ShowProposalRepository
    - Handles persistence and retrieval of ShowProposal entities, including their associated figures and drone mappings.
  
- FigureLibrary
    - Repository for accessing figures, supporting queries for all active figures and lookups by code.
  
- AddFigureToProposalController
    - Controller that coordinates the process of adding a figure to a proposal. Validates user permissions, figure status, and mapping completeness, then delegates to the domain model for rule enforcement and updates.
  
- AddFigureToProposalUI
  - Console UI that allows the CRM Collaborator to select a pending proposal, choose an active figure, provide the required drone type-to-model mapping, and receive feedback on the operation.
  
- ShowProposalDTO & ShowProposalDTOMapper
  - Data transfer object and mapper used to present proposal data in the UI, including the list of figures and their positions.
  
Persistence setup:

- JpaShowProposalRepository
   - JPA implementation for storing ShowProposal entities, including their ordered list of ShowProposalFigure objects and associated drone mappings.
  
- JpaFigureRepository
    - JPA repository for accessing figures, supporting filtering by status and lookups by code.
  
- Repository Factory & Context
    - Abstracts repository creation and manages transactional boundaries for proposal modifications.

## 6. Integration/Demonstration

Integration Points:
- The UI form (`AddFigureToProposalUI`) enables the CRM Collaborator to select a pending show proposal, pick an active figure from the catalogue, and provide a mapping between each required drone type and a drone model available in the proposal.
- The controller (`AddFigureToProposalController`) enforces business rules: it checks that the selected figure is active, that the same figure is not added in two consecutive positions, and that the mapping covers all required drone types for the figure. If all validations pass, the controller delegates the addition to the proposal entity.
- The repository (`ShowProposalRepository` via `JpaShowProposalRepository`) persists the updated proposal, including the new figure and its drone type-to-model mapping.
- Listing a proposal's figures (e.g., via a UI option or report) immediately shows the updated sequence of figures and their assigned positions.

Demonstration Instructions:
- Start the application and navigate to the "Show Proposal" menu.
- Select the option to "Add Figure to Show Proposal".
- Choose a pending proposal from the list.
- Select an active figure from the catalogue.
- For each required drone type in the figure, select a corresponding drone model from those available in the proposal.
- Submit the form.
- Verify that a success message is displayed and the figure is added to the proposal.
- Try to add the same figure again in the next position; the system should prevent this and display an error message.
- Try to submit the form without providing a mapping for all required drone types; the system should display a validation error.

## 7. Observations

- N/A



