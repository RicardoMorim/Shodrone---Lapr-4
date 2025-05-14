# US251 - Specification of the Language for Figure and Show Description

## 1. Context

As a PO, I want a high-level neutral language to describe figures to be specified. This language will have to support the requirements in section 3.1.3.

## 2. Requirements

**Acceptance Criteria:**

- US251.1 The system must define a high-level DSL (Domain-Specific Language) for describing figures and shows.
- US251.2 The DSL must support the description of figures using geometric figures or 3D bitmaps, but not both in the same figure.
- US251.3 The DSL must support movements such as rotation on an axle and translation.

**Dependencies/References:**

- Section 3.1.3 of the requirements document.

## 3. Analysis

- The DSL must allow the generation of drone-specific code for simulation and execution.
- Validation must ensure that unsupported features are not used with incompatible drone models.

## 4. Design

### 4.1. Realization

- Define the syntax and semantics of the DSL, including support for geometric figures, 3D bitmaps, and movements.
- Implement a versioning mechanism for the DSL to support future evolution and migration.
- Create a validation mechanism to ensure the DSL code is compatible with the drone models used.
- Develop tools to test and simulate figures and full shows based on the DSL.

### 4.3. Applied Patterns

- **Interpreter Pattern**: To parse and interpret the DSL code.
- **Builder Pattern**: To construct figures and shows from the DSL description.
- **Versioning Strategy**: To manage DSL versions and support migration.

### 4.4. Acceptance Tests

- Verify that the DSL supports the description of figures using geometric figures or 3D bitmaps.
- Verify that the DSL supports movements such as rotation and translation.
- Verify that the DSL code is validated for compatibility with drone models.
- Verify that the DSL versioning mechanism works as expected.

## 5. Implementation

- Develop tools for testing and simulating figures and shows based on the DSL.

## 6. Integration/Demonstration

- Demonstrate the creation of a figure and a show using the DSL.

## 7. Observations

- The DSL must be designed to allow future extensions, such as additional movements or features.
- Proper error handling must be implemented for invalid DSL code or unsupported features.
