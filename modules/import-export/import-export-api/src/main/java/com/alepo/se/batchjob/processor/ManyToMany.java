package com.alepo.se.batchjob.processor;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;


public class ManyToMany
{

    private String entity;
    private List<String> dependentEntities = new ArrayList<String>();
    private Map<String, String> entityKeyMap = new HashMap<String, String>();
    private List<String> dependentKeys = new ArrayList<String>();
    private String stopperKey;
    private String starterKey;
    private JSONObject jObject;
    private JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
    private Map<String, String> defaultContainer = new HashMap<String, String>();


    public ManyToMany(JSONObject jObject)
    {
        String str = jObject.getString("foreignkeys");
        String[] arr = str.split(",");
        int count = 0;
        int length = arr.length - 1;
        for (String s : arr)
        {
            String[] sArray = s.split(Pattern.quote("."));
            entityKeyMap.put(sArray[0], sArray[1]);
            dependentEntities.add(sArray[0]);
            String dependentKey = sArray[1];
            if (dependentKey.contains("="))
            {
                String array[] = dependentKey.split("=");
                defaultContainer.put(array[0], array[1]);
                dependentKey = array[0];
            }
            dependentKeys.add(dependentKey);
            if (count == 0)
            {
                starterKey = sArray[1];
            }
            else if (count == length)
            {
                stopperKey = sArray[1];
            }
            count++;
        }
        this.entity = jObject.getString("entity");
    }


    public JSONArray getJSONArray()
    {
        return jsonArray;
    }


    public List<String> getDependentEntities()
    {
        return dependentEntities;
    }


    public String getEntity()
    {
        return entity;
    }


    public String getStopperKey()
    {
        return stopperKey;
    }


    public String getStarterKey()
    {
        return starterKey;
    }


    public List<String> getDependentkeys()
    {
        return dependentKeys;
    }


    public JSONArray getJsonArray()
    {
        return jsonArray;
    }


    /**
     * Adds the key value pair in the entity depending on the keys defined in ManyToMany
     * attribute in tpl
     * 
     * @param key
     * @param value
     */
    public void add(String key, String value)
    {
        /**
         * If key is a starter key create a new JSON Object.
         */
        if (key.equals(starterKey))
        {
            jObject = JSONFactoryUtil.createJSONObject();
            for (Entry<String, String> e : defaultContainer.entrySet())
            {
                jObject.put(e.getKey(), e.getValue());
            }
        }
        /**
         * Key has to be in set of dependent keys.
         */
        if (dependentKeys.contains(key))
        {
            jObject.put(key, value);
            /**
             * Hack to handle 3 level cascading like planServiceOptions, This hack is not
             * capable of handling the fourth record!!
             */
            if (dependentKeys.indexOf(key) == 1 && dependentKeys.size() == 3)
            {
                if (!defaultContainer.containsKey(key))
                {
                    String keyToRemove = dependentKeys.get(2);
                    jObject.remove(keyToRemove);
                }
            }
            /*
             * Add to JSON array in case the jsonObject is fully loaded.
             */
            if (jObject.length() == dependentKeys.size())
            {
                jsonArray.put(getClone(jObject));
            }
        }
    }


    private JSONObject getClone(JSONObject jsonObject)
    {
        JSONObject newJObject = JSONFactoryUtil.createJSONObject();
        Iterator<String> it = jsonObject.keys();
        while (it.hasNext())
        {
            String k = it.next();
            newJObject.put(k, jsonObject.getString(k));
        }
        return newJObject;
    }
}
