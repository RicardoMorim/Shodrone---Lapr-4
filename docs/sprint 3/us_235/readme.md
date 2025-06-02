# US235 - List Show Requests of a Client

## 1. Context

As a CRM Manager or CRM Collaborator, I want to list all show requests of a client. The show request status information should be provided.

## 2. Requirements

**Acceptance Criteria:**

- US235.1 The system must display all show requests of a client.
- US235.2 The system must display the status of each show request.

**Dependencies/References:**

- Depends on US230 since the show requests must be registered in the system before being listed.

## 3. Analysis

This task lists all show requests associated with a client as well as their status.

![domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

### Sequence Diagram

![sequence-diagram](4.design/sequence-diagram-us235.png)

### 4.2. Class Diagram

![class-diagram](4.design/class-diagram-us235.png)

## 5. Implementation

- Implement the frontend component to display the list of show requests.
- Ensure proper integration with the CRM system.

## 6. Integration/Demonstration

- Demonstrate the functionality by listing all show requests of a client in the CRM interface.

## 7. Observations

- The implementation must ensure proper handling of cases where no show requests are found for a client.
- Proper error handling should be implemented for invalid client information.