/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.liferay.petra.string.StringPool;

import org.apache.commons.lang.StringUtils;


/**
 * The class TabLeauUtil is used to add and remove the search string.
 *
 */
public class TabLeauUtil
{

    /**
     * Adds the unique search string.
     *
     * @param source the source
     * @param searchString the search string
     * @return the string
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
     * Removes the search string.
     *
     * @param source the source
     * @param searchString the search string
     * @return the string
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
