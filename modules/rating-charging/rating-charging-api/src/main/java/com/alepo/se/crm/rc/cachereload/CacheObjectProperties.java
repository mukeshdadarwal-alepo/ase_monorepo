/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.cachereload;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ResourceBundle;


public final class CacheObjectProperties
{

    private static ResourceBundle config;
    private static CacheObjectProperties instance;
    private static final Log logger = LogFactoryUtil.getLog(CacheObjectProperties.class);


    private CacheObjectProperties()
    {
        try
        {
            // Loading properties file from the classpath
            config = ResourceBundle.getBundle("cache_refresh");
        }
        catch (Exception cex)
        {
            logger.error("Failed to load configuration file." + cex);
        }
    }


    public static synchronized CacheObjectProperties getInstance()
    {
        if (instance == null)
        {
            instance = new CacheObjectProperties();
        }
        return instance;
    }


    public String getConfig(String key)
    {
        return (String) config.getString(key);
    }
}