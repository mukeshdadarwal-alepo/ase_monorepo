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


/**
 * The ManyToMany class represents relationships where multiple entities are associated
 * with multiple other entities. It is designed to handle complex associations and
 * dependencies among various entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ManyToMany
{

    private String entity;
    /**
     * A list of entities that have dependencies. This list is used to track entities that
     * rely on other entities, which is crucial for maintaining the integrity of
     * operations that involve multiple interdependent entities.
     *
     * @AIGeneratedComment.
     */
    private List<String> dependentEntities = new ArrayList<String>();
    /**
     * Maps entities to their corresponding keys. This map is utilized to associate
     * specific entities with their unique identifiers, allowing for easy retrieval and
     * management of entities based on their keys.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> entityKeyMap = new HashMap<String, String>();
    /**
     * A list of keys that represent dependencies. This list is used to keep track of
     * which entities or configurations are dependent on others, ensuring that all
     * dependencies are accounted for before proceeding with operations.
     *
     * @AIGeneratedComment.
     */
    private List<String> dependentKeys = new ArrayList<String>();
    private String stopperKey;
    private String starterKey;
    private JSONObject jObject;
    private JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
    /**
     * Holds default values for container entities. This map is used to store and retrieve
     * default configuration settings that can be applied to container entities.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> defaultContainer = new HashMap<String, String>();


    /**
     * Constructor for creating a ManyToMany instance with a specified JSONObject.
     *
     * @param jObject The JSONObject to initialize the ManyToMany instance with.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a JSONArray from the internal state.
     *
     * Note: This method appears to be a duplicate of getJsonArray() and may need review
     * for redundancy.
     *
     * @return The JSONArray currently stored.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJSONArray()
    {
        return jsonArray;
    }


    /**
     * Retrieves the list of dependent entities.
     *
     * @return A list of Strings representing the dependent entities.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDependentEntities()
    {
        return dependentEntities;
    }


    /**
     * Gets the entity associated with this instance.
     *
     * @return The entity as a String.
     *
     * @AIGeneratedComment.
     */
    public String getEntity()
    {
        return entity;
    }


    /**
     * Retrieves the stopper key from the internal configuration.
     *
     * @return The stopper key as a String.
     *
     * @AIGeneratedComment.
     */
    public String getStopperKey()
    {
        return stopperKey;
    }


    /**
     * Retrieves the starter key from the internal configuration.
     *
     * @return The starter key as a String.
     *
     * @AIGeneratedComment.
     */
    public String getStarterKey()
    {
        return starterKey;
    }


    /**
     * Fetches the list of dependent keys.
     *
     * @return A list of Strings representing the dependent keys.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDependentkeys()
    {
        return dependentKeys;
    }


    /**
     * Retrieves a JSONArray from the internal state.
     *
     * @return The JSONArray currently stored.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJsonArray()
    {
        return jsonArray;
    }


    /**
     * Adds a key-value pair to an internal JSON object.
     *
     * @param key The key as a String.
     * @param value The value as a String to be associated with the key.
     *
     * @AIGeneratedComment.
     */
    public void add(String key, String value)
    {
        if (key.equals(starterKey))
        {
            jObject = JSONFactoryUtil.createJSONObject();
            for (Entry<String, String> e : defaultContainer.entrySet())
            {
                jObject.put(e.getKey(), e.getValue());
            }
        }
        if (dependentKeys.contains(key))
        {
            jObject.put(key, value);
            if (dependentKeys.indexOf(key) == 1 && dependentKeys.size() == 3)
            {
                if (!defaultContainer.containsKey(key))
                {
                    String keyToRemove = dependentKeys.get(2);
                    jObject.remove(keyToRemove);
                }
            }
            if (jObject.length() == dependentKeys.size())
            {
                jsonArray.put(getClone(jObject));
            }
        }
    }


    /**
     * Creates a deep copy of the provided JSONObject.
     *
     * @param jsonObject The JSONObject to clone.
     * @return A new JSONObject that is a deep copy of the original.
     *
     * @AIGeneratedComment.
     */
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
