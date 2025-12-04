package com.alepo.se.administrator.utils;

import java.util.HashMap;
import java.util.Map;


/**
 * CustomSession class provides a custom implementation of a session management system. It
 * allows storage, retrieval, and management of session attributes.
 *
 * This class encapsulates the session data and provides methods to manipulate it, such as
 * adding, removing, or retrieving session attributes, as well as setting and getting the
 * session identifier.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class CustomSession
{

    /**
     * A private map used to store session attributes. This map holds the data for a
     * session, with string keys and object values representing the session's state.
     *
     * @AIGeneratedComment.
     */
    private String sessionId;
    final private Map<String, Object> session = new HashMap<>();


    /**
     * Retrieves the session identifier. This method returns the unique identifier
     * assigned to the session, which can be used for tracking and management purposes.
     *
     * @return The unique session identifier.
     *
     * @AIGeneratedComment.
     */
    public String getSessionId()
    {
        return sessionId;
    }


    /**
     * Sets the session identifier. This method is used to assign a unique identifier to
     * the session, which can be used for tracking and management purposes.
     *
     * @param sessionId The unique identifier for the session.
     *
     * @AIGeneratedComment.
     */
    public void setSessionId(String sessionId)
    {
        this.sessionId = sessionId;
    }


    /**
     * Sets the value of the specified attribute in the session. If an attribute with the
     * same name already exists, its value is replaced with the new value.
     *
     * @param name The name of the attribute to set.
     * @param value The new value of the attribute.
     *
     * @AIGeneratedComment.
     */
    public void setAttribute(String name, Object value)
    {
        this.session.put(name, value);
    }


    /**
     * Retrieves the value of the specified attribute from the session. If the attribute
     * is not found, this method returns null.
     *
     * @param name The name of the attribute to retrieve.
     * @return The value of the attribute if it exists; null otherwise.
     *
     * @AIGeneratedComment.
     */
    public Object getAttribute(String name)
    {
        return this.session.get(name);
    }


    /**
     * Removes a single attribute from the session by its name. If the attribute with the
     * specified name is present, it is deleted from the session; otherwise, the call is
     * ignored.
     *
     * @param name The name of the attribute to remove.
     *
     * @AIGeneratedComment.
     */
    public void removeAttribute(String name)
    {
        this.session.remove(name);
    }


    /**
     * Clears all attributes from the session. This method is used to reset the session
     * state by removing all the data stored in it.
     *
     * @AIGeneratedComment.
     */
    public void clear()
    {
        SessionManager.getInstance().clear();
    }
}
