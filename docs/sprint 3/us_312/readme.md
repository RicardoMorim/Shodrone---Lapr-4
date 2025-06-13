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

- **Information Expert**: 
- **Controller**: 
- **Low Coupling**: 
- **High Cohesion**: 
- **Creator**: 

#### GoF Patterns

- **Factory Method**: 
- **Abstract Factory**:
- **Builder**:
- **Observer**:
- **Facade**:


#### Architecture & Other Patterns

- **Layered Architecture**: 
- **Ports and Adapters**:
 

### 4.4. Acceptance Tests

*Test 1:* Verifies that the system allows adding a valid figure to a proposal when the mapping is complete and no consecutive repetition occurs.

*Refers to Acceptance Criteria:* US312.1, US312.2, US312.3

    @Test
    void addFigure_validFigure_shouldAddSuccessfully() {
        Proposal proposal = new Proposal(...); // Create a proposal with necessary details
        Figure figure = new Figure(...); // Create a valid figure
        DroneModelMapping mapping = new DroneModelMapping(...); // Create a valid mapping
        
        boolean result = proposal.addFigure(figure, mapping);
        
        assertTrue(result);
        assertTrue(proposal.getFigures().contains(figure));
        assertEquals(mapping, proposal.getDroneModelMapping(figure));
    }

*()*

*Test 2:* Verifies that the system prevents adding a figure to a proposal if the figure is decommissioned or inactive.

*Refers to Acceptance Criteria:* US312.1

    @Test
    void addInactiveFigure_shouldThrowException() {
        Proposal proposal = new Proposal(...);
        Figure inactiveFigure = new Figure(...);
        inactiveFigure.decommission(); // Mark the figure as inactive
        Map<DroneType, DroneModel> validMapping = Map.of(...);

        assertThrows(InactiveFigureException.class,
            () -> proposal.addFigure(inactiveFigure, validMapping));
    }

*()*


*Test 3:* Verifies that the system prevents adding the same figure in two consecutive positions within the same proposal.

*Refers to Acceptance Criteria:* US312.2

    @Test
      void addSameFigureTwiceConsecutively_shouldFail() {
          proposal.addFigure(figure, validMapping);
          Exception ex = assertThrows(InvalidFigureOrderException.class,
          () -> proposal.addFigure(figure, validMapping));
    }


*()*

*Test 4:* Verifies that the system requires a complete mapping of drone types to models for each figure added to the proposal.

*Refers to Acceptance Criteria:* US312.3

    @Test
    void addFigureWithIncompleteMapping_shouldThrowException() {
        Proposal proposal = new Proposal(...);
        Figure figure = new Figure(...);
        Map<DroneType, DroneModel> incompleteMapping = Map.of(); // Empty mapping
        
        assertThrows(IncompleteMappingException.class,
            () -> proposal.addFigure(figure, incompleteMapping));
    }


## 5. Implementation

Main components:

- ShowProposal
    - The core domain entity that holds the list of figures, their positions, and the drone type-to-model mappings. Enforces rules such as no consecutive duplicates and complete mapping.
  
- Figure
    - Represents an individual figure available in the catalogue. Must be active (not decommissioned) to be eligible for proposals.
  
- DroneTypeMapping
    - Maps figure-level drone types to real models for simulation.

- ProposalRepository
    - Handles saving and retrieving proposals by ID, including their list of assigned figures and associated drone mappings.

- AddFigureToProposalController
    - Coordinates UI input with domain and application logic. Validates figure status and mapping completeness, then delegates to the proposal entity for rule enforcement and updates.
  
- AddFigureToProposalUI
    - Console interface that allows the CRM Collaborator to select a proposal, pick valid figures, enter mapping information, and receive success or error messages.
  
- AddFigureToProposalDTO & Mapper
  - Simple data transfer object used to receive figure selection, position, and mapping information from the UI. The mapper converts this DTO into domain operations (e.g., validated mapping objects).
  
Persistence setup:

- JpaProposalRepository
   - JPA implementation for storing proposals and their associated figure mappings. Ensures persistence of order and references to figures and drone models.

- JpaFigureRepository
    - Provides access to active figures in the catalogue, supporting lookups by code and filtering by status.
  
- Repository Factory & Context
    - Abstracts creation and configuration of repositories. Manages transaction boundaries when modifying proposals.
  
## 6. Integration/Demonstration

Integration Points:
- The UI form (AddFigureToProposalUI) allows the CRM Collaborator to select a proposal, choose figures from the catalogue, and input drone type-to-model mappings.
- The controller (AddFigureToProposalController) validates that the figure is active, not duplicated in sequence, and that the drone mapping is complete and valid. It then delegates the addition to the Proposal entity.
- The repository (ProposalRepository via JpaProposalRepository) saves the updated proposal with its figure list and associated drone model mappings.
- Listing a proposal's figures (e.g., through a UI option or report) immediately reflects added figures and their assigned positions.

Demonstration Instructions:
- Start the application and in the menu, select the option to edit an existing show proposal.
- Choose a valid proposal from the list.
- Select a figure from the active catalogue and enter the required drone type-to-model mappings.
- Submit the form.
- Confirm that the figure is added to the proposal successfully (success message shown in the UI).
- Attempt to add the same figure in the next position and verify that the system prevents this with an error message.
- Attempt to submit an incomplete mapping and confirm that an appropriate validation error is shown.

## 7. Observations

- N/A



