
# Software Requirements Specification (SRS)
## ClassFlow — Web-Based Teaching Tool

### 1. Introduction

#### 1.1 Purpose
This document defines the functional and non-functional
requirements of ClassFlow, a web-based classroom teaching
and management system.

It serves as a reference for software design, implementation,
testing, and the final classroom demonstration.

#### 1.2 Scope
ClassFlow provides a smartphone-accessible interface for
students and a web dashboard for lecturers.

Its main capabilities are:
- Classroom attendance registration and reporting.
- Student comments and suggestions.
- Classroom polls.
- AI-assisted lecture video summarization.
- LLM-based homework review and comparison.

The working prototype prioritizes attendance management
and student roster import. Other capabilities are included
in the proposed system design.

#### 1.3 Intended Users
- Students attending courses.
- Lecturers managing classroom activities.

### 2. Overall Description

#### 2.1 Product Perspective
ClassFlow is a web application composed of a Java backend,
a browser-based user interface, and supporting services.

The current prototype uses Spring Boot, Spring Security,
HTML, CSS, JavaScript, and CSV files.

#### 2.2 Operating Environment
- Desktop and mobile web browsers.
- Java 21 runtime environment.
- Spring Boot application server.
- Internet or suitable network connectivity.

#### 2.3 Constraints
- The system should follow the KISS principle.
- The interface should be smartphone-accessible.
- Integration with university systems is not required.
- AI functionality should be designed for feasible
  implementation using existing services.
- The classroom demonstration should fit within ten minutes.

### 3. Functional Requirements

#### FR-01: Student Registration
The system shall maintain student records containing
a unique student identifier and a student name.

Prototype status: Implemented using in-memory storage.

#### FR-02: Course Enrollment
The system shall associate registered students with
the courses in which they are enrolled.

Prototype status: Implemented.

#### FR-03: Student Roster Import
The lecturer shall be able to import student records
and course enrollments from a CSV file.

The system shall report successfully imported and
skipped records.

Prototype status: Implemented for simple CSV files.

#### FR-04: Attendance Session Management
The lecturer shall be able to open an attendance
registration window for a class session.

The prototype shall use a 90-second registration window.

Prototype status: Implemented.

#### FR-05: QR-Based Attendance
The system shall generate a QR code that allows students
to access the attendance registration page.

Attendance tokens shall have a limited validity period.

Prototype status: Implemented.

#### FR-06: Attendance Validation
The system shall register attendance only when:
- The class session exists.
- The attendance window is open.
- The student identifier is valid.
- The student is enrolled in the course.
- The submitted attendance token is valid.

Prototype status: Implemented.

#### FR-07: Duplicate Attendance Prevention
The system shall prevent a student from registering
attendance more than once for the same class session.

Prototype status: Implemented.

#### FR-08: Attendance Reporting
The lecturer shall be able to view attendance records,
including student identifiers, session identifiers,
and registration timestamps.

Prototype status: Implemented.

#### FR-09: Attendance Export
The lecturer shall be able to export attendance records
to a CSV file that can be opened in spreadsheet software.

Prototype status: Implemented.

#### FR-10: Student Comments and Suggestions
Students shall be able to submit comments, questions,
or suggestions during or after a lecture.

Lecturers shall be able to review submitted feedback.

Prototype status: Planned.

#### FR-11: Classroom Polls
Lecturers shall be able to create short polls related
to the current lesson.

Students shall be able to submit answers.

The system shall present aggregated poll results.

Prototype status: Planned.

#### FR-12: AI Lecture Summarization
The proposed system shall support processing a recorded
lecture to produce a structured summary.

The design shall consider video ingestion, transcription,
summarization, and presentation of results.

Prototype status: Design only.

#### FR-13: LLM-Based Homework Review
The proposed system shall support analysis of submitted
homework using an LLM.

The design shall consider correctness feedback,
explanations, and comparisons between submissions.

Comparisons must respect privacy and authorized access
to student work.

Prototype status: Design only.

#### FR-14: Lecturer Authentication
The system shall require lecturer authentication before
allowing access to lecturer-only operations.

Prototype status: Implemented using Spring Security.

### 4. Non-Functional Requirements

#### NFR-01: Usability
The student interface shall be simple and usable
from a smartphone browser.

#### NFR-02: Accessibility
The system should provide readable text, clear
navigation, and understandable feedback messages.

#### NFR-03: Security
Lecturer-only operations shall require authorization.

State-changing requests shall use appropriate
protection against unauthorized requests.

#### NFR-04: Privacy
Student information shall be handled with appropriate
access restrictions and data minimization.

Real personal identifiers should not be used
for demonstration purposes.

#### NFR-05: Reliability
The system shall reject invalid attendance requests
without creating attendance records.

#### NFR-06: Maintainability
The architecture shall separate responsibilities
between models, services, controllers, and interfaces.

#### NFR-07: Testability
Core business rules shall be testable through
automated unit tests.

#### NFR-08: Compatibility
The web interface should operate in common
desktop and smartphone browsers.

#### NFR-09: Data Persistence
The production design shall provide persistent
storage for students, courses, and attendance records.

The current prototype stores this information
in memory and does not satisfy this production requirement.

### 5. Main Use Cases

#### UC-01: Register Attendance
Actor: Student

Preconditions:
- The student is enrolled in the course.
- The lecturer has opened attendance registration.
- The student has obtained a valid attendance token.

Main Flow:
1. The student scans the QR code.
2. The attendance page opens.
3. The student enters their identifier.
4. The system validates the request.
5. The system records attendance.
6. A confirmation message is displayed.

Alternative Flows:
- Invalid token: registration is rejected.
- Expired attendance window: registration is rejected.
- Duplicate registration: registration is rejected.
- Unknown or unenrolled student: registration is rejected.

#### UC-02: Export Attendance
Actor: Lecturer

Main Flow:
1. The lecturer signs in.
2. The lecturer opens the attendance dashboard.
3. The lecturer views attendance records.
4. The lecturer selects CSV export.
5. The browser downloads the attendance report.

#### UC-03: Import Student Roster
Actor: Lecturer

Main Flow:
1. The lecturer signs in.
2. The lecturer selects a CSV file.
3. The lecturer submits the file.
4. The system validates and processes the records.
5. The system displays import results.

#### UC-04: Submit Feedback
Actor: Student

Main Flow:
1. The student opens the feedback interface.
2. The student enters a comment or suggestion.
3. The system validates and stores the submission.
4. The lecturer reviews the feedback.

Status: Planned.

#### UC-05: Participate in Poll
Actors: Lecturer, Student

Main Flow:
1. The lecturer creates a poll.
2. Students receive or open the poll.
3. Students select their answers.
4. The system collects the votes.
5. The lecturer views aggregated results.

Status: Planned.

### 6. External Interfaces

#### 6.1 Student Interface
A smartphone-accessible web page for attendance
registration and future classroom interactions.

#### 6.2 Lecturer Interface
A protected web page for managing attendance,
student roster import, and future teaching features.

#### 6.3 Backend Interfaces
The prototype uses HTTP endpoints for attendance,
session management, security tokens, and student import.

#### 6.4 File Interfaces
Student roster import:
CSV with studentId,name,courseId columns.

Attendance report export:
CSV containing studentId, sessionId, and checkInTime.

### 7. Data Requirements

The proposed data model includes:
- Student
- Course
- ClassSession
- CourseEnrollment
- Attendance
- Comment
- Poll
- PollOption
- PollResponse
- LectureRecording
- LectureSummary
- HomeworkSubmission
- HomeworkReview

Not all proposed entities are implemented
in the current prototype.

### 8. Acceptance Criteria

The attendance prototype is considered successful when:
1. The lecturer can open an attendance session.
2. An enrolled student can register attendance.
3. Invalid and expired tokens are rejected.
4. Duplicate attendance registration is prevented.
5. Attendance records appear in the lecturer dashboard.
6. Attendance records can be exported to CSV.
7. Student roster CSV import works with valid records.
8. Lecturer operations are access-controlled.
9. Automated tests pass.

The overall assignment deliverables additionally
require software design documentation, UML diagrams,
a testing strategy, and a classroom demonstration.

### 9. Known Limitations

- Student and attendance data are stored in memory.
- Data may be lost when the application restarts.
- Student identity is not independently authenticated.
- QR access alone cannot prove physical classroom presence.
- CSV import supports only a simple comma-separated format.
- Advanced AI/LLM capabilities are not implemented.
- The prototype is not intended for production deployment
  with real student personal data.

### 10. Conclusion

This SRS defines the intended behavior of ClassFlow
and distinguishes between implemented prototype features
and the broader proposed system.

It provides a foundation for software architecture,
UML modeling, testing, and the final demonstration.
