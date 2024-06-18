package com.alepo.se.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;


/**
 * Manages the retrieval of localized resources for an application.
 *
 * This class provides functionality to read strings from a ResourceBundle, allowing the
 * application to support multiple locales by providing localized text strings. It is
 * designed to handle the complexities of resource bundle caching and retrieval based on
 * the user's locale.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ResourceBundleReader
{

    private static final Map<Locale, ResourceBundleReader> RESOURCE_BUNDELS_MAP = new HashMap<Locale, ResourceBundleReader>();
    private final ResourceBundle bundle;


    /**
     * Constructor for ResourceBundleReader. Initializes the reader with the specified
     * locale, setting up the resource bundle.
     *
     * @param locale The Locale object representing the desired locale for resource bundle
     *            retrieval.
     *
     * @AIGeneratedComment.
     */
    private ResourceBundleReader(Locale locale)
    {
        bundle = ResourceBundle.getBundle("resources.Error_Messages", locale);
    }


    /**
     * Provides a singleton instance of ResourceBundleReader for the specified locale.
     * This method ensures that there is only one ResourceBundleReader instance per
     * locale.
     *
     * @param locale The Locale object representing the desired locale for resource bundle
     *            retrieval.
     * @return The singleton instance of ResourceBundleReader for the specified locale.
     *
     * @AIGeneratedComment.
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
     * Fetches the localized string for the given key from the resource bundle. If the key
     * is not found, the key itself is returned.
     *
     * @param key The key for the localized string to retrieve.
     * @return The localized string corresponding to the key, or the key itself if not
     *         found in the resource bundle.
     *
     * @AIGeneratedComment.
     */
    public String getString(String key)
    {
        return bundle.getString(key);
    }


    /**
     * Retrieves the resource bundle associated with the current locale. This bundle is
     * used to get localized text strings for the application's user interface.
     *
     * @return The ResourceBundle object for the current locale.
     *
     * @AIGeneratedComment.
     */
    public ResourceBundle getBundle()
    {
        return bundle;
    }
}
