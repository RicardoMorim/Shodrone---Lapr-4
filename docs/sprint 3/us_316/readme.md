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

![Domain Model]("Domain Model")


## 4. Design

### 4.1. Realization

![Class Diagram]("Class Diagram")

![Sequence Diagram]( "Sequence Diagram")

### 4.2. Applied Patterns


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


### 4.3. Acceptance Tests



## 5. Implementation

Main components:

## 6. Integration/Demonstration

**Integration Points**:
- The UI allows the CRM Collaborator to select a proposal and send it to the customer.
- The controller validates the proposal's status, generates the document, and sends it.

**Demonstration Instructions**:
1. Start the application and select the option to send a proposal.
2. Choose a valid proposal from the list.
3. Confirm that the proposal has passed testing.
4. Verify that the proposal document is sent to the customer's email address

## 7. Observations

- N/A