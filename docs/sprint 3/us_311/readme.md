# US311 - Add drones to a proposal

## 1. Context

This feature allows a CRM Collaborator to add drones to a show proposal. This is essential for defining the drone models and the quantity that will be used in the show.

### 1.1 List of issues

Analysis: Understand how to configure the list of drone models.

Design: Define how to add the drones to the proposal.

Implement: Add logic so that the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory.

Test: Check that the drones were correctly added and the number of drones of a given type in a proposal didn't exceed the total number of active drones of that type in the inventory.

## 2. Requirements

**US 311** As a CRM Collaborator, I want to configure the list of drone models (number of drones and model) of a show proposal. 

**Customer Specifications and Clarifications**

- The drones in the proposal must be compatible with the drones in the Shodrone’s inventory. As such, the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory. There is no need to verify if these drones are used in another show on the same date. 

**From the client clarifications:**

> **Question:** Boa tarde,
Uma maneira de configurar a lista de drones num proposal seria, por exemplo, pedir ao utilizador o modelo do drone e em seguida pedir o número de drones para esse mesmo modelo, continuando assim para todos os modelos que ele quiser. Acha correto?

> **Answer:**
Boa tarde,
Pode ser. Tenha em atenção que "the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory."

>**Question:** Boa tarde,
Queria confirmar algo, para não estar a assumir erradamente, sobre uma relação entre a US310 e a US311.
Na US310, é referido que um número total de drones será incluído no show proposal, e que todas as figuras irão utilizar esses drones. Assim, ao configurar a lista de modelos de drones num show proposal, devo ter em atenção que a soma do número de drones de cada modelo não deve ultrapassar o número total de drones associado ao show proposal, correto?

> **Answer:** Boa tarde,
Claro...
 

**Acceptance Criteria:**

- US311.1: The system must allow a CRM Collaborator to select one or more drone models from a list of available models in the inventory to add to a show proposal.

- US311.2: For each selected drone model, the system must allow the CRM Collaborator to specify the quantity of drones to be used in the show proposal.

- US311.3: The system must ensure that the number of drones of a given type in a proposal does not exceed the total number of active drones of that type in the inventory.

- US311.4: The system must save the list of drone models and their respective quantities to the show proposal.

**Dependencies/References:**

- There is a dependency on US310 - requires a show proposal to exist.

## 3. Analysis

![Domain Model](3.analysis/domainModel.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/class-diagram-us311.svg "Class Diagram")

![Sequence Diagram](4.design/sequence-diagram-us311.svg "Sequence Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: AddDroneToProposalControllerImpl is responsible for managing the logic of adding drones to a proposal, as it has access to the repository and services required for the operation.
 
- **Controller**: AddDroneToControllerProposalImpl acts as the controller, coordinating between the UI, domain, and persistence layers.

- **Low Coupling**: Dependencies between layers (UI, Application, Domain, Persistence) are minimized using interfaces and services.
 
- **High Cohesion**: Each class has a focused responsibility, such as ManageDronesInProposalUI.
 
- **Creator**: The AddDroneToProposalControllerImpl creates instances of domain objects and interacts with repositories.

#### GoF Patterns

- **Factory Method**: RepositoryFactory is used to create repository instances dynamically.

- **Facade**: AddDroneToProposalControllerImpl acts as a facade, simplifying interactions between the UI and the domain/persistence layers.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is divided into Presentation, Application, Domain, and Persistence layers.

- **Ports and Adapters**: Interfaces like DroneInventory and AddDroneToProposalController abstract the implementation details, enabling flexibility and adaptability.

### 4.3. Acceptance Tests

*Test 1:* Add a valid drone model to a show proposal.

    @Test
    void addDroneModel_multipleDroneModels_shouldAddAllCorrectly() {
        ShowProposal proposal = createValidShowProposal();
        int quantity1 = 3;
        int quantity2 = 7;

        proposal.addDroneModel(droneModel1, quantity1);
        proposal.addDroneModel(droneModel2, quantity2);
        
        assertEquals(quantity1, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(quantity2, proposal.getDroneQuantityForModel(droneModel2));
        assertEquals(quantity1 + quantity2, proposal.getTotalDroneCount());
        assertEquals(2, proposal.getProposalDrones().size());
        
        Map<String, Integer> quantities = proposal.getDroneModelQuantitiesMap();
        assertEquals(quantity1, quantities.get(droneModel1.identity()).intValue());
        assertEquals(quantity2, quantities.get(droneModel2.identity()).intValue());
    }

*Test 2:* Add a drone to a proposal not in a pending status should throw an exception.

    @Test
    void addDroneModel_nonPendingProposal_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Change status to SENT
        
        assertThrows(IllegalStateException.class, () -> 
            proposal.addDroneModel(droneModel1, 5));
    }

## 5. Implementation

Main components:

- **ShowProposal**
    - Domain entity representing a proposal for a show. Contains a collection of ShowProposalDrone entities that track specific drone models and their quantities. 

- **ShowProposalDrone**
  - Value object that represents the assignment of a specific drone model to a proposal with a given quantity. Contains the relationship between ShowProposal, DroneModel, and quantity. 

- **DroneModel**
  - Entity representing different types of drones available in the inventory. Contains information such as model name and identity. Used to validate drone availability and track inventory.
  
- **Drone**
  - Domain entity representing individual drones in the system. Each drone has a serial number and is associated with a specific DroneModel. Used for counting available drones per model.
  
- **ShowProposalRepository**
  - Provides methods to retrieve and update show proposals. Supports filtering by status (findByStatus()) for proposals that can be modified. Handles persistence of proposal and associated drone assignments through cascade operations.
  
- **DroneInventory**
  - Repository interface providing access to drone inventory data. Includes methods for finding available drone models , counting active drones by model, and validating drone availability for proposals.

- **AddDroneToProposalController**
  - Authenticates the request using role-based authorization. Coordinates the drone addition logic, validates inventory availability, and ensures proposals are in editable status.
  
- **ManageDronesInProposalUI**
  - Presentation layer component that allows CRM Collaborators to select proposals, view current drone assignments, add new drone models with specified quantities. Provides inventory information and validates user input for quantities.
  
- **ShowProposalDTO & Mapper**
  - Data transfer object that includes proposal details and a map of drone model quantities. The mapper converts domain entities into DTOs, including the dynamic calculation of total drone count and drone model assignments.

Persistence setup:

- **JpaShowProposalRepository**
  - Implements the repository interface using JPA. Maps ShowProposal entities and their associated ShowProposalDrone collections to the database. 
  
- **JpaDroneInventory**
    - JPA implementation providing access to drone and drone model data. Implements inventory counting queries and availability checks using efficient database operations for real-time inventory validation.
  
- **Repository Factory & Context**
  - Manages repository instantiation through PersistenceContext and ensures transactional consistency across controller operations.

## 6. Integration/Demonstration

**Integration Points**:
- The UI allows the CRM Collaborator to select a proposal and add a number of drones.
- The controller validates the proposal's status (Pending), validates the number of drones added and saves the modifications on the show proposal.

**Demonstration Instructions**:
1. Start the application and select the option to add drones to a proposal.
2. Choose a valid proposal from the list.
3. Choose the model you pretend to add and the number of drones.
4. Verify that the number of drones added appears in the proposal details.

## 7. Thought Process
The first step was to understand the user story requirements:
- The CRM Collaborator needs to add drone models and their quantities to a show proposal.
- The drones must be compatible with the drones in the Shodrone’s inventory, meaning the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory.
- The proposal must be in a pending status to allow modifications.

Implementation:
- **Initial Focus**: 
  - Focused on enabling the addition of drone models to a proposal by validating the model availability and quantity against the inventory.
  - Ensured that the proposal status is checked before allowing modifications.

- **Refinements**:
- Added validation to ensure that the number of drones of a given type in a proposal does not exceed the total number of active drones of that type in the inventory.
- Implemented a user interface that allows the CRM Collaborator to select drone models and specify quantities, providing real-time feedback on available inventory.
- Improved error handling for invalid operations, such as attempting to add drones when the proposal is not in a pending status or when the requested quantity exceeds available inventory.

- **Finalization**:
  - Integrated the UI with the controller to allow the CRM Collaborator to add drones to proposals seamlessly.
  - Ensured that all components work together to provide a smooth user experience, including validation feedback and inventory checks.

## 8. Observations

- N/A