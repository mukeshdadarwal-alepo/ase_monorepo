package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


/**
 * The AuditTrailDetailVO class represents a single detail of an audit trail record. It is
 * used to store and manipulate the audit information of a specific column within a
 * database record. This class implements Serializable to allow its instances to be
 * serialized for storage or transmission.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailDetailVO implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String column_name;
    private String column_value;


    /**
     * Retrieves the name of a column in the audit trail detail. This method is used to
     * access the name of the column stored in the column_name field of the object.
     *
     * @return The name of the column as a string.
     *
     * @AIGeneratedComment.
     */
    public String getColumn_name()
    {
        return column_name;
    }


    /**
     * Sets the name of a column in the audit trail detail. This method allows the user to
     * update the name of the column that is being audited.
     *
     * @param columnName The new name to be set for the column.
     *
     * @AIGeneratedComment.
     */
    public void setColumn_name(String columnName)
    {
        column_name = columnName;
    }


    /**
     * Retrieves the value of a column in the audit trail detail. This method is used to
     * access the value stored in the column_value field of the object.
     *
     * @return The value of the column as a string.
     *
     * @AIGeneratedComment.
     */
    public String getColumn_value()
    {
        return column_value;
    }


    /**
     * Sets the value of a column in the audit trail detail. This method allows the user
     * to update the value associated with a particular column.
     *
     * @param columnValue The new value to be set for the column.
     *
     * @AIGeneratedComment.
     */
    public void setColumn_value(String columnValue)
    {
        column_value = columnValue;
    }


    /**
     * Factory method for creating a new instance of AuditTrailDetailVO. This method
     * encapsulates the creation logic and provides a simple way to create new instances
     * of the AuditTrailDetailVO class without exposing the construction logic.
     *
     * @return A new instance of AuditTrailDetailVO.
     *
     * @AIGeneratedComment.
     */
    public static AuditTrailDetailVO createObject()
    {
        return new AuditTrailDetailVO();
    }


    /**
     * Converts the audit trail detail into a string representation. This method is used
     * to obtain a human-readable representation of the audit trail detail, which
     * typically includes the column name and value.
     *
     * @return A string representation of the AuditTrailDetailVO object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{column_name:" + column_name + ", column_value " + column_value + "}";
    }
}
