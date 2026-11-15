
# ClassFlow — UML Class Diagram

## 1. Implemented System

This diagram represents the main domain models,
services, and controllers in the working ClassFlow
prototype.

The diagram focuses on the core application classes.
Spring framework infrastructure is omitted for clarity.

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
        +getStudentId() String
        +getSessionId() String
        +getCheckInTime() LocalDateTime
    }

    class ClassSession {
        -String sessionId
        -String courseId
        -String courseName
        -boolean attendanceOpen
        -Instant attendanceDeadline
        +isAttendanceOpen() boolean
        +openAttendance() void
        +closeAttendance() void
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
        +markAttendance(studentId, sessionId) boolean
        +getAttendanceBySession(sessionId) List
    }

    class ClassSessionService {
        -Map sessions
        +getSession(sessionId) ClassSession
        +openAttendance(sessionId) void
        +closeAttendance(sessionId) void
        +isAttendanceOpen(sessionId) boolean
    }

    class AttendanceTokenService {
        -Map tokens
        +generateToken(sessionId) String
        +validateToken(token) String
    }

    class StudentCsvImportService {
        -StudentRegistry studentRegistry
        +importStudents(reader) ImportResult
    }

    class StudentImportController {
        -StudentCsvImportService importService
        +importStudents(file) ResponseEntity
    }

    class AttendanceController {
        -AttendanceService attendanceService
        -AttendanceTokenService tokenService
        +markAttendance(studentId, token) String
        +getAttendance(sessionId, format) ResponseEntity
    }

    class ClassSessionController {
        -ClassSessionService sessionService
        -AttendanceTokenService tokenService
    }

    class IsraeliIdValidator {
        +isValid(studentId) boolean
    }

    StudentRegistry "1" o-- "*" Student : stores
    AttendanceService "1" o-- "*" Attendance : stores
    ClassSessionService "1" o-- "*" ClassSession : manages

    AttendanceService --> StudentRegistry : validates enrollment
    AttendanceService --> ClassSessionService : checks session
    StudentCsvImportService --> StudentRegistry : registers students

    StudentImportController --> StudentCsvImportService : imports
    AttendanceController --> AttendanceService : records
    AttendanceController --> AttendanceTokenService : validates token

    ClassSessionController --> ClassSessionService : manages sessions
    ClassSessionController --> AttendanceTokenService : generates token

    StudentRegistry ..> IsraeliIdValidator : validates ID
    AttendanceService ..> IsraeliIdValidator : validates ID
    StudentCsvImportService ..> IsraeliIdValidator : validates ID
```

## 2. Diagram Explanation

### Domain Models
Student, Attendance, and ClassSession represent
the main entities of the attendance system.

### Services
The services contain the business rules for
attendance registration, course enrollment,
session management, token validation, and
student roster import.

### Controllers
Controllers expose HTTP endpoints and delegate
business operations to services.

### Relationships
- Aggregation represents objects managed in collections.
- Dependency arrows show services and controllers
  using other components.
- The design uses constructor-based dependency injection.

## 3. Planned Extensions

The following classes are proposed but are not
implemented in the current prototype:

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

These components will be designed separately
to distinguish the implemented prototype from
the proposed future system.

## 4. Design Notes

The architecture aims to follow:
- Encapsulation
- Single Responsibility Principle
- Separation of Concerns
- Dependency Injection
- Modularity
- KISS

The current implementation uses in-memory storage.
Persistent repositories and external AI providers
are planned extensions.
```
