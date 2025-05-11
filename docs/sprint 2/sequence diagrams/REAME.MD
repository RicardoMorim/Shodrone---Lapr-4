Information Display Pattern

UI -> Controller -> Repository -> Printer
User Stories:
"List all show requests of a client" (using ListShowRequestsByClientUI and ListShowRequestsController): Correctly follows this pattern.
"List all users" (using ListUsersUI and ListUsersController): Correctly follows this pattern.
Listing part of "Accept or Refuse Signup Request" (using AcceptRefuseSignupRequestUI and AcceptRefuseSignupRequestController): Correctly follows this pattern for displaying pending requests.
Listing part of "Deactivate User" (using DeactivateUserUI and DeactivateUserController): Correctly follows this pattern for displaying active users.
Data Creation/Registration and Event Initiation Pattern

UI -> Controller -> Factory/Entity -> Repository -> (optional) EventPublisher
User Stories:
"Add a new user to the system" (using AddUserUI and AddUserController): Correctly follows this pattern. The AddUserController uses the UserManagementService which handles entity creation and persistence. Standard EAPLI framework user creation might not publish a specific custom event from AddUserController itself, but the pattern accommodates optional event publishing.
"Register a new customer" (using RegisterCustomerUI and RegisterCustomerControllerEventfulImpl): Correctly follows this pattern, including the event publishing (CustomerRepresentativeRequiresUserAccountEvent).
"Register a new show request for a client" (using RegisterShowRequestUI and RegisterShowRequestController): Correctly follows this pattern. It may or may not publish an event; the diagram allows for this.
Data Modification / State Change Pattern

UI -> Controller (list) -> SelectWidget -> UI (action) -> Controller (modify) -> Entity -> Repository -> (optional) EventPublisher
User Stories:
"As Admin, I want to accept or refuse a signup request." (using AcceptRefuseSignupRequestUI and AcceptRefuseSignupRequestController): Correctly follows this pattern, including the event publishing.
"As Admin, I want to deactivate a user." (using DeactivateUserUI and DeactivateUserController): Correctly follows this pattern.
"As User, I want to change my password." (using ChangePasswordUI and AuthenticationService):
This is a simplified variant of the "Data Modification / State Change" pattern.
It doesn't involve listing and selecting a user because the action applies to the currently authenticated user.
The ChangePasswordUI directly calls the AuthenticationService (which acts as the controller in this context).
The core flow of UI -> Service/Controller -> Modifies Entity (SystemUser) -> Saves Entity is present.
The SelectWidget part of the generic diagram is bypassed.
