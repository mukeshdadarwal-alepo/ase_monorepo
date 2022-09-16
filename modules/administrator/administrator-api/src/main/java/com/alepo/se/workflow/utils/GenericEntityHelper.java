/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;


/**
 * The class GenericEntityHelper creates a entity in the form of a generic value and write
 * it to the database.
 * 
 */
public final class GenericEntityHelper
{

    /**
     * Instantiates a new generic entity helper.
     */
    private GenericEntityHelper()
    {
    }


    /**
     * Returns the valid entity class.
     *
     * @param configurationParam the configuration param
     * @return the class
     * @throws ClassNotFoundException the class not found exception
     */
    public static Class<?> validEntityClass(String configurationParam) throws ClassNotFoundException
    {
        Bundle appBundle = FrameworkUtil.getBundle(GenericEntityHelper.class);
        Class<?> appClass = appBundle.loadClass(configurationParam);
        return appClass;
    }


    /**
     * Checks whether the primary key is generated.
     *
     * @param primaryKeyParam the primary key param
     * @return true, if is primary key generate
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
     * Returns the finders key.
     *
     * @param string the string
     * @return the all finders key
     */
    public static String getAllFindersKey(String string)
    {
        return string;
    }


    /**
     * Returns the field that starts with new key.
     *
     * @param keySet the key set
     * @return the field starts with new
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
