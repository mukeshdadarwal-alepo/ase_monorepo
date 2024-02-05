/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.processor.list;

// TODO: Auto-generated Javadoc
/**
 * The class TableData is used to set and process the table data request and return the
 * table column name.
 */
public class TableData
{

    /** The column name. */
    private String columnName;
    /** The condition. */
    private String condition;


    /**
     * Returns the column name.
     *
     * @return the column name
     */
    public String getColumnName()
    {
        return columnName;
    }


    /**
     * Sets the column name.
     *
     * @param columnName the new column name
     */
    public void setColumnName(String columnName)
    {
        this.columnName = columnName;
    }


    /**
     * Returns the condition.
     *
     * @return the condition
     */
    public String getCondition()
    {
        return condition;
    }


    /**
     * Sets the condition.
     *
     * @param condition the new condition
     */
    public void setCondition(String condition)
    {
        this.condition = condition;
    }


    /**
     * Sets the key value.
     *
     * @param columnName the column name
     * @param condition the condition
     * @return the table data
     */
    public static TableData setKeyValue(String columnName, String condition)
    {
        TableData tableData = new TableData();
        tableData.setColumnName(columnName);
        tableData.setCondition(condition);
        return tableData;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        return "columnName=" + columnName + ", condition=" + condition + "\n";
    }
}
