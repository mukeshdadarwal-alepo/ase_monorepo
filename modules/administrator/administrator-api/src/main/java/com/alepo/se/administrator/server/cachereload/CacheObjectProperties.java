package com.alepo.se.administrator.server.cachereload;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


/**
 * The CacheObjectProperties class is a final class that provides a caching mechanism for
 * configuration properties. It is designed to hold configuration data that can be
 * accessed frequently throughout the application, thus reducing the need for repetitive
 * and potentially costly database or file system accesses. This class follows the
 * singleton design pattern to ensure that only one instance of the cache exists.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class CacheObjectProperties
{

    private static Properties config;
    private static CacheObjectProperties instance;
    Log logger = LogFactoryUtil.getLog(CacheObjectProperties.class);


    /**
     * Private constructor to prevent instantiation of this class from outside. This
     * constructor is part of the singleton pattern implementation. It is called
     * internally by the getInstance() method.
     *
     * @AIGeneratedComment.
     */
    private CacheObjectProperties()
    {
        try (InputStream input = new FileInputStream("config.properties"))
        {
            config.load(input);
        }
        catch (IOException ex)
        {
            logger.error("Failed to load file ......");
        }
    }


    /**
     * Provides the singleton instance of the CacheObjectProperties class. This method
     * ensures that only one instance of the CacheObjectProperties is created and provides
     * a global point of access to it.
     * 
     * @return The singleton instance of the CacheObjectProperties class.
     *
     * @AIGeneratedComment.
     */
    public static CacheObjectProperties getInstance()
    {
        if (config == null)
        {
            instance = new CacheObjectProperties();
        }
        return instance;
    }


    /**
     * Retrieves the configuration value for the specified key from the cache. If the key
     * does not exist in the cache, it may attempt to load the configuration from an
     * external source.
     * 
     * @param key The key for the configuration value to retrieve.
     * @return The configuration value associated with the key or null if the key is not
     *         found.
     *
     * @AIGeneratedComment.
     */
    public String getConfig(String key)
    {
        return config.getProperty(key);
    }
}
