package com.alepo.se.utils.user;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;


/**
 * Provides thread-local storage for UserThreadObject instances.
 *
 * This class encapsulates the ThreadLocal mechanism to provide a storage that is specific
 * to the current thread, allowing user contexts to be maintained separately across
 * different threads. It offers methods to set, get, and remove the user objects within
 * the thread.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class UserObjectThreadLocal
{

    /**
     * Retrieves the UserThreadObject associated with the current thread. If no object has
     * been associated, this method will return null. This allows for thread-confined
     * storage of a user object, useful in multi-threaded applications where each thread
     * needs to maintain its own instance of a user context.
     *
     * @return The UserThreadObject associated with the current thread, or null if
     *         none. @AIGeneratedComment.
     */
    public static UserThreadObject getObject()
    {
        UserThreadObject threadObject = _threadLocal.get();
        try
        {
            if (threadObject == null)
            {
                ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
                User u = UserLocalServiceUtil.getUser(serviceContext.getGuestOrUserId());
                UserThreadObject thObj = new UserThreadObject(u);
                thObj.setRemoteIp(serviceContext.getHeaders().getOrDefault("x-forwarded-for",
                        serviceContext.getHeaders().getOrDefault("X-Forwarded-Host", serviceContext.getRemoteAddr())));
                setObject(thObj);
                return thObj;
            }
        }
        catch (Exception e)
        {
        }
        return threadObject;
    }


    /**
     * Removes the UserThreadObject associated with the current thread. This method is
     * typically called when the thread is about to terminate to prevent potential memory
     * leaks in a thread-pooled environment.
     *
     * @AIGeneratedComment.
     */
    public static void remove()
    {
        _threadLocal.remove();
    }


    /**
     * Associates a UserThreadObject with the current thread. The UserThreadObject is
     * stored in a ThreadLocal, ensuring that each thread has its own instance of this
     * user-specific object.
     *
     * @param threadObject The UserThreadObject to be associated with the current
     *            thread. @AIGeneratedComment.
     */
    public static void setObject(UserThreadObject threadObject)
    {
        _threadLocal.set(threadObject);
    }

    private static Log _log = LogFactoryUtil.getLog(UserObjectThreadLocal.class);
    private static ThreadLocal<UserThreadObject> _threadLocal = new ThreadLocal<UserThreadObject>();
}