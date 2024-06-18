package com.alepo.se.administrator.datatable.list;

/**
 * The SortableColumns class represents a collection of columns that can be sorted.
 *
 * This class provides methods to set and get the properties of columns such as name,
 * index, and sorting direction. It is typically used in the context of table or grid
 * views where columns need to be dynamically sorted by the user.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SortableColumns
{

    private int index;
    private int name;
    private SortOrder sortDir;


    /**
     * Retrieves the index of a column within a sortable data structure. This method is
     * typically used to determine the column's position for display or processing
     * purposes.
     *
     * @return The index representing the column's position.
     *
     * @AIGeneratedComment.
     */
    public int getIndex()
    {
        return index;
    }


    /**
     * Assigns an index to a column within a sortable data structure. This index is used
     * to maintain the order of columns and is often used in conjunction with sorting
     * functionality.
     *
     * @param index The position index of the column.
     *
     * @AIGeneratedComment.
     */
    public void setIndex(int index)
    {
        this.index = index;
    }


    /**
     * Retrieves the name identifier of a column. This method is used to obtain the
     * identifier that has been set for a column, which is useful for reference in sorting
     * algorithms.
     *
     * @return The integer identifier of the column.
     *
     * @AIGeneratedComment.
     */
    public int getName()
    {
        return name;
    }


    /**
     * Sets the name identifier for a column in a sortable data structure. This is
     * typically used to assign a unique identifier to each column for sorting purposes.
     *
     * @param name The integer identifier for the column.
     *
     * @AIGeneratedComment.
     */
    public void setName(int name)
    {
        this.name = name;
    }


    /**
     * Retrieves the current sorting direction of a column. This method allows for
     * querying the sort direction to apply appropriate sorting logic elsewhere in the
     * application.
     *
     * @return The current SortOrder value representing the sorting direction of the
     *         column.
     *
     * @AIGeneratedComment.
     */
    public SortOrder getSortDir()
    {
        return sortDir;
    }


    /**
     * Sets the sorting direction for a column in a sortable data structure. This method
     * is typically used to change the sort order from ascending to descending, or vice
     * versa.
     *
     * @param sortDir The SortOrder enum value indicating the desired sorting direction.
     *
     * @AIGeneratedComment.
     */
    public void setSortDir(SortOrder sortDir)
    {
        this.sortDir = sortDir;
    }
}
