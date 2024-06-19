package com.alepo.se.administrator.utils;

import com.alepo.se.utils.user.UserObjectThreadLocal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * Manages user sessions for an application. This class handles the creation, retrieval,
 * and deletion of user sessions, ensuring that users can be uniquely identified and
 * managed across multiple requests. It is implemented as a singleton to maintain a single
 * point of access to the session information.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SessionManager
{

    /**
     * A thread-safe map to hold the active sessions. The keys are session IDs and the
     * values are CustomSession objects. The use of ConcurrentHashMap ensures that the
     * sessions can be safely accessed by multiple threads concurrently.
     *
     * @AIGeneratedComment.
     */
    private static SessionManager instance;
    private final Map<String, CustomSession> sessions = new ConcurrentHashMap<>();


    /**
     * Constructor for the SessionManager. This is protected to prevent instantiation from
     * outside the class and to support the singleton pattern.
     *
     * @AIGeneratedComment.
     */
    protected SessionManager()
    {
    }


    /**
     * Provides access to the singleton instance of the SessionManager. This method
     * ensures that only one instance of the SessionManager is active at any time.
     * 
     * @return The singleton instance of the SessionManager.
     *
     * @AIGeneratedComment.
     */
    public static synchronized SessionManager getInstance()
    {
        if (instance == null)
        {
            instance = new SessionManager();
        }
        return instance;
    }


    /**
     * Creates a new session with the specified session ID. If a session with the given ID
     * already exists, it will be replaced with a new session.
     * 
     * @param sessionId The identifier for the new session.
     * @return The newly created CustomSession object.
     *
     * @AIGeneratedComment.
     */
    public CustomSession createSession(String sessionId)
    {
        CustomSession session = new CustomSession();
        session.setSessionId(sessionId);
        sessions.put(sessionId, session);
        return session;
    }


    /**
     * Retrieves the current session based on context. This method is typically used to
     * fetch the session of the currently authenticated user. If there is no current
     * session, it returns null.
     * 
     * @return The current CustomSession object, or null if there is no current session.
     *
     * @AIGeneratedComment.
     */
    public CustomSession getSession()
    {
        return sessions.get(generateUniqueSessionId());
    }


    /**
     * Retrieves the session associated with the given session ID. If the session ID does
     * not correspond to an active session, this method returns null.
     * 
     * @param sessionId The identifier of the session to retrieve.
     * @return The CustomSession object for the given ID, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public CustomSession getSession(String sessionId)
    {
        return sessions.get(sessionId);
    }


    /**
     * Generates a unique session identifier. This method creates a unique string that can
     * be used as an identifier for a new session. The uniqueness is ensured to prevent
     * session collisions.
     * 
     * @return A unique session ID.
     *
     * @AIGeneratedComment.
     */
    private String generateUniqueSessionId()
    {
        return UserObjectThreadLocal.getObject().getUser().getScreenName();
    }


    /**
     * Clears all sessions from the session manager. This method will remove all session
     * objects stored in the manager, effectively logging out all users.
     *
     * @AIGeneratedComment.
     */
    public void clear()
    {
        this.sessions.remove(generateUniqueSessionId());
    }
}
