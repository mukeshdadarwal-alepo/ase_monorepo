package com.alepo.crm.provisioning.client.threadlocal;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * Manages thread-local storage for TokenThreadObject instances.
 *
 * The TokenObjectThreadLocal class provides a static ThreadLocal container specifically
 * for TokenThreadObject instances, allowing for thread-safe operations by ensuring that
 * each thread has its own instance of TokenThreadObject. This is particularly useful in
 * multi-threaded environments, such as web applications, where each thread represents a
 * different user or request.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TokenObjectThreadLocal
{

    /**
     * Retrieves the TokenThreadObject associated with the current thread.
     *
     * This method returns the TokenThreadObject stored in the current thread's
     * ThreadLocal variable. If the ThreadLocal has not been set before, this method may
     * return null or initialize a new instance, depending on the ThreadLocal's
     * initialValue method.
     *
     * @return The TokenThreadObject associated with the current thread, or null if not
     *         set.
     *
     * @AIGeneratedComment.
     */
    public static TokenThreadObject getObject()
    {
        TokenThreadObject threadObject = _threadLocal.get();
        return threadObject;
    }


    /**
     * Sets the TokenThreadObject for the current thread.
     *
     * This method assigns the provided TokenThreadObject to the current thread's copy of
     * the ThreadLocal variable. It allows different threads to store their own distinct
     * TokenThreadObject, which can be retrieved later with getObject.
     *
     * @param threadObject The TokenThreadObject to be associated with the current thread.
     *
     * @AIGeneratedComment.
     */
    public static void setObject(TokenThreadObject threadObject)
    {
        if (_log.isDebugEnabled())
        {
            _log.debug("setObject: " + threadObject);
        }
        _threadLocal.set(threadObject);
    }


    /**
     * Removes the TokenThreadObject for the current thread.
     * 
     * @AIGeneratedComment.
     */
    public static void remove()
    {
        _threadLocal.remove();
    }

    /**
     * ThreadLocal container for TokenThreadObject instances.
     *
     * This static field holds a ThreadLocal object, which provides thread-local instances
     * of TokenThreadObject. Each thread accessing this field will have its own,
     * independently initialized copy of the TokenThreadObject, ensuring thread safety
     * when using this object within concurrent contexts.
     *
     * @AIGeneratedComment.
     */
    private static Log _log = LogFactoryUtil.getLog(TokenObjectThreadLocal.class);
    private static ThreadLocal<TokenThreadObject> _threadLocal = new ThreadLocal<TokenThreadObject>();
}