package com.alepo.se.crm.provisioning.custom.model;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;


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
        Iterator<ProvisioningCommandVO> iterator = super.iterator();
        while (iterator.hasNext())
        {
            ProvisioningCommandVO itemInSuper = iterator.next();
            HashMap<String, String> mapInSuper = new HashMap<>(itemInSuper.getProvisioningParameterMap());
            // Create filtered versions of the maps for comparison
            Map<String, String> filteredBaseMap = new HashMap<>(baseParameterMap);
            Map<String, String> filteredSuperMap = new HashMap<>(mapInSuper);
            // Remove serviceState and oldServiceTransactionIndex from comparison
            filteredBaseMap.keySet().removeIf(key -> key.equalsIgnoreCase("serviceState") || key.equalsIgnoreCase("oldServiceTransactionIndex"));
            filteredSuperMap.keySet().removeIf(key -> key.equalsIgnoreCase("serviceState") || key.equalsIgnoreCase("oldServiceTransactionIndex"));
            if (filteredBaseMap.equals(filteredSuperMap))
            {
                // if duplicate request found then overriding list with new provisioning
                // list object
                itemInSuper.setProvisioningParameterMap(provisioningItem.getProvisioningParameterMap());
                return false;
            }
        }
        return true;
    }
}
