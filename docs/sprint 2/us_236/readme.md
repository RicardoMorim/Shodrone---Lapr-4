# US236 - Edit a Show Request of a Client

## 1. Context

As a CRM Collaborator, I want to edit a show request of a client. Only show requests without a proposal can be edited.

### 1.1 List of issues

- *Analysis*: Understand the requirements for editing show requests of a client and the restrictions based on request status.
- *Design*: Define the domain models, controllers, and UI components required for the edit functionality.
- *Implementation*: Develop the functionality according to the architectural patterns, ensuring proper validation and persistence of changes.
- *Testing*: Ensure proper functioning of the show request editing process, including validation of editable status and field constraints.

## 2. Requirements

**Acceptance Criteria:**

- US236.1: The system must allow editing of show requests for a client.
- US236.2: Only show requests without a linked proposal can be edited.
- US236.3: The system must allow updating the following fields:
  - Place (street, city, zip code, country)
  - Show date/time
  - Requested drone count
  - Duration
  - Description
  - Exclusivity requirements
  - Selected catalog figures
- US236.4: The system must validate the provided data before saving the changes.
- US236.5: The system must display a success or error message after attempting to save the changes.

**Dependencies/References:**

- Depends on US230 since the show requests must be registered in the system before being edited.
- Depends on US235 for listing show requests before selecting one to edit.

## 3. Analysis

This task involves editing existing show requests, with the constraint that only requests without associated proposals can be modified.

![domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

### Sequence Diagram

![sequence-diagram](4.design/sequence-diagram-us236.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- *Information Expert*: The ShowRequest class manages its own data and provides methods for updating its fields, ensuring encapsulation of domain logic.
- *Controller*: The EditShowRequestController coordinates the editing operation, handling authorization, validation, and transaction management.
- *Low Coupling*: Interface-based design with ShowRequestRepository and ShowProposalRepository separates domain logic from persistence concerns.
- *High Cohesion*: Each class has a focused responsibility - controllers handle coordination, domain entities manage business rules, and DTOs handle data transfer.
- *Polymorphism*: Interfaces like ShowRequestRepository allow different implementations to be used without affecting the controller logic.
- *Pure Fabrication*: ShowRequestUpdateDTO serves as a transfer object specifically designed to carry the update data, isolating the domain model from presentation concerns.
- *Protected Variations*: Repository interfaces protect the system from changes in persistence implementation, while the DTO pattern shields the domain from UI changes.
- *Indirection*: PersistenceContext and transaction contexts abstract database interaction details from the controller logic.

#### GoF Patterns

- *Factory Method*: Repository factories embedded in the PersistenceContext create repository instances.
- *Adapter*: ShowRequestDTOMapper acts as an adapter between domain entities and DTOs, facilitating data transfer without exposing domain details.
- *Command*: The update operation encapsulates a request as an object (ShowRequestUpdateDTO), allowing for different parameters to be updated selectively.

#### Architecture & Other Patterns

- *Layered Architecture*: Clear separation between UI, application, domain, and persistence layers.
- *Model-View-Controller (MVC)*: The controller handles update requests, the model (repositories and entities) manages data, and the UI displays results.
- *Exception Abstraction*: Domain and technical exceptions are converted to user-friendly messages in the controller.
- *Role-Based Authorization*: The system verifies the user has the necessary roles (CRM_COLLABORATOR, CRM_MANAGER, ADMIN) before allowing access to edit functionality.
- *Transaction Script*: The controller implements a transaction that coordinates multiple operations within a single business task.

#### Persistence Patterns

- *Unit of Work*: The transactional context manages the persistence operations as a single logical unit.
- *Repository*: The ShowRequestRepository provides collection-like access to domain objects.
- *Identity Field*: Each ShowRequest has a unique identifier allowing retrieval and tracking of entities.
- *Optimistic Locking*: The @Version field in ShowRequest prevents concurrent modifications from overwriting each other.

### 4.3. Acceptance Tests

N/A

## 5. Implementation

Main components:

- *ShowRequest*: Domain entity with methods for updating its fields, ensuring encapsulation of update logic and validation.
- *EditShowRequestController*: Interface defining the contract for show request editing operations.
- *EditShowRequestControllerImpl*: Implementation that coordinates the editing process, including authorization, validation, and transaction management.
- *ShowRequestUpdateDTO*: Data transfer object using Optional fields to track which properties are being updated.
- *ShowRequestRepository*: Interface for finding editable requests and saving updates.
- *ShowProposalRepository*: Used to verify that no proposals exist for a request before allowing edits.

Notable features:

- Use of Optional pattern in the DTO to track which fields are being updated and allow partial updates.
- Transactional context to ensure all updates are applied atomically.
- Authorization checks to ensure only authorized users can edit show requests.
- Validation of business rules, such as ensuring show dates are at least 24 hours in the future.
- Support for adding/removing selected catalog figures from the request.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to edit a show request.
- The system displays a list of editable show requests for the selected client using listEditableShowRequestsByClient().
- Upon selecting a request, the system retrieves details using getShowRequestDetails().
- The user modifies fields and submits the changes to the controller via updateShowRequest().
- The controller validates the data, applies the changes, and persists them to the database.
- The system displays a success message or appropriate error message based on the result.

Demonstration Instructions:

1. Start the application and select the option to edit a show request.
2. Enter a valid customer VAT number to list their editable requests.
3. Select a request from the list to edit.
4. Modify one or more fields (place, date/time, drone count, duration, description, exclusivity requirements).
5. Submit the changes and verify they are persisted correctly.
6. Attempt to edit a request that already has proposals to verify, the system prevents the edit.
7. Test validation by entering invalid data (e.g., a past date) and verify appropriate error messages.

## 7. Observations

- The implementation uses Optional pattern extensively to handle partial updates, allowing clients to update only the fields they need to change.
- Transaction management ensures data consistency even in case of errors during the update process.
- The system provides clear error messages for validation failures and business rule violations.
