# US253 - Configuration of a Drone’s Language

## 1. Context

As a Drone Tech, I want to specify in the system the programming language for a given drone model, so that drones of this model can be used in figures/shows. A given programming language can be supported by several drone models.

## 2. Requirements

**Acceptance Criteria:**

- US253.1 The system must allow associating a programming language with a drone model.
- US253.2 The system must allow multiple drone models to share the same programming language.
- US253.3 The system must validate that a programming language is specified for each drone model used in figures/shows.

**Dependencies/References:**

- Integration with the existing database of drone models and their attributes.
- Dependency on the DSL for figures and shows to ensure compatibility with drone programming languages.

## 3. Analysis

- The system must provide a mechanism to associate programming languages with drone models.
- Ensure that all drone models used in figures/shows have a specified programming language.

## 4. Design

### 4.1. Realization

- Implement a service layer to manage the association between drone models and programming languages.
- Create a user interface component to specify and update the programming language for a drone model.

### 4.3. Applied Patterns

- **Repository Pattern**: To handle database operations for drone models and programming languages.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

### 4.4. Acceptance Tests

- Verify that a programming language can be associated with a drone model.
- Verify that multiple drone models can share the same programming language.
- Verify that validation ensures all drone models used in figures/shows have a specified programming language.

## 5. Implementation

- Implement the frontend component to specify and update the programming language for a drone model.
- Ensure proper integration with the DSL for figures and shows to validate compatibility.

## 6. Integration/Demonstration

- Demonstrate the functionality by associating a programming language with a drone model.
- Showcase the validation of programming language compatibility with drone models used in figures/shows.

## 7. Observations

- The implementation must ensure scalability to handle a large number of drone models and programming languages.
- Proper error handling should be implemented for cases where invalid associations are made.