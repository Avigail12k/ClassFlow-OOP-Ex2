
# Technical Tools Evaluation Report
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This report evaluates the technologies and development tools
considered and used in the ClassFlow project.

The evaluation focuses on technical suitability,
ease of development, integration, security, testing,
deployment, and compatibility with the assignment's
object-oriented design requirements.

The report distinguishes practical experience from
design considerations.

### 2. Evaluation Criteria

The following criteria were used:

1. Ease of development and maintenance.
2. Support for object-oriented software design.
3. Compatibility with web browsers and smartphones.
4. Security and access-control capabilities.
5. Support for automated testing.
6. Ease of deployment and demonstration.
7. Availability of documentation and community support.
8. Suitability for the KISS principle.

### 3. Backend Technology Evaluation

#### 3.1 Node.js and Express

Node.js and Express were considered and initially
experimented with during the early development stage.

Advantages:
- Lightweight web server architecture.
- JavaScript can be used for both frontend and backend.
- Fast development of simple HTTP endpoints.
- Large package ecosystem.

Disadvantages:
- The project would require additional design decisions
  for authentication and application structure.
- JavaScript provides a different object-oriented
  development experience from Java.
- The final implementation would need to be reorganized
  around the course's Java-oriented OOP/OOD objectives.

Practical evaluation:
An initial Node.js development environment was prepared
in VS Code before the project moved to Spring Boot.

Decision:
Node.js and Express were not selected for the final
ClassFlow prototype.

#### 3.2 Java 21 and Spring Boot

Java 21 and Spring Boot were selected for the final
backend implementation.

Advantages:
- Strong support for object-oriented programming.
- Clear separation between models, services, and controllers.
- Constructor-based dependency injection.
- Integration with Spring Security.
- Support for automated testing using JUnit.
- Maven-based dependency and build management.

Disadvantages:
- More configuration than a minimal Express server.
- Application startup and build processes are relatively
  more complex.
- Dependency and environment configuration errors
  require troubleshooting.

Practical evaluation:
The ClassFlow application was implemented using Spring Boot.

The following capabilities were tested:
- Lecturer authentication.
- Attendance session management.
- QR-based student attendance registration.
- Attendance record retrieval.
- CSV attendance export.
- Student roster import.
- Duplicate enrollment detection.
- Automated test execution.
- Public deployment.

Decision:
Java and Spring Boot were selected because they support
a modular, object-oriented implementation that matches
the course's software design focus.

### 4. Frontend Technology Evaluation

#### HTML, CSS, and JavaScript

The application uses standard browser technologies for
its student and lecturer interfaces.

Advantages:
- No smartphone application installation is required.
- Supports desktop and mobile browsers.
- Simple integration with HTTP APIs.
- Suitable for a lightweight classroom demonstration.

Disadvantages:
- Browser compatibility requires testing.
- Client-side state must remain consistent with
  server-side state.
- Frontend validation cannot replace backend validation.

Practical evaluation:
The student interface was tested through QR-based access.

The lecturer interface was tested for attendance
management, CSV export, and student roster upload.

Decision:
A lightweight web frontend was selected instead
of developing native mobile applications.

### 5. Development Environment Evaluation

#### Visual Studio Code

VS Code was used during the early development phase.

Advantages:
- Lightweight development environment.
- Support for multiple programming languages.
- Integrated terminal and extensions.

Practical evaluation:
VS Code was used while preparing the initial
Node.js-based development environment.

#### IntelliJ IDEA

IntelliJ IDEA was used for the Java/Spring Boot project.

Advantages:
- Java code navigation and refactoring.
- Maven project integration.
- Support for JUnit tests.
- Integrated terminal and Git tools.

Practical evaluation:
IntelliJ was used to develop, modify, run,
and test the Java implementation.

Decision:
IntelliJ IDEA was selected as the main development
environment for the final project.

### 6. Build and Dependency Management

#### Maven

Maven manages project dependencies and builds.

Advantages:
- Standardized project structure.
- Reproducible build process.
- Test execution through Maven commands.
- Integration with Spring Boot.

Practical evaluation:
The following commands were used:

    ./mvnw test
    ./mvnw clean test
    ./mvnw spring-boot:run

Successful builds and test runs confirmed that
the project could be compiled and tested locally.

Decision:
Maven was retained as the project's build system.

### 7. Security Technology

#### Spring Security

Spring Security provides lecturer authentication
and access restrictions.

Implemented security mechanisms:
- A lecturer account with a configurable password.
- BCrypt password hashing.
- Role-based access control.
- CSRF protection.
- Protected lecturer management endpoints.

Practical evaluation:
Lecturer login and protected operations were
tested during development.

A password configuration issue was encountered
when the required environment variable was missing
or did not meet the minimum length requirement.

The issue was resolved by configuring the
environment variable correctly.

Limitations:
- Student identity is not independently authenticated.
- QR tokens do not prove physical classroom presence.
- A full security audit has not been performed.

Decision:
Spring Security was selected to provide established
authentication and authorization mechanisms.

### 8. Automated Testing

#### JUnit 5

JUnit 5 was selected for automated Java testing.

Practical evaluation:
Automated tests were implemented for:
- Attendance token behavior.
- Valid student CSV imports.
- Duplicate course enrollment handling.
- Invalid student identifiers.
- Invalid CSV headers.
- Empty CSV files.
- Enrollment of a student in multiple courses.

The Maven test command completed successfully.

Advantages:
- Repeatable validation of business rules.
- Early detection of regressions.
- Integration with the Maven build process.
- Support for testing individual service classes.

Limitations:
The existing tests do not cover every controller,
security scenario, or deployment condition.

Decision:
JUnit was selected as the primary automated
testing framework.

### 9. Version Control

#### Git and GitHub

Git and GitHub were used for source code management.

Advantages:
- Version history.
- Incremental development.
- Recovery of previous versions.
- Integration with deployment services.

Practical evaluation:
The project was committed and pushed to GitHub
throughout development.

The repository was also connected to the
deployment workflow.

Decision:
GitHub was selected as the project's central
source code repository.

### 10. Deployment Technology

#### Docker

Docker was used to package the application
for cloud deployment.

Practical evaluation:
A Dockerfile was created to build and run the
Spring Boot application using Java 21.

The deployment process successfully built
and started the application in the cloud.

#### Render

Render was selected for public web hosting.

Advantages:
- Public HTTPS address.
- Deployment from a GitHub repository.
- Environment-variable configuration.
- No local network or mobile hotspot required
  for students to reach the public website.

Practical evaluation:
The ClassFlow application was successfully
deployed and accessed through a public URL.

The public QR attendance workflow was tested
using a smartphone.

A manual deployment was also performed when
a repository update was not immediately reflected
in the live application.

Limitations:
- Service availability depends on the hosting platform.
- In-memory data may be lost when the application
  restarts or the service is redeployed.
- A persistent database has not yet been configured.

Decision:
Render was selected because it provides a practical
environment for demonstrating a web application
from ordinary smartphones.

### 11. CSV File Technology

CSV was selected for student roster import and
attendance report export.

Advantages:
- Simple text-based format.
- Compatibility with Excel and Numbers.
- Easy generation and parsing.
- Appropriate for a small demonstration system.

Practical evaluation:
- Student roster files were uploaded successfully.
- Invalid and duplicate records were detected.
- Attendance records were exported.
- Exported CSV files were opened in Numbers.

A spreadsheet formatting issue was observed:
leading zeros in student identifiers may be
hidden when spreadsheet software interprets
identifiers as numeric values.

Limitations:
- The current importer supports simple CSV files.
- Full CSV quoting rules are not implemented.
- Spreadsheet applications may automatically
  change data types.

Decision:
CSV was selected for the prototype because of its
simplicity and broad spreadsheet compatibility.

### 12. Technology Comparison Summary

| Technology | Evaluation | Decision |
|---|---|---|
| Node.js / Express | Experimented with during initial development | Not selected |
| Java 21 / Spring Boot | Implemented and tested | Selected |
| HTML / CSS / JavaScript | Implemented and tested | Selected |
| VS Code | Used during initial development | Initial tool |
| IntelliJ IDEA | Used for Java development | Selected IDE |
| Maven | Builds and tests completed | Selected |
| Spring Security | Authentication and access control implemented | Selected |
| JUnit 5 | Automated tests executed | Selected |
| Git / GitHub | Version control tested | Selected |
| Docker | Cloud application packaging tested through deployment | Selected |
| Render | Public deployment and smartphone access tested | Selected |
| CSV | Import and export tested | Selected |

### 13. Lessons Learned

The practical evaluation revealed several important
software engineering considerations.

First, selecting tools should consider the project's
design requirements rather than implementation speed alone.

Second, deploying a web application publicly can resolve
local network connectivity issues encountered during
smartphone-based demonstrations.

Third, automated tests help verify business logic,
but they must be combined with manual testing of
the full user workflow.

Fourth, environment configuration, access control,
and deployment are important aspects of software
engineering beyond writing application code.

Finally, the prototype demonstrates the importance
of documenting limitations and separating implemented
features from planned capabilities.

### 14. Conclusion

The technology evaluation supports the selection of
Java 21, Spring Boot, Spring Security, Maven, JUnit,
standard web technologies, Docker, GitHub, and Render
for the ClassFlow prototype.

These tools provide a practical balance between
object-oriented design, maintainability, testing,
security, and classroom demonstration requirements.

The final technology choices were informed by
practical development and testing experience,
not only theoretical comparison.
