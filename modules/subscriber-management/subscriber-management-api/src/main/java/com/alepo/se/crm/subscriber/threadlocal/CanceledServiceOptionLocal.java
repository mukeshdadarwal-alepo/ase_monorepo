package com.alepo.se.crm.subscriber.threadlocal;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CanceledServiceOptionLocal
{

    private static final Log _logger = LogFactoryUtil.getLog(CanceledServiceOptionLocal.class);
    Map<Long, List<Long>> serviceOptionIndices = new HashMap<>();
    private String _operationName = "";


    public Map<Long, List<Long>> getServiceOptionsIndices()
    {
        _logger.debug("CanceledServiceOptionLocal getServiceOptionIndices: " + this.serviceOptionIndices);
        return this.serviceOptionIndices;
    }


    public void setServiceOptionIndices(Map<Long, List<Long>> serviceOptionIndices)
    {
        this.serviceOptionIndices = serviceOptionIndices;
    }


    public Map<Long, List<Long>> addServiceOptionItem(Long serviceOptionIndex, Long subscriberIndex)
    {
        _logger.debug("CanceledServiceOptionLocal addServiceOptionItem: " + serviceOptionIndex);
        if (this.serviceOptionIndices.get(subscriberIndex) != null)
        {
            List<Long> list = this.serviceOptionIndices.get(subscriberIndex);
            if (list.stream().filter(index -> (index.longValue() == serviceOptionIndex.longValue())).count() <= 0L)
            {
                list.add(serviceOptionIndex);
                _logger.debug("CanceledServiceOptionLocal addServiceOptionItem: in if  :" + serviceOptionIndex);
            }
            else
            {
                _logger.debug("CanceledServiceOptionLocal addServiceOptionItem: in else:" + serviceOptionIndex);
            }
            this.serviceOptionIndices.put(subscriberIndex, list);
        }
        return this.serviceOptionIndices;
    }


    public Map<Long, List<Long>> createServiceOptionList(Long subscriberIndex)
    {
        List<Long> oldServiceOptionList = this.serviceOptionIndices.get(subscriberIndex);
        if (oldServiceOptionList == null || oldServiceOptionList.size() == 0)
            oldServiceOptionList = new ArrayList<>();
        this.serviceOptionIndices.put(subscriberIndex, oldServiceOptionList);
        return this.serviceOptionIndices;
    }


    public List<Long> getServiceOptionList(Long subscriberIndex)
    {
        return this.serviceOptionIndices.get(subscriberIndex);
    }


    public String getOperationName()
    {
        return this._operationName;
    }


    public void setOperationName(String operationName)
    {
        this._operationName = operationName;
    }


    public Map<Long, List<Long>> removeServiceOption(long subscriberIndex)
    {
        _logger.debug("before ServiceOption remove: " + this.serviceOptionIndices);
        if (this.serviceOptionIndices.get(Long.valueOf(subscriberIndex)) != null)
            this.serviceOptionIndices.remove(Long.valueOf(subscriberIndex));
        _logger.debug("after ServiceOption remove: " + this.serviceOptionIndices);
        return this.serviceOptionIndices;
    }
}