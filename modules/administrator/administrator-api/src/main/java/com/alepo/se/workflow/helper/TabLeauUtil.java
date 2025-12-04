package com.alepo.se.workflow.helper;

import com.liferay.petra.string.StringPool;

import org.apache.commons.lang.StringUtils;


/**
 * The TabLeauUtil class provides utility methods for manipulating strings related to
 * search operations in a tableau.
 *
 * This class includes methods to add or remove search strings from a given source string.
 * It is designed to handle common string operations that are frequently used when
 * interacting with tableau search functionality.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TabLeauUtil
{

    /**
     * Adds a searchString to the source string if it is not already present. This method
     * ensures that the searchString is added only once and avoids duplication. The
     * modified source string is then returned.
     *
     * @param source The original string to which the searchString will be added if not
     *            present.
     * @param searchString The string to be added to the source string uniquely.
     * @return The modified source string with the searchString added if it was not
     *         already present.
     *
     * @AIGeneratedComment.
     */
    public static String addUniqueSearchString(String source, String searchString)
    {
        String updatedSource = source;
        if (StringUtils.isNotBlank(source) && StringUtils.isNotBlank(searchString))
        {
            if (source.indexOf(searchString) == -1)
            {
                StringBuilder strBuilder = new StringBuilder(source);
                strBuilder.append(StringPool.COMMA);
                strBuilder.append(searchString);
                updatedSource = strBuilder.toString();
            }
        }
        else
        {
            updatedSource = searchString;
        }
        return updatedSource;
    }


    /**
     * Removes a specified searchString from the source string. If the searchString is
     * found within the source, it is removed from the source string. The method returns
     * the modified source string without the searchString.
     *
     * @param source The original string from which the searchString will be removed.
     * @param searchString The string to be removed from the source string.
     * @return The source string with the searchString removed, or the original source
     *         string if the searchString is not found.
     *
     * @AIGeneratedComment.
     */
    public static String removeSearchString(String source, String searchString)
    {
        String updatedSource = source;
        if (StringUtils.isNotBlank(source) && StringUtils.isNotBlank(searchString))
        {
            if (source.indexOf(searchString) != -1)
            {
                updatedSource = StringUtils.remove(updatedSource, searchString);
            }
        }
        return updatedSource;
    }
}
