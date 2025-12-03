package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;

import java.util.Map;
import java.util.Map.Entry;

import org.json.JSONArray;
import org.json.JSONObject;


/**
* Purpose of this class is to convert the serialized object into a proper JSON response
* format if the internal call has been made through delegate handler
*
* @author mukesh.dadarwal
*/
public class ResponseBuilder
{

    /**
     * Creates the response object as a JSON object.
     *
     * @param delegateResponse the delegate response
     * @return the JSON object
     */
    public static JSONObject createResponseObject(DelegateResponse delegateResponse)
    {
        if (delegateResponse == null || !delegateResponse.isSucceeded())
        {
            JSONObject jsonResponse = new JSONObject();
            return jsonResponse;
        }
        return processDelegateResponse(delegateResponse);
    }


    /**
     * Processes a DelegateResponse into a JSON object.
     *
     * @param delegateResponse the delegate response
     * @return the JSON object
     */
    private static JSONObject processDelegateResponse(DelegateResponse delegateResponse)
    {
        JSONObject jsonResponse = new JSONObject();
        if (delegateResponse == null)
        {
            return jsonResponse;
        }
        Map<String, Object> keyparamMap = delegateResponse.getKeyparamMap();
        for (Entry<String, Object> entry : keyparamMap.entrySet())
        {
            if (entry.getKey().equals("rowMap"))
            {
                jsonResponse.put(entry.getKey(), getJsonArray(entry));
            }
            else if (entry.getValue() instanceof DelegateResponse)
            {
                jsonResponse.put(entry.getKey(), processDelegateResponse((DelegateResponse) entry.getValue()));
            }
            else if (entry.getValue() instanceof Map)
            {
                jsonResponse.put(entry.getKey(), processMap((Map<String, Object>) entry.getValue()));
            }
            else
            {
                String value = String.valueOf(entry.getValue());
                value = value.equalsIgnoreCase("NULL") ? StringPool.BLANK : value;
                jsonResponse.put(entry.getKey(), value);
            }
        }
        return jsonResponse;
    }


    /**
     * Processes a Map into a JSON object.
     *
     * @param map the map to process
     * @return the JSON object
     */
    private static JSONObject processMap(Map<String, Object> map)
    {
        JSONObject jsonObject = new JSONObject();
        for (Entry<String, Object> entry : map.entrySet())
        {
            if (entry.getValue() instanceof DelegateResponse)
            {
                jsonObject.put(entry.getKey(), processDelegateResponse((DelegateResponse) entry.getValue()));
            }
            else if (entry.getValue() instanceof Map)
            {
                jsonObject.put(entry.getKey(), processMap((Map<String, Object>) entry.getValue()));
            }
            else
            {
                String value = String.valueOf(entry.getValue());
                value = value.equalsIgnoreCase("NULL") ? StringPool.BLANK : value;
                jsonObject.put(entry.getKey(), value);
            }
        }
        return jsonObject;
    }


    /**
     * Converts the entry to a JSON array for rowMap.
     *
     * @param entry the entry
     * @return the JSON array
     */
    @SuppressWarnings("unchecked")
    private static JSONArray getJsonArray(Entry<String, Object> entry)
    {
        JSONArray jsonArray = new JSONArray();
        if (entry.getValue() instanceof Map[])
        {
            Map<String, String>[] maps = (Map[]) entry.getValue();
            for (Map<String, String> map : maps)
            {
                JSONObject jsonObject = new JSONObject();
                for (Entry<String, String> newEntry : map.entrySet())
                {
                    String value = String.valueOf(newEntry.getValue());
                    value = value.equalsIgnoreCase("NULL") ? StringPool.BLANK : value;
                    jsonObject.put(newEntry.getKey(), value);
                }
                jsonArray.put(jsonObject);
            }
        }
        else if (entry.getValue() instanceof DelegateResponse)
        {
            jsonArray.put(processDelegateResponse((DelegateResponse) entry.getValue()));
        }
        return jsonArray;
    }
}