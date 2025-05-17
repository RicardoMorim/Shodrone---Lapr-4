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

[domain-model]()

## 4. Design

### 4.1. Realization

[class-diagram]()

### 4.2. Applied Patterns

- **Repository Pattern**: To handle database operations for adding figures.
- **Service Layer**: To encapsulate business logic for adding figures and validating inputs.
- **DTO (Data Transfer Object)**: To transfer data between the service layer and the controller.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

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

- Demonstrate the functionality by adding a public figure to the catalogue.
- Showcase the ability to add a custom-made figure and restrict its use to a specific customer.

## 7. Observations

- N/A