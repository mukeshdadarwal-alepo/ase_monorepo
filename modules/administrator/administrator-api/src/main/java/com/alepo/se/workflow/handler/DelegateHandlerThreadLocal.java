package com.alepo.se.workflow.handler;

/**
 * The DelegateHandlerThreadLocal class provides a thread-local storage mechanism for
 * DelegateThreadObject instances. It encapsulates the logic for managing thread-specific
 * instances of DelegateThreadObject, allowing for a clean separation of thread data
 * handling from business logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateHandlerThreadLocal
{

    /**
     * Retrieves the DelegateThreadObject associated with the current thread from the
     * ThreadLocal storage. If no object has been set for the current thread, this method
     * will return null. This method allows access to thread-specific data in a
     * thread-safe manner.
     *
     * @return The DelegateThreadObject associated with the current thread, or null if
     *         none is set.
     *
     * @AIGeneratedComment.
     */
    public static DelegateThreadObject getThreadObect()
    {
        DelegateThreadObject object = _threadLocal.get();
        if (object == null)
        {
            _threadLocal.set(new DelegateThreadObject());
        }
        return _threadLocal.get();
    }


    /**
     * Assigns the provided DelegateThreadObject to the current thread's ThreadLocal
     * storage. This method is used to set the thread-specific data that will be accessed
     * by other methods within the same thread.
     *
     * @param threadObject The DelegateThreadObject to be associated with the current
     *            thread.
     *
     * @AIGeneratedComment.
     */
    public static void setObject(DelegateThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }

    /**
     * ThreadLocal storage for DelegateThreadObject instances. This provides an isolated
     * storage of DelegateThreadObject per thread, ensuring that each thread has its own
     * instance of DelegateThreadObject, avoiding potential concurrency issues.
     *
     * @AIGeneratedComment.
     */
    private static ThreadLocal<DelegateThreadObject> _threadLocal = new ThreadLocal<DelegateThreadObject>();
}