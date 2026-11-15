
# ClassFlow — OOP/OOD Assignment 2

## Project Overview

ClassFlow is a web-based classroom management and teaching
support system developed for Assignment 2 of the
Introduction to Software Engineering (OOP/OOD) course.

The project combines a working web prototype with
object-oriented design, requirements analysis, UML diagrams,
testing, and proposed AI-assisted educational features.

The main implemented demonstration focuses on classroom
attendance management.

## Problem Definition

Lecturers often use separate systems for attendance,
student feedback, classroom polls, and learning support.

ClassFlow proposes a unified, smartphone-accessible
web platform that makes routine classroom activities
simpler for lecturers and students.

Students can use the system from a smartphone browser
without installing an application.

## Project Goals

1. Simplify classroom attendance registration.
2. Allow lecturers to view and export attendance reports.
3. Support student comments and suggestions.
4. Support quick classroom polls.
5. Design AI-assisted lecture recording summarization.
6. Design LLM-assisted homework review and comparison.
7. Apply object-oriented software design principles.

## Project Scope

The assignment emphasizes end-to-end software design,
supported by a working web demonstration.

The current prototype implements attendance management,
student enrollment, CSV import/export, and multiple class
sessions.

Other features, including comments, polls, lecture
summarization, and homework analysis, are documented
as proposed system designs rather than implemented
working features.

Integration with Moodle, Zoom, Google Classroom, or
university identity systems is outside the current scope.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Spring Boot | Web application framework |
| Spring Security | Lecturer authentication and authorization |
| HTML, CSS, JavaScript | Web interfaces |
| Maven | Build and dependency management |
| JUnit 5 | Automated testing |
| Git and GitHub | Version control |
| Docker | Containerized deployment |
| Render | Hosting the live demonstration |
| CSV | Student import and attendance export |

## Implemented Features

### 1. Class Session Management

- Lecturer can create a new class session.
- Each session receives a unique identifier generated using UUID.
- Lecturer can select between sessions created in the
  current browser page.
- Attendance records are associated with individual
  session IDs.
- Students may register separately for different lessons.
- Session start and end times are validated by the backend.

The current demonstration uses the course ID `OOP101`.

### 2. QR-Based Attendance

- Lecturer starts attendance registration.
- Attendance window remains open for 90 seconds.
- Temporary QR tokens are generated securely.
- Tokens expire after 30 seconds.
- QR codes refresh automatically while attendance is open.
- Students register through a smartphone-accessible form.
- Registration is validated by the backend.
- Duplicate attendance for the same session is prevented.
- Expired or invalid QR tokens are rejected.

### 3. Student Management

- Student registration and course enrollment.
- CSV-based student roster import.
- Israeli student ID validation.
- Duplicate student detection.
- Duplicate course enrollment detection.
- Row-level import error reporting.

Required CSV header:

`studentId,name,courseId`

### 4. Attendance Reporting

- Lecturer can view attendance records for the selected session.
- Records contain student ID, session ID, and check-in time.
- Attendance can be exported to a CSV spreadsheet file.
- Separate sessions have separate attendance records.

### 5. Security

- Password-protected lecturer interface.
- Lecturer-only access to protected operations.
- CSRF protection for relevant POST requests.
- Password hashing using BCrypt.
- Temporary tokens used for student attendance check-in.

## Planned System Features

The following capabilities are included in the system
design but are not implemented in the working prototype.

### Student Feedback

Students can submit comments and suggestions during
or after lectures.

The planned design includes feedback models, services,
controllers, and related use cases.

### Classroom Polls

Lecturers can create short polls, collect responses,
and view results.

The planned design covers poll creation, voting,
result aggregation, and validation.

### AI Lecture Summarization

A proposed workflow accepts a lecture recording
or transcript and uses AI-assisted processing
to generate a structured lecture summary.

### LLM Homework Review

A proposed workflow uses an LLM to review submitted
homework, provide feedback, and compare solutions.

The design considers data privacy, validation,
and human oversight.

Detailed designs are available in the
project documentation.

## Live Demonstration

The application is deployed at:

https://classflow-oop-ex2.onrender.com/

Lecturer interface:

https://classflow-oop-ex2.onrender.com/lecturer.html

Student interface:

https://classflow-oop-ex2.onrender.com/student.html

The lecturer interface requires authentication.

The lecturer username is `lecturer`.

The password is configured securely through the
deployment environment and is not stored in GitHub.

The student registration page normally receives
a temporary attendance token from a QR-code URL.

The free hosting instance may take additional
time to respond after a period of inactivity.

## Running Locally

### Requirements

- Java 21
- Maven or the included Maven Wrapper

### Configuration

Configure the environment variable:

`CLASSFLOW_LECTURER_PASSWORD`

Use a secure password of at least 12 characters.

### Start the Application

On macOS, when Java 21 is installed:

    JAVA_HOME=$(/usr/libexec/java_home -v 21) ./mvnw spring-boot:run

Alternatively, when Java 21 is already configured:

    ./mvnw spring-boot:run

Open:

http://localhost:8080/

Lecturer dashboard:

http://localhost:8080/lecturer.html

When testing locally on a smartphone, localhost
refers to the phone itself rather than the
development computer.

For smartphone demonstrations, use the
publicly deployed Render URL.

## Demonstration Workflow

The following workflow can be used for the
in-class demonstration.

1. Open the lecturer dashboard and log in.
2. Create a new class session.
3. Confirm that a unique session ID appears.
4. Start attendance registration.
5. Display the generated QR code.
6. Scan the QR code with a smartphone.
7. Enter an enrolled demo student ID.
8. Submit attendance registration.
9. Confirm that the student receives a success message.
10. View attendance records in the lecturer dashboard.
11. Export attendance records to CSV.
12. Attempt a duplicate registration and observe rejection.
13. Explain the 90-second window and temporary QR token.

A demonstration student is created automatically
when the application starts.

Demo student ID:

`000000000`

Demo course ID:

`OOP101`

Initial demonstration session:

`OOP101-LESSON1`

## Testing

The project uses automated JUnit tests and
manual end-to-end testing.

### Automated Testing

Existing automated tests cover attendance token
handling, student CSV import, duplicate enrollment,
invalid identifiers, invalid CSV headers, and
other import scenarios.

To run the automated test suite:

    ./mvnw clean test

### Manual Testing

The following scenarios have been tested:

- Lecturer authentication.
- Creating a new class session.
- Generating a QR code.
- Successful student attendance registration.
- Rejecting an expired QR token.
- Rejecting duplicate attendance.
- Displaying attendance records.
- Exporting attendance as CSV.
- Importing students from CSV.
- Detecting duplicate enrollments.
- Registering attendance in a newly created session.
- Accessing the deployed application from an iPhone.

Additional test cases and planned coverage are
documented in the testing strategy.

## UML Diagrams

### Implemented Class Diagram

![ClassFlow UML Class Diagram](docs/classflow_uml_class_diagram.png)

[Read the class diagram explanation](docs/CLASS_DIAGRAM.md)

### Attendance Sequence Diagram

![ClassFlow UML Sequence Diagram](docs/classflow_sequence_diagram.png)

[Read the sequence diagram explanation](docs/SEQUENCE_DIAGRAM.md)

The class diagram describes the implemented
domain objects, services, controllers, and
their relationships.

The sequence diagram describes the main
QR-based attendance registration workflow,
including successful and failed requests.

## Project Documentation

| Document | Description |
|---|---|
| [Scope of Work](docs/SOW.md) | Project scope, objectives, milestones, and deliverables |
| [SRS](docs/SRS.md) | Functional and non-functional requirements |
| [Use Cases](docs/USE_CASES.md) | Main actors, scenarios, and user stories |
| [Architecture](docs/ARCHITECTURE.md) | System components, responsibilities, and layers |
| [Class Diagram](docs/CLASS_DIAGRAM.md) | UML model of implemented classes |
| [Sequence Diagram](docs/SEQUENCE_DIAGRAM.md) | QR attendance registration interactions |
| [Testing Strategy](docs/TESTING_STRATEGY.md) | Automated, integration, and manual test planning |
| [Technical Tools Report](docs/TECHNICAL_TOOLS_REPORT.md) | Technology selection and experimentation |
| [Feedback and Polls Design](docs/FEEDBACK_POLLS_DESIGN.md) | Proposed student interaction features |
| [AI and LLM Design](docs/AI_LLM_DESIGN.md) | Proposed lecture summary and homework review systems |
| [Final Results and Conclusions](docs/FINAL_RESULTS.md) | Implementation results, testing outcomes, limitations, and conclusions |
## Object-Oriented Design Approach

The project applies:

- Encapsulation
- Single Responsibility Principle
- Separation of Concerns
- Constructor-based Dependency Injection
- Modularity
- KISS (Keep It Simple, Stupid)

The application separates domain models,
services, controllers, security configuration,
and user interfaces.

This structure supports testing and future
extension of the proposed features.

## Current Limitations

The current implementation has the following
limitations:

1. Student records, sessions, attendance records,
   and tokens are stored in memory.

2. Data is lost when the application restarts
   or the hosting instance is replaced.

3. The lecturer interface does not reload all
   previously created sessions after a page refresh.

4. Newly created sessions currently belong to
   the fixed demonstration course `OOP101`.

5. Sessions created by the demo are time-limited.
   New sessions currently have a two-hour duration.

6. QR codes can be forwarded to other people.
   Physical classroom proximity is not
   independently verified.

7. Student identity is not independently
   authenticated by a university system.

8. Expired tokens are rejected but are not
   automatically deleted from memory.

9. CSV import supports basic three-column
   comma-separated files.

10. Spreadsheet applications may interpret
    student IDs as numbers and remove
    leading zeros when opening CSV files.

11. The browser countdown may differ slightly
    from the server-enforced attendance deadline.

12. Comments, polls, AI summaries, and
    LLM homework review remain designed
    extensions rather than working features.

## Development Process

The project was developed iteratively.

An initial Node.js and Express prototype
was explored before selecting Java,
Spring Boot, and the final architecture.

AI-assisted development tools were used
to support implementation and design.

The resulting application was integrated,
tested, documented, and deployed using
GitHub, Docker, and Render.

## Conclusion

ClassFlow demonstrates an object-oriented
approach to classroom attendance management
with a working smartphone-accessible web app.

The prototype supports multiple class
sessions, QR-based attendance,
student enrollment verification,
duplicate prevention, attendance reports,
and CSV import/export.

The broader system design includes student
feedback, classroom polls, AI lecture
summarization, and LLM-assisted homework
analysis.

The project combines practical implementation
with software requirements, UML modeling,
testing, and architectural design.
