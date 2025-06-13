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

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `ShowProposal` class is responsible for managing its own status changes and validation logic. 

- **Controller**: The `AcceptShowProposalController` coordinates the acceptance operation between the UI layer and the domain layers.

- **Creator**: The `ShowProposalAcceptedWatchDog` is responsible for creating new `Show` entities when a proposal is accepted, as it has the necessary information and context to instantiate a show from an accepted proposal.

- **Low Coupling**: The system uses interfaces like `ShowProposalRepository` and `ShowRepository` to separate the controller from specific persistence implementations.

- **High Cohesion**: Each class has a focused responsibility.

- **Indirection**: The `EventPublisher` provides indirection between the proposal acceptance logic and the show creation logic, allowing them to remain decoupled while maintaining coordination through events.

- **Protected Variations**: The repository interfaces protect the system from changes in persistence implementation, while the event-driven architecture protects against changes in how show creation is triggered after proposal acceptance.

#### GoF Patterns

- **Observer**: The domain events system implements the Observer pattern where `ShowProposalAcceptedEvent` notifies the `ShowProposalAcceptedWatchDog` when a proposal is accepted. 

- **Factory Method**: Repository creation uses factory methods through `PersistenceContext.repositories()` to create specific repository implementations without exposing concrete classes to the client code.

- **Strategy**: The `ShowProposalAcceptedWatchDog` can be seen as implementing a strategy for handling proposal acceptance events, allowing different handling strategies without modifying the core event publishing logic.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between presentation (UI), application (Controller), domain (ShowProposal, Show), and persistence (Repository) layers with well-defined dependencies flowing downward.

- **Event-Driven Architecture**: The acceptance process triggers events that are handled asynchronously by event handlers, allowing for loose coupling between proposal acceptance and show creation while maintaining business process integrity.

- **Model-View-Controller (MVC)**: The controller handles proposal acceptance requests from the UI and coordinates with domain objects to execute the business workflow.

- **Role-Based Authorization**: The system enforces that only CRM Collaborators and Admins can accept proposals, implementing security at the application service layer through `AuthorizationService`.

