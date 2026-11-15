
# ClassFlow — Final Results and Conclusions

## 1. Project Overview

ClassFlow was developed as part of Assignment 2
in the Introduction to Software Engineering
(OOP/OOD) course.

The objective was to design an end-to-end,
web-based teaching support system and demonstrate
a working implementation of its core functionality.

The project emphasizes software requirements,
object-oriented design, architecture, UML modeling,
technology evaluation, and testing.

The working prototype focuses on classroom
attendance management, while additional teaching
features are documented as planned extensions.

## 2. Implemented Results

### 2.1 Web-Based Application

A working web application was developed using
Java 21, Spring Boot, Spring Security,
HTML, CSS, and JavaScript.

The system includes separate interfaces for
lecturers and students.

Students can access the attendance form through
a smartphone browser without installing an
additional application.

The application has been deployed publicly
using Docker and Render.

Live demonstration:

https://classflow-oop-ex2.onrender.com/

### 2.2 Class Session Management

The lecturer can create new class sessions
through the web interface.

Each session receives a unique identifier
generated using UUID.

Attendance records are associated with
individual session IDs.

This allows the same student to register
attendance in different lessons without
being considered a duplicate.

### 2.3 QR-Based Attendance Registration

The lecturer can open an attendance window
for 90 seconds.

During this period, the system generates
temporary QR tokens with a validity of
30 seconds.

The lecturer dashboard automatically refreshes
the displayed QR code while the attendance
window remains active.

Students scan the QR code and enter their
student identifier.

The backend validates the submitted token,
student identifier, course enrollment,
session status, and duplicate registrations.

A successful registration creates an attendance
record containing the student ID, session ID,
and check-in timestamp.

### 2.4 Student Enrollment and CSV Import

The system supports importing students
through CSV files.

Each row contains:

`studentId,name,courseId`

The implementation validates student identifiers,
detects duplicate enrollments, and provides
import results and validation errors.

### 2.5 Attendance Reporting and Export

Lecturers can view attendance records
for the currently selected session.

Records can be exported to CSV for use
in spreadsheet applications.

The exported data contains the student ID,
session ID, and registration timestamp.

### 2.6 Security

The application includes:

- Lecturer authentication.
- Role-based authorization.
- CSRF protection.
- BCrypt password hashing.
- Temporary attendance tokens.
- Server-side attendance validation.

These mechanisms provide basic access control
for the demonstration environment.

## 3. Testing and Verification

The application was evaluated using
automated tests and manual end-to-end checks.

### 3.1 Automated Tests

JUnit tests were executed successfully
during development.

Existing automated tests cover attendance
token behavior, CSV import validation,
duplicate enrollment scenarios, invalid
student identifiers, and related cases.

The Maven test command is:

    ./mvnw clean test

### 3.2 Manual Testing Results

| Test Scenario | Observed Result |
|---|---|
| Lecturer authentication | Successful |
| Create a new class session | Successful |
| Generate a QR code | Successful |
| Open attendance from an iPhone | Successful on the deployed website |
| Register an enrolled student | Successful |
| Display a success message | Green confirmation displayed |
| Submit an expired QR token | Rejected with an error message |
| Attempt duplicate attendance | Rejected with an error message |
| View attendance records | Successful |
| Export attendance to CSV | Successful |
| Import students from CSV | Successful |
| Detect duplicate enrollment during import | Successful |
| Register for a newly created session | Successful |
| Associate attendance with the new session ID | Verified in the exported CSV |

These tests demonstrate that the central
attendance workflow operates in the deployed
prototype.

The automated test suite does not yet cover
every controller, security rule, and boundary
condition.

## 4. Software Design Results

The project produced documentation for:

- Scope of Work (SoW).
- Software Requirements Specification (SRS).
- Use cases and user stories.
- System architecture and component responsibilities.
- UML class diagram.
- UML sequence diagram.
- Testing strategy.
- Technical tools evaluation.
- Planned student feedback and classroom polls.
- Planned AI and LLM functionality.

The class diagram represents the implemented
domain models, services, and controllers.

The sequence diagram describes the main
QR-based attendance registration workflow.

The software separates controllers,
services, domain models, and security
configuration.

This supports encapsulation, separation of
concerns, modularity, and testability.

## 5. Planned Features

The following features were designed but
were not implemented in the working prototype.

### 5.1 Student Feedback

Students can submit comments or suggestions
during or after a lecture.

The proposed design includes feedback models,
services, controllers, and related workflows.

### 5.2 Classroom Polls

Lecturers can create short classroom polls
and collect student responses.

The proposed design includes poll management,
response validation, and result aggregation.

### 5.3 AI Lecture Summarization

A planned AI-assisted workflow processes
lecture recordings or transcripts to produce
structured lecture summaries.

### 5.4 LLM Homework Review

A planned LLM-based workflow analyzes homework,
provides feedback, and supports comparison
between submitted solutions.

The design considers human oversight,
data privacy, and potential limitations
of generated feedback.

These features remain design proposals
rather than deployed functionality.

## 6. Challenges and Solutions

### 6.1 Smartphone Accessibility

During development, local network testing
created difficulties when accessing the
application from an iPhone.

Deploying the application to Render provided
a public HTTPS address that could be accessed
without relying on the developer's personal
hotspot.

### 6.2 Secure Attendance Registration

A permanent QR code would be easy to share.

The implementation therefore uses short-lived
tokens, a limited attendance window,
server-side eligibility checks, and duplicate
registration prevention.

These controls reduce some forms of misuse,
although they do not independently prove
physical presence.

### 6.3 Attendance Error Handling

An earlier version returned HTTP 200 even
when registration failed.

The controller was updated to return
HTTP 400 for invalid tokens and failed
registrations.

Manual testing confirmed that the interface
then displayed failure messages in red.

### 6.4 Managing Different Lessons

An earlier prototype supported only a
fixed demonstration session.

The design was extended to support creating
new sessions with unique identifiers.

Manual testing confirmed that attendance
could be registered for a new session and
associated with its unique session ID.

### 6.5 Hosting and Deployment

The application was deployed through
GitHub, Docker, and Render.

Some deployments experienced delays or
failures before a successful deployment
was completed.

The final updated prototype was tested
through the public deployment.

## 7. Current Limitations

The main limitations are:

1. Data is stored in memory and is lost
   after an application restart.

2. The browser does not retrieve the full
   list of previously created sessions
   after a page refresh.

3. New sessions currently use the
   demonstration course OOP101.

4. New sessions have a two-hour duration.

5. QR URLs can be shared remotely;
   physical proximity is not verified.

6. Student identity is not authenticated
   through an external institutional system.

7. Expired QR tokens remain stored
   in memory until the application restarts.

8. CSV import does not support every
   advanced CSV formatting convention.

9. Spreadsheet software may remove
   leading zeros from student IDs
   when displaying exported CSV files.

10. The planned classroom interaction
    and AI features are not yet implemented.

## 8. Possible Future Improvements

Future development could include:

- Persistent database storage.
- A complete session history interface.
- Course and session management for
  multiple courses.
- Improved attendance identity verification.
- Token cleanup and lifecycle management.
- More comprehensive automated testing.
- Enhanced CSV handling.
- Implementation of student feedback and polls.
- Integration of AI lecture summarization.
- Integration of LLM homework review.

These improvements would move the prototype
toward a more complete teaching platform.

## 9. Conclusions

ClassFlow demonstrates a functioning
smartphone-accessible classroom attendance
system supported by object-oriented design.

The prototype implements multiple class
sessions, secure temporary QR tokens,
student enrollment verification,
duplicate attendance prevention,
lecturer reports, and CSV import/export.

The development process combined requirements
analysis, iterative implementation, practical
technology evaluation, testing, documentation,
and public deployment.

The broader architecture provides a design
foundation for future classroom feedback,
polling, and AI-assisted educational features.

Overall, the project demonstrates how
object-oriented software engineering practices
can be applied to develop a modular,
testable, and extensible web application.
