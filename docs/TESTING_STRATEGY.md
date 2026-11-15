
# Testing Strategy and Test Plan
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This document defines the testing strategy for ClassFlow,
a web-based classroom management and teaching support system.

The strategy focuses on verifying functional requirements,
object-oriented classes, service interactions, security,
and end-to-end classroom workflows.

It distinguishes between tests already executed,
tests still required, and tests proposed for future features.

### 2. Testing Objectives

The main objectives are to:

- Verify that attendance registration works correctly.
- Prevent invalid or duplicate attendance records.
- Validate student registration and course enrollment.
- Verify CSV import and export.
- Check lecturer access restrictions.
- Confirm smartphone compatibility.
- Validate service behavior through automated tests.
- Identify limitations before the classroom demonstration.

### 3. Testing Levels

#### 3.1 Unit Testing

Unit tests verify individual classes and business rules
without requiring the full web application.

Framework: JUnit 5.

Examples:
- AttendanceTokenService
- StudentCsvImportService
- StudentRegistry
- AttendanceService
- ClassSession

#### 3.2 Integration Testing

Integration tests verify cooperation between components.

Examples:
- AttendanceController and AttendanceService.
- StudentImportController and StudentCsvImportService.
- Spring Security and lecturer-only endpoints.
- ClassSessionService and AttendanceTokenService.

#### 3.3 End-to-End Testing

End-to-end tests verify complete user workflows
through the web interface.

Examples:
- Lecturer opens attendance.
- Student scans QR code.
- Student submits attendance.
- Lecturer views the record.
- Lecturer exports attendance to CSV.

#### 3.4 Manual Usability Testing

Manual testing checks browser interactions,
interface clarity, and smartphone accessibility.

The demonstration was tested on a computer
and through smartphone-based QR access.

### 4. Test Environment

The project uses:

- Java 21.
- Spring Boot.
- Maven.
- JUnit 5.
- IntelliJ IDEA.
- Desktop web browser.
- Smartphone web browser.
- Render public deployment.

Automated tests can be executed using:

    ./mvnw test

A clean test run can be executed using:

    ./mvnw clean test

A successful build indicates that the existing
automated tests passed.

It does not prove that every application
requirement has been tested.

### 5. Implemented Automated Tests

The test suite currently contains 18 JUnit tests across
four test classes: 5 token tests, 6 CSV import tests,
6 attendance-service tests, and 1 application-context test.
The latest suite was reported as passing locally after
the AttendanceServiceTest was added.

#### 5.1 AttendanceTokenService Tests

The existing AttendanceTokenServiceTest
contains automated tests for attendance-token behavior.

Areas covered include token creation,
validation, and invalid-token handling.

Status: Implemented and executed successfully.

These tests exercise the token service directly.
More boundary and concurrency cases remain planned.

#### 5.2 StudentCsvImportService Tests

The StudentCsvImportServiceTest class contains
six automated tests:

| Test | Expected Result |
|---|---|
| Valid student import | Students are imported and enrolled |
| Duplicate enrollment | Existing enrollment is skipped |
| Invalid student ID | Invalid record is rejected |
| Invalid CSV header | Import throws an exception |
| Empty CSV file | Import throws an exception |
| Multiple courses | Same student can enroll in different courses |

Status: Implemented and passed locally.

#### 5.3 Application Context Test

The project includes a Spring Boot application
context test.

It verifies that the application context
can start with the required test configuration.

Status: Implemented and executed successfully.

#### 5.4 AttendanceService Tests

The AttendanceServiceTest class adds six automated tests:

| Test | Expected Result |
|---|---|
| Valid enrolled student | Attendance record is created once |
| Duplicate check-in | Second registration is rejected and record count remains one |
| Invalid student ID | Registration is rejected |
| Student not enrolled in course | Registration is rejected |
| Unknown session | Registration is rejected |
| Attendance window closed | Registration is rejected |

These are service-level unit tests using freshly created
StudentRegistry and ClassSessionService instances.
They do not exercise HTTP response handling or Spring Security.

Status: Implemented; latest local Maven test run reported successful.

### 6. Manual Tests Already Performed

| ID | Test Scenario | Observed Result |
|---|---|---|
| MT-01 | Lecturer login | Successful |
| MT-02 | Open attendance window | Successful |
| MT-03 | Generate QR code | Successful |
| MT-04 | Smartphone attendance access | Successful |
| MT-05 | Register demo student | Successful |
| MT-06 | Display attendance records | Successful |
| MT-07 | Export CSV file | Successful |
| MT-08 | Open CSV in Numbers | Successful |
| MT-09 | Import valid student CSV | Successful |
| MT-10 | Reimport same CSV | Duplicate enrollments skipped |
| MT-11 | Run public deployment | Successful |
| MT-12 | Create new session in lecturer dashboard | Successful |
| MT-13 | Check in from iPhone to newly created session | Successful |
| MT-14 | Export attendance for new session | New session ID observed in CSV |
| MT-15 | Submit expired QR token | Rejected with red error message |
| MT-16 | Attempt duplicate check-in | Rejected with red error message |

These results are based on manual observations
during prototype development.

They do not constitute a comprehensive
production acceptance test.

### 7. Planned Unit Tests by Class

#### 7.1 Student

Planned tests:
- Constructor stores identifier correctly.
- Constructor stores name correctly.
- Getter methods return expected values.

#### 7.2 StudentRegistry

Planned tests:
- Valid student registration.
- Duplicate student rejection.
- Enrollment in valid course.
- Enrollment of unknown student rejected.
- Enrollment lookup correctness.
- Retrieval of registered students.

#### 7.3 Attendance

Planned tests:
- Student ID is stored correctly.
- Session ID is stored correctly.
- Check-in timestamp is created.

#### 7.4 AttendanceService

**Implemented tests:**
- Valid attendance registration succeeds and record fields are verified.
- Invalid student ID is rejected.
- Unknown session is rejected.
- Unenrolled student is rejected.
- Closed attendance window is rejected.
- Duplicate attendance is rejected and only one record remains.

**Further planned tests:**
- Multiple sessions return only matching records.
- Attendance at the exact 90-second boundary.
- Concurrent check-in attempts.
- Student enrollment changing during a session.

#### 7.5 ClassSession

Planned tests:
- Attendance opens during an active session.
- Attendance cannot open outside the session period.
- Attendance closes correctly.
- Attendance expiration is enforced.
- Repeated opening is handled consistently.

#### 7.6 ClassSessionService

Planned tests:
- Session registration.
- Existing session retrieval.
- Unknown session handling.
- Attendance opening and closing.
- Correct session state reporting.

#### 7.7 AttendanceTokenService

Planned additional tests:
- Token expiry at the configured boundary.
- Token invalidation when attendance closes.
- Tokens for different sessions remain distinct.
- Invalid input handling.

#### 7.8 StudentCsvImportService

Planned additional tests:
- CSV with missing columns.
- CSV with extra columns.
- Empty student name.
- Empty course identifier.
- Duplicate ID associated with another name.
- Blank lines.
- UTF-8 BOM handling.
- Duplicate rows within the same file.
- Invalid encoding or malformed input.

### 8. Planned Controller and Security Tests

#### 8.1 AttendanceController

Verify:
- Valid check-in requests.
- Invalid or missing tokens.
- Duplicate registration responses.
- JSON attendance retrieval.
- CSV attendance export.
- Unauthorized access to lecturer reports.

#### 8.2 StudentImportController

Verify:
- Valid CSV upload.
- Empty upload rejection.
- Oversized upload rejection.
- Invalid CSV format rejection.
- Lecturer-only access.
- CSRF protection.

#### 8.3 ClassSessionController

Verify:
- Lecturer authorization.
- New session creation via POST /api/sessions/create.
- New session ID is unique and associated with course OOP101.
- Newly created session can open attendance.
- Session opening.
- Token generation.
- Invalid session handling.
- Requests after attendance expiration.

#### 8.4 SecurityConfig

Verify:
- Lecturer login succeeds with valid credentials.
- Invalid login credentials are rejected.
- Unauthenticated users cannot access lecturer endpoints.
- Public student check-in remains accessible.
- CSRF protection applies to state-changing operations.

### 9. Negative and Boundary Testing

Important cases include:

- Attendance submission after the 90-second deadline.
- Creating multiple sessions and confirming unique session IDs.
- Switching between sessions and verifying independent attendance lists.
- Browser refresh after creating a session (known session-list limitation).
- Attendance submission with an expired QR token.
- Repeated attendance attempts by the same student.
- Student not enrolled in the selected course.
- Invalid student identifier.
- Empty CSV upload.
- Invalid CSV column count.
- Duplicate student enrollment.
- Oversized upload.
- Server restart during a class session.
- Browser refresh during an active attendance window.

These cases should be evaluated before the final demo.

### 10. CSV Export Verification

The attendance export should be tested for:

- Empty attendance lists.
- A single attendance record.
- Multiple attendance records.
- Correct field order.
- Valid CSV formatting.
- Correct timestamp values.
- Spreadsheet compatibility.
- Preservation of leading zeros in student identifiers.
- Prevention of spreadsheet formula injection.

A known issue was observed when Numbers
displayed a zero-padded student identifier
as a numeric value.

This behavior must be considered when selecting
the final identifier and export format.

### 11. Security Testing

Security checks should cover:

- Authentication and authorization.
- CSRF handling.
- Input validation.
- Invalid attendance tokens.
- Unauthorized CSV import.
- Unauthorized attendance export.
- Potential CSV formula injection.
- Excessive request submissions.
- Access to student information.
- Expired-session behavior.

The project has not undergone a formal
penetration test.

### 12. Performance and Reliability Testing

The prototype should be evaluated under
a realistic classroom-sized workload.

Suggested checks:
- Multiple students submitting attendance.
- Concurrent duplicate attendance attempts.
- CSV import with many rows.
- Application behavior after restart.
- Public hosting startup and availability.

No formal load-testing benchmark has
been completed yet.

### 13. Planned Feedback and Poll Tests

The following tests are design proposals
for features not implemented in the prototype.

#### Feedback
- Submit valid feedback.
- Reject empty feedback.
- Reject excessive input length.
- Reject invalid course references.
- Restrict lecturer-only feedback retrieval.
- Safely display user-submitted text.

#### Polls
- Create a valid poll.
- Reject invalid poll options.
- Open and close voting.
- Accept a valid vote.
- Reject duplicate votes.
- Reject votes after closing.
- Calculate aggregated results correctly.
- Restrict poll management to lecturers.

### 14. Planned AI and LLM Tests

These tests apply to proposed AI components.

#### Lecture Summarization
- Valid recording request.
- Unsupported file format.
- Transcription failure.
- Summarization provider failure.
- Incomplete transcript.
- Unauthorized recording access.
- Lecturer review before publication.

#### Homework Review
- Valid submission.
- Invalid submission.
- LLM provider failure.
- Incorrect response format.
- Unauthorized comparison request.
- Privacy-sensitive comparison handling.
- Lecturer evaluation of generated feedback.

External providers should be replaced
with mocks during unit testing.

### 15. Defect Management

When a defect is discovered:

1. Record the observed behavior.
2. Identify steps to reproduce it.
3. Determine the affected requirement.
4. Investigate the responsible component.
5. Implement a correction.
6. Run relevant automated tests.
7. Repeat the manual scenario.
8. Commit the verified fix to GitHub.

The project already used this approach
during troubleshooting of application startup,
QR access, and CSV import behavior.

### 16. Acceptance and Exit Criteria

Before the classroom demonstration:

- The project builds successfully.
- All existing automated tests pass.
- The public application is accessible.
- Lecturer login works.
- Attendance can be opened.
- Lecturer can create a new session and record attendance against its ID.
- QR-based student registration works.
- Duplicate attendance is rejected.
- Attendance records can be viewed.
- CSV export works.
- Student roster import works.
- Invalid input is handled appropriately.
- Required design documentation is complete.
- UML diagrams match the implementation.
- Known limitations are documented.
- A ten-minute demonstration can be performed.

### 17. Test Traceability

| Requirement | Relevant Component | Test Status |
|---|---|---|
| FR-01 Student Registration | StudentRegistry | Planned unit tests |
| FR-02 Course Enrollment | StudentRegistry | Partially covered by import tests |
| FR-03 Roster Import | StudentCsvImportService | Automated tests passed |
| FR-04 Session Management | ClassSession, ClassSessionService, ClassSessionController | New-session manual test passed; automated tests planned |
| FR-05 QR Attendance | AttendanceTokenService | Automated and manual tests |
| FR-06 Attendance Validation | AttendanceService | Six automated service tests plus manual checks |
| FR-07 Duplicate Attendance | AttendanceService | Automated duplicate test passed; manual check passed |
| FR-08 Attendance Reporting | AttendanceController | Manual tests completed |
| FR-09 Attendance Export | AttendanceController | Manual tests completed |
| FR-10 Feedback | Proposed components | Design only |
| FR-11 Polls | Proposed components | Design only |
| FR-12 Lecture Summary | Proposed AI components | Design only |
| FR-13 Homework Review | Proposed LLM components | Design only |
| FR-14 Lecturer Authentication | SecurityConfig | Manual tests completed |

### 18. Conclusion

The ClassFlow testing strategy combines automated
unit tests, manual integration checks, end-to-end
workflow verification, and planned security testing.

The implemented tests provide initial confidence
in attendance registration, token behavior, and CSV import rules.

Additional controller, authentication, boundary, and load tests
are necessary before production use.

The strategy connects system requirements to
object-oriented classes and planned test cases,
supporting the assignment's design-oriented goals.
