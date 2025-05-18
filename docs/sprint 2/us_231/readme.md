# US231 - List Public Figures in Figure Catalogue

## 1. Context

As a CRM Collaborator, I want to list all active public figures in the catalogue so that I can select them during the design of a show request proposal.

### 1.1 List of issues

Analysis: Understand the requirements and implications of enabling/disabling users

Design: Create the necessary domain models, controllers, and UI components

Implement: Develop the functionality according to the architectural patterns

Test: Ensure proper functioning of the disable/enable capabilities

## 2. Requirements

**Acceptance Criteria:**

- US231.1 The system must display a list of all active public figures in the catalogue.
- US231.2 The list must include relevant details such as name, category, and availability status.

**Dependencies/References:**

- Depends on the existing database of public figures and their statuses.
- Integration with the CRM system for show request proposals.

## 3. Analysis

[domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

[class-diagram](4.design/class-diagram-us231.png)

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: The `Figure` class is responsible for managing its own data and logic for listing active public figures.
- **Controller**: The `ListActivePublicFiguresControllerImpl` coordinates the listing operation between UI and repository.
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
- **Model-View-Controller (MVC)**: DTOs and UI are separated from domain logic, the `ListActivePublicFiguresControllerImpl` acts as the controller, handling user input and updating the view.
- **Exception Abstraction**: Persistence exceptions are converted to user-friendly messages in the UI.

#### Persistence Patterns

- **Representing Objects as Tables**: The `Figure` class is mapped to a database table, allowing for easy persistence and retrieval of figure data.
- **Object Identifier**: The `Figure` class has a unique identifier (ID) to represent each figure in the database (`FigureCode`).
- **DataBase Mapper**: The `FigureRepository` acts as a mapper between the domain model and the database, handling the conversion between objects and database records.

### 4.3. Acceptance Tests

- N/A

## 5. Implementation

Main components:

- **Figure**
   The core domain entity holding figure data (code, name, description, category, status, etc.).

- **FigureRepository**  
  Interface for persistence, lookup by code, and listing active public figures. Implemented with JPA.

- **ListAllActiveFigureUI**  
  Console UI for CRM Collaborators to list all active public figures.

- **ListActivePublicFiguresControllerImpl**  
  Controller that coordinates listing logic, interacts with the repository, and converts entities to DTOs.

- **FigureDTO & FigureDTOMapper**  
  Simple objects and a helper to convert domain entities to display data (including formatting details).

Persistence setup:

- **JpaFigureRepository**  
  JPA implementation of the repository, ensuring efficient listing and mapping.

- **RepositoryFactory & PersistenceContext**  
  Abstract repository creation and transaction management.

## 6. Integration/Demonstration

Integration Points:

- The user accesses the menu and selects the option to list all active public figures.
- The UI (`ListAllActiveFigureUI`) calls the controller (`ListActivePublicFiguresControllerImpl`) to retrieve the list of active public figures.
- The controller retrieves all active figures from the repository using the factory/persistence context.
- The repository (`FigureRepository` via `JpaFigureRepository`) returns all active figures.
- The controller converts the figure entities to DTOs and returns them to the UI, which displays the list.

Demonstration Instructions:

1. Start the application and select the option to list all active public figures.
2. Verify that the system displays a list of all active public figures, including their name, category, and availability status.
3. Check that the list supports sorting by attributes such as name or category.
4. Confirm that the system displays an appropriate message if no active public figures are available.

## 7. Observations

- N/A