
# ClassFlow — UML Class Diagram

## 1. Implemented System

This UML class diagram describes the main domain models,
services, controllers, and their relationships in the
implemented ClassFlow prototype.

The application is developed using Java 21 and Spring Boot.

The diagram focuses on application-level classes.
Spring framework infrastructure is omitted for clarity.

Some collection types are simplified to Map and List
to keep the diagram readable. Their full generic types
are defined in the Java source code.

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
        <<record>>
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

The student ID and name are stored as private,
final fields. Public getter methods provide
read-only access to these values.

**Attendance**

Represents an attendance record for a student
in a specific class session.

Each record includes:
- Student ID
- Session ID
- Check-in timestamp

**ClassSession**

Represents an individual class meeting.

Each session includes:
- Unique session ID
- Course ID and course name
- Start and end times
- Attendance status
- Attendance deadline

A session can open an attendance registration
window for 90 seconds.

The server checks the attendance deadline
before accepting a registration.

### 2.2 Services

**StudentRegistry**

Manages students and course enrollments.

It validates Israeli student IDs, prevents
duplicate student records, and checks whether
a student is enrolled in a particular course.

**AttendanceService**

Implements the main attendance business rules.

Before registering attendance, it verifies:
1. The student's Israeli ID is valid.
2. The session exists.
3. The student is enrolled in the course.
4. Attendance registration is currently open.
5. The student has not already registered
   for the same session.

Attendance records are stored in memory.

**ClassSessionService**

Manages multiple class sessions.

It supports:
- Adding a new session
- Retrieving a session
- Opening attendance
- Closing attendance
- Checking attendance status

Each session has its own identifier, allowing
students to register attendance separately
for different lessons.

**AttendanceTokenService**

Generates and validates temporary QR tokens.

Tokens:
- Are generated using SecureRandom
- Are valid for 30 seconds
- Are associated with a specific session
- Are rejected when expired
- Are rejected when attendance is closed

The service uses the private inner class
TokenData to associate a token with a
session ID and expiration time.

**StudentCsvImportService**

Imports students from a CSV file.

The required columns are:

studentId,name,courseId

The service validates each row, handles
duplicate enrollments, and returns an
ImportResult containing:
- Number of imported records
- Number of skipped records
- Validation errors

The current parser supports simple,
comma-separated CSV files.

### 2.3 Controllers

**AttendanceController**

Provides HTTP endpoints for:
- Student attendance check-in
- Viewing attendance records
- Exporting attendance records as CSV

Successful check-in returns HTTP 200.

Invalid or expired tokens and failed
registrations return HTTP 400.

**ClassSessionController**

Provides endpoints for:
- Retrieving a session
- Creating a new session
- Starting attendance registration
- Generating temporary QR tokens

The createSession operation generates
a unique session identifier using UUID.

Newly created sessions are associated
with the demonstration course OOP101.

**StudentImportController**

Receives student CSV uploads from the
lecturer interface.

It:
- Rejects empty files
- Rejects files larger than 1 MB
- Reads CSV content using UTF-8
- Delegates validation and import to
  StudentCsvImportService
- Returns import results or error responses

Lecturer-only endpoint access is controlled
by Spring Security configuration.

### 2.4 Supporting Components

**IsraeliIdValidator**

Provides a reusable method for validating
Israeli identification numbers.

**DemoDataInitializer**

Creates the demonstration student and
initial class session when the application
starts.

The default demonstration session is:

OOP101-LESSON1

Additional sessions can be created through
the lecturer dashboard.

## 3. Relationships and OOP Design

The diagram includes:

**Aggregation**

StudentRegistry manages Student objects.

AttendanceService stores Attendance records.

ClassSessionService manages ClassSession
objects.

**Composition**

AttendanceTokenService contains private
TokenData objects used for temporary tokens.

**Dependency and Association**

Controllers depend on services.

Services collaborate to validate students,
manage sessions, and register attendance.

Spring Boot provides constructor-based
dependency injection for these components.

The architecture separates:
- HTTP request handling
- Business rules
- Domain objects
- In-memory data storage

This separation improves modularity,
testability, and maintainability.

## 4. Planned Extensions

The following components are designed
but are not implemented in the current
working prototype:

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

These planned components support:

1. Student comments and suggestions
2. Classroom polls
3. AI-assisted lecture summaries
4. LLM-assisted homework review
   and comparison

Their proposed workflows, APIs, and
testing approaches are documented in
the relevant design documents.

They are intentionally separated from
the implemented class diagram.

## 5. Design Principles

The ClassFlow design aims to follow:

**Encapsulation**

Domain fields are private and accessed
through public methods.

**Single Responsibility Principle**

Each component has a focused role.

For example:
- StudentRegistry manages enrollments.
- AttendanceService manages attendance rules.
- AttendanceTokenService manages QR tokens.

**Separation of Concerns**

Controllers handle HTTP requests,
services implement business logic,
and models represent domain information.

**Dependency Injection**

Spring provides dependencies through
constructors instead of requiring
controllers to create services directly.

**Modularity**

The separation between models, services,
and controllers allows additional features
to be designed independently.

**KISS**

The prototype uses a focused architecture
with in-memory storage and a simple
smartphone-accessible web interface.

## 6. Current Limitations

The implemented system has the
following limitations:

- Data is stored in memory and is lost
  when the application restarts.
- Newly created sessions are not stored
  in a persistent database.
- The lecturer interface does not yet
  reload the complete session list
  after a page refresh.
- The create-session demo currently
  uses the fixed course OOP101.
- A QR link can be forwarded to
  another person; physical proximity
  is not independently verified.
- Expired tokens are rejected but are
  not automatically removed from memory.
- The CSV parser supports basic
  comma-separated values, not all
  advanced CSV quoting conventions.
- AI summaries, homework review,
  comments, and polls are documented
  design extensions, not working features.

These limitations are appropriate to
discuss when presenting the prototype
and explaining possible future improvements.

## 7. Summary

The implemented ClassFlow prototype
demonstrates a modular object-oriented
design for classroom attendance management.

It supports multiple class sessions,
student enrollment management, QR-based
attendance registration, duplicate
prevention, attendance reporting,
and CSV import/export.

The UML class diagram documents the
implemented components and their
dependencies while distinguishing them
from planned future functionality.
