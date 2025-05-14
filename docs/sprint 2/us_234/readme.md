# US234 - Decommission Figure

## 1. Context

As a CRM Manager, I want to decommission a figure from the catalogue so that it will not be used anymore.

## 2. Requirements

**Acceptance Criteria:**

- US234.1 The system must allow marking a figure as decommissioned.
- US234.2 Decommissioned figures must not appear in the public catalogue or be available for selection in show requests.
- US234.3 The system must log the decommissioning action for auditing purposes.

**Dependencies/References:**

- Depends on the existing database structure for storing figure statuses.
- Integration with the CRM system to ensure decommissioned figures are excluded from active operations.

## 3. Analysis

- The system must provide a mechanism to update the status of a figure to "decommissioned."
- Ensure that decommissioned figures are excluded from all public and operational views.

## 4. Design

### 4.1. Realization

- Implement a service layer to handle the decommissioning of figures.
- Create a user interface component to trigger the decommissioning action.

### 4.3. Applied Patterns

- **Repository Pattern**: To handle database updates for figure statuses.
- **MVC Pattern**: To separate concerns between the UI, business logic, and data access.

### 4.4. Acceptance Tests

- Verify that a figure can be marked as decommissioned.
- Verify that decommissioned figures are not displayed in the public catalogue or available for selection.
- Verify that the decommissioning action is logged correctly.

## 5. Implementation

- Implement the frontend component to trigger the decommissioning action.
- Ensure proper integration with the CRM system to exclude decommissioned figures.

## 6. Integration/Demonstration

- Demonstrate the functionality by decommissioning a figure and verifying its exclusion from the public catalogue.
- Showcase the logging of the decommissioning action during the demonstration.

## 7. Observations

- The implementation must ensure scalability to handle a large number of figures.
- Proper error handling should be implemented for cases where the decommissioning action fails.