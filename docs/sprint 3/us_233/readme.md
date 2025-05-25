# US233 - Add Figure to the Catalogue

## 1. Context

As a Show Designer, I want to add a figure to the public catalogue. Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer’s request, it is not public and can only be used in shows for that customer.

### 1.1 List of issues

- Analysis: Understand the requirements and implications of adding figures to the catalogue.
- Design: Create the necessary domain models, controllers, and UI components for adding figures.
- Implement: Develop the functionality according to the architectural patterns.
- Test: Ensure proper functioning of the add figure functionality, including validation of required fields.

## 2. Requirements

**Acceptance Criteria:**

- US233.1 The system must allow adding a figure to the public catalogue with a category and a set of keywords.
- US233.2 The system must allow marking a figure as custom-made, restricting its use to shows for a specific customer.
- US233.3 The system must validate that all required fields (e.g., name, category) are provided when adding a figure.

**Dependencies/References:**

- Depends on the existing database structure for storing figures and their attributes.
- Integration with the CRM system for customer-specific figures.

## 3. Analysis

[domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

[class-diagram](4.design/class-diagram-us233.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `Figure` class is responsible for managing its own data and logic for validation and classification.
- **Controller**: The `AddFigureToCatalogueController` coordinates the addition operation between UI and repository.
- **Low Coupling**: The use of the `FigureRepository` interface separates domain logic from persistence.
- **High Cohesion**: Each class has a focused responsibility: domain, DTO, controller, UI, repository.
- **Polymorphism**: The use of interfaces (e.g., `FigureRepository`) allows for different implementations (e.g., JPA, in-memory) to be used interchangeably.
- **Pure Fabrication**: The `FigureDTO` and its mapper are created to facilitate data transfer between the UI and the domain model, ensuring that the domain model remains clean and focused on business logic.
- **Protected Variations**: The repository interface allows for different implementations to be used without affecting the rest of the system, providing flexibility in how data is stored and retrieved.
- **Indirection**: The use of a repository factory and context abstracts the creation of repositories and transaction management, allowing for easier testing and maintenance.

#### GoF Patterns

- **Factory Method**: Repository factories (e.g., `JpaRepositoryFactory`) provide methods to create repository instances, allowing for different implementations to be used without affecting the rest of the system.
- **Adapter**: The `FigureDTO` and its mapper act as an adapter between domain entities and DTOs for the UI, allowing for easy conversion between different representations of the data.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between UI, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `AddFigureToCatalogueController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `Figure` class is mapped to a database table, allowing for easy persistence and retrieval of figure data.
- **Object Identifier**: The `Figure` class has a unique identifier (ID) to represent each figure in the database (`FigureCode`).
- **DataBase Mapper**: The `FigureRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

*Test 1:* Ensures that the constructor of the `Figure` class throws an exception when any required parameter is null.

    @Test
    void constructor_NullParameters_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, null, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, null, dslVersion, type, testFigureCategory, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, null, type, testFigureCategory, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, null, testFigureCategory, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, null, keywords, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, null, testDesigner, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, null, null));
    }

*Test 2:* Ensures that the builder pattern is used correctly, allowing for a fluent interface to set properties.

    @Test
    void build_ThrowsExceptionIfRequiredFieldMissingBeforeBuild() {
        // Example: Figure constructor requires FigureCode. If builder.code is null,
        // FigureCode.valueOf(null) inside withCode(String) would throw.
        // If withCode(FigureCode) is used with null, Figure constructor's Preconditions.noneNull would throw.

        // Test missing code (will fail in Figure constructor)
        FigureBuilder fb1 = new FigureBuilder()
                .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywords(keywords)
                .designedBy(mockDesigner);
        assertThrows(IllegalArgumentException.class, fb1::build, "Building without code should fail in Figure constructor");

        // Test missing description
        FigureBuilder fb2 = new FigureBuilder()
                .withCode(figureCode)
                // .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywords(keywords)
                .designedBy(mockDesigner);
        assertThrows(IllegalArgumentException.class, fb2::build, "Building without description should fail in Figure constructor");

        // And so on for other non-nullable fields in Figure constructor:
        // dslCode, dslVersion, type, figureCategory, designer
        // (keywords can be empty but not null if passed to Figure constructor, builder handles this)
    }

*Test 3:* Ensures that the FigureBuilder allows setting optional fields (e.g., keywords) to null.

    @Test
    void constructor_EmptyKeywords_Allowed() {
        Set<Keyword> emptyKeywords = new HashSet<>();
        Figure figure = new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, emptyKeywords, testDesigner, null);
        assertTrue(figure.keywords().isEmpty());
    }

## 5. Implementation

Main components:

- **Figure**
  The core domain entity holding figure data (code, name, description, category, status, etc.).

- **FigureRepository**
  Interface for persistence, lookup by code, and adding figures. Implemented with JPA.

- **AddFigureToCatalogueUI**
  Console UI for Show Designers to add figures to the catalogue.

- **AddFigureToCatalogueControllerImpl**
  Controller that coordinates the addition logic, interacts with the repository, and converts entities to DTOs.

- **FigureDTO & FigureDTOMapper**
  Simple objects and a helper to convert domain entities to display data (including formatting details).

Persistence setup:

- **JpaFigureRepository**
  JPA implementation of the repository, ensuring efficient addition and mapping.

- **RepositoryFactory & PersistenceContext**
  Abstract repository creation and transaction management.


## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to add a figure to the catalogue.
- The UI (`AddFigureToCatalogueUI`) collects the required figure details (e.g., name, category, keywords, etc.).
- The UI calls the controller (`AddFigureToCatalogueControllerImpl`) to process the addition.
- The controller validates the data, creates the figure entity, and stores it in the repository using the factory/persistence context.
- The repository (`FigureRepository` via `JpaFigureRepository`) persists the figure.
- The controller converts the figure entity to a DTO and returns it to the UI, which displays a success message.

Demonstration Instructions:

1. Start the application and select the option to add a figure to the catalogue.
2. Enter the required figure details (e.g., name, category, keywords, etc.).
3. Verify that the system adds the figure and displays a success message.
4. Check the database to confirm that the figure has been stored correctly.
5. Attempt to add a figure with missing required fields (e.g., name or category) and verify that the system displays an appropriate error message.
6. Add a custom-made figure and confirm that it is restricted to a specific customer.

## 7. Observations

- N/A