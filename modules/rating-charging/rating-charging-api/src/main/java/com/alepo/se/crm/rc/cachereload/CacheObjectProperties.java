package com.alepo.se.crm.rc.cachereload;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ResourceBundle;


/**
 * Manages the properties of cache objects within the application. This final class cannot
 * be subclassed and is used to access configuration properties from a centralized cache.
 * It implements the Singleton design pattern to provide a consistent point of access.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class CacheObjectProperties
{

    private static ResourceBundle config;
    private static CacheObjectProperties instance;
    private static final Log logger = LogFactoryUtil.getLog(CacheObjectProperties.class);


    /**
     * Private constructor to prevent instantiation from outside the class. This is part
     * of the Singleton pattern to ensure only one instance of CacheObjectProperties
     * exists.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Provides a globally accessible instance of the CacheObjectProperties, ensuring a
     * single instance is used throughout the application. This method implements the
     * Singleton pattern to manage the instance.
     *
     * @return The singleton instance of CacheObjectProperties.
     *
     * @AIGeneratedComment.
     */
    public static synchronized CacheObjectProperties getInstance()
    {
        if (instance == null)
        {
            instance = new CacheObjectProperties();
        }
        return instance;
    }


    /**
     * Retrieves the configuration value associated with the given key. If the key does
     * not exist in the cache, a default value may be returned.
     *
     * @param key The key whose associated configuration value is to be returned.
     * @return The configuration value to which the specified key is mapped, or null if
     *         the cache contains no mapping for the key.
     *
     * @AIGeneratedComment.
     */
    public String getConfig(String key)
    {
        return (String) config.getString(key);
    }
}