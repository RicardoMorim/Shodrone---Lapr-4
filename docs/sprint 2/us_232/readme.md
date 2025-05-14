# US232 - Search Figure Catalogue

## 1. Context

As a CRM Collaborator, I want to search the figure catalogue by category and/or keyword. The search should ignore accents and shouldn’t be case sensitive.

## 2. Requirements

**Acceptance Criteria:**

- US232.1 The system must allow searching the figure catalogue by category and/or keyword.
- US232.2 The search functionality must ignore accents and be case insensitive.
- US232.3 The search results must display relevant details such as name, category, and availability status.

**Dependencies/References:**

- Depends on the existing database of public figures.
- Integration with the CRM system for show request proposals.

## 3. Analysis

- The system must implement a search mechanism that supports filtering by category and/or keyword.
- Ensure that the search functionality normalizes text to ignore accents and case differences.

## 4. Design

### 4.1. Realization

- Implement a service layer to handle search queries with normalization for accents and case.
- Create a user interface component to input search criteria and display results.

### 4.3. Applied Patterns

- **Repository Pattern**: To handle database queries for search functionality.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

### 4.4. Acceptance Tests

- Verify that the search functionality returns accurate results for given categories and keywords.
- Verify that the search ignores accents and is case insensitive.
- Verify that the search results display relevant details.

## 5. Implementation

- Implement the frontend component to input search criteria and display results.
- Ensure proper integration with the CRM system.

## 6. Integration/Demonstration

- Demonstrate the functionality by searching the figure catalogue using various categories and keywords.
- Showcase the ability to ignore accents and case sensitivity during the demonstration.

## 7. Observations

- The implementation must ensure scalability to handle a large number of public figures.
- Proper error handling should be implemented for cases where no results are found.