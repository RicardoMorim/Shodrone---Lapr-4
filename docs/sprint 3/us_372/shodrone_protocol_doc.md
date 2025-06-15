# Shodrone Application Protocol Documentation

## Overview

The Shodrone system implements a custom text-based application protocol for communication between client applications and the server. The protocol operates over TCP on port 12345 and uses a semicolon-delimited message format for both requests and responses.

## Protocol Architecture

### Transport Layer
- **Protocol**: TCP
- **Port**: 12345
- **Connection**: Persistent connection per client session
- **Character Encoding**: UTF-8
- **Message Termination**: Line-based (newline character)

### Message Format

#### Request Format
```
COMMAND[;parameter1=value1;parameter2=value2;...]
```

#### Response Format
```
RESPONSE_TYPE[;field1=value1;field2=value2;...]
```

### Message Structure Rules
1. **Command/Response Type**: First field, always uppercase
2. **Parameter Separator**: Semicolon (`;`)
3. **Key-Value Separator**: Equals sign (`=`)
4. **Case Sensitivity**: Commands are case-insensitive (converted to uppercase)
5. **Whitespace**: Leading/trailing whitespace is trimmed from all fields
6. **Empty Parameters**: Handled gracefully, missing parameters trigger appropriate error responses

## Supported Commands

### 1. LOGIN
**Purpose**: Authenticate user credentials

**Request Format**:
```
LOGIN;username=<username>;password=<password>
```

**Parameters**:
- `username` (required): User's login identifier
- `password` (required): User's password in plain text

**Response Success**:
```
LOGIN_SUCCESS;username=<username>
```

**Response Failure**:
```
LOGIN_FAILED;Invalid username or password
```

**Example**:
```
Request:  LOGIN;username=john.customer;password=mypassword
Response: LOGIN_SUCCESS;username=john.customer
```

### 2. ANALYSE_PROPOSAL
**Purpose**: Retrieve show proposals for a specific customer

**Request Format**:
```
ANALYSE_PROPOSAL;customerVat=<vat_number>
```

**Parameters**:
- `customerVat` (required): Customer's VAT identification number

**Response Success**:
```
PROPOSALS_DATA;<proposal1>|<proposal2>|...
```

**Response No Data**:
```
PROPOSALS_DATA;NONE
```

**Proposal Data Format**:
Each proposal contains: `id=<id>;status=<status>;time=<time>;duration=<duration>;contractType=<type>`

**Example**:
```
Request:  ANALYSE_PROPOSAL;customerVat=123456789
Response: PROPOSALS_DATA;id=1;status=SENT;time=2024-12-15T19:00;duration=PT30M;contractType=EXCLUSIVE|id=2;status=ACCEPTED;time=2024-12-20T20:30;duration=PT45M;contractType=NON_EXCLUSIVE
```

### 3. DECIDE_PROPOSAL
**Purpose**: Accept or reject a show proposal

**Request Format**:
```
DECIDE_PROPOSAL;proposalId=<id>;decision=<ACCEPT|REJECT>[;feedback=<feedback_text>]
```

**Parameters**:
- `proposalId` (required): Numeric ID of the proposal
- `decision` (required): Either "ACCEPT" or "REJECT"
- `feedback` (optional): Customer feedback text

**Response Success**:
```
PROPOSAL_DECIDED;proposalId=<id>;decision=<decision>;status=SUCCESS
```

**Example**:
```
Request:  DECIDE_PROPOSAL;proposalId=123;decision=ACCEPT;feedback=Great show concept!
Response: PROPOSAL_DECIDED;proposalId=123;decision=ACCEPT;status=SUCCESS
```

### 4. CHECK_SHOWS_DATES
**Purpose**: Retrieve scheduled shows for a user

**Request Format**:
```
CHECK_SHOWS_DATES;username=<username>
```

**Parameters**:
- `username` (required): Username to check shows for

**Response Success**:
```
SHOWS_DATES;<show1>|<show2>|...
```

**Response No Data**:
```
SHOWS_DATES;NONE
```

**Show Data Format**:
Each show contains: `date=<date>;time=<time>;location=<location>;duration=<duration>`

**Example**:
```
Request:  CHECK_SHOWS_DATES;username=john.customer
Response: SHOWS_DATES;date=2024-12-15;time=19:00;location=Central Park;duration=PT30M|date=2024-12-20;time=20:30;location=Harbor View;duration=PT45M
```

### 5. GET_SHOW_INFO
**Purpose**: Retrieve detailed information about a specific show

**Request Format**:
```
GET_SHOW_INFO;id=<show_identifier>
```

**Parameters**:
- `id` (required): Show identifier (ID or name)

**Response Success**:
```
SHOW_INFO;id=<id>;date=<date>;time=<time>;location=<location>;duration=<duration>[;droneModels=<models>][;figures=<figures>]
```

**Response No Data**:
```
SHOW_INFO;NONE
```

**Example**:
```
Request:  GET_SHOW_INFO;id=show123
Response: SHOW_INFO;id=show123;date=2024-12-15;time=19:00;location=Central Park;duration=PT30M;droneModels=DJI_Mini,DJI_Air;figures=Circle,Heart,Star
```

## Error Handling

### Error Response Types

#### 1. BAD_REQUEST
**Format**: `BAD_REQUEST;<error_message>`
**Cause**: Invalid parameters, missing required fields, or malformed requests

#### 2. SERVER_ERROR
**Format**: `SERVER_ERROR;<error_message>`
**Cause**: Internal server errors, database issues, or unexpected exceptions

#### 3. UNKNOWN_REQUEST
**Format**: `UNKNOWN_REQUEST;request=<original_request>;error=Unknown request type`
**Cause**: Unrecognized command

#### 4. NOT_FOUND
**Format**: `NOT_FOUND;message=<resource> not found`
**Cause**: Requested resource doesn't exist

### Error Handling Examples
```
Request:  LOGIN;username=john
Response: BAD_REQUEST;Missing username or password parameter

Request:  INVALID_COMMAND;param=value
Response: UNKNOWN_REQUEST;request=INVALID_COMMAND;param=value;error=Unknown request type
```

## Data Types and Formats

### Date/Time Formats
- **Date**: ISO 8601 date format (YYYY-MM-DD)
- **Time**: ISO 8601 time format (HH:MM)
- **DateTime**: ISO 8601 datetime format (YYYY-MM-DDTHH:MM)
- **Duration**: ISO 8601 duration format (PT30M = 30 minutes)

### Identifiers
- **Proposal ID**: Numeric (Long)
- **Customer VAT**: Alphanumeric string
- **Username**: Alphanumeric string with dots/underscores allowed

### Status Values
- **Proposal Status**: SENT, ACCEPTED, REJECTED, SHOW_CREATED
- **Contract Type**: EXCLUSIVE, NON_EXCLUSIVE

## Connection Management

### Session Lifecycle
1. **Connection**: Client establishes TCP connection to server port 12345
2. **Authentication**: Client sends LOGIN command (recommended first step)
3. **Operations**: Client sends various commands as needed
4. **Termination**: Client sends "EXIT" command or closes connection

### Connection Handling
- **Persistent Connections**: Each client maintains a single TCP connection
- **Concurrency**: Server handles multiple concurrent client connections
- **Thread Safety**: Each client connection is handled in a separate thread
- **Resource Cleanup**: Automatic cleanup on connection termination

### Exit Command
```
Request:  EXIT
Response: (Connection closed)
```

## Security Considerations

### Authentication
- Plain text password transmission (consider TLS for production)
- Role-based access control (Customer role validation)
- Session management through persistent connections

### Input Validation
- Parameter presence validation
- Data type validation (numeric IDs, valid decision values)
- Business rule validation (proposal status checks)

### Error Information
- Controlled error message disclosure
- Detailed logging for debugging
- Graceful error handling

## Implementation Notes

### Server-Side Processing
- **Parser**: `ShodroneProtocolMessageParser` handles message parsing
- **Request Objects**: Each command type has a dedicated request handler class
- **Response Generation**: Standardized response building methods
- **Logging**: Comprehensive server-side logging for debugging and monitoring

### Client Integration
- **Synchronous Communication**: Request-response pattern
- **Error Handling**: Clients must handle various error response types
- **Connection Management**: Clients responsible for connection lifecycle

### Protocol Extensions
The protocol is designed to be extensible:
- New commands can be added by implementing new request handler classes
- Additional parameters can be added to existing commands
- Response formats can be enhanced while maintaining backward compatibility

## Message Flow Examples

### Complete Login and Proposal Decision Flow
```
1. Client connects to server:12345
2. Client → Server: LOGIN;username=customer1;password=pass123
3. Server → Client: LOGIN_SUCCESS;username=customer1
4. Client → Server: ANALYSE_PROPOSAL;customerVat=123456789
5. Server → Client: PROPOSALS_DATA;id=1;status=SENT;time=2024-12-15T19:00;duration=PT30M;contractType=EXCLUSIVE
6. Client → Server: DECIDE_PROPOSAL;proposalId=1;decision=ACCEPT;feedback=Looks great!
7. Server → Client: PROPOSAL_DECIDED;proposalId=1;decision=ACCEPT;status=SUCCESS
8. Client → Server: EXIT
9. Connection closed
```

This protocol provides a simple, human-readable, and extensible communication mechanism suitable for the Shodrone system's client-server architecture while maintaining clear separation of concerns and robust error handling.