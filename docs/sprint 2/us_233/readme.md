# US233 - Add Figure to the Catalogue

## 1. Context

As a Show Designer, I want to add a figure to the public catalogue. Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer’s request, it is not public and can only be used in shows for that customer.

## 2. Requirements

**Acceptance Criteria:**

- US233.1 The system must allow adding a figure to the public catalogue with a category and a set of keywords.
- US233.2 The system must allow marking a figure as custom-made, restricting its use to shows for a specific customer.
- US233.3 The system must validate that all required fields (e.g., name, category) are provided when adding a figure.

**Dependencies/References:**

- Depends on the existing database structure for storing figures and their attributes.
- Integration with the CRM system for customer-specific figures.

## 3. Analysis

- The system must provide a form or interface to input figure details, including name, category, keywords, and public/custom-made status.
- Ensure that custom-made figures are associated with a specific customer and are not listed in the public catalogue.

## 4. Design

### 4.1. Realization

- Implement a service layer to handle the addition of figures to the database.
- Create a user interface component to input figure details and specify public or custom-made status.

### 4.3. Applied Patterns

- **Repository Pattern**: To handle database operations for adding figures.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

### 4.4. Acceptance Tests

- Verify that a figure can be added to the public catalogue with all required details.
- Verify that a custom-made figure is associated with a specific customer and not listed in the public catalogue.
- Verify that validation errors are displayed when required fields are missing.

## 5. Implementation

- Develop a REST API endpoint to handle the addition of figures to the catalogue.
- Implement the frontend component to input figure details and specify public or custom-made status.
- Ensure proper integration with the CRM system for customer-specific figures.

## 6. Integration/Demonstration

- Demonstrate the functionality by adding a public figure to the catalogue.
- Showcase the ability to add a custom-made figure and restrict its use to a specific customer.

## 7. Observations

- The implementation must ensure scalability to handle a large number of figures.
- Proper error handling should be implemented for cases where required fields are missing or invalid.