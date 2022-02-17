package com.alepo.se.jmx.helper;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.configuration.PropertiesConfiguration;


public class ConfigFileHelper
{

    private static Log log = LogFactoryUtil.getLog(ConfigFileHelper.class);
    static Configuration config;


    public static Configuration getConfigObj()
    {
        if (config == null)
        {
            try
            {
                config = new PropertiesConfiguration("cm.properties");
            }
            catch (Exception e)
            {
                log.error("Error while reading the configuration file " + e.getMessage());
            }
        }
        return config;
    }
}
