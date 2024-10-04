package com.alepo.se.batchjob.processor;

import com.liferay.portal.kernel.json.JSONObject;


/**
 * The IndexMapper class is responsible for mapping index values to corresponding JSON
 * objects.
 *
 * This class provides methods to set and retrieve both index values and the associated
 * JSON objects, allowing for easy manipulation and access of data within the class.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class IndexMapper
{

    private String index;
    private JSONObject jsonObject;


    /**
     * Retrieves the index value associated with this IndexMapper instance.
     *
     * @return The current index value as a String.
     *
     * @AIGeneratedComment.
     */
    public String getIndex()
    {
        return index;
    }


    /**
     * Sets the index value that this IndexMapper instance should use.
     *
     * @param index The index value to set.
     *
     * @AIGeneratedComment.
     */
    public void setIndex(String index)
    {
        this.index = index;
    }


    /**
     * Retrieves the JSON object associated with this IndexMapper instance.
     *
     * @return The current JSONObject.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getJsonObject()
    {
        return jsonObject;
    }


    /**
     * Sets the JSON object that this IndexMapper instance should use.
     *
     * @param jsonObject The JSONObject to set.
     *
     * @AIGeneratedComment.
     */
    public void setJsonObject(JSONObject jsonObject)
    {
        this.jsonObject = jsonObject;
    }
}
