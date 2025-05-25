# US212 - Disable/Enable Users

## 1. Context

This user story focus on user management functionality within the Shodrone system and is being developed for the first time. The ability to disable or enable users is a fundamental administrative function that allows the system administrator to control access to the backoffice without permanently deleting user accounts.

### 1.1 List of issues

Analysis: Understand the requirements and implications of enabling/disabling users

Design: Create the necessary domain models, controllers, and UI components

Implement: Develop the functionality according to the architectural patterns

Test: Ensure proper functioning of the disable/enable capabilities

## 2. Requirements

**US 212** As Administrator, I want to be able to disable/enable users of the backoffice.

**Acceptance Criteria:**

- US212.1: Only users with Administrator role should be able to disable/enable users.

- US212.2: Disabled users should not be able to authenticate in the system.

- US212.3: The system should maintain the user data even when the user is disabled.

- US212.4:The system should maintain the user data even when the user is disabled.

- US212.5: The system should provide visual feedback indicating the current status of each user (enabled/disabled).

**Dependencies/References:**

- There is a dependency on US210 - relies on the authentication infrastructure for secure password handling.

- There is a dependency on US211 - requires the user management functionality to be in place.

- There is a reference on US213 - operates on the same entity; user status affects authentication and listing the users but is not part of this story.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us212.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us211.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `User` class is responsible for managing its own data and logic for enabling and disabling users.
- **Controller**: The `UserManagementController` coordinates the enable/disable operation between UI and repository.
- **Low Coupling**: The use of the `UserRepository` interface separates domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- **Polymorphism**: The use of interfaces (e.g., `UserRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `UserDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- **Factory Method**: Repository factories (e.g., `JpaRepositoryFactory`) provide methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `UserDTO` and its mapper act as an adapter between domain entities and DTOs for the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `UserManagementController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `User` class is mapped to a database table, allowing for easy persistence and retrieval of user data.
- **Object Identifier**: The `User` class has a unique identifier (ID) to represent each user in the database (`UserId`).
- **DataBase Mapper**: The `UserRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

*Test 1:* 



*Test 2:*



*Test 3:*



## 5. Implementation

Main components:

- **User**
  - The core domain entity holding user data (username, email, status, and roles).

- **UserRepository**
  - Interface for persistence, lookup by username, and storing user data. Implemented with JPA.

- **UserManagementUI**
  - Console UI for Administrators to enable or disable users.

- **UserManagementControllerImpl**
  - Controller that coordinates the enable/disable logic, interacts with the repository, and converts entities to DTOs.

- **UserDTO & UserDTOMapper**
  - Simple objects and a helper to convert domain entities to display data (including formatting status and roles).

Persistence setup:

- **JpaUserRepository**
  - JPA implementation of the repository, ensuring efficient storage and retrieval of user data.

- **RepositoryFactory & PersistenceContext**
  - Abstract repository creation and transaction management.


## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to enable or disable a user.
- The UI (`UserManagementUI`) collects the required user information (e.g., username).
- The UI calls the controller (`UserManagementControllerImpl`) to process the enable/disable operation.
- The controller validates the operation, updates the user entity, and stores it in the repository using the factory/persistence context.
- The repository (`UserRepository` via `JpaUserRepository`) persists the updated user status.
- The controller converts the user entity to a DTO and returns it to the UI, which displays a success message.

Demonstration Instructions:

1. Start the application and select the option to enable or disable a user.
2. Enter the required user details (e.g., username).
3. Verify that the system updates the user status and displays a success message.
4. Check the database to confirm that the user status has been updated correctly.
5. Attempt to enable/disable a non-existent user and verify that the system displays an appropriate error message.
6. Verify that disabled users cannot authenticate in the system.

## 7. Observations

- N/A




