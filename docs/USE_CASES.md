
# Use Cases and User Stories
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This document defines the main user stories and
use cases of the ClassFlow system.

It describes the interactions between students,
lecturers, and the application.

The document distinguishes between implemented
prototype features and planned system capabilities.

### 2. System Actors

#### Student

A student uses ClassFlow through a smartphone
browser to register attendance and, in the
proposed system, participate in classroom activities.

#### Lecturer

A lecturer uses ClassFlow to create class sessions,
manage attendance, import student rosters, access
reports, and, in the proposed system, manage classroom
interaction and AI-assisted teaching tools.

#### External AI Provider

An external service that may provide speech
transcription, lecture summarization, and
LLM-based homework analysis.

This actor is part of the proposed design only.

### 3. User Stories

| ID | Actor | User Story | Status |
|---|---|---|---|
| US-01 | Student | As a student, I want to register attendance using a QR code so that I can check in quickly. | Implemented |
| US-02 | Lecturer | As a lecturer, I want to open attendance for a limited time so that check-in occurs during class. | Implemented |
| US-03 | Lecturer | As a lecturer, I want to view attendance records so that I can see who registered. | Implemented |
| US-04 | Lecturer | As a lecturer, I want to export attendance to CSV so that I can use it in spreadsheet software. | Implemented |
| US-05 | Lecturer | As a lecturer, I want to import student rosters so that I do not need to enter students individually. | Implemented |
| US-06 | Student | As a student, I want to submit suggestions or comments so that I can communicate with my lecturer. | Planned |
| US-07 | Lecturer | As a lecturer, I want to review student feedback so that I can respond to classroom needs. | Planned |
| US-08 | Lecturer | As a lecturer, I want to create a short poll so that I can check student understanding. | Planned |
| US-09 | Student | As a student, I want to vote in a poll so that I can participate during the lesson. | Planned |
| US-10 | Lecturer | As a lecturer, I want an AI-generated lecture summary so that recorded lessons are easier to review. | Design only |
| US-11 | Student | As a student, I want an LLM-assisted homework review so that I can understand my mistakes. | Design only |
| US-12 | Lecturer | As a lecturer, I want aggregated comparisons of homework submissions so that I can identify common learning difficulties. | Design only |
| US-13 | Lecturer | As a lecturer, I want to create a new class session so that attendance can be recorded separately for each lesson. | Implemented |
| US-14 | Lecturer | As a lecturer, I want to select a class session so that I can view and export attendance for the correct lesson. | Implemented |

---

### 4. UC-01: Register Attendance

**Primary Actor:** Student

**Status:** Implemented

**Goal:** Register attendance for an active class session.

**Preconditions:**
- The class session exists.
- The lecturer has opened attendance registration.
- The student is registered and enrolled in the course.
- The student has a valid QR token.

**Main Success Flow:**

1. The lecturer displays the attendance QR code.
2. The student scans the QR code.
3. The student attendance page opens.
4. The student enters their identifier.
5. The student submits the attendance form.
6. The system validates the QR token.
7. The system validates the student identifier.
8. The system verifies the class session and enrollment.
9. The system checks that attendance remains open.
10. The system checks that no duplicate record exists.
11. The system creates an attendance record.
12. The student receives a success message.

**Alternative Flows:**

- Invalid or expired token: registration is rejected.
- Invalid student identifier: registration is rejected.
- Unknown class session: registration is rejected.
- Student not enrolled: registration is rejected.
- Attendance window closed: registration is rejected.
- Duplicate attendance: registration is rejected.

**Postconditions:**
- On success, one attendance record exists for
  the student and class session.
- On failure, no new attendance record is created.

### 5. UC-02: Open Attendance Session

**Primary Actor:** Lecturer

**Status:** Implemented

**Goal:** Allow students to register attendance
during a limited period.

**Preconditions:**
- The lecturer is authenticated.
- The class session exists and is active.
- The lecturer has selected the appropriate session.

**Main Success Flow:**

1. The lecturer opens the lecturer dashboard.
2. The lecturer selects a class session.
3. The lecturer clicks Start Attendance.
4. The system validates the class session.
5. The system opens a 90-second attendance window.
6. The system generates a temporary QR token.
7. The lecturer dashboard displays the QR code
   and a countdown.
8. The QR token is refreshed while attendance
   registration remains open.
9. The registration window expires.
10. The backend rejects attendance after expiration.

**Alternative Flows:**

- Unknown session: attendance cannot be opened.
- Session outside its active period: request rejected.
- Attendance already open: request rejected.
- Unauthorized request: access denied.

**Postconditions:**
- Attendance registration becomes unavailable
  after the configured deadline.

### 6. UC-03: View and Export Attendance

**Primary Actor:** Lecturer

**Status:** Implemented

**Goal:** Access class attendance records
and export them to a spreadsheet.

**Preconditions:**
- The lecturer is authenticated.
- A class session identifier is available.

**Main Success Flow:**

1. The lecturer opens the dashboard.
2. The lecturer selects a class session.
3. The lecturer selects View Attendance.
4. The system retrieves attendance records
   for the selected session.
5. The dashboard displays the records.
6. The lecturer selects Export to Excel (CSV).
7. The system generates a CSV report for
   the selected session.
8. The browser downloads the file.
9. The lecturer opens the report using
   spreadsheet software.

**Alternative Flows:**
- No attendance records: an empty list is displayed.
- Invalid session: the request should be handled safely.
- Unauthorized access: the request is rejected.
- Spreadsheet software may remove leading zeros
  when displaying student identifiers.

**Postconditions:**
- Attendance data remains unchanged.
- A CSV report is available for download.

### 7. UC-04: Import Student Roster

**Primary Actor:** Lecturer

**Status:** Implemented

**Goal:** Register multiple students
and course enrollments using CSV.

**Preconditions:**
- The lecturer is authenticated.
- A compatible CSV file is available.

**Main Success Flow:**

1. The lecturer opens the dashboard.
2. The lecturer selects a CSV file.
3. The lecturer clicks Import Students.
4. The browser submits the file.
5. The server validates basic file constraints.
6. StudentCsvImportService reads each record.
7. Student identifiers and required fields
   are validated.
8. StudentRegistry registers students and
   course enrollments.
9. Existing course enrollments are skipped.
10. The lecturer receives an import summary.

**Alternative Flows:**
- Empty file: rejected.
- Invalid header: rejected.
- Invalid record: skipped with an error.
- Duplicate enrollment: skipped.
- Oversized upload: rejected.
- Unauthorized request: rejected.

**Postconditions:**
- Valid new records are registered.
- Invalid or duplicate enrollments are not added.

---

### 8. UC-05: Submit Feedback

**Primary Actor:** Student

**Status:** Planned

**Goal:** Submit a comment, question,
or suggestion related to a course.

**Preconditions:**
- The student is eligible to access the course.
- The feedback feature is available.

**Main Success Flow:**

1. The student opens the feedback interface.
2. The student enters a comment or suggestion.
3. The student submits the feedback.
4. The system validates the content and course.
5. The system stores the feedback.
6. The student receives confirmation.
7. An authorized lecturer can review the feedback.

**Alternative Flows:**
- Empty content: rejected.
- Excessively long content: rejected.
- Invalid course: rejected.
- Unauthorized request: rejected.

### 9. UC-06: Create and Participate in Poll

**Primary Actors:** Lecturer and Student

**Status:** Planned

**Goal:** Conduct a simple multiple-choice
poll during a class session.

**Preconditions:**
- An authorized lecturer can create polls.
- Students are eligible to access the class poll.

**Main Success Flow:**

1. The lecturer creates a poll question.
2. The lecturer adds answer options.
3. The lecturer opens the poll.
4. The student opens the poll page.
5. The student selects an answer.
6. The system verifies voting eligibility.
7. The system records the vote.
8. The system prevents duplicate voting.
9. The lecturer views aggregated results.

**Alternative Flows:**
- Invalid poll definition: rejected.
- Closed poll: voting rejected.
- Invalid answer option: rejected.
- Duplicate vote: rejected.
- Unauthorized student: rejected.

---

### 10. UC-07: Generate Lecture Summary

**Primary Actor:** Lecturer

**Supporting Actor:** External AI Provider

**Status:** Design only

**Goal:** Generate a structured summary
of a recorded lecture.

**Preconditions:**
- The lecturer is authenticated.
- A supported recording is available.
- Appropriate permissions for recording
  processing have been obtained.

**Main Success Flow:**

1. The lecturer submits a lecture recording.
2. The system validates the recording.
3. The system extracts or accesses audio.
4. A transcription provider generates text.
5. A summarization provider analyzes the transcript.
6. The system creates a structured summary.
7. The lecturer reviews the generated output.
8. The summary is made available to
   authorized students after approval.

**Alternative Flows:**
- Unsupported recording: rejected.
- Transcription failure: processing fails safely.
- AI provider unavailable: status is reported.
- Inaccurate summary: lecturer requests correction.

**Postconditions:**
- An approved summary may be stored
  for authorized access.

### 11. UC-08: Review Homework Using an LLM

**Primary Actors:** Student and Lecturer

**Supporting Actor:** External AI Provider

**Status:** Design only

**Goal:** Provide educational feedback
on submitted homework.

**Preconditions:**
- A homework assignment and rubric exist.
- The submission is valid.
- The user has appropriate permissions.

**Main Success Flow:**

1. The student submits homework.
2. The system validates the submission.
3. The system retrieves the assignment rubric.
4. HomeworkReviewService prepares the review request.
5. An LLM analyzes the submitted work.
6. The system receives structured draft feedback.
7. The output is validated and reviewed as required.
8. Authorized users receive the feedback.

**Optional Comparison Flow:**

1. The system selects authorized submissions.
2. Identifiable information is minimized.
3. The system generates aggregated comparisons.
4. The lecturer reviews the results.
5. Authorized users receive suitable feedback.

**Alternative Flows:**
- Invalid submission: rejected.
- Unauthorized access: rejected.
- AI provider error: processing failure reported.
- Inaccurate feedback: flagged for human review.
- Privacy-sensitive comparison: restricted.

---

### 12. UC-09: Create and Select Class Session

**Primary Actor:** Lecturer

**Status:** Implemented

**Goal:** Create a new class session and manage
attendance separately for different lessons.

**Preconditions:**
- The lecturer is authenticated.
- The lecturer dashboard is accessible.

**Main Success Flow:**

1. The lecturer opens the lecturer dashboard.
2. The lecturer clicks Create New Session.
3. The browser sends a protected POST request
   to /api/sessions/create.
4. ClassSessionController generates a unique
   session identifier using UUID.
5. A new ClassSession object is created for
   the demonstration course OOP101.
6. The session receives a start time and
   an end time two hours later.
7. ClassSessionService stores the session
   in its in-memory session collection.
8. The backend returns the new session ID.
9. The lecturer dashboard adds the session
   to its selection dropdown.
10. The newly created session is selected.
11. The lecturer may open attendance for
    the selected session.
12. Attendance records, attendance viewing,
    and CSV export use the selected session ID.

**Alternative Flows:**

- Unauthorized request: access is denied.
- Session creation fails: an error is displayed.
- Session expires: attendance cannot be opened
  outside its active time range.
- Browser page refresh: dynamically created
  session options are not restored automatically.
- Server restart: in-memory sessions and
  attendance records are lost.

**Postconditions:**

- A new class session exists in server memory.
- The session has its own unique identifier.
- Attendance is initially closed.
- Attendance records are associated with
  the new session ID.
- Attendance registered for another session
  does not count as a duplicate for this session.

**Related Components:**

- Lecturer Web Page
- ClassSessionController
- ClassSessionService
- ClassSession
- AttendanceService
- AttendanceController

---

### 13. Requirements Traceability

| Use Case | Related SRS Requirements |
|---|---|
| UC-01 Register Attendance | FR-01, FR-02, FR-05, FR-06, FR-07 |
| UC-02 Open Attendance Session | FR-04, FR-05, FR-14, FR-15 |
| UC-03 View and Export Attendance | FR-08, FR-09, FR-14, FR-15 |
| UC-04 Import Student Roster | FR-01, FR-02, FR-03, FR-14 |
| UC-05 Submit Feedback | FR-10 |
| UC-06 Classroom Poll | FR-11 |
| UC-07 Lecture Summary | FR-12 |
| UC-08 Homework Review | FR-13 |
| UC-09 Create and Select Class Session | FR-04, FR-14, FR-15 |

### 14. Design Considerations

#### Simplicity

Students should complete common actions through
a small number of straightforward steps.

Lecturers can create a session and open attendance
using a small number of dashboard actions.

#### Security

Lecturer operations must require authentication.
Student access rules must be enforced independently
of frontend controls.

#### Privacy

Sensitive student information must not be exposed
to unauthorized users.

The current demonstration uses synthetic student IDs.

#### Reliability

Invalid operations must not create inconsistent records.

Attendance registration for a session must not affect
attendance records associated with another session.

#### Maintainability

The implementation should follow separation
of concerns between interfaces, controllers,
services, and domain models.

#### Session Lifecycle

Each class meeting has its own session ID.

The attendance window lasts 90 seconds.

QR tokens expire after 30 seconds.

New demonstration sessions are active for two hours.

Session data is stored in memory and is not persistent.

#### Transparency

The project must clearly distinguish between
implemented functionality and proposed designs.

### 15. Conclusion

The use cases describe the core user interactions
of the ClassFlow teaching system.

The working prototype demonstrates:
- Class session creation and selection.
- QR-based attendance registration.
- Lecturer attendance reporting.
- CSV attendance export.
- Student roster import.
- Duplicate attendance prevention.

The broader design covers classroom feedback,
polling, lecture summarization, and LLM-based
homework review.

Together, these use cases provide a foundation
for requirements validation, object-oriented
design, UML modeling, and testing.
