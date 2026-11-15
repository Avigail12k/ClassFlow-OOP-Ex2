
# AI and LLM Feature Design
## ClassFlow — Web-Based Teaching Tool

### 1. Purpose

This document describes the proposed architecture for
two AI-assisted educational capabilities in ClassFlow:

1. Automatic summarization of recorded lectures.
2. LLM-based homework review and comparison.

Both capabilities are part of the system design.
They are not implemented in the current prototype.

The proposed solution uses existing AI services through
replaceable interfaces rather than developing or training
machine learning models from scratch.

### 2. Design Goals

The design aims to:

- Support lecturers and students with educational AI tools.
- Keep AI functionality separate from core attendance logic.
- Use modular, object-oriented components.
- Protect student privacy and academic information.
- Allow different AI providers to be used in the future.
- Provide understandable and verifiable results.
- Follow the KISS principle.

---

## Part A: AI Lecture Summarization

### 3. Feature Overview

The lecture summarization feature would allow a lecturer
to submit a recording of a class session.

The system would process the recording and produce
an organized summary of the lecture.

The summary could include:

- Main topics.
- Important concepts.
- Key explanations.
- Questions discussed during the lecture.
- A concise overall summary.

This feature could help students review lecture material
and help lecturers prepare learning resources.

### 4. Proposed Workflow

1. The lecturer signs in to ClassFlow.
2. The lecturer selects a course and class session.
3. The lecturer uploads a recording or supplies an
   authorized recording reference.
4. The system validates the submitted recording.
5. An audio-processing component extracts or receives audio.
6. A speech-to-text service generates a transcript.
7. An AI summarization service analyzes the transcript.
8. The system generates a structured lecture summary.
9. The lecturer reviews the generated content.
10. After approval, authorized students can view the summary.

The proposed workflow does not require direct integration
with Zoom, Moodle, or Google Classroom.

### 5. Proposed Components

#### LectureSummaryController

Responsibilities:
- Accept lecture summarization requests.
- Check lecturer authorization.
- Validate input references.
- Return processing status and available summaries.

#### LectureSummaryService

Responsibilities:
- Coordinate the lecture-processing workflow.
- Request transcription.
- Request summarization.
- Store processing results through a repository interface.
- Handle processing failures.

#### AudioExtractionService

Responsibilities:
- Convert supported lecture recordings into an audio
  format accepted by the transcription provider.

#### TranscriptionProvider

A proposed interface:

    transcribe(audioReference): Transcript

An implementation would communicate with an external
speech-to-text provider.

#### SummarizationProvider

A proposed interface:

    summarize(transcript): LectureSummary

An implementation would communicate with a supported
AI summarization provider.

#### LectureSummaryRepository

Responsibilities:
- Store generated summaries.
- Retrieve summaries by lecture or course.
- Support persistent storage.

### 6. Proposed Data Models

#### LectureRecording

Fields:
- recordingId
- courseId
- sessionId
- storageReference
- uploadTime
- processingStatus

#### Transcript

Fields:
- transcriptId
- recordingId
- transcriptText
- language
- createdAt

#### LectureSummary

Fields:
- summaryId
- recordingId
- mainTopics
- keyConcepts
- summaryText
- reviewStatus
- generatedAt

### 7. Example Interfaces

Proposed HTTP endpoints:

    POST /api/lectures/summaries
    GET /api/lectures/summaries/{summaryId}
    GET /api/lectures/summaries/{summaryId}/status

These endpoints are design proposals and are not
available in the working ClassFlow prototype.

### 8. Failure and Edge Cases

The system should handle:

- Unsupported recording formats.
- Invalid or missing recordings.
- Excessively large files.
- Failed audio extraction.
- Failed transcription.
- AI provider unavailability.
- Long-running requests.
- Incorrect or incomplete AI summaries.

A failed request should not produce an approved summary.

### 9. Privacy and Quality Controls

- Only authorized lecturers may upload recordings.
- Recording processing requires an appropriate legal basis
  and any necessary participant permissions.
- Access to recordings and transcripts must be restricted.
- AI provider data-processing terms must be evaluated.
- Sensitive student information should be minimized.
- Generated content must be labeled as AI-generated.
- The lecturer should review the summary before publication.
- Original recordings and transcripts should follow
  an explicit retention and deletion policy.

---

## Part B: LLM-Based Homework Review

### 10. Feature Overview

The homework review feature would use a large language
model to analyze student submissions.

The goal is to provide educational feedback and help
students understand possible errors or improvements.

Potential feedback includes:

- Explanation of mistakes.
- Suggestions for improvement.
- Comparison with the assignment rubric.
- Identification of missing requirements.
- Guidance for further learning.

The feature would not automatically replace the
lecturer's academic judgment.

### 11. Proposed Workflow

1. The lecturer creates an assignment and its rubric.
2. A student submits homework through ClassFlow.
3. The system validates submission type and permissions.
4. The submission is prepared for analysis.
5. HomeworkReviewService requests feedback from an LLM.
6. The LLM returns structured draft feedback.
7. The system checks response format and completeness.
8. The lecturer reviews or approves feedback where required.
9. The student receives authorized feedback.

For comparisons between submissions:

10. The system selects authorized submissions.
11. Student identifiers are removed or pseudonymized
    where possible.
12. The system produces an aggregated comparison.
13. The results are checked for privacy and accuracy.
14. Only authorized users receive the comparison.

### 12. Proposed Components

#### HomeworkReviewController

Responsibilities:
- Receive homework review requests.
- Validate the current user's permissions.
- Return feedback and review status.

#### HomeworkReviewService

Responsibilities:
- Coordinate submission validation.
- Retrieve assignment rubrics.
- Prepare requests for the language model.
- Process generated feedback.
- Save review results through a repository interface.

#### LlmProvider

A proposed interface:

    review(submission, rubric): ReviewResult

The provider implementation would call an external LLM
through an authenticated API.

#### SubmissionComparisonService

Responsibilities:
- Select submissions for comparison.
- Prevent unauthorized disclosure of student work.
- Generate aggregated comparison information.
- Avoid exposing other students' identifiable submissions.

#### HomeworkRepository

Responsibilities:
- Store homework submissions.
- Retrieve submissions by student and assignment.
- Enforce access-control requirements.

### 13. Proposed Data Models

#### HomeworkAssignment

Fields:
- assignmentId
- courseId
- title
- instructions
- rubric

#### HomeworkSubmission

Fields:
- submissionId
- assignmentId
- studentId
- contentReference
- submittedAt

#### HomeworkReview

Fields:
- reviewId
- submissionId
- feedback
- suggestedImprovements
- reviewStatus
- generatedAt

#### ComparisonReport

Fields:
- comparisonId
- assignmentId
- aggregatedFindings
- commonMistakes
- generatedAt

### 14. Example Interfaces

Proposed HTTP endpoints:

    POST /api/homework/submissions
    POST /api/homework/reviews
    GET /api/homework/reviews/{reviewId}
    GET /api/homework/comparisons/{assignmentId}

These endpoints are design proposals, not implemented
features.

### 15. AI Review Risks

#### Incorrect Feedback

An LLM may generate incorrect explanations or
misunderstand an assignment.

Mitigation:
- Include the assignment instructions and rubric.
- Request structured feedback.
- Allow lecturer review.
- Avoid automatic final grading.

#### Privacy Leakage

A comparison may reveal details about another
student's submission.

Mitigation:
- Restrict comparison access.
- Prefer anonymized, aggregated findings.
- Avoid displaying another student's raw submission.

#### Academic Integrity

AI-generated feedback could become a replacement
for independent student work.

Mitigation:
- Provide explanations and improvement guidance.
- Avoid automatically rewriting complete submissions.
- Follow the institution's academic integrity policies.

#### Prompt Injection

A submitted document may contain instructions
intended to manipulate the language model.

Mitigation:
- Treat homework content as untrusted input.
- Keep system instructions separate from submissions.
- Validate generated outputs.
- Require authorization independently of AI responses.

---

## Part C: Shared Architecture

### 16. Architectural Principles

The AI components should remain separate from the
existing attendance management system.

The proposed design uses:

- Controllers for HTTP request handling.
- Services for business workflows.
- Provider interfaces for external AI services.
- Repository interfaces for data persistence.
- Domain models for educational information.

Using provider interfaces makes it possible to replace
an external AI service without changing the rest of
the application.

### 17. Proposed Dependencies

LectureSummaryController
-> LectureSummaryService
-> TranscriptionProvider
-> SummarizationProvider
-> LectureSummaryRepository

HomeworkReviewController
-> HomeworkReviewService
-> LlmProvider
-> HomeworkRepository

HomeworkReviewService
-> SubmissionComparisonService

These are planned relationships, not existing Java
dependencies in the prototype.

### 18. Testing Strategy

#### Unit Tests

Test service behavior using mock AI providers:

- Valid lecture processing request.
- Invalid recording input.
- Transcription provider failure.
- Summarization provider failure.
- Successful homework review.
- Invalid homework submission.
- Unauthorized comparison attempt.
- Invalid or incomplete AI output.

#### Integration Tests

Test:
- Request validation.
- Repository operations.
- Authorization rules.
- Provider response handling.
- Failure and retry behavior.

#### Quality Evaluation

Evaluate generated summaries against lecturer-approved
reference summaries.

Evaluate homework feedback using sample assignments
and lecturer-reviewed expected findings.

Do not use output fluency alone as evidence of accuracy.

### 19. Non-Functional Requirements

#### Security
All AI-related operations must enforce authentication
and role-based authorization.

#### Privacy
Student submissions and lecture recordings must follow
institutional privacy and data-handling requirements.

#### Reliability
External AI failures must not damage existing data
or affect the attendance subsystem.

#### Scalability
Long-running AI operations should use asynchronous
processing and status tracking.

#### Maintainability
AI providers should be replaceable through interfaces.

#### Explainability
AI-generated feedback should include understandable
reasoning and, where practical, references to
relevant lecture content or assignment rubrics.

### 20. Implementation Feasibility

The proposed architecture is technically feasible
using existing speech-to-text services and LLM APIs.

A production implementation would additionally require:

- Selection and evaluation of AI service providers.
- Secure storage for recordings and homework.
- Data retention and deletion policies.
- Appropriate user consent or authorization.
- API credentials and usage-cost management.
- Background processing for long-running tasks.
- Output validation and human review.

No AI integration, provider performance benchmark,
or cost evaluation has been implemented in the
current ClassFlow prototype.

### 21. Current Prototype Status

The implemented prototype currently provides:

- Lecturer authentication.
- Student course enrollment.
- CSV roster import.
- QR-based attendance.
- Attendance reporting and CSV export.

The lecture summarization and homework review
components described here are design proposals only.

### 22. Conclusion

ClassFlow's proposed AI architecture extends the
teaching platform without coupling external language
models directly to the attendance system.

Lecture summarization would help organize recorded
learning material, while LLM-based homework review
would provide educational feedback and privacy-conscious
comparisons.

The proposed modular design supports future
implementation, provider replacement, testing,
security, and maintainability.
