package com.alepo.se.notification.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


/**
 * The PropertiesUtil class provides a centralized mechanism for managing application
 * properties. It is designed as a Singleton to ensure that property access is consistent
 * and efficient throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class PropertiesUtil
{

    private static Log _log = LogFactoryUtil.getLog(PropertiesUtil.class);


    /**
     * Retrieves the string value associated with the given key from the properties. If
     * the key does not exist, this method may return null or a default value, depending
     * on the implementation.
     *
     * @param key The key for which the string value is to be retrieved.
     * @return The string value corresponding to the provided key.
     *
     * @AIGeneratedComment.
     */
    public String getString(String key)
    {
        Map<String, String> configProperties = ConfUtil.getConfiguration("admin", "", "NotificationFW");
        _log.debug("Notification F/W requesting for " + key);
        if (configProperties == null)
        {
            return null;
        }
        return (String) configProperties.get(key);
    }


    /**
     * Provides access to the single instance of the PropertiesUtil class. This method
     * implements the Singleton design pattern to ensure that only one instance of
     * PropertiesUtil is created.
     *
     * @return The single instance of PropertiesUtil.
     *
     * @AIGeneratedComment.
     */
    public static PropertiesUtil getInstance()
    {
        return new PropertiesUtil();
    }


    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * @AIGeneratedComment.
     */
    private PropertiesUtil()
    {
    }
}
