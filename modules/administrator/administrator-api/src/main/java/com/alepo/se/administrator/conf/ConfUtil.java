/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.conf;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;


// TODO: Auto-generated Javadoc
/**
 * The class ConfUtil reads the configuration from system configuration.
 *
 */
public class ConfUtil
{

    /** The conf util. */
    private static ConfUtil confUtil;
    /** The Constant log_. */
    private final static Log log_ = LogFactoryUtil.getLog(ConfUtil.class);


    /**
     * Returns the single instance of conf util.
     *
     * @return single instance of ConfUtil
     */
    public static ConfUtil getInstance()
    {
        if (confUtil == null)
        {
            confUtil = new ConfUtil();
        }
        return confUtil;
    }


    /**
     * Returns the key from value.
     *
     * @param section the section
     * @param value the value
     * @param subsystem the subsystem
     * @return the key from value
     */
    public String getKeyFromValue(String section, String value, String subsystem)
    {
        return getKeyFromValue(section, value, subsystem, "");
    }


    /**
     * Returns the key from value.
     *
     * @param section the section
     * @param value the value
     * @param fileName the file name
     * @param defaultValue the default value
     * @return the key from value
     */
    public String getKeyFromValue(String section, String value, String fileName, String defaultValue)
    {
        try
        {
            Map<String, String> map = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", section);
            for (Entry<String, String> e : map.entrySet())
            {
                if (e.getValue() != null && e.getValue().equals(value))
                {
                    return e.getKey();
                }
            }
        }
        catch (SystemException ex)
        {
            log_.error("Failed to read system configuration for section '" + section + "'");
        }
        return defaultValue;
    }


    /**
     * Returns the key value.
     *
     * @param key the key
     * @param fileName the file name
     * @return the key values
     */
    public Map<String, String> getKeyValues(String key, String fileName)
    {
        String updatedKey = key;
        updatedKey = updatedKey.replace("[", "").replace("]", "");
        return getConfiguration("admin", "", updatedKey);
    }


    /**
     * Returns the configuration.
     *
     * @param key the key
     * @return the string
     */
    public static String get(String key)
    {
        return getConfiguration("admin", "", "Misc").get(key);
    }


    /**
     * Returns the value.
     *
     * @param key the key
     * @param defaultValue the default value
     * @return the string
     */
    public static String get(String key, String defaultValue)
    {
        try
        {
            return SystemConfigurationsLocalServiceUtil.get(key, defaultValue);
        }
        catch (SystemException ex)
        {
            log_.error("Failed to read system configuration for key '" + key + "'");
        }
        return defaultValue;
    }


    /**
     * Returns the configuration.
     *
     * @param subSystemId the sub system id
     * @param subSystemType the sub system type
     * @param configGroup the config group
     * @return the configuration
     */
    public static Map<String, String> getConfiguration(String subSystemId, String subSystemType, String configGroup)
    {
        try
        {
            return SystemConfigurationsLocalServiceUtil.getConfiguration(subSystemId, configGroup);
        }
        catch (SystemException ex)
        {
            log_.error("Failed to read system configuration for key '" + configGroup + "'");
            return Collections.emptyMap();
        }
    }


    /**
     * Returns the key value.
     *
     * @param section the section
     * @param key the key
     * @param fileName the file name
     * @return the key value
     */
    public String getKeyValue(String section, String key, String fileName)
    {
        try
        {
            section = section.replace("[", "").replace("]", "");
            return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", section, key);
        }
        catch (SystemException ex)
        {
            log_.error("Failed to read system configuration for section '" + section + "'");
            return null;
        }
    }


    public String getMapValuesAsCommaSeparatedString(String subSystemId, String subSystemType, String configGroup)
    {
        Map<String, String> configuration = getConfiguration(subSystemId, subSystemType, configGroup);
        return configuration.isEmpty()
                ? ""
                : configuration.keySet().stream().filter(item -> !item.equalsIgnoreCase("")).map(Object::toString).collect(Collectors.joining(","));
    }
}
