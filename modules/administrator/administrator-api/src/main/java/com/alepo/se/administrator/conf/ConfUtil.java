package com.alepo.se.administrator.conf;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;


/**
 * The ConfUtil class provides utility functions for accessing and managing application
 * configuration settings.
 *
 * This class is designed to simplify the retrieval and management of configuration values
 * from various sources such as files or databases. It encapsulates the logic for reading,
 * parsing, and obtaining configuration data, providing a centralized way to access this
 * information throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ConfUtil
{

    private static ConfUtil confUtil;
    private final static Log log_ = LogFactoryUtil.getLog(ConfUtil.class);


    /**
     * Provides access to the singleton instance of the ConfUtil class. This static method
     * ensures that only one instance of the ConfUtil class is created and provides a
     * global point of access to it.
     *
     * @return The singleton instance of the ConfUtil class.
     *
     * @AIGeneratedComment.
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
     * Retrieves the key associated with a given value within a specific section and
     * subsystem of a configuration. This method facilitates the identification of a
     * configuration key based on its value, within a particular subsystem context.
     *
     * @param section The section of the configuration to search within.
     * @param value The value whose associated key is being sought.
     * @param subsystem The subsystem context to narrow down the search.
     * @return The key associated with the value, or null if the value is not found.
     *
     * @AIGeneratedComment.
     */
    public String getKeyFromValue(String section, String value, String subsystem)
    {
        return getKeyFromValue(section, value, subsystem, "");
    }


    /**
     * Determines the key associated with a given value within a specific section of a
     * configuration file, returning a default key if the value is not found. This method
     * is useful for reverse lookups where the value is known but the key is needed.
     *
     * @param section The section in the configuration file to search for the value.
     * @param value The value for which the associated key is to be found.
     * @param fileName The name of the configuration file to search in.
     * @param defaultValue The default key to return if the value is not found.
     * @return The key associated with the value, or the default key if the value is not
     *         present.
     *
     * @AIGeneratedComment.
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
     * Retrieves a map of key-value pairs from a configuration file based on a provided
     * key. This method is intended to parse a specific configuration file and return all
     * associated key-value pairs.
     *
     * @param key The key to search for within the configuration file.
     * @param fileName The name of the configuration file to be parsed.
     * @return A map of key-value pairs corresponding to the key, or an empty map if the
     *         key is not found.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getKeyValues(String key, String fileName)
    {
        String updatedKey = key;
        updatedKey = updatedKey.replace("[", "").replace("]", "");
        return getConfiguration("admin", "", updatedKey);
    }


    /**
     * Retrieves the value for a given configuration key, returning null if the key is not
     * found. This static method is a straightforward way to fetch configuration values
     * based on a key, without providing a default value.
     *
     * @param key The configuration key to look up.
     * @return The value associated with the key, or null if the key is not present.
     *
     * @AIGeneratedComment.
     */
    public static String get(String key)
    {
        return getConfiguration("admin", "", "Misc").get(key);
    }


    /**
     * Retrieves the value for a given configuration key, returning a default value if the
     * key is not found. This static method provides a fail-safe way of obtaining
     * configuration values, ensuring that a sensible default is returned if the key does
     * not exist.
     *
     * @param key The configuration key to look up.
     * @param defaultValue The default value to return if the key is not found in the
     *            configuration.
     * @return The value associated with the key, or the default value if the key is not
     *         present.
     *
     * @AIGeneratedComment.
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
     * Retrieves a map of configuration key-value pairs for a given subsystem ID, type,
     * and configuration group. This static method is utilized to collect all the
     * configuration settings associated with specific criteria and return them as a map.
     *
     * @param subSystemId The identifier for the subsystem whose configuration is being
     *            requested.
     * @param subSystemType The type of the subsystem.
     * @param configGroup The configuration group to retrieve settings from.
     * @return A map containing the configuration key-value pairs, or an empty map if no
     *         configurations are found.
     *
     * @AIGeneratedComment.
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
     * Fetches the value of a given key within a specified section of a configuration
     * file. This method is designed to read from a file and extract the value associated
     * with a key, which is located under a particular section.
     *
     * @param section The section in the configuration file where the key is located.
     * @param key The key whose value needs to be retrieved.
     * @param fileName The name of the configuration file to read from.
     * @return The value associated with the key, or null if either the key or section
     *         does not exist.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves a string of comma-separated values associated with a specific subsystem
     * and configuration group. This method is used to obtain a concatenated string of all
     * values within the configuration map that matches the given parameters. It is useful
     * for configurations where multiple values are stored as a list.
     *
     * @param subSystemId The identifier for the subsystem.
     * @param subSystemType The type of the subsystem.
     * @param configGroup The group within the configuration to retrieve values from.
     * @return A string containing all values from the configuration map, separated by
     *         commas, or an empty string if no values are found.
     *
     * @AIGeneratedComment.
     */
    public String getMapValuesAsCommaSeparatedString(String subSystemId, String subSystemType, String configGroup)
    {
        Map<String, String> configuration = getConfiguration(subSystemId, subSystemType, configGroup);
        return configuration.isEmpty()
                ? ""
                : configuration.keySet().stream().filter(item -> !item.equalsIgnoreCase("")).map(Object::toString).collect(Collectors.joining(","));
    }
}
