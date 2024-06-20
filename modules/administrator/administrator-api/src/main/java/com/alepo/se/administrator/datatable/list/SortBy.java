package com.alepo.se.administrator.datatable.list;

import java.util.HashMap;
import java.util.Map;


/**
 * The SortBy class is used to encapsulate sorting criteria for collections of data.
 *
 * This class provides methods to add and retrieve sorting criteria which can be applied
 * to sort data in a specific order. The criteria are stored internally as a map where the
 * key is the field name and the value is the sort order (ascending or descending).
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SortBy
{

    private Map<String, SortOrder> mapOfSorts;


    /**
     * Constructor for creating an instance of SortBy. This constructor initializes a new
     * SortBy object that can be used to hold sorting criteria. Sorting criteria can then
     * be added to it using the addSort methods.
     *
     * @AIGeneratedComment.
     */
    public SortBy()
    {
        if (null == mapOfSorts)
        {
            mapOfSorts = new HashMap<String, SortOrder>();
        }
    }


    /**
     * Retrieves the current set of sorting criteria and their respective sort orders.
     * This method returns a map where each entry consists of a field name and the
     * corresponding sort order. This is useful for applying these sorting criteria to a
     * collection of items.
     *
     * @return A map of field names to their sort orders.
     *
     * @AIGeneratedComment.
     */
    public Map<String, SortOrder> getSortBys()
    {
        return mapOfSorts;
    }


    /**
     * Adds a sorting criterion with a default sort order to the current SortBy instance.
     * This method allows for adding just a field name to the list of sorting criteria,
     * using a default sort order, typically ascending.
     *
     * @param sortBy The field name to sort by, with a default sort order applied.
     *
     * @AIGeneratedComment.
     */
    public void addSort(String sortBy)
    {
        mapOfSorts.put(sortBy, SortOrder.ASC);
    }


    /**
     * Adds a sorting criterion to the current SortBy instance. This method allows for
     * adding a field and its corresponding sort order (ascending or descending) to the
     * list of criteria used for sorting a collection of items.
     *
     * @param sortBy The field name to sort by.
     * @param sortOrder The order (ascending or descending) to apply to the sort field.
     *
     * @AIGeneratedComment.
     */
    public void addSort(String sortBy, SortOrder sortOrder)
    {
        mapOfSorts.put(sortBy, sortOrder);
    }
}