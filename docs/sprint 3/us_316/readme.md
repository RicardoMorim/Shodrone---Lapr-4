# US316 - Send show proposal to the customer

## 1. Context

In this user story, the CRM Collaborator sends a show proposal to the customer. The proposal must be a properly formatted document containing the show details and a link to the video preview. The document format must be supported by the system and generated using the correct plugin. Additionally, no proposal can be sent without prior successful testing of its show.

## 2. Requirements

**US316**: As a CRM Collaborator, I want to send the show proposal to the customer.

**From the client clarifications:**

> **Question:** Quando se refere a enviar a proposta ao cliente, significa: Ficar disponível na aplicação do cliente ou enviar um email?
> 
> **Answer:** Tem de ficar disponível na App, como é possível ver na figura 3. Se quiserem também enviar um email ao cliente há um problema: para quem o enviam? Para todos os Customer Representatives?

**Acceptance Criteria:**

- **US316.1**: The proposal document must include all show details and a link to the video preview.

**Dependencies/References:**

- **US310 - Create Show Proposal**: A show proposal must exist before it can be sent to the customer.
- **US311 - Add drones to a proposal**: The drones in the proposal must be configured and compatible with the Shodrone inventory.
- **US312 - Add figures to a proposal**: Figures must be added to the proposal, with proper mapping between drone types and models.
- **US315 - Add video of simulation to the proposal**: A video preview of the simulated show must be added to the proposal.
- **US317 - Mark show proposal as accepted**: The proposal can only be sent after it has been marked as accepted by the customer.
- **US318 - Templates for show proposals**: The proposal document must be generated using a predefined and validated template.
- **US347 - Proposal generation**: The system must generate and validate the proposal document using the correct template and plugin.
- **US376 - Show testing**: The show must pass testing in the Show Simulator before the proposal can be sent.


## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-excerpt-us316.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us316.svg "Class Diagram")

![Sequence Diagram]( 4.design/svg/sequence-diagram-us316.svg "Sequence Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: SendProposalControllerImpl is responsible for managing the logic of sending proposals, as it has access to the repository and services required for the operation. ProposalFormatterService is the expert for formatting proposals.
- **Controller**: SendProposalControllerImpl acts as the controller, coordinating between the UI, domain, and persistence layers.
- **Low Coupling**: Dependencies between layers (UI, Application, Domain, Persistence) are minimized using interfaces and services (ShowProposalRepository, ProposalFormatterService).
- **High Cohesion**: Each class has a focused responsibility, such as SendProposalUI for user interaction and ProposalFormatterService for formatting.
- **Creator**: The SendProposalControllerImpl creates instances of domain objects and interacts with repositories.

#### GoF Patterns

- **Factory Method**: RepositoryFactory is used to create repository instances dynamically.
- **Builder**: The proposal document is constructed using the ProposalFormatterService.
- **Facade**: SendProposalControllerImpl acts as a facade, simplifying interactions between the UI and the domain/persistence layers.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is divided into Presentation, Application, Domain, and Persistence layers.
- **Ports and Adapters**: Interfaces like ShowProposalRepository and SendProposalController abstract the implementation details, enabling flexibility and adaptability.

### 4.3. Acceptance Tests

*Test 1:* Send a valid show proposal to the customer.

    @Test
    void sendToClient_fromPendingStatus_shouldChangeStatusToSent() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        proposal.sendToClient();

        assertEquals(ProposalStatus.SENT, proposal.getStatus());
    }

*Test 2:* Send a show proposal with an invalid template should throw an exception.

    @Test
    void sendToClient_fromNonPendingStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Now it's SENT

        assertThrows(IllegalStateException.class, () -> proposal.sendToClient());
    }

## 5. Implementation

Main components:

- **ShowProposal**
    - Domain entity representing a proposal for a show. Contains key information such as show details, video preview link, and proposal status. Includes methods for status transitions (e.g., `markAsSent()`).

- **Customer**
    - Represents the customer associated with the show proposal. Ensures that proposals are sent to the correct customer.

- **ShowProposalRepository**
    - Provides methods to retrieve and update show proposals. Supports filtering by status (e.g., `PENDING`) and saving updated proposals.

- **SendProposalController**
    - Authenticates the request, delegates the logic to the service layer, and returns formatted data to the UI.

- **ProposalFormatterService**
    - Handles business logic for formatting the proposal document. Ensures the document adheres to the predefined template and includes all required details.

- **SendProposalUI**
    - Presentation layer component that interacts with the CRM Collaborator. Allows the user to select and send proposals.

- **ProposalDTO & Mapper**
    - Data transfer object returned by the controller. Includes show details, video preview link, and formatted proposal content. The mapper converts domain entities into DTOs.

Persistence setup:

- **JpaShowProposalRepository**
    - Implements the repository interface using Spring Data JPA. Maps `ShowProposal` entities to the database and allows queries by status.

- **JpaCustomerRepository**
    - Provides access to customer data needed to associate proposals with the correct customer.

- **Repository Factory & Context**
    - Manages repository instantiation and ensures consistency across service and controller layers.

## 6. Integration/Demonstration

**Integration Points**:
- The UI allows the CRM Collaborator to select a proposal and send it to the customer.
- The controller validates the proposal's status, generates the document, and sends it.

**Demonstration Instructions**:
1. Start the application and select the option to send a proposal.
2. Choose a valid proposal from the list.
3. Confirm that the proposal has passed testing.
4. Verify that the proposal document is sent to the customer's email address

## 7. Thought Process

The first step was to understand the user story requirements: 
- The CRM Collaborator needs to send a show proposal to the customer, which must include show details and a video preview link. 
- The proposal must be formatted using a predefined template and can only be sent if the show has passed testing. 
- Clarified whether the proposal should be sent via email or made available in the Customer App. Based on client feedback, it was decided that the proposal would be made available in the app.

Implementation:

- **Initial Focus**:  
  - Focused on retrieving pending proposals and validating their status.
  - Ensured the proposal document was formatted correctly using the predefined template.

- **Refinements**:  
  - Added validation to ensure the proposal could only be sent if it was marked as sent and had passed testing.
  - Improved error handling for invalid operations, such as attempting to send a non-pending proposal.

- **Finalization**:
  - Integrated the UI with the controller to allow the CRM Collaborator to select and send proposals.
  - Verified the end-to-end flow through integration tests.

## 8. Observations

- N/A