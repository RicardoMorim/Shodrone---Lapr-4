# US213 - List users

## 1. Context

This user story is part of the backoffice users management functionality in the Shodrone system. It's the first implementation of this feature, allowing administrators to view a comprehensive list of all backoffice users in the system.

### 1.1 List of issues

Analysis: Analyze requirements for listing backoffice users

Design: Design the user listing functionality

Implement: Implement the user listing feature

Test: Test the user listing functionality

## 2. Requirements

**US 213** As an Administrator, I want to be able to list the users of the backoffice, including their status.

**Acceptance Criteria:**

- US213.1: The system must display a list of all registered backoffice users.

- US213.2: For each user, the system must show basic information such as username, email, and status (enabled/disabled).

- US213.3: The system should allow sorting by different attributes (e.g., username, email).

- US213.4: The list should support pagination if there are many users.

**Dependencies/References:**

- There is a dependency on US210 - relies on the authentication infrastructure for secure password handling.

- There is a dependency on US211 - requires the user management functionality to be in place.

- There is a dependency on US212 - requires the user entity to be fully defined and operational.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us213.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us213.svg "Class Diagram")

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `User` class is responsible for managing its own data and logic for listing users, including their status.
- **Controller**: The `ListUsersController` coordinates the listing operation between UI and repository.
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
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `ListUsersController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `User` class is mapped to a database table, allowing for easy persistence and retrieval of user data.
- **Object Identifier**: The `User` class has a unique identifier (ID) to represent each user in the database (`UserId`).
- **DataBase Mapper**: The `UserRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

- N/A

## 5. Implementation

Main components:

- **User**
  - The core domain entity holding user data (username, email, status, and roles).

- **UserRepository**
  - Interface for persistence, lookup by username, and storing user data. Implemented with JPA.

- **ListUsersUI**
  - Console UI for Administrators to list all backoffice users.

- **ListUsersControllerImpl**
  - Controller that coordinates the user listing logic, interacts with the repository, and converts entities to DTOs.

- **UserDTO & UserDTOMapper**
  - Simple objects and a helper to convert domain entities to display data (including formatting status and roles).

Persistence setup:

- **JpaUserRepository**
  - JPA implementation of the repository, ensuring efficient storage and retrieval of user data.

- **RepositoryFactory & PersistenceContext**
  - Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to list all backoffice users.
- The UI (`ListUsersUI`) calls the controller (`ListUsersControllerImpl`) to retrieve the list of users.
- The controller retrieves all users from the repository using the factory/persistence context.
- The repository (`UserRepository` via `JpaUserRepository`) returns all users, including their status.
- The controller converts the user entities to DTOs and returns them to the UI, which displays the list.

Demonstration Instructions:

1. Start the application and select the option to list all backoffice users.
2. Verify that the system displays a list of all users, including their username, email, and status.
3. Check that the list supports sorting by attributes such as username and email.
4. If there are many users, verify that the list supports pagination.
5. Confirm that the system displays an appropriate message if no users are registered.

## 7. Observations

- N/A




