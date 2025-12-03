package com.alepo.se.workflow.utils;

import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;


/**
 * Utility class providing static methods for generic entity operations. This class
 * includes methods for key generation, primary key handling, and identifying specific
 * entity fields. It is a helper class designed to be used throughout the application
 * wherever such utility functions are required.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class GenericEntityHelper
{

    /**
     * Private constructor to prevent instantiation of this utility class. The
     * GenericEntityHelper class provides static utility methods and is not meant to be
     * instantiated.
     *
     * @AIGeneratedComment.
     */
    private GenericEntityHelper()
    {
    }


    public static Class<?> validEntityClass(String configurationParam) throws ClassNotFoundException
    {
        Bundle appBundle = FrameworkUtil.getBundle(GenericEntityHelper.class);
        Class<?> appClass = appBundle.loadClass(configurationParam);
        return appClass;
    }


    /**
     * Determines whether the primary key should be generated for an entity based on the
     * provided parameter. This method typically checks a configuration or a naming
     * convention that indicates whether an entity's primary key is to be auto-generated.
     *
     * @param primaryKeyParam The parameter or configuration that dictates primary key
     *            generation policy.
     * @return true if the primary key should be generated; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean isPrimaryKeyGenerate(String primaryKeyParam)
    {
        if (!StringUtils.isEmpty(primaryKeyParam))
        {
            return Boolean.parseBoolean(primaryKeyParam);
        }
        return true;
    }


    /**
     * Constructs a key that represents all finder methods for a given entity. This key is
     * used to identify and retrieve all finder method names associated with an entity,
     * which are methods used to locate entities based on certain criteria.
     *
     * @param string The entity name for which the finder methods key is to be generated.
     * @return A string representing the key for all finder methods associated with the
     *         entity.
     *
     * @AIGeneratedComment.
     */
    public static String getAllFindersKey(String string)
    {
        return string;
    }


    /**
     * Retrieves the first field name from the provided set that starts with 'new'. This
     * method is useful for identifying fields that are intended to represent new values
     * in a collection of fields, typically used in update operations.
     *
     * @param keySet The set of field names to search through.
     * @return The first field name starting with 'new', or null if no such field is
     *         found.
     *
     * @AIGeneratedComment.
     */
    public static String getFieldStartsWithNew(Set<String> keySet)
    {
        for (String key : keySet)
        {
            if (key.startsWith("new") && keySet.contains(key.substring(3)))
            {
                return key;
            }
        }
        return null;
    }
}
