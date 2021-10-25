package com.alepo.se.taglib.core;

import java.util.Collection;


public class ContainsUtil
{

    public static boolean contains(Collection<?> coll, Object o)
    {
        if (coll == null)
            return false;
        return coll.contains(o);
    }


    public static boolean contains(String str1, String str2)
    {
        return str1.contains(str2);
    }


    public static boolean equals(Object obj1, Object obj2)
    {
        return (obj1 == obj2);
    }


    public static boolean equalsIgnoreCase(String str1, String str2)
    {
        return str1.equalsIgnoreCase(str2);
    }
}
