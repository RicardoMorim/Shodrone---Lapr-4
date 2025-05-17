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

- **Repository Pattern**: To handle database updates for figure statuses.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.
- **Service Layer**: To encapsulate business logic for decommissioning figures.
- **DTO (Data Transfer Object)**: To transfer data between the service layer and the controller.

### 4.4. Acceptance Tests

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

- Demonstrate the functionality by decommissioning a figure and verifying its exclusion from the public catalogue.
- Showcase the logging of the decommissioning action during the demonstration.

## 7. Observations

- N/A