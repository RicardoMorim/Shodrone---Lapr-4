# US220 - Register Customer

## 1. Context

This user story involves creating a functionality for CRM Collaborators to register new customers in the Shodrone system. It's the first implementation of this feature, which will allow CRM users to add new customers to the system. The registration process will include collecting necessary customer information and storing it securely.

### 1.1 List of issues

Analysis: Understand customer and customer representative domain concepts, workflows, and validations

Design: Design controller, service and repository components, domain model classes and validation logic

Implement: Create domain entities, DTOs, controllers, services, repositories, and validation rules

Test: Unit tests for domain entities, services and integration tests for the full workflow

## 2. Requirements

**US 220** As a CRM Collaborator, I want to register a customer, and that the system automatically creates a customer representative for that customer.

**Acceptance Criteria:**

- US220.1: The system should capture essential customer information including VAT number, name, address, and other attributes.

- US213.2: The system should automatically create a customer representative user when creating a customer.

- US213.3: The customer representative will be a user of the Customer App with appropriate permissions.

- US213.4: Customer status should be set to "Created" by default when registered in the system

**Dependencies/References:**

- There is a dependency on US210 - relies on the authentication infrastructure for secure password handling.

- There is a dependency on US211 - requires the user management functionality to be in place, similar workflow for user registration.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us220.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us220.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `Customer` class is responsible for managing its own data and logic for registration, including validation and default status assignment.
- **Controller**: The `RegisterCustomerController` coordinates the registration operation between UI, service, and repository.
- **Low Coupling**: The use of the `CustomerRepository` interface separates domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository, and service.
- **Polymorphism**: The use of interfaces (e.g., `CustomerRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `CustomerDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- **Factory Method**: Repository factories (e.g., `JpaRepositoryFactory`) provide methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `CustomerDTO` and its mapper act as an adapter between domain entities and DTOs for the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `RegisterCustomerController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `Customer` class is mapped to a database table, allowing for easy persistence and retrieval of customer data.
- **Object Identifier**: The `Customer` class has a unique identifier (ID) to represent each customer in the database (`CustomerId`).
- **DataBase Mapper**: The `CustomerRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

*Test 1:* Verifies the creation of a customer with valid data.

    @Test
    void ensureCustomerCreatedWithValidData() {
        Customer customer = new Customer(vatNumber, address);
        assertNotNull(customer);
        assertEquals(vatNumber, customer.identity());
        assertEquals(vatNumber, customer.getVatNumber());
        assertEquals(address, customer.getAddress());
        assertEquals(CustomerStatus.CREATED, customer.getStatus());
        assertTrue(customer.getRepresentatives().isEmpty());
        assertNull(customer.getVersion()); // Version is null initially
    }

*Test 2:* Ensures that creating a customer without a VAT number throws an exception

    @Test
    void ensureCustomerCreationFailsWithNullVATNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(null, address));
    }

*Test 3:* Verifies that a representative is successfully added during customer creation.

    @Test
    void addRepresentativeWithNameEmailPositionSuccessfully() {
        Customer customer = new Customer(vatNumber, address);
        CustomerRepresentative rep = customer.addRepresentative(repName, repEmail, repPosition);

        assertNotNull(rep);
        assertEquals(1, customer.getRepresentatives().size());
        assertTrue(customer.getRepresentatives().contains(rep));
        assertEquals(customer, rep.getCustomer());
        assertEquals(repName, rep.getName());
        assertEquals(repEmail, rep.email());
        assertEquals(repPosition, rep.getPosition());
    }

## 5. Implementation

Main components:

- **Customer**  
  - The core domain entity holding customer data (VAT number, name, address, status, and representatives).

- **CustomerRepository**  
  - Interface for persistence, lookup by VAT number, and storing customer data. Implemented with JPA.

- **RegisterCustomerUI**  
  - Console UI for CRM Collaborators to register new customers.

- **RegisterCustomerControllerImpl**  
  - Controller that coordinates the registration logic, interacts with the repository, and converts entities to DTOs.

- **CustomerDTO & CustomerDTOMapper**  
  - Simple objects and a helper to convert domain entities to display data (including formatting status and representative details).

Persistence setup:

- **JpaCustomerRepository**  
  - JPA implementation of the repository, ensuring efficient storage and retrieval of customer data.

- **RepositoryFactory & PersistenceContext**  
  - Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to register a new customer.
- The UI (`RegisterCustomerUI`) collects the required customer data (VAT number, name, address, etc.).
- The UI calls the controller (`RegisterCustomerControllerImpl`) to process the registration.
- The controller validates the data, creates the customer entity, and stores it in the repository using the factory/persistence context.
- The repository (`CustomerRepository` via `JpaCustomerRepository`) persists the customer and its representative.
- The controller converts the customer entity to a DTO and returns it to the UI, which displays a success message.

Demonstration Instructions:

1. Start the application and select the option to register a new customer.
2. Enter the required customer details (VAT number, name, address, etc.).
3. Verify that the system registers the customer and displays a success message.
4. Check the database to confirm that the customer and its representative have been stored correctly.
5. Attempt to register a customer with invalid data (e.g., missing VAT number) and verify that the system displays an appropriate error message.

## 7. Observations

- N/A




