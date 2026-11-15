# ClassFlow-OOP-Ex2

## Project Overview

ClassFlow is a web-based classroom management and teaching support system developed for Assignment 2 of the Introduction to Software Engineering (OOP/OOD) course.

The project combines a working web demonstration with object-oriented software design, requirements analysis, testing, and planned AI-assisted educational features.

## Problem Definition

Existing teaching tools are often fragmented and inconvenient for everyday classroom activities.

Lecturers need an accessible system to manage attendance, collect student feedback, conduct polls, and support learning activities.

Students need a simple smartphone-friendly interface without installing a separate application.

## Project Goals

- Simplify classroom attendance tracking.
- Provide attendance reports that can be exported to spreadsheets.
- Support real-time and offline student comments and suggestions.
- Support simple classroom polls.
- Design AI-assisted lecture video summarization.
- Design LLM-based homework review and comparison.
- Apply object-oriented software design principles.

## Project Scope

ClassFlow focuses on designing an end-to-end teaching platform and implementing a working web demonstration.

The implemented demonstration currently focuses on attendance management and student roster import.

Additional classroom interaction features and AI-assisted capabilities are part of the planned system design.

Direct integration with Moodle, Zoom, Google Classroom, and university information systems is outside the project scope.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Web application framework |
| Spring Security | Lecturer authentication and access control |
| HTML, CSS, JavaScript | Web-based user interfaces |
| Maven | Build and dependency management |
| JUnit 5 | Automated testing |
| Git and GitHub | Version control |
| Docker | Application packaging and deployment |
| Render | Public hosting |
| CSV | Student import and attendance export |

## Implemented Features

### Attendance Management

- Lecturer-controlled attendance sessions.
- QR-code-based student check-in.
- 90-second attendance window.
- Short-lived attendance tokens.
- Student enrollment validation.
- Duplicate attendance prevention.
- Lecturer attendance table.
- Attendance export to CSV.

### Student Management

- Student registration and course enrollment.
- CSV-based student roster import.
- Validation of student identifiers.
- Duplicate enrollment detection.
- Import error reporting.

### Security

- Password-protected lecturer account.
- Role-based authorization for lecturer operations.
- CSRF protection for relevant requests.
- Password hashing using BCrypt.

## Planned Features

- Student comments and suggestions.
- Classroom polls and voting.
- ML-based lecture video summarization.
- LLM-based homework evaluation and comparison.
- Additional automated tests and architectural improvements.

## Running the Application Locally

Requirements:

- Java 21
- Maven or the included Maven Wrapper

Set the `CLASSFLOW_LECTURER_PASSWORD` environment variable to a secure password of at least 12 characters.

Run the application from the project directory:

```bash
./mvnw spring-boot:run
```

Open the application at:

http://localhost:8080

The lecturer username is `lecturer`. The password is configured using the environment variable.

## Live Demo

The publicly deployed application is available at:

https://classflow-oop-ex2.onrender.com

Student and lecturer interfaces are accessible through the website.

## Testing Strategy

The project uses JUnit tests and manual end-to-end testing.

Automated tests include:

- Attendance token functionality.
- Successful student CSV import.
- Duplicate enrollment prevention.
- Invalid student identifier rejection.
- Invalid CSV header rejection.
- Empty file rejection.
- Enrollment of a student in multiple courses.

Run the automated tests using:

```bash
./mvnw test
```

Manual tests have covered lecturer login, QR attendance registration, attendance viewing, CSV export, and student CSV import.

## Current Limitations

- Student and attendance records are currently stored in memory and may be lost when the application restarts.
- The demonstration does not provide persistent database storage.
- Student identity is not independently verified through institutional authentication.
- A QR code alone does not guarantee the student's physical presence in the classroom.
- Student CSV import supports a simple three-column format and does not yet implement full CSV quoting rules.
- AI-assisted features are planned and have not been integrated into the working demonstration.

## Design Approach

The project follows object-oriented design principles, separation of concerns, and the KISS (Keep It Simple, Stupid) approach.

The backend separates data models, business services, HTTP controllers, security configuration, and user interfaces.

The project also uses AI-assisted development tools alongside manual implementation, integration, and testing.

## Project Documentation

The assignment documentation is intended to include:

- Scope of Work (SoW)
- Software Requirements Specification (SRS)
- Main Use Cases and User Stories
- Software Component Design
- UML Class Diagrams
- UML Sequence Diagrams
- Testing Strategy
- Technical Tools Evaluation Report
- Final Results and Conclusions

Documentation completeness will be verified before final submission.

## Conclusion

ClassFlow demonstrates a smartphone-accessible classroom attendance workflow, including student registration, QR-based check-in, lecturer reporting, and CSV export.

The broader design aims to extend the platform with classroom interaction and AI-assisted educational tools while maintaining simplicity, modularity, and testability.
