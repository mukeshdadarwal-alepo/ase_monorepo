package com.alepo.se.administrator.datatable.list;

/**
 * The Enum SortOrder.
 */
public enum SortOrder {
    /** The asc. */
    ASC("asc"),
    /** The desc. */
    DESC("desc");

    /** The value. */
    private final String value;


    /**
     * Instantiates a new sort order.
     * 
     * @param v the v
     */
    SortOrder(String v)
    {
        value = v;
    }


    /**
     * From value.
     * 
     * @param v the v
     * @return the sort order
     */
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


    /**
     * Value.
     * 
     * @return the string
     */
    public String value()
    {
        return value;
    }
}