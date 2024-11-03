package com.alepo.se.administrator.datatable.list;

import java.util.HashMap;
import java.util.Map;


/**
 * The FilterBy class provides mechanisms for building and applying filter criteria to a
 * set of data.
 *
 * This class allows clients to specify individual filters or a global search flag, manage
 * the filters, and retrieve the current set of filters. It is typically used in scenarios
 * where data needs to be filtered based on user input or other dynamic criteria.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class FilterBy
{

    private Map<String, String> mapOfFilters;
    private boolean globalSearch;


    /**
     * Constructor for the FilterBy class. Initializes a new instance of the FilterBy
     * class with no filters set.
     *
     * @AIGeneratedComment.
     */
    public FilterBy()
    {
        if (null == mapOfFilters)
        {
            mapOfFilters = new HashMap<String, String>();
        }
    }


    /**
     * Retrieves the current map of filters. This method returns a map containing all the
     * filter criteria set so far, where each key is a column name and each value is the
     * corresponding filter term.
     *
     * @return The map of current filter criteria.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getMapOfFilters()
    {
        return mapOfFilters;
    }


    /**
     * Sets the map of filters with the provided map. This method overwrites any existing
     * filters with the new set provided in the map.
     *
     * @param mapOfFilters A map containing key-value pairs where each key is a column
     *            name and each value is the corresponding filter term.
     *
     * @AIGeneratedComment.
     */
    public void setMapOfFilters(Map<String, String> mapOfFilters)
    {
        this.mapOfFilters = mapOfFilters;
    }


    /**
     * Adds a filter criterion to the current set of filters. This method allows adding a
     * key-value pair where the key represents the column to be filtered, and the value is
     * the filter term.
     *
     * @param filterColumn The column name on which the filter should be applied.
     * @param filterValue The value to filter by in the specified column.
     *
     * @AIGeneratedComment.
     */
    public void addFilter(String filterColumn, String filterValue)
    {
        mapOfFilters.put(filterColumn, filterValue);
    }


    /**
     * Checks if the global search flag is set for the filter criteria. This method is
     * typically used to determine if the filter should apply across all searchable fields
     * or be restricted to specific ones.
     *
     * @return A boolean value indicating if the global search is enabled (true) or not
     *         (false).
     *
     * @AIGeneratedComment.
     */
    public boolean isGlobalSearch()
    {
        return globalSearch;
    }


    /**
     * Sets the global search flag for the filter criteria. When set to true, the filter
     * will apply to all searchable fields.
     *
     * @param globalSearch A boolean value indicating whether the search should be global
     *            (true) or specific (false).
     *
     * @AIGeneratedComment.
     */
    public void setGlobalSearch(boolean globalSearch)
    {
        this.globalSearch = globalSearch;
    }
}