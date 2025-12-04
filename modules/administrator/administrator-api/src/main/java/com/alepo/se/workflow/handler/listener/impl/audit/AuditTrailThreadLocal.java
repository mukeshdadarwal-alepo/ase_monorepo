package com.alepo.se.workflow.handler.listener.impl.audit;

/**
 * Manages thread-local storage for audit trail objects.
 *
 * The AuditTrailThreadLocal class provides static methods to manage a ThreadLocal
 * variable that stores AuditTrailThreadObject instances. These instances contain
 * audit-related data that is specific to each thread, allowing for thread-safe audit
 * logging in a multi-threaded environment.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailThreadLocal
{

    /**
     * Retrieves the AuditTrailThreadObject associated with the current thread. This
     * method provides access to the thread-specific audit information stored in the
     * ThreadLocal variable.
     *
     * @return The AuditTrailThreadObject associated with the current thread, or null if
     *         no object has been set.
     *
     * @AIGeneratedComment.
     */
    public static AuditTrailThreadObject getThreadObect()
    {
        AuditTrailThreadObject object = _threadLocal.get();
        if (object == null)
        {
            _threadLocal.set(new AuditTrailThreadObject());
        }
        return _threadLocal.get();
    }


    /**
     * Removes the AuditTrailThreadObject associated with the current thread. This method
     * is typically called when the processing for the current thread is complete, to
     * clear the audit information and prevent memory leaks.
     *
     * @AIGeneratedComment.
     */
    public static void remove()
    {
        if (_threadLocal != null && _threadLocal.get() != null)
        {
            _threadLocal.get().clearList();
            _threadLocal.remove();
        }
    }


    /**
     * Sets the AuditTrailThreadObject for the current thread. This method is used to
     * initialize the thread-local variable with the audit information for the current
     * thread.
     *
     * @param threadObject The AuditTrailThreadObject to be associated with the current
     *            thread.
     *
     * @AIGeneratedComment.
     */
    public static void setObject(AuditTrailThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }

    /**
     * ThreadLocal storage for AuditTrailThreadObject to keep track of audit information
     * specific to the current thread. This ensures that the audit trail is maintained
     * separately for each thread in a multi-threaded environment.
     *
     * @AIGeneratedComment.
     */
    private static ThreadLocal<AuditTrailThreadObject> _threadLocal = new ThreadLocal<AuditTrailThreadObject>();
}