package com.alepo.se.crm.provisioning.custom.model;

import java.util.LinkedList;
import java.util.ListIterator;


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
            isAdded = super.add(provisioningItem);
        }
        return isAdded;
    }
}
