# US317 - Mark show proposal as accepted 

## 1. Context

This feature allows a CRM Collaborator to mark a show proposal as accepted. This action is crucial for the creation of a show.

### 1.1 List of issues

Analysis: Understand the rules for accepting a show proposal.

Design: Define how to mark a show proposal as accepted.

Implement: Add logic for saving the show.

Test: Check that the status of the show proposal was correctly updated, and that no more than one show proposal from a show request can be accepted.

## 2. Requirements

**US 317** As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accept by a Customer Representative in the Customer App.

**Customer Specifications and Clarifications**
 
- None

**From the client clarifications:**

- None

**Acceptance Criteria:**

- US317.1: Only accepted (by the customers) show proposals can be accepted.

- US317.2: When a show proposal is accepted by the CRM all the others show proposals must be marked as rejected.

- US317.3: When a show proposal is accepted by the CRM a show is created.

**Dependencies/References:**

- There is a dependency on US310 - requires a show proposal to exist.

- There is a dependency on US316 - the customer representative must have accepted the proposal in the Customer App.

## 3. Analysis

![Domain Model](3.analysis/domainModelExercpt.svg "Domain Model")

## 4. Design

### 4.1. Realization

