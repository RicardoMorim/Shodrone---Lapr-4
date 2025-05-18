# US230 - Register a Show Request

## 1. Context

As a CRM Collaborator, I want to register (create) a show request so that I can manage client requests effectively.

### 1.1 List of issues

- *Analysis*: Understand the requirements for registering a show request and the necessary validations.
- *Design*: Define the domain models, controllers, and UI components required for the functionality.
- *Implementation*: Develop the functionality according to the architectural patterns.
- *Testing*: Ensure proper functioning of the show request registration process, including validations and error handling.

## 2. Requirements

*Acceptance Criteria:*

- US230.1: The system must persist the show request in the database with all required information.
- US230.2: The system must maintain an audit log of who created the request and when.
- US230.3: The system must generate a unique identifier for each show request.
- US230.4: All validations must occur before saving the request to the database.
- US230.5: The system must properly handle and report validation errors.

*Dependencies/References:*

- No dependencies.

## 3. Analysis

The task enables the creation of a show request, ensuring that all required information is validated and stored in the database. The system must also maintain an audit log and generate unique identifiers for each request.

![Domain Model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/class-diagram-us230.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- *Information Expert*: The ShowRequest class is responsible for managing its own data and logic for validation and persistence.
- *Controller*: The RegisterShowRequestControllerImpl coordinates the registration operation between UI and repository.
- *Low Coupling*: The use of the ShowRequestRepository interface separates domain logic from persistence.
- *High Cohesion*: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- *Polymorphism*: The use of interfaces (e.g., ShowRequestRepository) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- *Pure Fabrication*: The ShowRequestDTO and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- *Protected Variations*: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- *Indirection*: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- *Factory Method*: Repository factories (e.g., JpaRepositoryFactory) provide methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- *Adapter*: The ShowRequestDTO and its mapper act as an adapter between domain entities and DTOs for the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- *Layered Architecture*: Clear separation between UI, application, domain, and persistence layers.
- *Model-View-Controller (MVC)*: DTOs and UI are separated from domain logic, the RegisterShowRequestControllerImpl acts as the controller, handling user input and updating the view.
- *Exception Abstraction*: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- *Representing Objects as Tables*: The ShowRequest class is mapped to a database table, allowing for easy persistence and retrieval.
- *Object Identifier*: The ShowRequest class has a unique identifier (ID) to represent each request in the database.
- *DataBase Mapper*: The ShowRequestRepository acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

Test 1: Ensures that the ShowRequest constructor correctly initializes a show request with all required fields.

     @Test
    void constructor_nullCustomer_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(null, place, time, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, null, time, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullTime_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, null, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullRequestedDroneCount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, null, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullDuration_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, null, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullDescription_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, duration, null, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullExclusivityRequirements_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, duration, description, null, selectedFigures));
    }

    @Test
    void constructor_nullSelectedFigures_createsInstanceWithEmptySet() {
        ShowRequest sr = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements, null);
        assertNotNull(sr.getSelectedCatalogueFigures());
        assertTrue(sr.getSelectedCatalogueFigures().isEmpty());
    }

Test 2: Ensures that creating a ShowRequest with null selected figures initializes an empty set.

    @Test
    void constructor_nullSelectedFigures_createsInstanceWithEmptySet() {
        ShowRequest sr = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements, null);
        assertNotNull(sr.getSelectedCatalogueFigures());
        assertTrue(sr.getSelectedCatalogueFigures().isEmpty());
    }

## 5. Implementation

Main components:

- *ShowRequest*: The core domain entity holding show request data (e.g., client, description, date, etc.).
- *ShowRequestRepository*: Interface for persistence, lookup by ID, and saving show requests. Implemented with JPA.
- *RegisterShowRequestUI*: Console UI for CRM Collaborators to register a show request.
- *RegisterShowRequestControllerImpl*: Controller that coordinates registration logic, interacts with the repository, and converts entities to DTOs.
- *ShowRequestDTO & ShowRequestDTOMapper*: Simple objects and a helper to convert domain entities to display data (including formatting details).

Persistence setup:

- *JpaShowRequestRepository*: JPA implementation of the repository, ensuring efficient persistence and mapping.
- *RepositoryFactory & PersistenceContext*: Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to register a show request.
- The UI (RegisterShowRequestUI) calls the controller (RegisterShowRequestControllerImpl) to register the show request.
- The controller validates the input, interacts with the repository, and saves the request.
- The repository (ShowRequestRepository via JpaShowRequestRepository) persists the request in the database.

Demonstration Instructions:

1. Start the application and select the option to register a show request.
2. Fill in the required fields (e.g., client, description, date).
3. Verify that the system persists the request in the database and displays a success message.
4. Check that the system logs the creation of the request with the user and timestamp.
5. Confirm that the system displays appropriate error messages for invalid input.

## 7. Observations

-N/A