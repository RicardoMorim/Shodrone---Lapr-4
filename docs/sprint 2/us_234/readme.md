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

[domain-model]()

## 4. Design

### 4.1. Realization

[class-diagram]()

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

*Test 1:* Verifica se uma figura ativa tem o status alterado para inativo ao ser desativada.

    @Test
    void decommission_ActiveFigure_SetsStatusToInactive() {
        Figure figure = createDefaultFigure();
        figure.decommission();
        assertEquals(FigureStatus.INACTIVE, figure.status());
        assertFalse(figure.isActive());
    }

*Test 2:* Verifica se uma figura inativa não pode ser desativada novamente.

    void decommission_InactiveFigure_ThrowsIllegalStateException() {
        Figure figure = createDefaultFigure();
        figure.decommission(); // Now inactive
        assertThrows(IllegalStateException.class, figure::decommission);
    }

*Test 3:* Verifica se a figura desativada não aparece no catálogo público.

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

- Demonstrate the functionality by decommissioning a figure and verifying its exclusion from the public catalogue.
- Showcase the logging of the decommissioning action during the demonstration.

## 7. Observations

- N/A