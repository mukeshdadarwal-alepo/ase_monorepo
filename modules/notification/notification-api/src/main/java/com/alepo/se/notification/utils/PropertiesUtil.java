/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class PropertiesUtil contains the utility methods for creating, retrieving and loading properties.
 */
public final class PropertiesUtil
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(PropertiesUtil.class);


    /**
     * Returns the string.
     * 
     * @param key the key
     * @return the string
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
     * Returns the single instance of properties util.
     * 
     * @return single instance of PropertiesUtil
     */
    public static PropertiesUtil getInstance()
    {
        return new PropertiesUtil();
    }


    /**
     * Instantiates a new properties util.
     */
    private PropertiesUtil()
    {
    }
}
