# US210 - Authentication and Authorization

## 1. Context

This user story introduces, for the first time, the core security layer of the Shodrone back‑office. It must provide a
foundation for all subsequent user‑centric features (user management, CRM, drone tech operations).

### 1.1 List of issues

Analysis: Identify authentication method and role hierarchy.

Design: Select and configure a security framework to enforce login and permissions.

Implement: Integrate authentication and authorization into the application stack.

Test: Validate login flows, protected endpoints, role‑based access, and error handling.

## 2. Requirements

**US 210** As a Project Manager, I want the system to support and apply authentication and authorization for all its
users and functionalities.

**Acceptance Criteria:**

- US210.1: The system must require users to authenticate (email/password) before accessing any protected functionality.

- US210.2: The system must securely store passwords (hashed).

- US210.3: Each functionality must enforce authorization based on user roles.

**Dependencies/References:**

- There is a reference on US220 - only authenticated CRM roles may create customers.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us210.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us210.svg "Class Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The SystemUser class is responsible for managing its own authentication data and roles,
  ensuring encapsulation of user-related logic.
- **Controller**: The AuthService class acts as a controller, mediating between the UI and the domain, handling
  authentication requests and session management.
- **Low Coupling**: The UserRepository interface decouples the persistence logic from the application and domain layers,
  allowing for flexible changes in storage mechanisms.
- **High Cohesion**: Each class has a focused responsibility, such as user authentication (AuthService), session
  management (Session), or data access (UserRepository).
- **Polymorphism**: Interfaces like UserRepository allow for multiple implementations (e.g., JPA, in-memory) to be used
  interchangeably.
- **Pure Fabrication**: The Session class is introduced to manage user sessions, a responsibility not naturally
  belonging to any domain entity.
- **Protected Variations**: The repository interface shields the rest of the system from changes in the persistence
  implementation.
- **Indirection**: The use of PersistenceContext and RepositoryFactory abstracts repository instantiation and
  transaction management.
- **Creator**: The AuthService creates Session objects when authentication is successful.

#### GoF Patterns

- **Factory Method**: The RepositoryFactory provides methods to create repository instances, supporting different
  persistence strategies.
- **Adapter**: The Session object adapts the domain user to the needs of the authentication subsystem, encapsulating
  session-specific data.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is organized into presentation, application, domain, and persistence layers, each
  with clear responsibilities.
- **Model-View-Controller (MVC)**: The LoginUI and LogoutUI act as views, AuthService as the controller, and SystemUser
  as the model.
- **Exception Abstraction**: Custom exceptions are used to handle authentication errors, providing clear feedback to the
  UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The SystemUser class is mapped to a database table for persistence.
- **Object Identifier**: The Username class serves as a unique identifier for users in the database.
- **DataBase Mapper**: The UserRepository acts as a mapper between domain objects and database records.

### 4.4. Acceptance Tests

*Test 1:*

*Refers to Acceptance Criteria:* US210.
...

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
    }

*Test 2:*

*Refers to Acceptance Criteria:* US210.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:*

*Refers to Acceptance Criteria:* US210.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 4:*

*Refers to Acceptance Criteria:* US210.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

## 5. Implementation

Main components:

- SystemUser
- Core domain entity representing a user, with username, password, name, email, and roles.

- UserRepository
- Interface for user persistence, supporting lookup by username and saving users.

- LoginUI / LogoutUI
- Console interfaces for user login and logout, collecting credentials and displaying results.

- AuthService
- Handles authentication logic, session creation, and user role checks.

- Session
- Represents an authenticated user session, with token and validity management.

Persistence setup:

- JpaUserRepository
- JPA implementation of UserRepository, supporting case-insensitive username lookups and secure password storage.

- PersistenceContext & RepositoryFactory
- Abstract repository creation and transaction management, supporting different storage backends.

## 6. Integration/Demonstration

Integration Points:

- The UI (LoginUI) collects username and password from the user and calls AuthService.authenticate.
- AuthService retrieves the user from UserRepository, validates the password, and creates a Session if successful.
- The session is returned to the UI, which displays the result to the user.
- LogoutUI calls AuthService.logout to invalidate the session.
- All user and session data is persisted and managed via the repository and factory abstractions.

Demonstration Instructions:

- Start the application and select the login option in the menu.
- Enter a valid username and password.
- Submit the form.
- Confirm that the login is successful and a session is created (success message shown in the UI).
- Attempt to log in with an invalid username or password and verify that an error message is displayed.
- Use the logout option to end the session and confirm that the user is logged out.

## 7. Observations

- N/A




