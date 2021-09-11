/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;


// TODO: Auto-generated Javadoc
/**
 * The class ResourceBundleReader manages the resources for a locale using the resource bundle reader.
 */
public final class ResourceBundleReader
{

    /** The resource bundle reader. */
    private static final Map<Locale, ResourceBundleReader> RESOURCE_BUNDELS_MAP = new HashMap<Locale, ResourceBundleReader>();
    /** The bundle. */
    private final ResourceBundle bundle;


    /**
     * Instantiates a new resource bundle reader.
     *
     * @param locale the locale
     */
    private ResourceBundleReader(Locale locale)
    {
        bundle = ResourceBundle.getBundle("resources.Error_Messages", locale);
    }


    /**
     * Returns the single instance of resource bundle reader.
     *
     * @param locale the locale
     * @return single instance of ResourceBundleReader
     */
    public static ResourceBundleReader getInstance(Locale locale)
    {
        if (!RESOURCE_BUNDELS_MAP.containsKey(locale))
        {
            RESOURCE_BUNDELS_MAP.put(locale, new ResourceBundleReader(locale));
        }
        return RESOURCE_BUNDELS_MAP.get(locale);
    }


    /**
     * Returns the string.
     *
     * @param key the key
     * @return the string
     */
    public String getString(String key)
    {
        return bundle.getString(key);
    }


    /**
     * Returns the bundle.
     *
     * @return the bundle
     */
    public ResourceBundle getBundle()
    {
        return bundle;
    }
}
