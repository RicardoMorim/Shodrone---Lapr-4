# US348 - Show generation

## 1. Context

This user story introduces functionality to generate a high-level description of a drone show, based on a selected set of figures. This is the first time this functionality is being implemented, and it is a critical step in preparing a full drone show for simulation and execution. The generated description will later be used to create drone-specific code for simulations and real-world deployment.

### 1.1 List of issues

Analysis: Understand how figures are composed and sequenced to form a valid show description. Define how drone type mappings are handled across figures.

Design: Define a data model and structure for the show description DSL. Ensure support for figure ordering and reuse, while enforcing constraints (e.g., no duplicate consecutive figures).

Implement: Build a function/module that takes a list of figures and drone mappings as input and outputs a high-level show DSL file.

Test: Ensure the generated show description is syntactically valid and correctly references figures, drone types, and ordering. Validate corner cases such as repeated figures or invalid mappings.

## 2. Requirements

**US 348** As a Drone Tech, I want the system to generate the show high-level description from its set of figures, so that I can later generate the actual code for each drone

**Acceptance Criteria:**

- US348.1: The system must support creation of a show from a sequence of figures.

- US348.2: The show description must include the relationship between each figure’s drone types and the actual drone models in the show.

- US348.3: The show DSL must comply with the existing syntax and structure used in the system.

- US348.4: Consecutive duplicate figures are not allowed.

**Dependencies/References:**

- There is a dependency on US312 - figures added to a show proposal.

- There is a reference of US344 - which generates drone code based on the high-level description.


## 3. Analysis

A show is defined as a sequence of figures, each potentially reusing previously defined figure elements. Each figure requires mapping its drone types to actual drone models. The same model may be reused across types.

Important constraints include:

- All figures in a show must use the same drone set.

- No figure can appear in consecutive positions.

- Each figure reference must point to a valid, active figure in the catalogue.

Artifacts to support this:

- Domain model including Show, Figure, and DroneMapping entities.

-  DSL structure specification for shows.

## 4. Design

### 4.1. Realization

*Key Components:*

- ShowBuilderService – accepts figures and drone mappings and outputs a DSL representation of the show.

- FigureValidator – ensures input constraints (active, no duplicates, correct mappings).

- DslWriter – serializes show data into a structured DSL format.

*Data Flow:*

1. Receive selected figures and associated mappings.

2. Validate inputs (figure availability, no repeats).

3. Generate show object.

4. Write DSL output using existing DSL format.

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

- N/A

## 5. Implementation

-

## 6. Integration/Demonstration

- 

## 7. Observations

- N/A




