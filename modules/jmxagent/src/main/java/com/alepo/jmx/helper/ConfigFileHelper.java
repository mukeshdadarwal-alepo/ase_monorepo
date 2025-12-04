package com.alepo.jmx.helper;

import java.util.logging.Logger;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.configuration.PropertiesConfiguration;

import com.alepo.jmx.beans.AlepoConfiguration;


public class ConfigFileHelper
{

    
    private static Logger log = Logger.getLogger(CommandHelper.class.getName());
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
                log.severe("Error while reading the configuration file " + e.getMessage());
            }
        }
        return config;
    }
}
