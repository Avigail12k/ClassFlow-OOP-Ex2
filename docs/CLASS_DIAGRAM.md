
# ClassFlow — UML Class Diagram

## 1. Implemented System
![ClassFlow UML Class Diagram](classflow_uml_class_diagram.png)
This UML class diagram describes the main domain models,
services, controllers, and their relationships in the
implemented ClassFlow prototype.

The application uses Java 21 and Spring Boot.

The diagram focuses on application-level classes.
Spring framework infrastructure is omitted for clarity.

Collection types are simplified in the diagram to improve
readability. Their complete generic types are available
in the Java source code.

```mermaid
classDiagram
    direction TB

    class Student {
        -String studentId
        -String name
        +Student(studentId, name)
        +getStudentId() String
        +getName() String
    }

    class Attendance {
        -String studentId
        -String sessionId
        -LocalDateTime checkInTime
        +Attendance(studentId, sessionId)
        +getStudentId() String
        +getSessionId() String
        +getCheckInTime() LocalDateTime
    }

    class ClassSession {
        -long ATTENDANCE_WINDOW_SECONDS
        -String sessionId
        -String courseId
        -String courseName
        -LocalDateTime startTime
        -LocalDateTime endTime
        -boolean attendanceOpen
        -Instant attendanceDeadline
        +ClassSession(sessionId, courseId, courseName, startTime, endTime)
        +getSessionId() String
        +getCourseId() String
        +getCourseName() String
        +getStartTime() LocalDateTime
        +getEndTime() LocalDateTime
        +isAttendanceOpen() boolean
        +openAttendance() void
        +closeAttendance() void
        +getAttendanceDeadline() Instant
    }

    class StudentRegistry {
        -Map students
        -Map courseEnrollments
        +addStudent(student) boolean
        +enrollStudent(studentId, courseId) boolean
        +isEnrolled(studentId, courseId) boolean
        +getStudent(studentId) Student
    }

    class AttendanceService {
        -List attendanceRecords
        -StudentRegistry studentRegistry
        -ClassSessionService classSessionService
        +AttendanceService(studentRegistry, classSessionService)
        +markAttendance(studentId, sessionId) boolean
        +getAttendanceBySession(sessionId) List
    }

    class ClassSessionService {
        -Map sessions
        +addSession(session) boolean
        +getSession(sessionId) ClassSession
        +openAttendance(sessionId) boolean
        +closeAttendance(sessionId) boolean
        +isAttendanceOpen(sessionId) boolean
    }

    class AttendanceTokenService {
        -long TOKEN_VALIDITY_SECONDS
        -SecureRandom secureRandom
        -Map tokens
        -ClassSessionService sessionService
        +AttendanceTokenService(sessionService)
        +generateToken(sessionId) String
        +validateToken(token) String
    }

    class TokenData {
        -String sessionId
        -Instant expiresAt
        -TokenData(sessionId, expiresAt)
    }

    class StudentCsvImportService {
        -StudentRegistry studentRegistry
        +StudentCsvImportService(studentRegistry)
        +importStudents(reader) ImportResult
    }

    class ImportResult {
        +int imported
        +int skipped
        +List errors
    }

    class StudentImportController {
        -StudentCsvImportService importService
        +StudentImportController(importService)
        +importStudents(file) ResponseEntity
    }

    class AttendanceController {
        -AttendanceService attendanceService
        -AttendanceTokenService tokenService
        +AttendanceController(attendanceService, tokenService)
        +markAttendance(studentId, token) ResponseEntity
        +getAttendance(sessionId, format) ResponseEntity
    }

    class ClassSessionController {
        -ClassSessionService sessionService
        -AttendanceTokenService tokenService
        +ClassSessionController(sessionService, tokenService)
        +getSession(sessionId) ResponseEntity
        +createSession() ResponseEntity
        +startAttendance(sessionId) ResponseEntity
        +generateToken(sessionId) ResponseEntity
    }

    class IsraeliIdValidator {
        +isValid(studentId) boolean
    }

    class DemoDataInitializer {
        -StudentRegistry studentRegistry
        -ClassSessionService sessionService
        +DemoDataInitializer(studentRegistry, sessionService)
        +run(args) void
    }

    StudentRegistry "1" o-- "*" Student : stores
    AttendanceService "1" o-- "*" Attendance : stores
    ClassSessionService "1" o-- "*" ClassSession : manages

    AttendanceTokenService *-- TokenData : stores
    StudentCsvImportService ..> ImportResult : returns

    AttendanceService --> StudentRegistry : checks enrollment
    AttendanceService --> ClassSessionService : retrieves sessions

    AttendanceTokenService --> ClassSessionService : checks attendance

    StudentCsvImportService --> StudentRegistry : imports students
    StudentImportController --> StudentCsvImportService : delegates

    AttendanceController --> AttendanceService : registers attendance
    AttendanceController --> AttendanceTokenService : validates tokens

    ClassSessionController --> ClassSessionService : manages sessions
    ClassSessionController --> AttendanceTokenService : creates tokens

    DemoDataInitializer --> StudentRegistry : initializes students
    DemoDataInitializer --> ClassSessionService : initializes demo session

    StudentRegistry ..> IsraeliIdValidator : validates IDs
    AttendanceService ..> IsraeliIdValidator : validates IDs
    StudentCsvImportService ..> IsraeliIdValidator : validates IDs
```

## 2. Diagram Explanation

### 2.1 Domain Models

**Student**

Represents a student in the system.

The student ID and name are stored in private,
final fields. Getter methods provide read-only
access to the student's data.

**Attendance**

Represents an attendance registration for a
student in a specific class session.

Each record includes:
- Student ID
- Session ID
- Check-in timestamp

**ClassSession**

Represents an individual class meeting.

Each session contains:
- Unique session ID
- Course ID and course name
- Start and end times
- Attendance status
- Attendance deadline

The attendance registration window is open
for 90 seconds.

The server validates the attendance deadline
before accepting registrations.

### 2.2 Services

**StudentRegistry**

Manages students and course enrollments.

Responsibilities:
- Adding students
- Validating Israeli student IDs
- Preventing duplicate student records
- Enrolling students in courses
- Checking course enrollment

**AttendanceService**

Implements the attendance registration rules.

Before registering attendance, it checks:

1. The student's Israeli ID is valid.
2. The requested session exists.
3. The student is enrolled in the course.
4. The attendance window is open.
5. The student has not already registered
   for the same session.

Attendance records are stored in memory.

**ClassSessionService**

Manages multiple class sessions.

Responsibilities:
- Adding sessions
- Retrieving sessions
- Opening attendance registration
- Closing attendance registration
- Checking attendance status

Each session has a unique identifier.

A student can register for different sessions
of the same course without being treated
as a duplicate.

**AttendanceTokenService**

Generates and validates QR attendance tokens.

Tokens:
- Are generated using SecureRandom
- Remain valid for 30 seconds
- Are associated with a specific session
- Are rejected after expiration
- Are rejected when attendance is closed

TokenData is a private inner class containing
the session ID and expiration timestamp.

Expired tokens are not automatically removed
from the in-memory collection.

**StudentCsvImportService**

Imports student records from CSV files.

The expected header is:

`studentId,name,courseId`

The service validates rows, checks for duplicate
enrollments, and reports errors.

The ImportResult record contains:
- Number of imported records
- Number of skipped records
- Validation errors

The CSV parser supports simple comma-separated
files without advanced quoting features.

### 2.3 Controllers

**AttendanceController**

Provides endpoints for:
- Registering attendance
- Viewing attendance records
- Exporting attendance records to CSV

Successful attendance registration returns
HTTP 200.

Invalid tokens and unsuccessful registrations
return HTTP 400.

**ClassSessionController**

Provides endpoints for:
- Retrieving session details
- Creating a new class session
- Starting attendance registration
- Generating temporary QR tokens

The createSession method uses UUID to generate
a unique session ID.

New sessions are currently associated with
the demonstration course OOP101.

**StudentImportController**

Receives student CSV uploads from the lecturer.

The controller:
- Rejects empty files
- Rejects files larger than 1 MB
- Reads uploaded content using UTF-8
- Delegates import to StudentCsvImportService
- Returns import results or error messages

Spring Security restricts the import endpoint
to authorized lecturer access.

### 2.4 Supporting Components

**IsraeliIdValidator**

Provides reusable Israeli ID validation.

**DemoDataInitializer**

Creates demonstration data when the
application starts.

The initial session is:

`OOP101-LESSON1`

Additional sessions can be created through
the lecturer dashboard.

## 3. Relationships and OOP Design

### Aggregation

StudentRegistry manages Student objects.

AttendanceService stores Attendance objects.

ClassSessionService manages ClassSession objects.

### Composition

AttendanceTokenService contains the internal
TokenData objects used for temporary tokens.

### Dependencies

Controllers use services to perform operations.

Services collaborate to validate students,
manage sessions, and register attendance.

The implementation uses constructor-based
dependency injection provided by Spring.

### Architecture Layers

The application separates:
- HTTP request handling
- Business logic
- Domain models
- In-memory data storage

This supports modularity and testing.

## 4. Planned Extensions

The following components are planned but
not implemented in the current prototype:

- Comment
- FeedbackService
- FeedbackController
- Poll
- PollOption
- PollResponse
- PollService
- PollController
- LectureSummaryService
- HomeworkReviewService

These components support four additional
features:

1. Student comments and suggestions
2. Classroom polls
3. AI-generated lecture summaries
4. LLM-assisted homework review and comparison

Their proposed designs are documented
separately in the project documentation.

The class diagram above represents the
implemented system rather than presenting
planned features as completed functionality.

## 5. Design Principles

**Encapsulation**

Domain fields are private and exposed
through controlled public methods.

**Single Responsibility Principle**

Different classes have focused roles.

For example:
- StudentRegistry manages enrollment.
- AttendanceService manages attendance rules.
- AttendanceTokenService manages QR tokens.

**Separation of Concerns**

Controllers handle HTTP requests.

Services implement business rules.

Domain classes represent system entities.

**Dependency Injection**

Spring provides service dependencies
through constructors.

**Modularity**

Features are organized into separate
components to support future extensions.

**KISS**

The demonstration prototype uses a relatively
simple architecture with in-memory storage.

## 6. Current Limitations

The implemented prototype has several
limitations:

- Data is stored in memory and is lost
  when the server restarts.
- Class sessions are not persisted in a database.
- The lecturer interface does not reload
  previously created sessions after a page refresh.
- New sessions currently use the fixed
  course ID OOP101.
- A QR link can be forwarded to another person.
- Physical proximity is not independently verified.
- Expired tokens are rejected but remain
  in memory until the application restarts.
- Advanced CSV quoting is not supported.
- Student IDs with leading zeros may be
  displayed incorrectly by spreadsheet programs.
- Comments, polls, AI lecture summaries,
  and LLM homework review are currently
  design extensions rather than working features.

## 7. Summary

The ClassFlow prototype demonstrates an
object-oriented architecture for classroom
attendance management.

The implemented system supports:
- Multiple class sessions
- Student enrollment management
- QR-based attendance registration
- Attendance windows and token expiration
- Duplicate attendance prevention
- Attendance reports
- CSV import and export

The UML diagram documents the relationships
between the implemented domain models,
services, and controllers.

Planned functionality is documented
separately from the working prototype.
