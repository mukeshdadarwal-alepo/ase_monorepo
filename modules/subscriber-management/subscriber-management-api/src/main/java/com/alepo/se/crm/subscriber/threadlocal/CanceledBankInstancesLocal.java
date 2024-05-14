package com.alepo.se.crm.subscriber.threadlocal;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CanceledBankInstancesLocal
{

    private static final Log _logger = LogFactoryUtil.getLog(CanceledBankInstancesLocal.class);
    Map<Long, List<BankInstances>> _bankInstancesItems = new HashMap<>();
    private String _operationName = "";


    public Map<Long, List<BankInstances>> getBankInstancesItems()
    {
        _logger.debug("CanceledBankInstancesLocal getBankInstancesItems: " + this._bankInstancesItems);
        return this._bankInstancesItems;
    }


    public void setBankInstancesItems(Map<Long, List<BankInstances>> bankInstancesItems)
    {
        this._bankInstancesItems = bankInstancesItems;
    }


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


    public List<BankInstances> getBankInstancesList(Long subscriberIndex)
    {
        return (List<BankInstances>) this._bankInstancesItems.get(subscriberIndex);
    }


    public String getOperationName()
    {
        return this._operationName;
    }


    public void setOperationName(String operationName)
    {
        this._operationName = operationName;
    }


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