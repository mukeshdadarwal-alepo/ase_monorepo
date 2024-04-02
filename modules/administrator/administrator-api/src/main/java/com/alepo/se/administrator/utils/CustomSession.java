package com.alepo.se.administrator.utils;

import java.util.HashMap;
import java.util.Map;


public class CustomSession
{

    private String sessionId;
    final private Map<String, Object> session = new HashMap<>();


    public String getSessionId()
    {
        return sessionId;
    }


    public void setSessionId(String sessionId)
    {
        this.sessionId = sessionId;
    }


    public void setAttribute(String name, Object value)
    {
        this.session.put(name, value);
    }


    public Object getAttribute(String name)
    {
        return this.session.get(name);
    }


    public void removeAttribute(String name)
    {
        this.session.remove(name);
    }


    public void clear()
    {
        SessionManager.getInstance().clear();
    }
}
