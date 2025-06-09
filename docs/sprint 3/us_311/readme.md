# US311 - Add drones to a proposal

## 1. Context

This feature allows a CRM Collaborator to add drones to a show proposal. This is essential for defining the drone models and the quantity that will be used in the show.

### 1.1 List of issues

Analysis: Understand how to configure the list of drone models.

Design: Define how to add the drones to the proposal.

Implement: Add logic so that the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory.

Test: Check that the drones were correctly added and the number of drones of a given type in a proposal didn't exceed the total number of active drones of that type in the inventory.

## 2. Requirements

**US 311** As a CRM Collaborator, I want to configure the list of drone models (number of drones and model) of a show proposal. 

**Customer Specifications and Clarifications**

- The drones in the proposal must be compatible with the drones in the Shodrone’s inventory. As such, the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory. There is no need to verify if these drones are used in another show on the same date. 

**From the client clarifications:**

- None

**Acceptance Criteria:**

- US311.1: The system must allow a CRM Collaborator to select one or more drone models from a list of available models in the inventory to add to a show proposal.

- US311.2: For each selected drone model, the system must allow the CRM Collaborator to specify the quantity of drones to be used in the show proposal.

- US311.3: The system must ensure that the number of drones of a given type in a proposal does not exceed the total number of active drones of that type in the inventory.

- US311.4: The system must save the list of drone models and their respective quantities to the show proposal.

**Dependencies/References:**

- There is a dependency on US310 - requires a show proposal to exist.


