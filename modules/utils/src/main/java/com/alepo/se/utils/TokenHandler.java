package com.alepo.se.utils;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The TokenHandler class provides static utility methods for manipulating strings with
 * tokens. It includes methods for adding and removing tokens from strings, which are
 * often used in parsing and formatting tasks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class TokenHandler
{

    /**
     * Private constructor to prevent instantiation of the utility class. This class is
     * designed to provide static methods for token handling and is not meant to be
     * instantiated.
     *
     * @AIGeneratedComment.
     */
    private TokenHandler()
    {
    }


    /**
     * Removes the first occurrence of the specified token from the given string. This
     * method is often used to clean up a string by removing a specific unwanted token.
     * 
     * @param string The string from which the token is to be removed.
     * @param token The token string to be removed from the original string.
     * @return The modified string with the specified token removed.
     *
     * @AIGeneratedComment.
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
     * Removes the first occurrence of any of the specified tokens from the given string.
     * This method is useful for stripping unwanted tokens from a string before further
     * processing.
     * 
     * @param string The string from which tokens are to be removed.
     * @param tokens An array of token strings to be removed from the original string.
     * @return The modified string with the first occurrence of any token removed.
     *
     * @AIGeneratedComment.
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
     * Appends the specified tokens to the end of the given string. This method is
     * typically used to add delimiters or other token sequences to a string for further
     * processing.
     * 
     * @param string The original string to which tokens will be added.
     * @param tokens The string tokens to add to the original string.
     * @return The new string with the tokens appended.
     *
     * @AIGeneratedComment.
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
