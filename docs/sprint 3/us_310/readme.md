# US310 - Create Show Proposal

## 1. Context

As a CRM Collaborator, I want to start the process for creating a show proposal so that we can reply to the customer. This feature enables the creation of show proposals based on existing show requests, establishing the workflow from request to proposal generation.

### 1.1 List of issues

- Analysis: Understand the requirements for creating show proposals and their relationship with show requests.
- Design: Create the necessary domain models, controllers, and UI components for show proposal creation.
- Implement: Develop the functionality according to the architectural patterns, ensuring proper validation and business rules.
- Test: Ensure proper functioning of the show proposal creation process, including validation of business rules and drone count requirements.

## 2. Requirements

**Acceptance Criteria:**

- US310.1 The system must allow creating a show proposal based on an existing show request.
- US310.2 The show proposal must include the total number of drones to be used in the show.
- US310.3 All figures in a show must use all drones (no subsets per figure).
- US310.4 The system must validate that the show request exists and is in a valid state for proposal creation.
- US310.5 The system must maintain an audit log of who created the proposal and when.
- US310.6 Only CRM Collaborators and Admins can create show proposals.

**Dependencies/References:**

- Depends on US230 since show requests must exist before proposals can be created.
- Integration with the customer management system for proposal association.

## 3. Analysis

This task enables the creation of show proposals from show requests, establishing the foundation for the proposal workflow. The system must ensure proper validation of business rules and enforce the constraint that all figures use the total drone count specified.

![Domain Model](3.analysis/domainModelExcerpt.svg)

## 4. Design

### 4.1 Sequence Diagram

![Sequence Diagram](4.design/sequence-diagram-us310.svg)

### 4.2 Class Diagram

![Class Diagram](4.design/class-diagram-us310.svg)

### 4.3 Design Patterns

#### GRASP Patterns

- *Information Expert*: The ShowProposal class manages its own data and validation logic.
- *Controller*: The CreateShowProposalController coordinates the proposal creation operation.
- *Low Coupling*: Interface-based design separates domain logic from persistence concerns.
- *High Cohesion*: Each class has focused responsibilities within the proposal creation workflow.
- *Creator*: The ShowProposalFactory creates ShowProposal instances with proper validation.

#### SOLID Principles

- *Single Responsibility Principle*: Each class has one reason to change - ShowProposal handles domain logic, Controller handles coordination, Repository handles persistence.
- *Open/Closed Principle*: The system is open for extension (new proposal types) but closed for modification through interface-based design.
- *Liskov Substitution Principle*: Repository implementations can be substituted without affecting the controller logic.
- *Interface Segregation Principle*: Separate interfaces for different repository concerns (ShowProposal, ShowRequest repositories).
- *Dependency Inversion Principle*: Controller depends on abstractions (interfaces) rather than concrete implementations.

#### Architecture & Other Patterns

- *Layered Architecture*: Clear separation between presentation, application, domain, and persistence layers.
- *Model-View-Controller (MVC)*: Controller handles proposal creation requests and coordinates with domain objects.
- *Role-Based Authorization*: Ensures only authorized CRM Collaborators can create proposals.

## 5. Implementation

Main components:

- *ShowProposal*: Domain entity representing a show proposal with associated drone count and business rules validation.
- *CreateShowProposalController*: Interface and implementation for coordinating proposal creation logic.
- *ShowProposalRepository*: Interface for persistence operations on show proposals.
- *ShowRequestRepository*: Interface for retrieving existing show requests.
- *ShowProposalDTO & Mapper*: Data transfer objects for UI interaction following SOLID principles.

Key features:

- Validation that all figures use the total drone count (no subsets).
- Business rule enforcement for proposal creation eligibility.
- Audit logging for proposal creation tracking.
- Authorization checks for CRM Collaborator role access.

## 6. Integration

Integration Points:

- The user accesses the menu and selects the option to create a show proposal.
- The system lists available show requests eligible for proposal creation.
- Upon selecting a request, the system prompts for proposal details including drone count.
- The controller validates business rules, creates the proposal, and persists it to the database.
- The system displays confirmation of successful proposal creation.

Demonstration Instructions:

1. Start the application and select the option to create a show proposal.
2. Select an existing show request from the available options.
3. Specify the total number of drones for the show.
4. Verify that the system creates and persists the proposal correctly.
5. Confirm that audit logging captures the creation event with user and timestamp.
6. Verify that only CRM Collaborators and Admins can access this functionality.

## 7. Observations

- Proper validation should prevent proposal creation for invalid or already-processed show requests.
- The system enforces role-based access control for proposal creation functionality.