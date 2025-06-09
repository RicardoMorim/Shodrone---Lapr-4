# Feature: US315 - Add Video of Simulation to the Proposal

## 1. Context

As a CRM Collaborator, I want to add a video of simulation to a show proposal so that customers can preview the show before finalizing their decision. This feature enhances the proposal presentation by including visual simulation content that demonstrates the planned drone show.

### 1.1 List of issues

- Analysis: Understand how videos are integrated with existing show proposals and where they are stored.
- Design: Create the necessary domain model extensions and controllers to handle video addition to proposals.
- Implement: Develop the functionality to upload/associate videos with proposals while maintaining data integrity.
- Test: Ensure proper video handling, validation, and integration with the existing proposal system.

## 2. Requirements

**User Story**: As a CRM Collaborator, I want to add a video of simulation to the proposal.

**Acceptance Criteria:**

- US315.1: The system must allow adding a video file to an existing show proposal.
- US315.2: The video can be any video file (doesn't need to be automatically generated).
- US315.3: The system must validate that the video file is in a supported format.
- US315.4: Only one video per proposal is allowed (replacing any existing video).
- US315.5: The video information must be stored with the proposal and retrievable for later use.
- US315.6: Only CRM Collaborators and Admins can add videos to proposals.
- US315.7: The system must maintain audit information about when and who added the video.

**Dependencies/References:**

- Depends on US310 since show proposals must exist before videos can be added.
- Integration with file storage system for video persistence.

## 3. Analysis

This feature extends the existing ShowProposal functionality by adding video simulation capabilities. The video serves as a visual representation that helps customers understand the proposed drone show.

Key domain concepts:
- **VideoFile**: A value object representing the video file information (path, filename, format, size).
- **Show Proposal Enhancement**: Extending the existing ShowProposal entity to include optional video information.
- **File Management**: Handling video file storage and retrieval operations.

![Domain Model](3.analysis/domainModelExcerpt.svg)

## 4. Design

### 4.1 Sequence Diagram

![Sequence Diagram](4.design/puml/sequence-diagram-us315.svg)

### 4.2 Class Diagram

![Class Diagram](4.design/puml/class-diagram-us315.svg)

### 4.3 Design Patterns

#### GRASP Patterns

- **Information Expert**: The ShowProposal class manages its video information and provides methods for video operations.
- **Controller**: The AddVideoToProposalController coordinates the video addition operation.
- **Low Coupling**: Interface-based design separates video handling logic from persistence concerns.
- **High Cohesion**: Each class has focused responsibilities within the video addition workflow.
- **Creator**: VideoFile instances are created through proper factory methods with validation.

#### SOLID Principles

- **Single Responsibility Principle**: Each class has one reason to change - VideoFile handles video data, Controller handles coordination, Repository handles persistence.
- **Open/Closed Principle**: The system is open for extension (new video formats) but closed for modification through interface-based design.
- **Liskov Substitution Principle**: Repository implementations can be substituted without affecting the controller logic.
- **Interface Segregation Principle**: Separate interfaces for different repository concerns and video operations.
- **Dependency Inversion Principle**: Controller depends on abstractions (interfaces) rather than concrete implementations.

#### Architecture & Other Patterns

- **Layered Architecture**: Clear separation between presentation, application, domain, and persistence layers.
- **Model-View-Controller (MVC)**: Controller handles video addition requests and coordinates with domain objects.
- **Value Object Pattern**: VideoFile encapsulates video-related data and validation.
- **Role-Based Authorization**: Ensures only authorized CRM Collaborators can add videos.

## 5. Implementation

Main components:

- **VideoFile**: Value object representing video file information with validation for supported formats.
- **ShowProposal**: Extended domain entity to include optional video information and methods for video management.
- **AddVideoToProposalController**: Interface and implementation for coordinating video addition logic.
- **ShowProposalRepository**: Extended interface for updating proposals with video information.
- **AddVideoToProposalUI**: User interface for selecting proposals and uploading video files.

Key features:

- **File Format Validation**: Ensures only supported video formats (MP4, AVI, MOV) are accepted.
- **File Size Limits**: Validates that video files don't exceed maximum size constraints.
- **Unique Video Per Proposal**: Business rule enforcement that only one video per proposal is allowed.
- **Audit Logging**: Tracks when videos are added and by whom.
- **Authorization Checks**: Ensures only CRM Collaborators and Admins can add videos.
- **File Storage Management**: Handles secure storage and retrieval of video files.

Notable implementation details:

- Use of Optional pattern for video information since videos are not mandatory for proposals.
- Transaction management to ensure video file storage and database updates are atomic.
- Error handling for file I/O operations and storage failures.
- Validation of file paths and security considerations for file access.

## 6. Integration

Integration Points:

- The user accesses the menu and selects the option to add video to a proposal.
- The system lists existing show proposals that can have videos added.
- Upon selecting a proposal, the system prompts for video file selection.
- The controller validates the video file, stores it securely, and updates the proposal.
- The system displays confirmation of successful video addition.

Demonstration Instructions:

1. Start the application and select the option to add video to a proposal.
2. Select an existing show proposal from the available options.
3. Choose a video file from the file system (MP4, AVI, or MOV format).
4. Verify that the system validates the file format and size.
5. Confirm that the video is stored and associated with the proposal.
6. Verify that audit logging captures the video addition event.
7. Confirm that only CRM Collaborators and Admins can access this functionality.
8. Test that attempting to add a second video replaces the existing one.

## 7. Observations

- Proper validation should prevent invalid video files from being added to proposals.
- The system should handle file storage failures gracefully and provide meaningful error messages.
- Security considerations must be addressed for file upload and storage operations.
- The video file storage location should be configurable for different deployment environments.
