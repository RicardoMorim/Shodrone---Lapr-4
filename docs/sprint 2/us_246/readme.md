# US246 - Edit Figure Category

## 1. Context

This user story focus on back‐office figure catalogue management. The functionality described here is being developed for the first time, following the successful creation flow in US245, implementing the ability to modify an existing category’s name.

### 1.1 List of issues

Analysis: Identify editable fields and validation rules for category names.

Design: Define service and controller methods for updating a category.

Implement: Extend the controller, service, and repository layers to handle category renaming and enforce validation.

Test: Create tests for successful updates, duplicate names, and missing categories.

## 2. Requirements

**US 246** As a Show Designer, I want to edit an existing figure category in the figure category catalogue.
 
**Acceptance Criteria:**

- US246.1: The system must allow modifying the name of an existing category.

- US246.2: The new name must be non‑empty and unique (case‑insensitive).

- US246.3: Attempting to rename to an already existing name (differing only by case) must fail with an error.

- US246.4: Other fields (keywords, status, etc.) must remain unchanged.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US247 - the list of categories must be updated to reflect the changes made.

- There is a reference on US248 - operates on the same entity but concerns state transitions rather than renaming.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us246.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us246.svg "Class Diagram")

### 4.3. Applied Patterns

- 

### 4.4. Acceptance Tests

*Test 1:* Verifies that a category’s name can be successfully updated when the new name is valid and unique.

*Refers to Acceptance Criteria:* US246.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that attempting to edit a non‑existent category ID throws a NoSuchElementException.

*Refers to Acceptance Criteria:* US246.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Verifies that editing to a name already in use (case‑insensitive) fails.

*Refers to Acceptance Criteria:* US246.2, US246.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that other attributes remain unchanged after a successful update.

*Refers to Acceptance Criteria:* US246.4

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




