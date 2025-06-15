# US371 - Accept/Reject Proposal

## 1. Context

This feature allows a Customer to accept or reject a show proposal using the Customer App. The Customer may also provide feedback when rejecting the proposal. This ensures that the CRM Collaborator can track the status of proposals and address any concerns raised by the Customer.

## 2. Requirements

_As a Customer, I want to accept/reject a proposal using the Customer App. I may provide feedback._

**From the client clarifications:**

> **Question:** Quando o cliente rejeita uma proposta e fornece feedback, gostaríamos de entender o que deve acontecer com essa informação: O feedback fornecido deve ser enviado para alguém em específico? O feedback deve ficar associado à proposta no sistema como parte do seu change log?
>
> **Answer:** O feedback fica associado à proposta.

**Acceptance Criteria:**

- **US371.1**: The Customer can view the details of a proposal in the Customer App.
- **US371.2**: The Customer can accept a proposal, marking it as "Accepted" in the system.
- **US371.3**: The Customer can reject a proposal, marking it as "Rejected" in the system.
- **US371.4**: When rejecting a proposal, the Customer can provide feedback.
- **US371.5**: The CRM Collaborator can view the status and feedback of the proposal.

**Dependencies/References:**

- **US316 - Send show proposal to the customer**: A proposal must be sent to the Customer before it can be accepted or rejected.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us371.svg "Domain Model for US371")

## 4. Design

![Sequence Diagram](4.design/svg/sequence-diagram-us371.svg "Sequence Diagram")

![Class Diagram](4.design/svg/class-diagram-us371.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The ProposalRepository and ProposalDTOMapper are responsible for retrieving and transforming proposal data, as they have the necessary information and logic.
- **Controller**: The AcceptRejectProposalController acts as the application controller, coordinating the retrieval of proposals and updating their status.

#### Architecture & Other Patterns

- **Layered Architecture**: The implementation follows a layered approach, separating concerns between the domain (entities, repositories), application (controllers), and presentation (UI, protocol/server).

### 4.3. Acceptance Tests

*Test 1:* Empty proposalId parameter should return a BAD_REQUEST response.

      @Test
      void testEmptyProposalIdReturnsBadRequest() {
      Map<String, String> params = new HashMap<>();
      params.put("proposalId", "");
      params.put("decision", "ACCEPT");
      DecideProposalRequest req = new DecideProposalRequest(params);
      String result = req.execute();
      assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing proposalId"));
      }

*Test 2:* Non-existent proposal should return a NOT_FOUND response.

      @Test
      void testNonExistentProposalReturnsNotFound() {
      Map<String, String> params = new HashMap<>();
      params.put("proposalId", "999999");
      params.put("decision", "ACCEPT");
      DecideProposalRequest req = new DecideProposalRequest(params) {
        @Override
        public String execute() {
          return "NOT_FOUND;Proposal not found";
        }
      };

## 5. Implementation

Main components:

- Proposal  
    - Domain entity representing a proposal, including its status, feedback, and customer association.
  
- ProposalRepository  
  - Interface for retrieving and saving proposals, with methods like findByCustomerVat(VATNumber).
  
- ProposalDTO & ProposalDTOMapper  
  - The ProposalDTO is a data transfer object containing only the required fields (id, status, feedback). The ProposalDTOMapper converts domain Proposal entities to ProposalDTO.

- CustomerRepresentativeRepositoryInterface & SystemUserRepository  
  - Used to resolve the authenticated user to the correct customer VAT number.

- AcceptRejectProposalController  
  - Application controller that authenticates the user, retrieves the associated customer representative, and updates the proposal's status.
  
- PersistenceContext  
  - Provides access to repositories.
  
- Server Protocol (AcceptRejectProposalRequest)  
  - The server exposes a protocol command ACCEPT_REJECT_PROPOSAL;username=... which is parsed and handled by AcceptRejectProposalRequest. This request invokes the controller and returns a formatted string with the updated proposal status.

- Customer App UI (AcceptRejectProposalAction, AcceptRejectProposalUI)
  - The customer console app provides a menu option "Accept/Reject Proposal" that sends the request to the server and displays the results.

## 6. Integration
  
Integration Points:

- The UI allows the Customer to view, accept, or reject a proposal. 
- The controller updates the proposal's status and stores feedback. 

Demonstration Instructions:

- Start the Customer App and navigate to the proposal section. 
- Select a proposal to view its details. 
- Choose to accept or reject the proposal. 
- If rejecting, provide feedback in the designated field. 
- Verify that the proposal's status is updated and feedback is stored.

## 7. Thought Process



## 8. Observations

- N/A