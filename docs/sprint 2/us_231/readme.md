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

[domain-model]()

## 4. Design

### 4.1. Realization

[class-diagram]()

### 4.2. Applied Patterns

- **MVC (Model-View-Controller)**: The design will follow the MVC pattern to separate concerns between the data model, user interface, and control logic.
- **Repository Pattern**: A repository will be used to abstract the data access layer, allowing for easier testing and maintenance.
- **Service Layer**: A service layer will be implemented to handle business logic and interactions with the repository.
- **DTO (Data Transfer Object)**: DTOs will be used to transfer data between the service layer and the controller, ensuring a clean separation of concerns.

### 4.3. Acceptance Tests

*Test 1:*

*Refers to Acceptance Criteria:* US212.
...

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
    }

*Test 2:*

*Refers to Acceptance Criteria:* US212.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:*

*Refers to Acceptance Criteria:* US212.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:*

*Refers to Acceptance Criteria:* US212.

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

## 5. Implementation



## 6. Integration/Demonstration

- Demonstrate the functionality by listing active public figures in the CRM interface.

## 7. Observations

- N/A