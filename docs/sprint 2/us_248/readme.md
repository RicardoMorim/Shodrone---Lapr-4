# US248 - Inactivate/Activate a Figure Category

## 1. Context

This user story focuses on back‑office figure catalogue management. The functionality described here is being developed for the first time, following the creation flow in US245, rename flow in US246, and listing flow in US247, by implementing the ability to inactivate or reactivate an existing category.

### 1.1 List of issues

Analysis: Determine valid state transitions and permission requirements.

Design: Decide how to represent active/inactive status in the API response.

Implement: Build the toggle functionality to flip a category’s status flag.

Test: Verify activation, inactivation, and error handling for non‑existent IDs.

## 2. Requirements

**US 248** As a Show Designer, I want to inactivate/activate an existing figure category in the figure category catalogue.

**Acceptance Criteria:**

- US248.1: The system must allow changing a category’s status between ACTIVE and INACTIVE.

- US248.2: Inactivated categories cannot be assigned to new figures (enforced elsewhere).

- US248.3: Attempting to toggle status on a non‑existent category must return an error.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US246 - requires that renamed categories appear correctly in the listing.

- There is a dependency on US247 - listing must reflect status changes immediately.

- There is a reference on US233 - prevents assignment of inactive categories when adding new figures.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us248.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us248.svg "Class Diagram")

### 4.3. Applied Patterns

- 

### 4.4. Acceptance Tests

*Test 1:* Verifies that a category’s status changes from ACTIVE to INACTIVE successfully.

*Refers to Acceptance Criteria:* US248.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that a category’s status changes from INACTIVE to ACTIVE successfully.

*Refers to Acceptance Criteria:* US248.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Verifies that an inactive category cannot be assigned when creating a new figure.

*Refers to Acceptance Criteria:* US248.2

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that toggling a non‑existent category ID returns error.

*Refers to Acceptance Criteria:* US248.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


## 5. Implementation

-


## 6. Integration/Demonstration

- 

## 7. Observations

-




