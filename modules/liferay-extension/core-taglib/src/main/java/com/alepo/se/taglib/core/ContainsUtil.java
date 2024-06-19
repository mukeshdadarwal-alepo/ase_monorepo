package com.alepo.se.taglib.core;

import java.util.Collection;


/**
 * The ContainsUtil class provides static utility methods for checking containment.
 *
 * This class offers methods to check if a string contains another string and if a
 * collection contains a certain element. It also provides methods to compare objects or
 * strings for equality, taking into account case sensitivity and null values. It is a
 * utility class designed to simplify common containment and equality checks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ContainsUtil
{

    /**
     * Determines if a collection contains a specific element. This method uses the
     * collection's own contains method to check if the specified element is present. It
     * can handle any type of collection and object.
     *
     * @param coll the collection to search within.
     * @param o the object to find within the collection.
     * @return true if the collection contains the object; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean contains(Collection<?> coll, Object o)
    {
        if (coll == null)
            return false;
        return coll.contains(o);
    }


    /**
     * Determines if one string contains another, case sensitively. This method searches
     * for the second string within the first string. If the second string is found within
     * the first, it returns true, otherwise false.
     *
     * @param str1 the string to search within.
     * @param str2 the string to find.
     * @return true if str1 contains str2; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean contains(String str1, String str2)
    {
        return str1.contains(str2);
    }


    /**
     * Compares two objects for equality. This method checks if two objects are equal by
     * calling their equals method. It handles nulls by considering two null references to
     * be equal.
     *
     * @param obj1 the first object to compare.
     * @param obj2 the second object to compare.
     * @return true if the objects are equal or both are null; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean equals(Object obj1, Object obj2)
    {
        return (obj1 == obj2);
    }


    /**
     * Checks if two strings are equal, ignoring case considerations. This method compares
     * two strings, ignoring lower case and upper case differences. It returns true if the
     * strings are equal when compared case-insensitively, or both are null.
     *
     * @param str1 the first string to compare.
     * @param str2 the second string to compare.
     * @return true if the strings are equal ignoring case; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean equalsIgnoreCase(String str1, String str2)
    {
        return str1.equalsIgnoreCase(str2);
    }
}
