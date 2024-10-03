package com.alepo.se.administrator.processor.list;

/**
 * Represents the data associated with a table in a database.
 *
 * The TableData class encapsulates the properties of a database table, such as column
 * names and conditions, and provides methods to set and retrieve these properties. It can
 * be used in various database operations to represent rows, conditions, or updates.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TableData
{

    private String columnName;
    private String condition;


    /**
     * Retrieves the column name of the TableData instance. This method returns the column
     * name set in the TableData object, which can be used to identify the column in a
     * database table that this object refers to.
     *
     * @return The column name as a String.
     *
     * @AIGeneratedComment.
     */
    public String getColumnName()
    {
        return columnName;
    }


    /**
     * Sets the column name for the TableData instance. This method updates the column
     * name field of the TableData object, which is used to reference a specific column in
     * a database table.
     *
     * @param columnName The name of the column to be set.
     *
     * @AIGeneratedComment.
     */
    public void setColumnName(String columnName)
    {
        this.columnName = columnName;
    }


    /**
     * Retrieves the condition of the TableData instance. This method returns the current
     * condition set in the TableData object, which could be used in database operations
     * to apply filters or criteria.
     *
     * @return The current condition as a String.
     *
     * @AIGeneratedComment.
     */
    public String getCondition()
    {
        return condition;
    }


    /**
     * Sets the condition for the TableData instance. This method updates the condition
     * field of the TableData object, which may represent a filter or a specific criteria
     * used in database queries.
     *
     * @param condition The condition as a String to be set for this TableData.
     *
     * @AIGeneratedComment.
     */
    public void setCondition(String condition)
    {
        this.condition = condition;
    }


    /**
     * Creates a new TableData object with specified column name and condition. This
     * static method acts as a factory for creating TableData instances with initial
     * key-value pairs set, which can be used to represent a row or a condition in a
     * table.
     *
     * @param columnName The name of the column to set.
     * @param condition The condition to associate with the column.
     * @return A new TableData instance with the specified key-value pair.
     *
     * @AIGeneratedComment.
     */
    public static TableData setKeyValue(String columnName, String condition)
    {
        TableData tableData = new TableData();
        tableData.setColumnName(columnName);
        tableData.setCondition(condition);
        return tableData;
    }


    /**
     * Provides a string representation of the TableData object. This method overrides the
     * default toString method and provides a custom string that typically includes the
     * class name and its fields. This can be used for logging or debugging purposes.
     *
     * @return A string representation of the TableData object.
     *
     * @AIGeneratedComment.
     */
    public String toString()
    {
        return "columnName=" + columnName + ", condition=" + condition + "\n";
    }
}
