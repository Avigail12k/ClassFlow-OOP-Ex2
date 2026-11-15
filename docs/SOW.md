# Statement of Work (SoW)
## ClassFlow — Web-Based Teaching Tool

### 1. Project Overview
ClassFlow is a web-based teaching tool designed to improve classroom management and interaction between students and lecturers.

The project is developed as part of Assignment 2 in the Introduction to Software Engineering (OOP/OOD) course.

The primary focus is software design, supported by a functional web application demonstration.

### 2. Project Objectives
- Design a simple, smartphone-accessible teaching application.
- Enable student attendance registration and attendance data export.
- Support student comments and suggestions.
- Allow lecturers to create classroom polls.
- Design AI-assisted lecture video summarization.
- Design LLM-based homework reviews and comparisons.
- Apply object-oriented software design principles.

### 3. Project Scope

**In Scope:**
- Student and lecturer interfaces.
- Attendance management and spreadsheet export.
- Classroom comments and suggestions.
- Classroom polls.
- Design of AI-assisted lecture summarization and homework review features.
- Software requirements and architecture documentation.
- UML class and sequence diagrams.
- Testing strategy and a working web demonstration.

**Out of Scope:**
- Direct integration with Moodle, Zoom, Google Meet, or university information systems.
- Development of native iOS or Android applications.
- Training a machine learning model from scratch.

### 4. Main Deliverables
1. GitHub repository and README.
2. Technical tools evaluation report.
3. Statement of Work (SoW).
4. Software Requirements Specification (SRS).
5. Use cases and user stories.
6. Software component architecture.
7. UML class and sequence diagrams.
8. Testing strategy and test results.
9. Functional web application demo.
10. Ten-minute classroom demonstration.
11. Final project summary.

### 5. Development Approach
The project will use an incremental development approach.

The first implementation priority is attendance tracking and spreadsheet export, followed by student feedback and classroom polling.

AI-assisted features will be designed and evaluated, with implementation depending on the selected tools and technical feasibility.

The implementation may use AI-assisted coding and existing software components.

### 6. Success Criteria
- The web application can be opened from a smartphone.
- A student can register attendance for a class session.
- A lecturer can view attendance records and export them.
- The demonstrated features operate correctly.
- The system design is documented and consistent with the implementation.
- A working demonstration can be presented within ten minutes.

### 7. Constraints and Assumptions
- The application should follow the KISS principle.
- The project is intended for classroom demonstration.
- No direct integration with university systems is required.
- Only technically feasible functionality should be included in the implemented demonstration.
- The implementation scope may be refined after evaluating development tools.

### 8. Expected Outcome
The expected outcome is a documented, object-oriented design for a classroom teaching application, accompanied by a working web-based prototype demonstrating its core functionality.

### 9. Project Milestones

1. Requirements analysis and project scope definition.
2. Technology evaluation and architecture design.
3. Attendance management prototype development.
4. Student roster management and CSV integration.
5. Classroom feedback and polling feature design.
6. AI and LLM feature architecture design.
7. UML diagrams, testing, and documentation.
8. Final verification and classroom demonstration.

### 10. Risks and Mitigation

| Risk | Mitigation |
|---|---|
| Internet connection failure | Test the application before the demonstration and prepare screenshots as backup. |
| Unauthorized attendance registration | Use short-lived QR tokens, server-side validation, and document the limitations of QR-based presence verification. |
| Duplicate student registration | Validate student identifiers and detect existing course enrollments. |
| Data loss after server restart | Use persistent storage in a future implementation or explicitly limit the current system to demonstration use. |
| AI integration complexity | Define modular interfaces and present feasible designs without requiring full AI integration. |

### 11. Acceptance Criteria

The project will be considered ready for demonstration when:

- The web application is accessible from a smartphone.
- A lecturer can open an attendance session.
- An enrolled student can register attendance using a valid QR code.
- Duplicate attendance registration is rejected.
- The lecturer can view and export attendance records.
- Student roster CSV import works with valid input.
- Invalid student data is handled appropriately.
- Automated tests pass.
- The required design documents and UML diagrams are completed.
- The demonstration can be performed within ten minutes.
