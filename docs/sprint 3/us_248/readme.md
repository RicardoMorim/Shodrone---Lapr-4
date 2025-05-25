# US248 - Inactivate/Activate a Figure Category

## 1. Context

This user story focuses on back‑office figure catalogue management. The functionality described here is being developed for the first time, following the creation flow in US245, rename flow in US246, and listing flow in US247, by implementing the ability to inactivate or reactivate an existing category.

### 1.1 List of issues

Analysis: Determine valid state transitions and permission requirements.

Design: Decide how to represent active/inactive status in the API response.

Implement: Build the toggle functionality to flip a category’s status flag.

Test: Verify activation, inactivation, and error handling for non‑existent IDs.

## 2. Requirements

**US 248** As a Show Designer, I want to inactivate/activate an existing figure category in the figure category catalogue.

**Acceptance Criteria:**

- US248.1: The system must allow changing a category’s status between ACTIVE and INACTIVE.

- US248.2: Inactivated categories cannot be assigned to new figures (enforced elsewhere).

- US248.3: Attempting to toggle status on a non‑existent category must return an error.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US246 - requires that renamed categories appear correctly in the listing.

- There is a dependency on US247 - listing must reflect status changes immediately.

- There is a reference on US233 - prevents assignment of inactive categories when adding new figures.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us248.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us248.svg "Class Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `FigureCategory` class manages its own data and enforces business rules for activation/inactivation and state transitions.
- **Controller**: The `FigureCategoryController` mediates between the UI and the domain, coordinating the activation/inactivation logic.
- **Low Coupling**: The use of the `FigureCategoryRepository` interface differentiate domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- **Polymorphism**: The use of interfaces (e.g., `FigureCategoryRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `FigureCategoryDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.
- **Creator**: The `FigureCategory` class is responsible for creating its own instances, ensuring that the necessary properties are set correctly.

#### GoF Patterns

- **Factory Method**: Repository factories (e.g., JpaRepositoryFactory) provides methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `FigureCategoryDTO` and its mapper act as an adapter between the domain model and the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the FigureCategoryController acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `FigureCategory` class is mapped to a database table, allowing for easy persistence and retrieval of category data.
- **Object Identifier**: The `FigureCategory` class has a unique identifier (ID) to represent each category in the database (`CategoryCode`).
- **DataBase Mapper**: The `JpaFigureCategoryRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.


### 4.4. Acceptance Tests

*Test 1:* Verifies that a category’s status changes from ACTIVE to INACTIVE successfully.

*Refers to Acceptance Criteria:* US248.1

    @Test
    void deactivate_activeCategory_shouldBecomeInactiveAndUpdateTimestamp() throws InterruptedException {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertEquals(CategoryStatus.ACTIVE, category.status());
        StatusAlterationTimestamp oldTimestamp = category.statusAlterationDate();

        // Ensure time progresses for timestamp check
        Thread.sleep(10);

        category.deactivate();
        assertEquals(CategoryStatus.INACTIVE, category.status());
        assertNotEquals(oldTimestamp, category.statusAlterationDate());
        assertTrue(category.statusAlterationDate().asCalendar().after(oldTimestamp.asCalendar()));
    }
*(FigureCategoryTest)*

*Test 2:* Verifies that a category’s status changes from INACTIVE to ACTIVE successfully.

*Refers to Acceptance Criteria:* US248.1

    @Test
    void activate_inactiveCategory_shouldBecomeActiveAndUpdateTimestamp() throws InterruptedException {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate(); // Make it inactive first
        StatusAlterationTimestamp oldTimestamp = category.statusAlterationDate();

        // Ensure time progresses for timestamp check
        Thread.sleep(10);

        category.activate();
        assertEquals(CategoryStatus.ACTIVE, category.status());
        assertNotEquals(oldTimestamp, category.statusAlterationDate());
        assertTrue(category.statusAlterationDate().asCalendar().after(oldTimestamp.asCalendar()));
    }
*(FigureCategoryTest)*

## 5. Implementation

Main components:

- FigureCategory
 - The core domain entity that stores category data (code, name, description, status, creation and status change dates) and enforces business rules for activation/inactivation, including state transition validation.

- FigureCategoryRepository
 - Responsible for persisting, searching by name or code, and listing categories. Implements methods to fetch all categories or only active ones. Uses JPA for persistence.

- ChangeFigureCategoryStatusUI
 - Console interface for the Show Designer to select a category and choose to activate or inactivate it, displaying success or error messages.

- FigureCategoryController
 - Coordinates the activation/inactivation logic, validating permissions, business rules, and interacting with the repository via factory/transactional context.

- FigureCategoryDTO & Mapper
 - Simple objects and helper to convert domain entities into display data (including formatting dates and status).

Persistence setup:

- JpaFigureCategoryRepository
 - JPA implementation of the repository, with methods for searching by name/code and filtered listing by status.

- Repository Factory & Context
 - Abstracts repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The UI form (ChangeFigureCategoryStatusUI) presents the existing categories and allows the Show Designer to select one and activate/inactivate it.
- The controller (FigureCategoryController) validates permissions, business rules (e.g., cannot activate an already active category), and interacts with the repository via factory/transactional context.
- The repository (FigureCategoryRepository via JpaFigureCategoryRepository) persists the status change and it is immediately reflected in listings.
- Listing categories (e.g., via a menu option) shows the updated status after each operation.


Demonstration Instructions:

- Start the application and, in the menu, select the option to activate/inactivate a figure category.
- Choose a category from the presented list.
- Select the desired action (activate or inactivate).
- Confirm that the status change is performed successfully (success message in the UI).
- Try to activate an already active category or inactivate an already inactive one and verify that an error message is displayed.
- Try to change the status of a non-existent category and confirm that the error is handled correctly.

## 7. Observations

- N/A




