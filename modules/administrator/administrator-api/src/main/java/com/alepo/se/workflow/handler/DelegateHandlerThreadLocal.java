/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class DelegateHandlerThreadLocal is used to handle the delegate thread objects.
 * 
 */
public class DelegateHandlerThreadLocal
{

    /**
     * Returns the thread object.
     *
     * @return the thread obect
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
     * Sets the object.
     *
     * @param threadObject the new object
     */
    public static void setObject(DelegateThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }
    
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(DelegateHandlerThreadLocal.class);
    
    /** The _thread local. */
    private static ThreadLocal<DelegateThreadObject> _threadLocal = new ThreadLocal<DelegateThreadObject>();
}