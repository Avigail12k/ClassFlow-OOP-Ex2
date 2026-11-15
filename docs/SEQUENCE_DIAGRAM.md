
# ClassFlow — UML Sequence Diagram

## 1. QR-Based Attendance Registration
![ClassFlow UML Sequence Diagram](classflow_sequence_diagram.png)
This sequence diagram describes the attendance registration workflow implemented in the ClassFlow prototype.

It illustrates how the lecturer opens attendance registration, how temporary QR tokens are generated, and how students submit attendance requests.

The diagram focuses on the main interactions between the browser interfaces, controllers, and services.

```mermaid
sequenceDiagram
    autonumber

    actor Lecturer
    participant LUI as Lecturer Web Page
    participant SC as ClassSessionController
    participant SS as ClassSessionService
    participant TS as AttendanceTokenService
    actor Student
    participant SUI as Student Web Page
    participant AC as AttendanceController
    participant AS as AttendanceService
    participant SR as StudentRegistry

    Lecturer->>LUI: Click Start Attendance
    LUI->>SC: POST /api/sessions/{id}/start
    SC->>SS: openAttendance(sessionId)
    SS-->>SC: Attendance window opened
    SC-->>LUI: Success response

    LUI->>SC: POST /api/sessions/{id}/token
    SC->>TS: Generate temporary token
    TS-->>SC: Token (30-second validity)
    SC-->>LUI: Return token
    LUI-->>Lecturer: Display QR code and countdown

    Note over LUI,TS: QR tokens are refreshed while attendance is open

    Student->>SUI: Scan QR code
    SUI-->>Student: Display attendance form
    Student->>SUI: Enter student ID
    SUI->>AC: POST /api/attendance/check-in

    AC->>TS: validateToken(token)

    alt Token invalid or expired
        TS-->>AC: Invalid token
        AC-->>SUI: Registration rejected
    else Token valid
        TS-->>AC: Session ID
        AC->>AS: markAttendance(studentId, sessionId)

        Note over AS: Validate Israeli ID
        Note over AS: Verify session exists

        AS->>SR: isEnrolled(studentId, courseId)
        SR-->>AS: Enrollment result

        Note over AS: Check attendance window
        Note over AS: Check duplicate attendance

        alt Any validation fails
            AS-->>AC: false
            AC-->>SUI: Registration failed
        else All validations pass
            AS->>AS: Create and store attendance record
            AS-->>AC: true
            AC-->>SUI: Registration successful
        end
    end

    SUI-->>Student: Display result message

    opt Attendance window expires
        LUI-->>Lecturer: Hide QR and show closed status
    end
```

## 2. Main Participants

### Lecturer
The lecturer initiates the attendance registration window and displays the QR code to students.

### Lecturer Web Page
The lecturer interface sends session management requests, displays temporary QR codes, and shows the attendance countdown.

### ClassSessionController
Handles HTTP requests for opening attendance registration and generating QR tokens.

### ClassSessionService
Manages class sessions and the attendance registration state.

### AttendanceTokenService
Generates temporary attendance tokens and validates their expiration and associated class sessions.

### Student
Scans the QR code and submits an identifier through the attendance form.

### Student Web Page
Provides the smartphone-accessible attendance form and sends check-in requests to the backend.

### AttendanceController
Processes attendance registration requests and validates the submitted token before invoking the attendance service.

### AttendanceService
Validates student eligibility, verifies the attendance window, prevents duplicate registration, and creates attendance records.

### StudentRegistry
Maintains student information and course enrollments and verifies whether a student is enrolled in a particular course.

## 3. Main Success Scenario

1. The lecturer opens the attendance registration window.
2. ClassSessionService opens attendance for 90 seconds.
3. AttendanceTokenService generates a temporary token.
4. The lecturer interface displays a QR code.
5. The student scans the QR code.
6. The student enters an identifier.
7. AttendanceController validates the submitted token.
8. AttendanceService validates the student identifier and class session.
9. StudentRegistry verifies course enrollment.
10. AttendanceService verifies that attendance remains open and that no duplicate attendance exists.
11. A new attendance record is created.
12. The student receives a success message.

## 4. Alternative Scenarios

### 4.1 Invalid or Expired Token
If the submitted QR token is invalid or expired, the attendance request is rejected.

### 4.2 Invalid Student Identifier
If the submitted identifier fails the prototype's Israeli ID validation, registration is rejected.

### 4.3 Unknown Class Session
If the referenced class session does not exist, registration is rejected.

### 4.4 Student Not Enrolled
If the student is not enrolled in the course associated with the session, registration is rejected.

### 4.5 Attendance Window Closed
If the 90-second attendance window has expired or registration is closed, attendance is rejected by the backend.

### 4.6 Duplicate Attendance
If the student has already registered attendance for the same class session, the new request is rejected.

## 5. Security and Design Considerations

- Lecturer operations require authentication and authorization.
- Student attendance registration uses temporary QR tokens.
- Tokens have a validity period of 30 seconds.
- The lecturer interface refreshes tokens while the attendance window is open.
- Attendance eligibility is validated by the backend.
- Duplicate attendance registration is prevented.
- QR scanning alone does not prove that a student is physically present in the classroom.
- Student identity is not independently authenticated in the current prototype.

## 6. Current Implementation Limitations

The current prototype stores attendance records in memory.

Consequently, attendance data may be lost when the application restarts.

The lecturer interface maintains a browser-side countdown, while the backend independently enforces the attendance deadline.

The browser may temporarily display an outdated session state after reloading the page.

The prototype uses a demonstration student registry and does not connect to a university identity management system.

## 7. Object-Oriented Design Principles

### Separation of Concerns
Each component has a clearly defined responsibility.

### Encapsulation
Domain entities manage their internal state through methods rather than direct external field access.

### Dependency Injection
Controllers and services receive their dependencies through constructors.

### Modularity
Attendance management, session management, token handling, and student registration are separated into independent components.

### Testability
The business logic is implemented in services that can be tested independently of the user interface.

## 8. Conclusion

The UML Sequence Diagram illustrates the main attendance registration workflow of ClassFlow.

It demonstrates how browser interfaces, controllers, services, and domain models collaborate to validate and record attendance.

The diagram distinguishes successful registration from common failure scenarios and supports the project's object-oriented design documentation.
```
