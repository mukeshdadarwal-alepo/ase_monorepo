package com.alepo.se.administrator.datatable.list;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;


/**
 * Represents the specifications of a column in a DataTable.
 *
 * This class encapsulates the properties of a DataTable column such as its name, data,
 * and index, providing methods to get and set these properties. It is typically used in
 * the context of dynamic table generation where column specifications are required to
 * render the table correctly.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataTableColumnSpecs
{

    private int index;
    private String data;
    private String name;
    private boolean searchable;
    private boolean orderable;
    private String search;
    private boolean regex;
    private String sortDir;


    /**
     * Constructs a new DataTableColumnSpecs instance, initializing the column
     * specifications based on the provided HTTP request parameters and sort order map.
     *
     * @param request The HTTP request containing parameters for initializing column
     *            specs.
     * @param mapOfSortOrder The mapping of column indices to their respective sort
     *            orders.
     * @param i The initial index for the column specs.
     *
     * @AIGeneratedComment.
     */
    public DataTableColumnSpecs(HttpServletRequest request, Map<Integer, String> mapOfSortOrder, int i)
    {
        this.setIndex(i);
        prepareColumnSpecs(request, mapOfSortOrder, i);
    }


    /**
     * Prepares the column specifications based on the provided request parameters and
     * sort order mapping. This method is typically used internally to configure column
     * specs for DataTables.
     *
     * @param request The incoming HTTP request containing parameters for column specs.
     * @param mapOfSortOrder The mapping of column indices to their respective sort
     *            orders.
     * @param i The index of the column to prepare specs for.
     *
     * @AIGeneratedComment.
     */
    private void prepareColumnSpecs(HttpServletRequest request, Map<Integer, String> mapOfSortOrder, int i)
    {
        this.setData(request.getParameter("columns[" + i + "][data]"));
        this.setName(request.getParameter("columns[" + i + "][name]"));
        this.setOrderable(Boolean.valueOf(request.getParameter("columns[" + i + "][orderable]")));
        this.setRegex(Boolean.valueOf(request.getParameter("columns[" + i + "][search][regex]")));
        this.setSearch(request.getParameter("columns[" + i + "][search][value]"));
        this.setSearchable(Boolean.valueOf(request.getParameter("columns[" + i + "][searchable]")));
        if (mapOfSortOrder.containsKey(i))
        {
            this.setSortDir(mapOfSortOrder.get(i));
        }
    }


    /**
     * Retrieves the index property of the current instance.
     *
     * @return The current index value.
     *
     * @AIGeneratedComment.
     */
    public int getIndex()
    {
        return index;
    }


    /**
     * Sets the index property of the current instance.
     *
     * @param index The new index value to set.
     *
     * @AIGeneratedComment.
     */
    public void setIndex(int index)
    {
        this.index = index;
    }


    /**
     * Retrieves the data property of the current instance.
     *
     * @return The current data value.
     *
     * @AIGeneratedComment.
     */
    public String getData()
    {
        return data;
    }


    /**
     * Sets the data property of the current instance.
     *
     * @param data The new data value to set.
     *
     * @AIGeneratedComment.
     */
    public void setData(String data)
    {
        this.data = data;
    }


    /**
     * Retrieves the name property of the current instance.
     *
     * @return The current name value.
     *
     * @AIGeneratedComment.
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name property of the current instance.
     *
     * @param name The new name value to set.
     *
     * @AIGeneratedComment.
     */
    public void setName(String name)
    {
        this.name = name;
    }


    /**
     * Determines whether a column in a tabular data structure is searchable. This method
     * returns true if the column can be included in search operations, otherwise false.
     *
     * @return A boolean indicating if the column is searchable.
     *
     * @AIGeneratedComment.
     */
    public boolean isSearchable()
    {
        return searchable;
    }


    /**
     * Sets the searchable status of a column in a tabular data structure. When set to
     * true, the column will be included in search operations.
     *
     * @param searchable A boolean flag indicating whether the column is searchable.
     *
     * @AIGeneratedComment.
     */
    public void setSearchable(boolean searchable)
    {
        this.searchable = searchable;
    }


    /**
     * Indicates whether a column in a tabular data structure is orderable. This method
     * returns true if the column can be sorted, otherwise false.
     *
     * @return A boolean indicating if the column is orderable.
     *
     * @AIGeneratedComment.
     */
    public boolean isOrderable()
    {
        return orderable;
    }


    /**
     * Sets the orderable status of a column in a tabular data structure. When set to
     * true, the column will be orderable, allowing sorting operations to be performed on
     * it.
     *
     * @param orderable A boolean flag indicating whether the column is orderable.
     *
     * @AIGeneratedComment.
     */
    public void setOrderable(boolean orderable)
    {
        this.orderable = orderable;
    }


    /**
     * Retrieves the current search term used for filtering data in a tabular data
     * structure. This method returns the search term as a string.
     *
     * @return The current search term as a string.
     *
     * @AIGeneratedComment.
     */
    public String getSearch()
    {
        return search;
    }


    /**
     * Sets the search term for filtering data within a tabular data structure. This
     * method accepts a string that represents the search term to be used for filtering
     * the data.
     *
     * @param search The search term as a string.
     *
     * @AIGeneratedComment.
     */
    public void setSearch(String search)
    {
        this.search = search;
    }


    /**
     * Checks if the current search pattern is set to be treated as a regular expression.
     * This method returns true if the search pattern is a regex, and false if it is plain
     * text.
     *
     * @return A boolean indicating whether the search pattern is a regular expression.
     *
     * @AIGeneratedComment.
     */
    public boolean isRegex()
    {
        return regex;
    }


    /**
     * Configures whether the search pattern should be treated as a regular expression.
     * When set to true, the search string will be interpreted as a regex pattern,
     * otherwise as plain text.
     *
     * @param regex A boolean flag indicating if the search pattern is a regular
     *            expression.
     *
     * @AIGeneratedComment.
     */
    public void setRegex(boolean regex)
    {
        this.regex = regex;
    }


    /**
     * Retrieves the current sorting direction set for a column in a tabular data
     * structure. The returned string indicates the sorting order, which can be 'asc' for
     * ascending or 'desc' for descending.
     *
     * @return The current sort direction as a string, either 'asc' or 'desc'.
     *
     * @AIGeneratedComment.
     */
    public String getSortDir()
    {
        return sortDir;
    }


    /**
     * Sets the direction of sorting for a column in a tabular data structure. This method
     * accepts a string representing the sort direction, typically 'asc' for ascending or
     * 'desc' for descending order, and applies it to the column's sorting behavior.
     *
     * @param sortDir The direction of sorting, either 'asc' or 'desc'.
     *
     * @AIGeneratedComment.
     */
    public void setSortDir(String sortDir)
    {
        this.sortDir = sortDir;
    }
}