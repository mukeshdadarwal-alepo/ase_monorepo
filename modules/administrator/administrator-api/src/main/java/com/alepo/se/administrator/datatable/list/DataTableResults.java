package com.alepo.se.administrator.datatable.list;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

import java.util.List;


/**
 * Represents the results of a query in a format suitable for data tables.
 *
 * This class is designed to hold the results of a database query, including information
 * such as the total number of records, the number of records after filtering, and the
 * actual list of data objects to be displayed. It is typically used in server-side
 * processing for data tables that require pagination, sorting, and filtering
 * functionalities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataTableResults
{

    private String draw;
    private String recordsFiltered;
    private String recordsTotal;
    @SerializedName("data")
    List listOfDataObjects;


    /**
     * Converts the data table results to a JSON string.
     *
     * This method serializes the DataTableResults object into a JSON formatted string.
     * This is typically used to send the data table's state to the client-side for
     * rendering or further processing.
     *
     * @return The JSON representation of the data table results.
     *
     * @AIGeneratedComment.
     */
    public String getJson()
    {
        return new Gson().toJson(this);
    }


    /**
     * Retrieves the draw counter of the data table.
     *
     * This method returns the draw counter value as a string, which is used by
     * client-side data tables to sync Ajax requests for server-side processing.
     *
     * @return The draw counter as a string.
     *
     * @AIGeneratedComment.
     */
    public String getDraw()
    {
        return draw;
    }


    /**
     * Sets the draw counter for the data table.
     *
     * This method is used to set the draw counter which is typically used by data tables
     * to ensure that the Ajax returns from server-side processing requests are drawn in
     * sequence and not out of order.
     *
     * @param draw The string representing the draw counter.
     *
     * @AIGeneratedComment.
     */
    public void setDraw(String draw)
    {
        this.draw = draw;
    }


    /**
     * Retrieves the number of records after filtering.
     *
     * This method returns the number of records that are available after filters have
     * been applied, as a string. It is useful for letting the user know how many records
     * are being displayed after their filters have been taken into account.
     *
     * @return The number of filtered records as a string.
     *
     * @AIGeneratedComment.
     */
    public String getRecordsFiltered()
    {
        return recordsFiltered;
    }


    /**
     * Sets the number of records after filtering.
     *
     * This method is used to set the count of records that are available after any
     * filters have been applied. This count is used to inform the user of the number of
     * records that match their filtering criteria.
     *
     * @param recordsFiltered The string representing the number of filtered records.
     *
     * @AIGeneratedComment.
     */
    public void setRecordsFiltered(String recordsFiltered)
    {
        this.recordsFiltered = recordsFiltered;
    }


    /**
     * Retrieves the total number of records.
     *
     * This method returns the total number of records that the data table can display, as
     * a string. It is typically used in conjunction with pagination features to indicate
     * to the user how many total entries are available.
     *
     * @return The total number of records as a string.
     *
     * @AIGeneratedComment.
     */
    public String getRecordsTotal()
    {
        return recordsTotal;
    }


    /**
     * Sets the total number of records for the data table.
     *
     * This method updates the total record count which represents the total number of
     * entries that can be displayed in the data table. This is often used for pagination
     * purposes to inform the user of the total available records.
     *
     * @param recordsTotal The string representing the total number of records.
     *
     * @AIGeneratedComment.
     */
    public void setRecordsTotal(String recordsTotal)
    {
        this.recordsTotal = recordsTotal;
    }


    /**
     * Retrieves the list of data objects managed by this data table.
     *
     * This method returns the current list of data objects that have been set for this
     * instance of the DataTableResults. It is useful for accessing the data after it has
     * been set, for example, when rendering the data table.
     *
     * @return The list of data objects.
     *
     * @AIGeneratedComment.
     */
    public List getListOfDataObjects()
    {
        return listOfDataObjects;
    }


    /**
     * Sets the list of data objects to be used in the data table.
     *
     * This method is used to update the internal list of data objects that the
     * DataTableResults object will manage. These data objects are typically the results
     * retrieved from a database query, ready to be displayed or processed.
     *
     * @param listOfDataObjects The list of data objects to set.
     *
     * @AIGeneratedComment.
     */
    public void setListOfDataObjects(List listOfDataObjects)
    {
        this.listOfDataObjects = listOfDataObjects;
    }
}
