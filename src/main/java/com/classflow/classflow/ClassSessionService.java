
package com.classflow.classflow;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class ClassSessionService {

    private final Map<String, ClassSession> sessions = new HashMap<>();

    public synchronized boolean addSession(ClassSession session) {

        if (session == null
                || sessions.containsKey(session.getSessionId())) {
            return false;
        }

        sessions.put(session.getSessionId(), session);
        return true;
    }

    public synchronized ClassSession getSession(String sessionId) {
        return sessions.get(sessionId);
    }

    public synchronized boolean openAttendance(String sessionId) {

        ClassSession session = sessions.get(sessionId);

        if (session == null) {
            return false;
        }

        session.openAttendance();
        return session.isAttendanceOpen();
    }

    public synchronized boolean closeAttendance(String sessionId) {

        ClassSession session = sessions.get(sessionId);

        if (session == null) {
            return false;
        }

        session.closeAttendance();
        return true;
    }

    public synchronized boolean isAttendanceOpen(String sessionId) {

        ClassSession session = sessions.get(sessionId);

        return session != null && session.isAttendanceOpen();
    }
}
