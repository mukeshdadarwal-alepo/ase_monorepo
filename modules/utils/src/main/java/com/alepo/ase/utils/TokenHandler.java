/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class TokenHandler provides the utility methods to add, update, delete or modify the tokens.
 */
public final class TokenHandler
{

    /**
     * Instantiates a new token handler.
     */
    private TokenHandler()
    {
    }


    /**
     * Removes the single token.
     *
     * @param string the string
     * @param token the token
     * @return the string
     */
    public static String removeSingleToken(String string, String token)
    {
        String[] array = string.split(",");
        boolean first = true;
        List<String> list = new ArrayList<String>();
        for (int index = 0; index < array.length; index++)
        {
            if (first && array[index].equals(token))
            {
                first = false;
            }
            else
            {
                list.add(array[index]);
            }
        }
        return StringUtils.join(list, ",");
    }


    /**
     * Removes the single token.
     *
     * @param string the string
     * @param tokens the tokens
     * @return the string
     */
    public static String removeSingleToken(String string, String[] tokens)
    {
        String newString = string;
        for (String token : tokens)
        {
            newString = removeSingleToken(newString, token);
        }
        return newString;
    }


    /**
     * Adds the token.
     *
     * @param string the string
     * @param tokens the tokens
     * @return the string
     */
    public static String addToken(String string, String tokens)
    {
        List<String> list = new ArrayList<String>();
        if (StringUtils.isEmpty(string))
        {
            return tokens;
        }
        else
        {
            if (!StringUtils.isEmpty(string))
            {
                for (String str : string.split(","))
                {
                    list.add(str);
                }
            }
            if (!StringUtils.isEmpty(tokens))
            {
                for (String str : tokens.split(","))
                {
                    list.add(str);
                }
            }
        }
        return StringUtils.join(list, ",");
    }
}
