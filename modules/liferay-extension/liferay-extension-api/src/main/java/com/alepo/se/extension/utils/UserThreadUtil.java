package com.alepo.se.extension.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author mukesh.dadarwal
 *
 */
public class UserThreadUtil
{

    /** The Urser Thread Util. */
    private static UserThreadUtil userThreadUtil;
    /** The Constant log_. */
    private final static Log log_ = LogFactoryUtil.getLog(UserThreadUtil.class);
    String remoteIp = "";


    /**
     * @return create new instance or get the existing object.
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
     * @param remoteIp setting the remote ip address of client
     */
    public void setRemoteIp(String remoteIp)
    {
        this.remoteIp = remoteIp;
    }


    /**
     * @return return the ip address of client.
     */
    public String getRemoteIp()
    {
        return remoteIp;
    }
}
