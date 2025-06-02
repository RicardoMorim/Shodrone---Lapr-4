# US230 - Register a Show Request

## 1. Context

As a CRM Collaborator, I want to register (create) a show request.

## 2. Requirements

**Acceptance Criteria:**

- US230.1 The system must persist the show request in the database with all required information.
- US230.2 The system must maintain an audit log of who created the request and when.
- US230.3 The system must generate a unique identifier for each show request.
- US230.4 All validations must occur before saving the request to the database.
- US230.5 The system must properly handle and report validation errors.

**Dependencies/References:**

- No dependencies.

## 3. Analysis

This task enables the creation of a show request.

![domain-model](3.analysis/domainModelExcerpt.png)
## 4. Design

### 4.1. Realization

### Sequence Diagram

![sequence-diagram](4.design/sequence-diagram-us230.png)

### 4.2. Class Diagram

![class-diagram](4.design/class-diagram-us230.png)

## 5. Implementation

- Implement the frontend component to allow the registration of show requests.
- Ensure proper integration with the CRM system.

## 6. Integration/Demonstration

- Demonstrate the functionality by registering a show request in the CRM interface.

## 7. Observations

- The implementation must ensure proper validation of all required fields.
- Proper error handling should be implemented for cases where the show request cannot be registered.