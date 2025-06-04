# US232 - Search Figure Catalogue

## 1. Context

As a CRM Collaborator, I want to search the figure catalogue by category and/or keyword. The search should ignore accents and shouldn’t be case sensitive.

### 1.1 List of issues

- Analysis: Understand the requirements and implications of the search functionality.
- Design: Create the necessary domain models, controllers, and UI components for the search functionality.
- Implement: Develop the search functionality according to the architectural patterns.
- Test: Ensure proper functioning of the search functionality, including ignoring accents and case sensitivity.

## 2. Requirements

**Acceptance Criteria:**

- US232.1 The system must allow searching the figure catalogue by category and/or keyword.
- US232.2 The search functionality must ignore accents and be case insensitive.
- US232.3 The search results must display relevant details such as name, category, and availability status.

**Dependencies/References:**

- Depends on the existing database of public figures.
- Integration with the CRM system for show request proposals.

## 3. Analysis

[domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

[class-diagram](4.design/class-diagram-us232.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `Figure` class is responsible for managing its own data and logic for searching by category and/or keyword.
- **Controller**: The `SearchFigureCatalogueController` coordinates the search operation between UI and repository.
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
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `SearchFigureCatalogueController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `Figure` class is mapped to a database table, allowing for easy persistence and retrieval of figure data.
- **Object Identifier**: The `Figure` class has a unique identifier (ID) to represent each figure in the database (`FigureCode`).
- **DataBase Mapper**: The `FigureRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

*Test 1:* Ensures that the `FigureDTOMapper` correctly maps a list of `Figure` entities to `FigureDTO` objects, including handling null values.

        @Test
        void toDTOList_ListWithNullEntity_MapsNonNullsAndIncludesNullPlaceholder() {
            // Arrange
            Figure figure1 = new FigureBuilder()
                    .withCode(FigureCode.valueOf("F03"))
                    .withDescription(Description.valueOf("D3"))
                    .withType(FigureType.STATIC)
                    .withDslCode(DSLCode.valueOf("C3")).withDslVersion(DSLVersion.valueOf("1.0"))
                    .withFigureCategory(testFigureCategory)
                    .designedBy(testDesigner)
                    .build();
    
            List<Figure> entities = new ArrayList<>();
            entities.add(figure1);
            entities.add(null); // Add a null entity
    
            // Act
            List<FigureDTO> dtoList = figureDTOMapper.toDTOList(entities);
    
            // Assert
            assertNotNull(dtoList);
            assertEquals(2, dtoList.size());
    
            FigureDTO dto1 = dtoList.get(0);
            assertNotNull(dto1, "The DTO from figure1 should not be null.");
            assertEquals(figure1.identity(), dto1.code);
            assertNotNull(dto1.category);
            assertEquals(expectedTestFigureCategoryDTO, dto1.category);
    
            assertNull(dtoList.get(1), "The placeholder for the null entity in the list should be null.");
        }
    }

*Test 2:* Ensures that the `Keyword` class correctly trims leading and trailing spaces from the keyword value.

    @Test
    void ensureKeywordIsTrimmed() {
        String keywordWithSpaces = "  TrimmedKeyword  ";
        String expectedKeyword = "TrimmedKeyword";
        Keyword keyword = new Keyword(keywordWithSpaces);
        assertEquals(expectedKeyword, keyword.getValue());
    }

*Test 3:* Ensure that the `compareTo` method of the `Keyword` class works correctly, ignoring case and leading/trailing spaces.

    @Test
    void testCompareTo() {
        Keyword keyword1 = new Keyword("Alpha");
        Keyword keyword2 = new Keyword("Beta");
        Keyword keyword3 = new Keyword(" Alpha "); // Will be trimmed

        assertTrue(keyword1.compareTo(keyword2) < 0);
        assertTrue(keyword2.compareTo(keyword1) > 0);
        assertEquals(0, keyword1.compareTo(keyword3));
    }

## 5. Implementation

Main components:

- **Figure**
  The core domain entity holding figure data (code, name, description, category, status, etc.).

- **FigureRepository**
  Interface for persistence, lookup by category/keyword, and listing figures. Implemented with JPA.

- **SearchFigureCatalogueUI**
  Console UI for CRM Collaborators to search the figure catalogue.

- **SearchFigureCatalogueControllerImpl**
  Controller that coordinates search logic, interacts with the repository, and converts entities to DTOs.

- **FigureDTO & FigureDTOMapper**
  Simple objects and a helper to convert domain entities to display data (including formatting details).

Persistence setup:

- **JpaFigureRepository**
  JPA implementation of the repository, ensuring efficient search and mapping.

- **RepositoryFactory & PersistenceContext**
  Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to search the figure catalogue.
- The UI (`SearchFigureCatalogueUI`) collects the search criteria (category and/or keyword).
- The UI calls the controller (`SearchFigureCatalogueControllerImpl`) to process the search.
- The controller retrieves matching figures from the repository using the factory/persistence context.
- The repository (`FigureRepository` via `JpaFigureRepository`) performs the search, ignoring accents and case sensitivity.
- The controller converts the figure entities to DTOs and returns them to the UI, which displays the results.

Demonstration Instructions:

1. Start the application and select the option to search the figure catalogue.
2. Enter a category and/or keyword to perform the search.
3. Verify that the system displays a list of matching figures, including their name, category, and availability status.
4. Confirm that the search ignores accents and is case insensitive.
5. Test with invalid or empty search criteria and verify that the system displays an appropriate message.

## 7. Observations

- N/A