# US232 - Search Figure Catalogue

## 1. Context

As a CRM Collaborator, I want to search the figure catalogue by category and/or keyword. The search should ignore accents and shouldn’t be case sensitive.

### 1.1 List of issues

- Analysis: Understand the requirements and implications of the search functionality.
- Design: Create the necessary domain models, controllers, and UI components for the search functionality.
- Implement: Develop the search functionality according to the architectural patterns.
- Test: Ensure proper functioning of the search functionality, including ignoring accents and case sensitivity.

## 2. Requirements

**Acceptance Criteria:**

- US232.1 The system must allow searching the figure catalogue by category and/or keyword.
- US232.2 The search functionality must ignore accents and be case insensitive.
- US232.3 The search results must display relevant details such as name, category, and availability status.

**Dependencies/References:**

- Depends on the existing database of public figures.
- Integration with the CRM system for show request proposals.

## 3. Analysis

[domain-model]()

## 4. Design

### 4.1. Realization

[class-diagram]()

### 4.2. Applied Patterns

- **Repository Pattern**: To handle database queries for search functionality.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.
- **DTO (Data Transfer Object)**: To transfer data between the service layer and the controller.
- **Service Layer**: To encapsulate business logic and interactions with the repository.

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

- Demonstrate the functionality by searching the figure catalogue using various categories and keywords.
- Showcase the ability to ignore accents and case sensitivity during the demonstration.

## 7. Observations

- N/A