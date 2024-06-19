package com.alepo.se.extension.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The UserThreadUtil class provides utilities for managing user-related data within the
 * context of a thread. This class typically handles thread-local storage of user
 * information like IP addresses, user identifiers, etc. It is designed to ensure that
 * user-specific data is correctly managed and accessible across different parts of the
 * application that serve the same user request.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class UserThreadUtil
{

    private static UserThreadUtil userThreadUtil;
    private final static Log log_ = LogFactoryUtil.getLog(UserThreadUtil.class);
    String remoteIp = "";


    /**
     * Provides the singleton instance of the UserThreadUtil class. This method ensures
     * that only one instance of UserThreadUtil is used throughout the application,
     * following the Singleton design pattern.
     *
     * @return The singleton instance of the UserThreadUtil class.
     *
     * @AIGeneratedComment.
     */
    public static UserThreadUtil getInstance()
    {
        if (userThreadUtil == null)
        {
            userThreadUtil = new UserThreadUtil();
        }
        return userThreadUtil;
    }


    /**
     * Sets the IP address of the remote user. This method is used to store the IP address
     * from which the user is accessing the system.
     *
     * @param remoteIp The IP address of the remote user to be set.
     *
     * @AIGeneratedComment.
     */
    public void setRemoteIp(String remoteIp)
    {
        this.remoteIp = remoteIp;
    }


    /**
     * Retrieves the IP address of the remote user as a string. This method is typically
     * called to log the IP address or to perform security checks.
     *
     * @return A string representation of the remote user's IP address.
     *
     * @AIGeneratedComment.
     */
    public String getRemoteIp()
    {
        return remoteIp;
    }
}
