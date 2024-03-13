package com.alepo.se.administrator.utils;

import com.alepo.se.utils.user.UserObjectThreadLocal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class SessionManager
{

    private static SessionManager instance;
    private final Map<String, CustomSession> sessions = new ConcurrentHashMap<>();


    protected SessionManager()
    {
    }


    public static synchronized SessionManager getInstance()
    {
        if (instance == null)
        {
            instance = new SessionManager();
        }
        return instance;
    }


    public CustomSession createSession()
    {
        String sessionId = generateUniqueSessionId();
        CustomSession session = new CustomSession();
        session.setSessionId(sessionId);
        sessions.put(sessionId, session);
        return session;
    }


    public CustomSession getSession()
    {
        return sessions.get(generateUniqueSessionId());
    }


    public CustomSession getSession(String sessionId)
    {
        return sessions.get(sessionId);
    }


    private String generateUniqueSessionId()
    {
        return UserObjectThreadLocal.getObject().getUser().getScreenName();
    }


    public void clear()
    {
        this.sessions.remove(generateUniqueSessionId());
    }
}


