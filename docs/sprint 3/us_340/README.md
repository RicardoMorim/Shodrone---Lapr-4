# US340 - DSL Analysis Module

## 1. Context

This module provides DSL analysis capabilities for the Figure DSL language defined by the figure.g4 grammar. It validates both syntax and semantics of figure descriptions, ensuring they conform to version 1.1.23 of the Figure DSL specification. This is a core system component that supports figure validation throughout the application.

## 2. Requirements

**US340** - As a system component, I want to provide DSL analysis capabilities for validating Figure DSL syntax and semantics using the predefined figure.g4 grammar.

**Acceptance Criteria:**

- **US340.1**: The system shall validate Figure DSL syntax using the figure.g4 grammar and report parsing errors with line numbers and positions.
- **US340.2**: The system shall perform semantic analysis including variable validation, type checking, and forward reference detection.
- **US340.3**: The system shall support only Figure DSL version 1.1.23 and reject other versions with clear error messages.
- **US340.4**: The system shall provide comprehensive error reporting with detailed validation results for debugging purposes.

**Dependencies/References:**

- US341 - Validate Figure Description (depends on this DSL analysis functionality)

## 3. Analysis

[Domain Model](3.analysis/domain-model-us340.svg)

The DSL Analysis Module introduces several key domain concepts:

- **DSLValidationResult**: Aggregates all validation outcomes including errors, warnings, and parsed commands
- **FigureGrammar**: Represents the fixed figure.g4 grammar specification for version 1.1.23
- **DSLVariable**: Models variables declared in DSL (Position, Velocity, Distance, DroneType, geometric objects)
- **Command**: Represents executable commands extracted from valid DSL (move, rotate, lightsOn, etc.)
- **ValidationError/Warning**: Detailed error reporting with line numbers and error types

The analysis focuses on:
- Variable lifecycle management (declaration, initialization, usage)
- Type system validation (Position coordinates, numeric values, geometric objects)
- Mathematical expression evaluation (PI constants, arithmetic operations)
- Command sequencing and block structure (before, group, after blocks)

## 4. Design

### 4.1. Realization

[Sequence Diagram](4.design/sequence-diagram-us340.svg)

[Class Diagram](4.design/class-diagram-us340.svg)

### 4.2. Applied Patterns

#### GRASP Patterns

- **Information Expert**: FigureDSLVisitor contains the knowledge about DSL semantics and performs validation based on grammar rules and domain constraints.
- **Controller**: DSLAnalysisController coordinates user interactions and delegates to domain services for DSL processing.
- **Creator**: DSLAnalyzerFacadeImpl creates and manages ANTLR components (lexer, parser, visitor, listener) for DSL analysis.
- **Low Coupling**: Clean separation between UI, application layer, and domain services with well-defined interfaces.
- **High Cohesion**: Each component has focused responsibilities - lexing, parsing, semantic validation, error collection.
- **Pure Fabrication**: DSLAnalyzerFacade is created to provide a clean interface that doesn't directly correspond to domain concepts.

#### GoF Patterns

- **Facade**: DSLAnalyzerFacade provides a simplified interface to the complex ANTLR subsystem.
- **Visitor**: FigureDSLVisitor implements the visitor pattern to traverse and analyze parse trees.
- **Strategy**: Different validation strategies for various DSL constructs (variables, commands, expressions).

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between presentation (UI), application (controller), and domain (services, entities) layers.
- **DTO (Data Transfer Object)**: DSLValidationResultDTO transfers validation results between layers without exposing domain complexity.
- **Mapper**: DSLValidationResultDTOMapper converts between domain objects and DTOs.
- **Value Object**: ValidationError, ValidationWarning, Command, and other domain concepts implemented as immutable value objects.

#### Persistence Patterns

- **N/A**: This module performs analysis only and does not persist data. DSL validation results are ephemeral.

5. Implementation
## Main components:

- DSLAnalyzerFacade: Interface providing clean API for DSL analysis operations (validateSyntax, parseFigure, interpretCommands).
- DSLAnalyzerFacadeImpl: Implementation coordinating ANTLR components for the figure.g4 grammar.
- FigureDSLVisitor: Custom visitor for semantic analysis of Figure DSL, including variable validation, type checking, and forward reference detection.
- FigureDSLListener: Custom listener for collecting parsing information and syntax errors.
- DSLValidationResult: Value object encapsulating validation results with detailed error reporting.

6. Observations

- This plugin only works with code of the version 1.1.23.