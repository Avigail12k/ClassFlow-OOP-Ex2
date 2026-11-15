
# Software Architecture and Component Design
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This document describes the software architecture of
ClassFlow, including its main components, responsibilities,
dependencies, and interactions.

The design distinguishes between the implemented prototype
and the planned extensions.

### 2. Architecture Overview

ClassFlow uses a layered web application architecture
based on object-oriented design principles.

The main layers are:

1. Presentation Layer
2. Controller Layer
3. Service Layer
4. Domain Model Layer
5. Data Storage Layer

The system follows the KISS principle and separates
user interface logic from backend business logic.

### 3. Presentation Layer

The presentation layer consists of HTML, CSS,
and JavaScript pages.

#### index.html
Provides the application home page and navigation.

#### student.html
Allows students to register attendance using a
QR-based access token and student identifier.

#### lecturer.html
Provides the lecturer dashboard for:
- Opening attendance sessions.
- Displaying QR codes.
- Viewing attendance records.
- Exporting attendance to CSV.
- Importing student rosters from CSV.

The interface communicates with backend controllers
through HTTP requests.

### 4. Controller Layer

Controllers receive HTTP requests, invoke the
appropriate services, and return responses.

#### AttendanceController
Responsibilities:
- Process student attendance check-in requests.
- Return attendance records.
- Export attendance records to CSV.

#### ClassSessionController
Responsibilities:
- Return class session information.
- Open attendance registration.
- Request temporary attendance tokens.

#### StudentImportController
Responsibilities:
- Receive uploaded CSV files.
- Check basic file constraints.
- Invoke the student import service.
- Return import results.

#### CsrfController
Responsibilities:
- Provide CSRF token information to browser clients.

### 5. Service Layer

The service layer contains the application's
main business logic.

#### AttendanceService
Responsibilities:
- Validate student attendance eligibility.
- Check course enrollment.
- Check attendance session availability.
- Prevent duplicate attendance registration.
- Store and retrieve attendance records.

#### ClassSessionService
Responsibilities:
- Manage class sessions.
- Retrieve sessions.
- Open and close attendance registration.

#### AttendanceTokenService
Responsibilities:
- Generate temporary attendance tokens.
- Associate tokens with class sessions.
- Validate token expiration and session availability.

#### StudentRegistry
Responsibilities:
- Maintain student records.
- Associate students with courses.
- Prevent duplicate student identifiers.
- Check student enrollment.

#### StudentCsvImportService
Responsibilities:
- Parse simple student CSV files.
- Validate student records.
- Register students and course enrollments.
- Detect duplicate enrollments.
- Report imported and skipped records.

### 6. Domain Model Layer

#### Student
Represents a student using:
- studentId
- name

#### Attendance
Represents an attendance record using:
- studentId
- sessionId
- checkInTime

#### ClassSession
Represents a scheduled class session using:
- sessionId
- courseId
- courseName
- start and end times
- attendance registration state
- attendance deadline

#### IsraeliIdValidator
Provides validation of Israeli identification numbers
used by the current prototype.

### 7. Security Components

#### SecurityConfig
Configures:
- Lecturer authentication.
- Role-based access restrictions.
- Password hashing using BCrypt.
- Spring Security's CSRF protection.

Student attendance check-in is publicly accessible,
while lecturer management endpoints require the
LECTURER role.

### 8. Application Initialization

#### ClassflowApplication
Starts the Spring Boot application.

#### DemoDataInitializer
Creates demonstration data, including a sample
student and class session.

### 9. Data Storage

The current prototype stores information in memory:

- StudentRegistry uses maps and sets for student
  records and course enrollment.
- AttendanceService stores attendance records
  in an in-memory list.
- ClassSessionService maintains class sessions
  in an in-memory map.
- AttendanceTokenService maintains temporary tokens.

This storage is not persistent.

A future production implementation should introduce
a database and repository interfaces for durable storage.

### 10. Main Component Interactions

#### 10.1 Attendance Registration

1. The lecturer opens attendance through lecturer.html.
2. ClassSessionController requests the session to open.
3. ClassSessionService updates the session state.
4. AttendanceTokenService issues temporary tokens.
5. The lecturer interface displays a QR code.
6. The student scans the QR code.
7. student.html sends the identifier and token.
8. AttendanceController validates the token.
9. AttendanceService checks registration eligibility.
10. The attendance record is stored in memory.
11. A result message is returned to the student.

#### 10.2 Student Roster Import

1. The lecturer selects a CSV file.
2. lecturer.html uploads the file.
3. StudentImportController validates the upload.
4. StudentCsvImportService parses the file.
5. StudentRegistry registers students and enrollments.
6. Import results are returned to the lecturer.

#### 10.3 Attendance Export

1. The lecturer requests attendance export.
2. AttendanceController retrieves attendance records.
3. AttendanceService returns matching records.
4. AttendanceController formats the data as CSV.
5. The browser downloads the attendance file.

### 11. Planned Classroom Interaction Components

The proposed architecture includes the following
components that are not yet implemented:

#### FeedbackController and FeedbackService
Allow students to submit comments and suggestions
and lecturers to review them.

#### PollController and PollService
Allow lecturers to create polls, students to vote,
and lecturers to view aggregated results.

Proposed domain models include:
- Comment
- Poll
- PollOption
- PollResponse

### 12. Planned AI and LLM Components

#### LectureSummaryService
A proposed service for processing recorded lectures.

Planned workflow:
1. Receive a lecture recording.
2. Extract or obtain an audio transcript.
3. Use an ML/AI summarization service.
4. Generate a structured lecture summary.
5. Make the summary available to authorized users.

#### HomeworkReviewService
A proposed service for reviewing homework submissions.

Planned workflow:
1. Receive homework submissions.
2. Validate access permissions.
3. Process submissions using an LLM.
4. Generate explanatory feedback.
5. Produce privacy-conscious comparisons.
6. Present results to authorized users.

External AI services would be accessed through
replaceable provider interfaces rather than
being directly coupled to the web controllers.

### 13. Object-Oriented Design Principles

#### Encapsulation
Domain data is accessed through methods rather than
direct public field modification.

#### Separation of Concerns
Controllers handle HTTP communication, while
services implement business rules.

#### Dependency Injection
Spring injects dependencies through constructors,
making components easier to replace and test.

#### Single Responsibility Principle
Each major service focuses on a specific business
responsibility, such as attendance, session
management, or roster import.

#### Modularity
The proposed design supports adding classroom
interaction and AI capabilities as independent modules.

### 14. Known Architectural Limitations

- Student and attendance information are not persistent.
- The demo session is initialized relative to application
  startup rather than from a persistent course schedule.
- Student identities are not independently authenticated.
- QR access does not prove physical classroom presence.
- CSV import supports only a simple format.
- The current application does not implement the
  planned feedback, polling, or AI components.

### 15. Conclusion

The current ClassFlow prototype uses a modular,
layered architecture that separates presentation,
HTTP controllers, business services, and domain models.

The design supports a working classroom attendance
demonstration and provides a foundation for future
feedback, polling, and AI-assisted learning features.
