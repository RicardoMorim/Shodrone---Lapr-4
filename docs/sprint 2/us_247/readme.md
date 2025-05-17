# US247 - List Figure Categories

## 1. Context

This user story focuses on back‐office figure catalogue management. The functionality described here is being developed for the first time, following the successful creation flow in US245 and the rename capability of US246, by implementing the ability to retrieve and display all existing categories.

### 1.1 List of issues

Analysis: Identify required fields to display (name, status).

Design: Choose repository method and DTO fields.

Implement: Build the functionality to fetch, sort, and return the categories.

Test:  Verify correct listing order, inclusion of active/inactive status, and empty catalog behavior.

## 2. Requirements

**US 247** As a Show Designer or as a CRM Collaborator, I want to list all figure categories in the catalogue.

**Acceptance Criteria:**

- US247.1: The system must return all categories, including name and status.

- US247.2: Categories should be sorted alphabetically by name.

- US247.3: Both active and inactive categories must be included.

- US247.4: If no categories exist, the system should return an empty list or a message indicating that no categories are available.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US246 - requires that renamed categories appear correctly in the listing.

- There is a reference on US248 - operates on same entity; activation/inactivation affects listing results but is not part of this story.

## 3. Analysis

![Domain Model](../us_247/3.analysis/svg/domain-model-expert-us247.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](../us_247/4.design/svg/class-diagram-us247.svg "Class Diagram")

### 4.3. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `FigureCategory` class is responsible for managing its own data and logic for listing (name, status, etc.)..
- **Controller**: The `FigureCategoryController`  coordinates the listing operation between UI and repository.
- **Low Coupling**: The use of the `FigureCategoryRepository` interface differentiate domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- **Polymorphism**: The use of interfaces (e.g., `FigureCategoryRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `FigureCategoryDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- **Factory Method**: Repository factories (e.g., JpaRepositoryFactory) provides methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `FigureCategoryDTO` and its mapper act as an adapter between domain entities to DTOs for the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the FigureCategoryController acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `FigureCategory` class is mapped to a database table, allowing for easy persistence and retrieval of category data.
- **Object Identifier**: The `FigureCategory` class has a unique identifier (ID) to represent each category in the database (`CategoryCode`).
- **DataBase Mapper**: The `FigureCategoryRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.


### 4.4. Acceptance Tests

*Test 1:* Verifies that all categories are returned with correct names and status.

*Refers to Acceptance Criteria:* US247.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that the list is sorted alphabetically by category name.

*Refers to Acceptance Criteria:* US247.2

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Verifies that both active and inactive categories appear in the list.

*Refers to Acceptance Criteria:* US247.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that an empty list is returned when no categories exist.

*Refers to Acceptance Criteria:* US247.4

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


## 5. Implementation

Main components:

- FigureCategory
 - The core domain entity holding category data (code, name, description, status, creation and status alteration dates).

- FigureCategoryRepository
 - Interface for persistence, lookup by name/code, and listing categories (active/all). Implemented with JPA.

- ListFigureCategoriesUI
 - Console UI for Show Designers or CRM Collaborators to list all figure categories.

- FigureCategoryControllerImpl
 - Controller that coordinates listing logic, interacts with the repository, and converts entities to DTOs.

- FigureCategoryDTO & FigureCategoryDTOMapper
 - Simple objects and a helper to convert domain entities to display data (including formatting dates and status).

Persistence setup:

- JpaFigureCategoryRepository
 - JPA implementation of the repository, ensuring efficient listing and mapping.

- RepositoryFactory & PersistenceContext
 - Abstract repository creation and transaction management.


## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to list figure categories.
- The UI (ListFigureCategoriesUI) calls the controller (ListFigureCategoryControllerImpl).
- The controller checks permissions and retrieves all categories via the repository, using the factory/persistence context.
- The repository (FigureCategoryRepository via JpaFigureCategoryRepository) returns all categories, both active and inactive.
- The controller converts entities to DTOs and returns them to the UI, which displays the list sorted alphabetically.


Demonstration Instructions:

- Start the application and select the option to list figure categories.
- Verify that all categories are displayed, sorted by name.
- If no categories exist, the UI should indicate that no categories are available.
- Add, activate/inactivate, or rename categories and repeat the listing to confirm that changes are immediately reflected.

## 7. Observations

-N/A




