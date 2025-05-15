# US247 - List Figure Categories

## 1. Context

This user story focuses on back‐office figure catalogue management. The functionality described here is being developed for the first time, following the successful creation flow in US245 and the rename capability of US246, by implementing the ability to retrieve and display all existing categories.

### 1.1 List of issues

Analysis: Identify required fields to display (name, status).

Design: Choose repository method and DTO fields.

Implement: Build the functionality to fetch, sort, and return the categories.

Test:  Verify correct listing order, inclusion of active/inactive status, and empty catalog behavior.

## 2. Requirements

**US 247** As a Show Designer or as a CRM Collaborator, I want to list all figure categories in the catalogue.

**Acceptance Criteria:**

- US247.1: The system must return all categories, including name and status.

- US247.2: Categories should be sorted alphabetically by name.

- US247.3: Both active and inactive categories must be included.

- US247.4: If no categories exist, the system should return an empty list or a message indicating that no categories are available.

**Dependencies/References:**

- There is a dependency on US245 - relies on the same domain model and validation logic established there.

- There is a dependency on US246 - requires that renamed categories appear correctly in the listing.

- There is a reference on US248 - operates on same entity; activation/inactivation affects listing results but is not part of this story.

## 3. Analysis

![Domain Model](../us_247/3.analysis/svg/domain-model-expert-us247.svg "Domain Model")

## 4. Design

### 4.1. Realization

![Class Diagram](../us_247/4.design/svg/class-diagram-us247.svg "Class Diagram")

### 4.3. Applied Patterns

-

### 4.4. Acceptance Tests

*Test 1:* Verifies that all categories are returned with correct names and status.

*Refers to Acceptance Criteria:* US247.1

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 2:* Verifies that the list is sorted alphabetically by category name.

*Refers to Acceptance Criteria:* US247.2

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }

*Test 3:* Verifies that both active and inactive categories appear in the list.

*Refers to Acceptance Criteria:* US247.3

    @Test(expected = IllegalArgumentException.class)
    public void ensureXxxxYyyy() {
        ...
    }


*Test 4:* Verifies that an empty list is returned when no categories exist.

*Refers to Acceptance Criteria:* US247.4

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




