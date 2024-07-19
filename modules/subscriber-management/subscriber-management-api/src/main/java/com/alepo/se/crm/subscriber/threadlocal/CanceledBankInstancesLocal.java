package com.alepo.se.crm.subscriber.threadlocal;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The CanceledBankInstancesLocal class manages the storage and retrieval of canceled bank
 * instances. It provides methods to create, retrieve, add, and remove bank instances for
 * subscribers within a local context. This class is designed to handle operations related
 * to the cancellation of bank instances in a localized system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CanceledBankInstancesLocal
{

    private static final Log _logger = LogFactoryUtil.getLog(CanceledBankInstancesLocal.class);
    Map<Long, List<BankInstances>> _bankInstancesItems = new HashMap<>();
    private String _operationName = "";


    /**
     * Retrieves the map that associates subscriber indexes with their lists of
     * BankInstances. This method provides access to the complete set of bank instance
     * data.
     * 
     * @return The map of subscriber indexes to their corresponding lists of
     *         BankInstances.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<BankInstances>> getBankInstancesItems()
    {
        _logger.debug("CanceledBankInstancesLocal getBankInstancesItems: " + this._bankInstancesItems);
        return this._bankInstancesItems;
    }


    /**
     * Sets the entire map of subscriber indexes to their corresponding lists of
     * BankInstances. This method can be used to initialize or replace the map with a new
     * set of data.
     * 
     * @param bankInstancesItems The map of subscriber indexes to their lists of
     *            BankInstances to set.
     *
     * @AIGeneratedComment.
     */
    public void setBankInstancesItems(Map<Long, List<BankInstances>> bankInstancesItems)
    {
        this._bankInstancesItems = bankInstancesItems;
    }


    /**
     * Adds a single BankInstances item to the list associated with a given subscriber
     * index in the map. This method is typically used when a new bank instance needs to
     * be associated with a subscriber.
     * 
     * @param bankInstances The BankInstances item to be added.
     * @param subscriberIndex The unique identifier of the subscriber to which the bank
     *            instance should be added.
     * @return A map with the subscriber index as the key and the updated list of
     *         BankInstances as the value.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<BankInstances>> addBankInstancesItem(BankInstances bankInstances, Long subscriberIndex)
    {
        _logger.debug("CanceledBankInstancesLocal addBankInstancesItem: " + bankInstances);
        if (this._bankInstancesItems.get(subscriberIndex) != null)
        {
            List<BankInstances> list = (List<BankInstances>) this._bankInstancesItems.get(subscriberIndex);
            if (list.stream().filter(instance -> instance.getBankTypeIndex() == bankInstances.getBankTypeIndex()).count() <= 0)
            {
                list.add(bankInstances);
                _logger.debug("CanceledBankInstancesLocal addBankInstancesItem: in if  :" + bankInstances);
            }
            else
            {
                _logger.debug("CanceledBankInstancesLocal addBankInstancesItem: in else:" + bankInstances);
            }
            this._bankInstancesItems.put(subscriberIndex, list);
        }
        return this._bankInstancesItems;
    }


    /**
     * Creates a new list of BankInstances for a given subscriber index and adds it to the
     * map. This method is used when initializing bank instances for a new subscriber.
     * 
     * @param subscriberIndex The unique identifier of the subscriber for whom to create
     *            the bank instances list.
     * @return A map with the subscriber index as the key and the newly created list of
     *         BankInstances as the value.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<BankInstances>> createBankInstancesList(Long subscriberIndex)
    {
        List<BankInstances> oldBankInstanceList = (List<BankInstances>) this._bankInstancesItems.get(subscriberIndex);
        if ((oldBankInstanceList == null) || (oldBankInstanceList.size() == 0))
        {
            oldBankInstanceList = new ArrayList<>();
        }
        this._bankInstancesItems.put(subscriberIndex, oldBankInstanceList);
        return this._bankInstancesItems;
    }


    /**
     * Fetches the list of BankInstances associated with a given subscriber index. This
     * method is typically used to retrieve all bank instances for a particular subscriber
     * to process them.
     * 
     * @param subscriberIndex The unique identifier of the subscriber whose bank instances
     *            are to be retrieved.
     * @return The list of BankInstances for the specified subscriber index, or null if no
     *         instances are found.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getBankInstancesList(Long subscriberIndex)
    {
        return (List<BankInstances>) this._bankInstancesItems.get(subscriberIndex);
    }


    /**
     * Retrieves the name of the current operation. This name is used to identify what
     * operation is being performed, useful for logging or auditing.
     * 
     * @return The name of the current operation.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return this._operationName;
    }


    /**
     * Sets the name of the operation being performed. This can be used for logging or
     * auditing purposes to identify the nature of the operation.
     * 
     * @param operationName The name of the operation to set.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this._operationName = operationName;
    }


    /**
     * Removes the list of BankInstances associated with the given subscriber index from
     * the map. This method is typically called when all bank instances for a subscriber
     * need to be cancelled.
     * 
     * @param subscriberIndex The unique identifier of the subscriber whose bank instances
     *            need to be removed.
     * @return A map with the subscriber index as the key and the list of removed
     *         BankInstances as the value.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<BankInstances>> removeBankInstances(long subscriberIndex)
    {
        _logger.debug("before BankInstances remove: " + _bankInstancesItems);
        if (this._bankInstancesItems.get(subscriberIndex) != null)
        {
            _bankInstancesItems.remove(subscriberIndex);
        }
        _logger.debug("after BankInstances remove: " + _bankInstancesItems);
        return _bankInstancesItems;
    }
}