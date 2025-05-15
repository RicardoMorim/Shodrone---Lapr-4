# US245 - Add Figure Category

## 1. Context

This user story aims to support back-office operations related to drone show management. The functionality described here is being developed for the first time. It is essential for organizing the figure catalogue (essentially the category of the figures), which supports the creation and management of drone show figures.

### 1.1 List of issues

Analysis: Clarify uniqueness rules for figure category names.

Design: Determine entity relationships between categories and figures.

Implement: Add UI and backend services for creation of figure categories.

Test: Verify constraints (uniqueness, case insensitivity) and correct persistence behavior.

## 2. Requirements

**US 245** As a Show Designer, I want to add a figure category to the figure category catalogue.
 
**Acceptance Criteria:**

- US245.1: The system must allow a Show Designer to create a new figure category.

- US245.2: The category name must be unique in the catalogue.

- US245.3: The uniqueness check must be case-insensitive.

- US245.4: If a category with the same name already exists (case-insensitive), the creation must fail and the user should be notified.

**Dependencies/References:**

- This US is closely related to US246 (Edit Figure Category), US247 (List Categories), and US248 (Activate/Inactivate Categories).

- The category will be reference in US233 (Add Figure to Catalogue), so proper persistence and retrieval are essential.

## 3. Analysis

![Domain Model](3.analysis/svg/domain-model-expert-us245.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](4.design/svg/class-diagram-us245.svg "Class Diagram")

### 4.3. Applied Patterns

- 

### 4.4. Acceptance Tests

*Test 1:* Verifies that a figure category can be successfully added when the name is valid and unique.

*Refers to Acceptance Criteria:* US245.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that the system prevents the creation of a category if its name is empty or null.

*Refers to Acceptance Criteria:* US245.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Ensure categories cannot be duplicated (case-insensitive).

*Refers to Acceptance Criteria:* US245.2, US245.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that an appropriate error message is shown when a duplicate category name is submitted.

*Refers to Acceptance Criteria:* US245.4

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


## 5. Implementation

Key classes:

    FigureCategory

    FigureCategoryService

    FigureCategoryRepository

    AddFigureCategoryUI

    FigureCategoryController




## 6. Integration/Demonstration

- 

## 7. Observations

- 



