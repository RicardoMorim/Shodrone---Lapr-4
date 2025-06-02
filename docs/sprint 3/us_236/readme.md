# US236 - Edit Show Requests of a Client

## 1. Context

As a CRM Collaborator, I want to edit a show request of a client. Only show requests without a proposal can be edited.

## 2. Requirements

**Acceptance Criteria:**

- US236.1 The system must allow editing of show requests for a client.
- US236.2 Only show requests without a linked proposal can be edited.
- US236.3 The system must allow updating the following fields:
  - Place (street, city, zip code, country)
  - Show date/time
  - Requested drone count
  - Duration
  - Description
  - Exclusivity requirements
- US236.4 The system must validate the provided data before saving the changes.
- US236.5 The system must display a success or error message after attempting to save the changes.

**Dependencies/References:**

- Depends on US230 since the show requests must be registered in the system before being edited.

## 3. Analysis

![domain-model](3.analysis/domainModelExcerpt.png)

## 4. Design

### 4.1. Realization

### Sequence Diagram

![sequence-diagram](4.design/sequence-diagram-us236.png)

### 4.2. Class Diagram

![class-diagram](4.design/class-diagram-us235.png)

## 5. Implementation

- Implement the frontend component to allow editing of show requests.
- Ensure proper integration with the CRM system.

## 6. Integration/Demonstration

- Demonstrate the functionality by editing a show request in the CRM interface.

## 7. Observations

- The implementation must ensure proper validation of editable fields.
- Proper error handling should be implemented for cases where the show request cannot be edited.