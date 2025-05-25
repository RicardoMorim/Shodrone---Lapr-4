# US245 - Add Figure Category

## 1. Context

This user story aims to support back-office operations related to drone show management. The functionality described here is being developed for the first time. It is essential for organizing the figure catalogue (essentially the category of the figures), which supports the creation and management of drone show figures.

### 1.1 List of issues

Analysis: Clarify uniqueness rules for figure category names.

Design: Determine entity relationships between categories and figures.

Implement: Add UI and backend services for creation of figure categories.

Test: Verify constraints (uniqueness, case insensitivity) and correct persistence behavior.

## 2. Requirements

**US 245** As a Show Designer, I want to add a figure category to the figure category catalogue.
 
**Acceptance Criteria:**

- US245.1: The system must allow a Show Designer to create a new figure category.

- US245.2: The category name must be unique in the catalogue.

- US245.3: The uniqueness check must be case-insensitive.

- US245.4: If a category with the same name already exists (case-insensitive), the creation must fail and the user should be notified.

**Dependencies/References:**

- This US is closely related to US246 (Edit Figure Category), US247 (List Categories), and US248 (Activate/Inactivate Categories).

- The category will be reference in US233 (Add Figure to Catalogue), so proper persistence and retrieval are essential.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us245.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us245.svg "Class Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `FigureCategory` class is responsible for managing its own data and enforcing business rules related to its properties (e.g., name uniqueness).
- **Controller**: The `FigureCategoryController` acts as a mediator between the UI and the domain model, handling user input and coordinating actions.
- **Low Coupling**: The `FigureCategoryRepository` is designed to be loosely coupled with the rest of the system, allowing for easy changes in the persistence layer without affecting the domain logic.
- **High Cohesion**: Each class has a single responsibility, such as managing figure categories or handling UI interactions, which makes the system easier to understand and maintain.
- **Polymorphism**: The use of interfaces (e.g., `FigureCategoryRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `FigureCategoryDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.
- **Creator**: The `FigureCategory` class is responsible for creating its own instances, ensuring that the necessary properties are set correctly.

#### GoF Patterns

- **Factory Method**: The `FigureCategoryRepositoryFactory` provides a method to create instances of `FigureCategoryRepository`, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `FigureCategoryDTO` and its mapper act as an adapter between the domain model and the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: The `FigureCategoryController` acts as the controller in the MVC pattern, handling user input and updating the view (UI) accordingly.
- **Exception Abstraction**: The system uses custom exceptions to handle errors related to figure category creation, allowing for better error handling and user feedback.

#### Persistence Patterns

- **Representing Objects as Tables**: The `FigureCategory` class is mapped to a database table, allowing for easy persistence and retrieval of category data.
- **Object Identifier**: The `FigureCategory` class has a unique identifier (ID) to represent each category in the database (`CategoryCode`).
- **DataBase Mapper**: The `FigureCategoryRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.4. Acceptance Tests

*Test 1:* Verifies that a figure category can be successfully added when the name is valid and unique. 

*Refers to Acceptance Criteria:* US245.1

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertNotNull(category);
        assertEquals(code1, category.identity());
        assertEquals(name1, category.name());
        assertEquals(description1, category.description());
        assertEquals(CategoryStatus.ACTIVE, category.status());
        assertNotNull(category.creationDate());
        assertNotNull(category.statusAlterationDate());
    }
*(FigureCategoryTest)*

*Test 2:* Verifies that the system prevents the creation of a category if its name is empty or null. 

*Refers to Acceptance Criteria:* US245.1

    @Test
    void valueOf_nullName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(null));
    }

    @Test
    void valueOf_emptyName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(""));
    }

    @Test
    void valueOf_blankName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf("   "));
    }
*(CategoryNameTest)*


## 5. Implementation

Main components:

- FigureCategory
    - The core domain entity that holds category data (code, name, description, status, dates) and enforces name‑uniqueness rules.

- FigureCategoryRepository
    - Handles saving, lookups by name or code, and listing categories. Backed by JPA with case‑insensitive queries.

- AddFigureCategoryUI
    - Console interface for Show Designers to enter category details and see success or error messages.

- FigureCategoryController
    - Coordinates UI input with service logic to create new categories.

- FigureCategoryDTO & Mapper
    - Simple objects and helper to convert between domain entities and display data (e.g., formatting dates and status).

Persistence setup:

- JpaFigureCategoryRepository
    - JPA implementation enforcing case‑insensitive uniqueness.

- Repository Factory & Context
    - Abstracts repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:
- The UI form (AddFigureCategoryUI) collects the category code, name, and description from the Show Designer and calls the controller.
- The controller (FigureCategoryController) validates business rules (case-insensitive uniqueness for name and code) and interacts with the repository via the factory.
- The repository (FigureCategoryRepository via JpaFigureCategoryRepository) persists the new category and enforces uniqueness at the database level.
- Listing categories (e.g., via a UI option or endpoint) immediately reflects any new or updated categories.

Demonstration Instructions:
- Start the application and in the menu, select the option to add a new figure category.
- Enter a unique category code, name, and description.
- Submit the form.
- Confirm that the category is created successfully (success message shown in the UI).
- Attempt to create a category with the same name (case-insensitive) and verify that an error message is displayed.

## 7. Observations

- N/A



