
# Feedback and Classroom Polls Design
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This document describes the proposed design of two
classroom interaction features in ClassFlow:

1. Student comments and suggestions.
2. Simple classroom polls.

These features are included in the assignment
requirements but are not implemented in the
current working prototype.

The design follows the KISS principle and
object-oriented software design practices.

### 2. Design Objectives

- Allow students to share feedback during or after lessons.
- Allow lecturers to review classroom feedback.
- Allow lecturers to create short polls.
- Allow students to participate using smartphones.
- Provide clear and simple poll results.
- Separate user interfaces, business logic,
  and data models.
- Apply appropriate validation and access control.

---

## Part A: Student Feedback

### 3. Feature Description

Students should be able to submit comments,
questions, or suggestions related to their course.

Feedback may be submitted during a lecture
or after a class session.

Lecturers should be able to review feedback
through their dashboard.

### 4. Proposed Functional Requirements

#### FB-01: Submit Feedback
The system shall allow a student to submit
a comment or suggestion for a valid course
or class session.

#### FB-02: Validate Feedback
The system shall reject empty feedback
and submissions exceeding a defined length limit.

#### FB-03: Store Feedback
The system shall store feedback records
with their associated course or session
and submission timestamp.

#### FB-04: View Feedback
Authenticated lecturers shall be able to view
feedback associated with their courses.

#### FB-05: Feedback Availability
The system shall support submissions during
and after class sessions, subject to
course access rules.

### 5. Proposed Domain Model

#### Feedback

Fields:
- feedbackId: String
- courseId: String
- sessionId: String
- studentId: String
- content: String
- submittedAt: LocalDateTime
- status: FeedbackStatus

The student identifier should only be stored
when required by the chosen feedback policy.

#### FeedbackStatus

Possible values:
- NEW
- REVIEWED
- ARCHIVED

### 6. Proposed Components

#### FeedbackController

Responsibilities:
- Receive feedback submissions.
- Validate request structure.
- Return submission results.
- Provide lecturer-only feedback retrieval.

#### FeedbackService

Responsibilities:
- Validate feedback content.
- Verify course and session references.
- Enforce submission policies.
- Store feedback.
- Retrieve feedback for authorized lecturers.

#### FeedbackRepository

Responsibilities:
- Save feedback records.
- Retrieve feedback by course or session.
- Support persistent storage.

The initial demonstration may use an
in-memory repository implementation.

### 7. Proposed API Endpoints

    POST /api/feedback
    GET /api/feedback/course/{courseId}

POST is intended for authorized students.

GET is intended for authenticated lecturers
authorized to access the relevant course.

These endpoints are proposed and not
implemented in the current prototype.

### 8. Feedback Use Case

#### UC-FB-01: Submit a Comment

Actor: Student

Preconditions:
- The student can access the relevant course.
- The feedback feature is available.

Main Flow:
1. The student opens the feedback form.
2. The student enters a comment or suggestion.
3. The student submits the form.
4. The system validates the content and course.
5. The system stores the feedback.
6. The student receives confirmation.

Alternative Flows:
- Empty content: submission rejected.
- Excessively long content: submission rejected.
- Invalid course reference: submission rejected.
- Unauthorized request: submission rejected.

### 9. Feedback Privacy and Security

- Lecturer access must be authenticated.
- Course-specific authorization must be enforced.
- Student identities should not be exposed unnecessarily.
- Feedback content must be treated as untrusted input.
- The interface must prevent script injection.
- Submission limits should reduce spam.
- The system should define data retention rules.
- Anonymous feedback requires a documented policy.

---

## Part B: Classroom Polls

### 10. Feature Description

Lecturers should be able to create short
multiple-choice polls during a class session.

Students should be able to vote using
their smartphone browsers.

The lecturer should see aggregated results.

### 11. Proposed Functional Requirements

#### PL-01: Create Poll
An authenticated lecturer shall be able
to create a poll for a class session.

#### PL-02: Poll Options
Each poll shall contain a question and
at least two answer options.

#### PL-03: Open and Close Poll
The lecturer shall be able to open
and close voting.

#### PL-04: Submit Vote
An eligible student shall be able to
submit one response to an open poll.

#### PL-05: Duplicate Vote Prevention
The system shall prevent multiple votes
from the same eligible student
for the same poll.

#### PL-06: Poll Results
The lecturer shall be able to view
aggregated votes by answer option.

#### PL-07: Invalid Vote Handling
The system shall reject votes for
closed polls or invalid answer options.

### 12. Proposed Domain Models

#### Poll

Fields:
- pollId: String
- courseId: String
- sessionId: String
- question: String
- status: PollStatus
- createdAt: LocalDateTime

#### PollOption

Fields:
- optionId: String
- pollId: String
- optionText: String

#### PollResponse

Fields:
- responseId: String
- pollId: String
- optionId: String
- studentId: String
- submittedAt: LocalDateTime

#### PollStatus

Possible values:
- DRAFT
- OPEN
- CLOSED

### 13. Proposed Components

#### PollController

Responsibilities:
- Receive poll creation requests.
- Handle poll opening and closing.
- Receive student votes.
- Return aggregated results.

#### PollService

Responsibilities:
- Validate polls and answer options.
- Manage poll state.
- Verify voting eligibility.
- Prevent duplicate votes.
- Count votes.
- Provide aggregated results.

#### PollRepository

Responsibilities:
- Store polls and options.
- Store poll responses.
- Retrieve polls by session.
- Support persistent storage.

### 14. Proposed API Endpoints

    POST /api/polls
    POST /api/polls/{pollId}/open
    POST /api/polls/{pollId}/close
    GET /api/polls/{pollId}
    POST /api/polls/{pollId}/vote
    GET /api/polls/{pollId}/results

Poll creation, management, and full results
are lecturer-only operations.

Voting requires appropriate student eligibility
verification.

These endpoints are proposed and
not yet implemented.

### 15. Poll Use Case

#### UC-PL-01: Participate in a Poll

Actors: Lecturer, Student

Preconditions:
- A poll exists for the class session.
- Voting is currently open.
- The student is eligible to participate.

Main Flow:
1. The lecturer creates a poll.
2. The lecturer opens voting.
3. The student opens the poll page.
4. The student selects an answer.
5. The system validates the submission.
6. The vote is recorded.
7. The lecturer views aggregated results.

Alternative Flows:
- Poll closed: vote rejected.
- Invalid option: vote rejected.
- Duplicate vote: vote rejected.
- Unauthorized student: vote rejected.

### 16. Poll Security and Privacy

- Only authorized lecturers can create and manage polls.
- Students must not be able to modify poll definitions.
- Voting rules must be enforced by the backend.
- Poll responses must be protected from unauthorized access.
- The lecturer should primarily see aggregated results.
- Student identity should not be disclosed in public results.
- Inputs must be validated and safely rendered.
- Rate limiting should reduce automated abuse.

---

## Part C: Shared Design

### 17. Architecture

Both features follow a layered architecture:

Presentation Layer
-> Controller Layer
-> Service Layer
-> Repository Layer

Feedback uses:
- FeedbackController
- FeedbackService
- FeedbackRepository
- Feedback

Polling uses:
- PollController
- PollService
- PollRepository
- Poll
- PollOption
- PollResponse

The planned components remain separate
from the current attendance logic.

### 18. Integration with ClassFlow

The student interface would include:
- A feedback submission form.
- A list of currently open polls.
- A simple voting interface.

The lecturer interface would include:
- A feedback review section.
- Poll creation controls.
- Poll opening and closing controls.
- Aggregated poll results.

The implementation should reuse existing
Spring Security configuration where appropriate.

Student eligibility must be verified
independently of the QR attendance token.

### 19. Testing Strategy

#### Feedback Tests

- Successful valid feedback submission.
- Empty feedback rejection.
- Excessive length rejection.
- Invalid course rejection.
- Lecturer-only retrieval.
- Unauthorized access rejection.
- HTML/script input safely displayed.

#### Poll Tests

- Successful poll creation.
- Rejection of polls with fewer than two options.
- Successful voting on an open poll.
- Rejection of voting on a closed poll.
- Duplicate voting prevention.
- Invalid option rejection.
- Correct aggregated vote counting.
- Unauthorized poll management rejection.

### 20. Non-Functional Requirements

#### Usability
Student actions should require only a few
simple interactions on a smartphone.

#### Security
Management operations must require
appropriate lecturer authorization.

#### Privacy
Student information should be minimized
and access-controlled.

#### Reliability
Invalid submissions must not modify
stored feedback or polling results.

#### Maintainability
Controllers and services should have
clearly separated responsibilities.

#### Performance
The design should support classroom-sized
groups without unnecessary processing overhead.

### 21. Current Prototype Status

The current ClassFlow application implements:

- Student roster management.
- QR attendance registration.
- Attendance validation.
- Attendance viewing and CSV export.
- Lecturer authentication.

Feedback submission and classroom polling
remain proposed features.

No feedback or polling controllers, services,
repositories, or user interfaces have been
implemented yet.

### 22. Conclusion

The proposed feedback and polling features
extend ClassFlow beyond attendance management
while preserving a simple classroom experience.

Their modular design supports future implementation,
testing, security, and integration with the
existing web application.
