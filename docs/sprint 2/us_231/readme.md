# US231 - List Public Figures in Figure Catalogue

## 1. Context

As a CRM Collaborator, I want to list all active public figures in the catalogue so that I can select them during the design of a show request proposal.

## 2. Requirements

**Acceptance Criteria:**

- US231.1 The system must display a list of all active public figures in the catalogue.
- US231.2 The list must include relevant details such as name, category, and availability status.

**Dependencies/References:**

- Depends on the existing database of public figures and their statuses.
- Integration with the CRM system for show request proposals.

## 3. Analysis

- The system must query the database to retrieve all active public figures.
- Ensure that only active figures are displayed in the list.

## 4. Design

### 4.1. Realization

- Implement a service layer to fetch active public figures from the database.

### 4.3. Applied Patterns

- **Repository Pattern**: To handle database queries for public figures.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

### 4.4. Acceptance Tests

- Verify that the list displays only active public figures.
- Verify that filtering by name and category works as expected.
- Verify that the search functionality returns accurate results.

## 5. Implementation

- Implement the frontend component to display the list.
- Ensure proper integration with the CRM system.

## 6. Integration/Demonstration

- Demonstrate the functionality by listing active public figures in the CRM interface.

## 7. Observations

- The implementation must ensure scalability to handle a large number of public figures.
- Proper error handling should be implemented for cases where no active figures are found.