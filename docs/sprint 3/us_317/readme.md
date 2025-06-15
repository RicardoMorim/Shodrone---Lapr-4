# US317 - Mark show proposal as accepted 

## 1. Context

This feature allows a CRM Collaborator to mark a show proposal as accepted. This action is crucial for the creation of a show.

### 1.1 List of issues

Analysis: Understand the rules for accepting a show proposal.

Design: Define how to mark a show proposal as accepted.

Implement: Add logic for saving the show.

Test: Check that the status of the show proposal was correctly updated, and that no more than one show proposal from a show request can be accepted.

## 2. Requirements

**US 317** As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accept by a Customer Representative in the Customer App.

**Customer Specifications and Clarifications**
 
- None

**From the client clarifications:**

> **Question:** Boa tarde,
Gostaria de obter, se possível, alguns esclarecimentos:
1 - US317 Mark show proposal as accepted
O acceptance email é um email gerado automaticamente assim que o cliente aceita a proposta no Customer App?

> **Answer:** Bom dia,
1 - Aceitar é na App. Não há email.

> **Question:** Boa tarde,
Relativamente à user story US317, gostaríamos de confirmar se a seguinte abordagem está correta:
A funcionalidade será implementada de forma que o CRM Collaborator possa consultar, para um determinado cliente, se existe algum show proposal que já tenha sido aceite por um dos seus representativos (via Customer App). Caso exista, o Collaborator poderá então decidir marcar (ou não) essa proposta como formalmente aceite no sistema.
Esta abordagem está de acordo com o pretendido para esta user story?
Cumprimentos,
Grupo 41

>  **Question:** Boa tarde,
É "representante", não "representativo".
O cenário que descreve não me parece mal.
Cumprimentos,
Angelo Martins

**Acceptance Criteria:**

- US317.1: Only accepted (by the customers) show proposals can be accepted.

- US317.2: When a show proposal is accepted by the CRM all the others show proposals must be marked as rejected.

- US317.3: When a show proposal is accepted by the CRM a show is created.

**Dependencies/References:**

- There is a dependency on US310 - requires a show proposal to exist.

- There is a dependency on US316 - the customer representative must have accepted the proposal in the Customer App.

## 3. Analysis

![Domain Model](3.analysis/domainModelExercpt.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/class-diagram-us317.svg "Class Diagram")

![Sequence Diagram](4.design/sequence-diagram-us317.svg "Sequence Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The ShowProposal class is responsible for managing its own status changes and validation logic. 

- **Controller**: The AcceptShowProposalController coordinates the acceptance operation between the UI layer and the domain layers.

- **Creator**: The ShowProposalAcceptedWatchDog is responsible for creating new Show entities when a proposal is accepted, as it has the necessary information and context to instantiate a show from an accepted proposal.

- **Low Coupling**: The system uses interfaces like ShowProposalRepository and ShowRepository to separate the controller from specific persistence implementations.

- **High Cohesion**: Each class has a focused responsibility.

- **Indirection**: The EventPublisher provides indirection between the proposal acceptance logic and the show creation logic, allowing them to remain decoupled while maintaining coordination through events.

- **Protected Variations**: The repository interfaces protect the system from changes in persistence implementation, while the event-driven architecture protects against changes in how show creation is triggered after proposal acceptance.

#### GoF Patterns

- **Observer**: The domain events system implements the Observer pattern where ShowProposalAcceptedEvent notifies the ShowProposalAcceptedWatchDog when a proposal is accepted. 

- **Factory Method**: Repository creation uses factory methods through PersistenceContext.repositories() to create specific repository implementations without exposing concrete classes to the client code.

- **Strategy**: The ShowProposalAcceptedWatchDog can be seen as implementing a strategy for handling proposal acceptance events, allowing different handling strategies without modifying the core event publishing logic.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is divided into Presentation, Application, Domain, and Persistence layers.

### 4.3. Acceptance Tests

*Test 1: * Accepting a valid Show Proposal
    
    @Test
    void constructor_validProposal_shouldCreateInstanceAndCopyFields() {
    Show show = new Show(validProposal);
        assertNotNull(show);
        assertEquals(validProposal, show.getOriginatingProposal());
        assertEquals(validProposal.getShowPlace(), show.getPlace());
        assertEquals(validProposal.getShowTime(), show.getShowTime());
        assertEquals(validProposal.getTotalDroneCount(), show.getDroneCount().value());
        assertEquals(validProposal.getDuration(), show.getDuration());
        assertEquals(validProposal.getShowDescription(), show.getShowDescription());
        assertEquals(validProposal.getExclusivityContract(), show.getExclusivityContract());
    }

*Test 2: * Tests the transition of a show proposal through its lifecycle, ensuring that the status changes correctly and that the business rules are enforced.

    @Test
    void statusTransitionWorkflow_fullFlow_shouldWorkCorrectly() {
        ShowProposal proposal = createValidShowProposal();

        // Initial state
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        // PENDING -> SENT
        proposal.markAsSent();
        assertEquals(ProposalStatus.SENT, proposal.getStatus());

        // SENT -> ACCEPTED
        proposal.markShowAccepted();
        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());

        // ACCEPTED -> SHOW_CREATED
        proposal.markShowCreated();
        assertEquals(ProposalStatus.SHOW_CREATED, proposal.getStatus());
    }

## 5. Implementation

Main components:
- **AcceptShowProposalUI**: User interface for CRM Collaborators to accept show proposals.

- **ShowProposal**: Represents a proposal for a show, including its status and associated details.
 
- **ShowProposalRepository**: Interface for accessing and managing show proposals in the persistence layer.

- **ShowProposalAcceptedWatchDog**: Monitors accepted proposals and triggers show creation.
 
- **AcceptShowProposalController**: Coordinates the acceptance of show proposals, ensuring business rules are followed.
 
- **Show**: Represents a show created from an accepted proposal, encapsulating all necessary details.

- **ShowRepository**: Interface for managing shows in the persistence layer.

Persistence setup:

- **PersistenceContext**: Configures repositories and manages database connections.

- **JPA Repositories**: Implementations of ShowProposalRepository and ShowRepository for database operations.

# 6. Integration/Demonstration

**Integration Points**:
- The UI allows the CRM Collaborator to select an ACCEPTED show proposal and accept it.
- The controller validates the proposal's status (ACCEPTED), changes the status of the show proposal and creates the show.

**Demonstration Instructions**:
1. Start the application and select to accept a show proposal.
2. Give the VAT of the customer and select the show proposal to accept.
3. Select the proposal and click "Accept".
4. Verify that the proposal status changes to ACCEPTED and a new show is created.

## 7. Thought Process
The first step was to understand the user story requirements:
- The CRM Collaborator needs to mark a show proposal as accepted after it has been accepted by a Customer Representative.
- Only one proposal can be accepted per show request, and all others must be marked as rejected.
- When a proposal is accepted, a show must be created.

Implementation:
- **Initial Focus**: 
- The initial focus was on the domain model, ensuring that the ShowProposal class encapsulated all necessary logic for status transitions and validations.
- Create the show domain to represent the show created from an accepted proposal.

- **Refinements**:
- Refined the acceptance logic to ensure that only proposals with the status ACCEPTED can be marked as such by the CRM Collaborator.

- **Finalization**:
- Finalized the integration with the UI, ensuring that the acceptance process is seamless and that all business rules are enforced.
- Added tests to cover the acceptance workflow and status transitions.
- Ensured that the system is robust against invalid state transitions and that the show creation logic is triggered correctly.

## 8. Observations

- N/A

