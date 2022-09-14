/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.server.cachereload;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


// TODO: Auto-generated Javadoc
/**
 * The class CacheObjectProperties is used to manage the website performance issues.
 */
public final class CacheObjectProperties
{

    /** The config. */
    private static Properties config;
    /** The instance. */
    private static CacheObjectProperties instance;
    /** The logger. */
    Log logger = LogFactoryUtil.getLog(CacheObjectProperties.class);


    /**
     * Instantiates a new cache object properties.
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
     * Returns the single instance of cache object properties.
     *
     * @return single instance of CacheObjectProperties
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
     * Returns the config.
     *
     * @param key the key
     * @return the config
     */
    public String getConfig(String key)
    {
        return config.getProperty(key);
    }
}
