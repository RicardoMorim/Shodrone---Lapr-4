# US246 - Edit Figure Category

## 1. Context

This user story focus on back‐office figure catalogue management. The functionality described here is being developed for the first time, following the successful creation flow in US245, implementing the ability to modify an existing category’s name.

### 1.1 List of issues

Analysis: Identify editable fields and validation rules for category names.

Design: Define service and controller methods for updating a category.

Implement: Extend the controller, service, and repository layers to handle category renaming and enforce validation.

Test: Create tests for successful updates, duplicate names, and missing categories.

## 2. Requirements

**US 246** As a Show Designer, I want to edit an existing figure category in the figure category catalogue.
 
**Acceptance Criteria:**

- US246.1: The system must allow modifying the name of an existing category.

- US246.2: The new name must be non‑empty and unique (case‑insensitive).

- US246.3: Attempting to rename to an already existing name (differing only by case) must fail with an error.

- US246.4: Other fields (keywords, status, etc.) must remain unchanged.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US247 - the list of categories must be updated to reflect the changes made.

- There is a reference on US248 - operates on the same entity but concerns state transitions rather than renaming.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us246.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us246.svg "Class Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: FigureCategory encapsulates its own data and business rules for editing (e.g., name validation).
- **Controller**: `EditFigureCategoryController` mediates between the UI and the domain, coordinating the edit operation
- **Low Coupling**: The use of interfaces like FigureCategoryRepository decouples domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- **Polymorphism**: `FigureCategoryRepository` allows for different implementations (e.g., JPA, in-memory).
- **Pure Fabrication**: The `FigureCategoryDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: Interfaces and factories shield the system from changes in persistence details.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- **Factory Method**: Static methods like CategoryName.valueOf() and repository factories (e.g., `JpaRepositoryFactory`) encapsulate object creation, abstracting the instantiation logic.
- **Adapter**: `FigureCategoryDTOMapper` adapts domain entities (FigureCategory) to DTOs for the UI.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `FigureCategory` class is mapped to a database table, allowing for easy persistence and retrieval of category data.
- **Object Identifier**: The `FigureCategory` class has a unique identifier (ID) to represent each category in the database (`CategoryCode`).
- **DataBase Mapper**: The `JPAFigureCategoryRepository` maps between objects and database records.


### 4.4. Acceptance Tests

*Test 1:* Verifies that a category’s name can be successfully updated when the new name is valid and unique.

*Refers to Acceptance Criteria:* US246.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that attempting to edit a non‑existent category ID throws a NoSuchElementException.

*Refers to Acceptance Criteria:* US246.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Verifies that editing to a name already in use (case‑insensitive) fails.

*Refers to Acceptance Criteria:* US246.2, US246.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that other attributes remain unchanged after a successful update.

*Refers to Acceptance Criteria:* US246.4

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


## 5. Implementation

Main components:  

- FigureCategory  
 - The core domain entity that holds category data (code, name, description, status, dates) and enforces name uniqueness rules. Allows editing of name and description while maintaining business rules.

- FigureCategoryRepository  
 - Handles saving, lookups by name or code, and listing categories. Implements uniqueness checks and persistence via JPA.

- EditFigureCategoryUI  
 - Console interface that allows the Show Designer to select an existing category, enter a new name and description, and view success or error messages.

- EditFigureCategoryController
 - Coordinates interaction between the UI and service logic, exposing methods to list and edit categories, validating business rules (uniqueness, non-empty).

- FigureCategoryDTO & Mapper
 - Simple objects and helper to convert domain entities into display data (including formatting dates and status).

Persistence setup:

- JpaFigureCategoryRepository
 - JPA implementation that ensures name uniqueness (case-insensitive) and update operations.

- Repository Factory & Context
 - Abstracts repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The UI form (EditFigureCategoryUI) displays the list of categories, allows selection, and submits the new name/description to the controller.
- The controller (EditFigureCategoryController) validates rules (name uniqueness, non-empty) and interacts with the repository via factory/context.
- The repository (FigureCategoryRepository via JpaFigureCategoryRepository) persists changes and ensures uniqueness at the database level.
- Listing categories immediately reflects any changes made.

Demonstration Steps:

- Start the application and, in the menu, select the option to edit a figure category.
- Choose an existing category from the presented list.
- Enter a new name and/or description.
- Submit the changes.
- Confirm that the category is updated successfully (success message in the UI).
- Try to edit to a name that already exists (case-insensitive) and verify that an error message is shown.

## 7. Observations

- N/A




