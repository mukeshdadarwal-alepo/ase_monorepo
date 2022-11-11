/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl.audit;

/**
 * The class AuditTrailHandlerThreadLocal is used to handle the AuditTrail thread objects.
 * 
 */
public class AuditTrailThreadLocal
{

    /**
     * Returns the thread object.
     *
     * @return the thread obect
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


    public static void remove()
    {
        if (_threadLocal != null && _threadLocal.get() != null)
        {
            _threadLocal.get().clearList();
            _threadLocal.remove();
        }
    }


    /**
     * Sets the object.
     *
     * @param threadObject the new object
     */
    public static void setObject(AuditTrailThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }

    /** The _thread local. */
    private static ThreadLocal<AuditTrailThreadObject> _threadLocal = new ThreadLocal<AuditTrailThreadObject>();
}