package com.alepo.se.crm.provisioning.custom.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;


public class ProvisioningList extends LinkedList<ProvisioningCommandVO>
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    @Override
    public boolean add(ProvisioningCommandVO provisioningItem)
    {
        /**
         * This code is for replacing the existing item in the list which is subset of the
         * current item.
         */
        ListIterator<ProvisioningCommandVO> listIterator = this.listIterator();
        while (listIterator.hasNext())
        {
            ProvisioningCommandVO iterItem = listIterator.next();
            if (iterItem.compareObjectWithoutMap(provisioningItem) && iterItem.getProvisioningParameterMap().entrySet().stream()
                    .allMatch(e -> e.getValue().equals(provisioningItem.getProvisioningParameterMap().get(e.getKey()))))
            {
                provisioningItem.setProvisioningLogIndex(iterItem.getProvisioningLogIndex());
                listIterator.set(provisioningItem);
            }
        }
        // Avoid duplicate item addition to list
        boolean isAdded = false;
        if (!super.contains(provisioningItem))
        {
            if (validateProvisioningList(provisioningItem))
            {
                isAdded = super.add(provisioningItem);
            }
        }
        return isAdded;
    }


    public boolean validateProvisioningList(ProvisioningCommandVO provisioningItem)
    {
        Map<String, String> provListMap = provisioningItem.getProvisioningParameterMap();
        Map<String, String> baseParameterMap = new HashMap<>();
        baseParameterMap.putAll(provListMap);
        provListMap = null;
        Iterator<ProvisioningCommandVO> iterator = super.iterator();
        while (iterator.hasNext())
        {
            ProvisioningCommandVO itemInSuper = iterator.next();
            HashMap<String, String> mapInSuper = new HashMap<>(itemInSuper.getProvisioningParameterMap());
            // Create filtered versions of the maps for comparison
            Map<String, String> filteredBaseMap = new HashMap<>(baseParameterMap);
            Map<String, String> filteredSuperMap = new HashMap<>(mapInSuper);
            Set<String> keysToRemove = new HashSet<>();
            try
            {
                // Remove keys "serviceState", "oldServiceTransactionIndex" and any
                // key with value "TO_BE_REPLACED" from the maps
                filteredBaseMap.keySet().forEach(key -> {
                    if (key.equalsIgnoreCase("serviceState") || key.equalsIgnoreCase("oldServiceTransactionIndex")
                            || filteredBaseMap.get(key).contains("TO_BE_REPLACED"))
                    {
                        keysToRemove.add(key);
                    }
                });
                // Removing the unwanted keys from both the base map and the super
                // map
                filteredBaseMap.keySet().removeAll(keysToRemove);
                filteredSuperMap.keySet().removeAll(keysToRemove);
                if (filteredBaseMap.equals(filteredSuperMap))
                {
                    // If a duplicate request is found, then overwrite the
                    // provisioning list object with the new one
                    itemInSuper.setProvisioningParameterMap(provisioningItem.getProvisioningParameterMap());
                    return false;
                }
            }
            finally
            {
                mapInSuper = null;
                filteredBaseMap.clear();
                filteredSuperMap = null;
                itemInSuper = null;
            }
        }
        baseParameterMap = null;
        return true;
    }
}