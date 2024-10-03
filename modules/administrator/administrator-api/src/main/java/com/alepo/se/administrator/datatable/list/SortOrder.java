package com.alepo.se.administrator.datatable.list;

/**
 * The SortOrder enum defines the possible orderings (e.g., ascending, descending) that
 * can be applied to a collection of items when sorting. It provides a standardized way to
 * specify the sort direction in sorting algorithms and database queries.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum SortOrder {
    ASC("asc"), DESC("desc");

    private final String value;


    SortOrder(String v)
    {
        value = v;
    }


    public static SortOrder fromValue(String v)
    {
        for (SortOrder c : SortOrder.values())
        {
            if (c.value().equals(v))
            {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }


    public String value()
    {
        return value;
    }
}