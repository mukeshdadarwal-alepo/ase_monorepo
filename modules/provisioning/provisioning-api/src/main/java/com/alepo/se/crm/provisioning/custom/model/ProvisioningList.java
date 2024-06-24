package com.alepo.se.crm.provisioning.custom.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;


/**
 * The ProvisioningList class, a specialized version of LinkedList, is designed to hold a
 * list of ProvisioningCommandVO objects. This class is tailored to manage the
 * provisioning commands that are used for network or service configuration tasks. It may
 * include additional methods for specific provisioning-related operations, such as
 * validation and execution of the commands.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningList extends LinkedList<ProvisioningCommandVO>
{

    private static final long serialVersionUID = 1L;


    /**
     * The method add, attempts to append a provisioning command to the list of
     * provisioning operations. It ensures that the list maintains a valid state after the
     * addition of the new item.
     * 
     * @param provisioningItem The provisioning command value object to be added to the
     *            list.
     * @return true if the item was successfully added, false if it could not be added.
     *
     * @AIGeneratedComment.
     */
    @Override
    public boolean add(ProvisioningCommandVO provisioningItem)
    {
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


    /**
     * The method validateProvisioningList, checks if the given provisioning item meets
     * the criteria for a valid provisioning operation. This may involve checking against
     * business rules, data integrity constraints, or other validation checks.
     * 
     * @param provisioningItem The provisioning command value object to validate.
     * @return true if the provisioning item is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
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
        provListMap = null;
        return true;
    }
}