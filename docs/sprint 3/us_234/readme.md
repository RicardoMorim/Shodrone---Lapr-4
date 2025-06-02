# US234 - Decommission Figure

## 1. Context

As a CRM Manager, I want to decommission a figure from the catalogue so that it will not be used anymore.

### 1.1 List of issues

- Analysis: Understand the requirements and implications of decommissioning figures.
- Design: Create the necessary domain models, controllers, and UI components for decommissioning figures.
- Implement: Develop the functionality according to the architectural patterns.
- Test: Ensure proper functioning of the decommissioning functionality, including validation of required fields.

## 2. Requirements

**Acceptance Criteria:**

- US234.1 The system must allow marking a figure as decommissioned.
- US234.2 Decommissioned figures must not appear in the public catalogue or be available for selection in show requests.
- US234.3 The system must log the decommissioning action for auditing purposes.

**Dependencies/References:**

- Depends on the existing database structure for storing figure statuses.
- Integration with the CRM system to ensure decommissioned figures are excluded from active operations.

## 3. Analysis

[domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

[class-diagram](4.design/class-diagram-us234.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `Figure` class is responsible for managing its own data and logic for decommissioning (status updates, etc.).
- **Controller**: The `DecommissionFigureController` coordinates the decommissioning operation between UI and repository.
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
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `DecommissionFigureController` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `Figure` class is mapped to a database table, allowing for easy persistence and retrieval of figure data.
- **Object Identifier**: The `Figure` class has a unique identifier (ID) to represent each figure in the database (`FigureCode`).
- **DataBase Mapper**: The `FigureRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.4. Acceptance Tests

*Test 1:* Verifies if a figure can be decommissioned successfully.

    @Test
    void decommission_ActiveFigure_SetsStatusToInactive() {
        Figure figure = createDefaultFigure();
        figure.decommission();
        assertEquals(FigureStatus.INACTIVE, figure.status());
        assertFalse(figure.isActive());
    }

*Test 2:* Verifies if an exception is thrown when trying to decommission an already inactive figure.

    void decommission_InactiveFigure_ThrowsIllegalStateException() {
        Figure figure = createDefaultFigure();
        figure.decommission(); // Now inactive
        assertThrows(IllegalStateException.class, figure::decommission);
    }

*Test 3:* Verifies if the decommissioned figure is not available in the catalogue.

    @Test
    void toDTO_InactiveFigure_MapsStatusCorrectly() {
        // Arrange
        Figure inactiveFigure = new FigureBuilder()
                .withCode(FigureCode.valueOf("FIGINACT"))
                .withDescription(Description.valueOf("Inactive Figure"))
                .withDslCode(DSLCode.valueOf("Inactive DSL"))
                .withDslVersion(DSLVersion.valueOf("1.0"))
                .withType(FigureType.STATIC)
                .withFigureCategory(testFigureCategory)
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("inactive"))))
                .designedBy(testDesigner)
                .build();
        inactiveFigure.decommission(); // Make it inactive

        // Act
        FigureDTO dto = figureDTOMapper.toDTO(inactiveFigure);

        // Assert
        assertNotNull(dto);
        assertEquals(FigureStatus.INACTIVE, dto.status);
        assertFalse(dto.isActive);
    }

## 5. Implementation

Main components:

- **Figure**
  The core domain entity holding figure data (code, name, description, category, status, etc.).

- **FigureRepository**
  Interface for persistence, lookup by code, and updating figure statuses. Implemented with JPA.

- **DecommissionFigureUI**
  Console UI for CRM Managers to decommission figures.

- **DecommissionFigureControllerImpl**
  Controller that coordinates the decommissioning logic, interacts with the repository, and converts entities to DTOs.

- **FigureDTO & FigureDTOMapper**
  Simple objects and a helper to convert domain entities to display data (including formatting details).

Persistence setup:

- **JpaFigureRepository**
  JPA implementation of the repository, ensuring efficient updates and mapping.

- **RepositoryFactory & PersistenceContext**
  Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to decommission a figure.
- The UI (`DecommissionFigureUI`) collects the required figure details (e.g., figure code).
- The UI calls the controller (`DecommissionFigureControllerImpl`) to process the decommissioning.
- The controller validates the operation, updates the figure status, and stores it in the repository using the factory/persistence context.
- The repository (`FigureRepository` via `JpaFigureRepository`) persists the updated figure status.
- The controller converts the figure entity to a DTO and returns it to the UI, which displays a success message.

Demonstration Instructions:

1. Start the application and select the option to decommission a figure.
2. Enter the required figure details (e.g., figure code).
3. Verify that the system updates the figure status to decommissioned and displays a success message.
4. Check the database to confirm that the figure status has been updated correctly.
5. Attempt to decommission a figure that is already inactive and verify that the system displays an appropriate error message.
6. Verify that decommissioned figures no longer appear in the public catalogue or are available for selection in show requests.
7. Confirm that the decommissioning action is logged for auditing purposes.

## 7. Observations

- N/A