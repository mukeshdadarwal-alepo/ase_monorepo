/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


// TODO: Auto-generated Javadoc
/**
 * The class AuditTrailDetailVO lists the audit trial details on each update.
 */
public class AuditTrailDetailVO implements Serializable
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The column_name. */
    private String column_name;
    /** The column_value. */
    private String column_value;


    /**
     * Returns the column_name.
     *
     * @return the column_name
     */
    public String getColumn_name()
    {
        return column_name;
    }


    /**
     * Sets the column_name.
     *
     * @param columnName the new column_name
     */
    public void setColumn_name(String columnName)
    {
        column_name = columnName;
    }


    /**
     * Returns the column_value.
     *
     * @return the column_value
     */
    public String getColumn_value()
    {
        return column_value;
    }


    /**
     * Sets the column_value.
     *
     * @param columnValue the new column_value
     */
    public void setColumn_value(String columnValue)
    {
        column_value = columnValue;
    }


    /**
     * Creates the object.
     *
     * @return the audit trail detail vo
     */
    public static AuditTrailDetailVO createObject()
    {
        return new AuditTrailDetailVO();
    }


    @Override
    public String toString()
    {
        return "{column_name:" + column_name + ", column_value " + column_value + "}";
    }
}
