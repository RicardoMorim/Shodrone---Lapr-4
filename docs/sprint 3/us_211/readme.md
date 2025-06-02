# US211 - Register Users

## 1. Context

This user story introduces the initial user registration flow for the back‑office. It lays the groundwork for user management (US212, US213) and builds on the authentication framework established in US210.

### 1.1 List of issues

Analysis: Determine required user attributes and registration constraints.

Design: Specify the registration endpoint payload and response DTO.

Implement: Build the user registration flow including password hashing and default role assignment.

Test: Validate successful registration, duplicate email rejection, and bootstrap behavior.

## 2. Requirements

**US 211** As Administrator, I want to be able to register users of the backoffice. This must also be achieved by a bootstrap process.

**Acceptance Criteria:**

- US211.1: The system must accept user details: name, email (Shodrone domain), phone, and initial role.

- US211.2: The system must reject registration if the email already exists.

- US211.3: Passwords must be stored securely (hashed).

- US211.4: On success, the system returns HTTP 201 with user details (excluding password).

- US211.5: A bootstrap process must allow seeding users (including initial ADMIN) without manual signup.

**Dependencies/References:**

- There is a dependency on US210 - relies on the authentication infrastructure for secure password handling.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us211.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us211.jpg "Class Diagram")

![Sequence Diagram](4.design/svg/sequence-diagram-us211.svg "Sequence Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The SystemUser class manages its own authentication data and roles, ensuring encapsulation of user logic.
- **Controller**: The AddUserController mediates between the UI and the domain, coordinating user creation and business rules.
- **Low Coupling**: Interfaces like UserRepository and ShodroneUserRepository decouple persistence from the rest of the system, allowing easy changes in storage.
- **High Cohesion**: Each class has a clear responsibility, such as user construction (UserBuilder), persistence (UserRepository), or UI interaction (AddUserUI).
- **Polymorphism**: Interfaces like UserRepository allow for multiple implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: UserBuilder and ShodroneUserBuilder are fabricated to facilitate valid entity creation, keeping the domain clean.
- **Protected Variations**: Repository interfaces protect the system from changes in persistence implementation.
- **Indirection**: PersistenceContext and RepositoryFactory abstract repository creation and transaction management.
- **Creator**:  UserBuilder is responsible for creating SystemUser instances, ensuring all required attributes are set.

#### GoF Patterns

- **Factory Method**: RepositoryFactory provides methods to create repository instances, supporting different persistence strategies.
- **Builder**: The Builder pattern is applied in UserBuilder and ShodroneUserBuilder for controlled construction of complex objects.
- **Adapter**: Response DTOs (not explicit in the diagram, but common in APIs) can act as adapters between domain and UI.

#### Architecture & Other Patterns

- **Layered Architecture**: The system is organized into presentation, application, domain, and persistence layers, each with clear responsibilities.
- **Model-View-Controller (MVC)**: AddUserUI (view), AddUserController (controller), SystemUser (model).
- **Exception Abstraction**: Custom exceptions are used to handle registration errors, such as duplicate email.

#### Persistence Patterns

- **Representing Objects as Tables**: Domain classes are mapped to database tables.
- **Object Identifier**: Email (or username) serves as the unique identifier for the user.
- **DataBase Mapper**: Repositories act as mappers between domain objects and database records.


### 4.4. Acceptance Tests

*Test 1:* Ensure that the constructor of ShodroneUser correctly initializes the object with valid parameters.

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertNotNull(shodroneUser);
        assertEquals(systemUser, shodroneUser.user());
        assertEquals(username, shodroneUser.identity());
        assertEquals(phoneNumber1, shodroneUser.phoneNumber()); // Added getter to ShodroneUser for this
    }

*Test 2:* Ensures that the constructor of ShodroneUser throws an exception when given null parameters.

    @Test
    void constructor_nullSystemUser_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(null, phoneNumber1));
    }

*Test 3:* Ensures that the constructor of ShodroneUser throws an exception when given null parameters.

    @Test
    void constructor_nullPhoneNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(systemUser, null));
    }

*Test 4:* Verifies that the user() method of the ShodroneUser class correctly returns the SystemUser instance that was used to create the ShodroneUser object.

    @Test
    void user_shouldReturnCorrectSystemUser() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertEquals(systemUser, shodroneUser.user());
    }

## 5. Implementation

Main components:

- SystemUser
 - Core domain entity representing the user, with username, hashed password, name, email, and roles.

- ShodroneUser
 - Subclass of SystemUser, representing users with Shodrone email addresses.

- UserBuilder/ ShodroneUserBuilder
 - Builders to ensure valid and complete user creation.

- UserRepository / ShodroneUserRepository
 - Interfaces for user persistence and extra data.

- AddUserUI
 - Console interface for the administrator to enter new user data and receive feedback.

- AddUserController
 - Coordinates registration logic, validates email uniqueness, assigns roles, and interacts with builders and repositories.

Persistence setup:

- JpaUserRepository / JpaShodroneUserRepository
 - JPA implementations ensuring email uniqueness and secure persistence (hashed passwords).

- PersistenceContext & RepositoryFactory
 - Abstract repository creation and transaction management, supporting different storage backends.

## 6. Integration/Demonstration

Integration Points:
- The UI form (AddUserUI) collects name, email (Shodrone), phone, password, and roles for the new user and calls the controller.
- The controller (AddUserController) validates email uniqueness, builds the user via builder, and persists it using the repositories.
- The repository (UserRepository) ensures email uniqueness and stores the user with encrypted password.
- The bootstrap process can use the same controller to create initial users (e.g., ADMIN) at application startup.

Demonstration Instructions:
- Start the application and select the option to register a new user in the menu.
- Enter name, email (Shodrone), phone, password, and role.
- Submit the form.
- Confirm that the user is created successfully (success message in the UI).
- Try to register a user with the same email and verify that an error message is displayed.
- Restart the application and confirm that the ADMIN user was created automatically by the bootstrap (check in the database or try to log in).


## 7. Observations

- N/A




