# US235 - List Show Requests of a Client

## 1. Context

As a CRM Manager or CRM Collaborator, I want to list all show requests of a client. The show request status information should be provided.

### 1.1 List of issues
- *Analysis*: Understand the requirements for listing show requests of a client and displaying their status information.
- *Design*: Define the domain models, controllers, and UI components required for the list functionality.
- *Implementation*: Develop the functionality according to the architectural patterns, ensuring proper display of all requests and their status.
- *Testing*: Ensure proper functioning of the show request listing process, including filtering by client and handling cases with no results.
## 2. Requirements

**Acceptance Criteria:**

- US235.1: The system must display all show requests of a client.
- US235.2: The system must display the status of each show request.

**Dependencies/References:**

- Depends on US230 since the show requests must be registered in the system before being listed.

## 3. Analysis

This task lists all show requests associated with a client as well as their status.

![domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

### Sequence Diagram

![class-diagram](4.design/class-diagram-us235.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- *Information Expert*: The ShowRequest class manages its own data and status, while the ListShowRequestsController coordinates the listing operation.
- *Controller*: The ListShowRequestsController acts as mediator between the UI and the repository, encapsulating the logic for finding requests by client.
- *Low Coupling*: The use of interfaces like ShowRequestRepository separates domain logic from persistence, allowing changes in implementation without affecting the controller.
- *High Cohesion*: Each class has a well-defined responsibility - the controller manages the listing, the repository accesses data, and the domain contains business rules.
- *Polymorphism*: Interfaces such as ShowRequestRepository and CustomerRepositoryInterface allow different implementations (JPA, in-memory) to be used interchangeably.
- *Pure Fabrication*: DTOs for display can be created to transfer only necessary data to the UI, keeping the domain model clean.
- *Protected Variations*: The repository interface protects the system from changes in persistence implementation.
- *Indirection*: The use of PersistenceContext abstracts repository creation and transaction management.

#### GoF Patterns

- *Factory Method*: The PersistenceContext functions as a factory providing repository instances, allowing different implementations without affecting the rest of the system.
- *Adapter*: DTOs (when implemented) act as adapters between domain entities and data for the UI.
- *Iterator*: The listShowRequestsByClient method returns an Iterable<ShowRequest> allowing iteration over results without exposing the underlying implementation.

#### Architecture & Other Patterns

- *Layered Architecture*: Clear separation between UI, application, domain and persistence layers.
- *Model-View-Controller (MVC)*: The controller handles requests from the UI, the repository accesses the model, and the UI displays results.
- *Exception Abstraction*: Persistence exceptions are converted to user-friendly messages in the controller and UI.
- *Role-Based Authorization*: The system verifies the user has the necessary roles (CRM_MANAGER, ADMIN) before allowing access to the functionality.

#### Persistence Patterns

- *Representing Objects as Tables*: The ShowRequest class is mapped to a database table.
- *Object Identifier*: The ShowRequest class has a unique identifier (ID) to represent each request in the database.
- *Database Mapper*: The ShowRequestRepository acts as a mapper between the domain model and the database.
- *Query by Criteria*: The findByCustomerVat method allows searching requests based on a specific criteria (customer's VAT number).

### 4.3. Acceptance Tests

N/A

## 5. Implementation

Main components:

- *ShowRequest*: The core domain entity holding show request data and status information.
- *ShowRequestRepository*: Interface with methods to find requests by customer VAT using findByCustomerVat().
- *ListShowRequestsUI*: Console UI for CRM Managers and Collaborators to list show requests for a client.
- *ListShowRequestsController*: Controller that coordinates the listing logic, validating customer existence and retrieving requests.
- *CustomerRepositoryInterface*: Used to verify if the specified customer exists before attempting to list their requests.

Persistence setup:

- *JpaShowRequestRepository*: JPA implementation of the repository with optimized queries for filtering requests by customer.
- *RepositoryFactory & PersistenceContext*: Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to list show requests for a client.
- The UI (ListShowRequestsUI) prompts for the customer VAT number and calls the controller.
- The controller validates the customer exists, then retrieves all associated requests with their status.
- The repository (ShowRequestRepository) queries the database for requests matching the customer VAT.
- Results are displayed to the user with appropriate status information for each request.

Demonstration Instructions:

1. Start the application and select the option to list show requests for a client.
2. Enter a valid customer VAT number.
3. Verify that the system displays all show requests associated with that customer.
4. Confirm that each show request displays its current status (PENDING, PROPOSAL_CREATED, REJECTED, CANCELLED).
5. Test the scenario with a customer who has no show requests to ensure proper handling.
6. Verify appropriate error handling for invalid VAT numbers or non-existent customers.

## 7. Observations

- The implementation ensures proper role verification, allowing only users with CRM_MANAGER or ADMIN roles to access this functionality.
- The system provides clear error messages for various failure scenarios (invalid VAT, customer not found).