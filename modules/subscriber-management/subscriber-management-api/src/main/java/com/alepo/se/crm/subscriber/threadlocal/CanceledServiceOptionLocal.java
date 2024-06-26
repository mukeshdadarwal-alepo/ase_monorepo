package com.alepo.se.crm.subscriber.threadlocal;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The CanceledServiceOptionLocal class is responsible for managing the service options
 * that are canceled for subscribers. It provides methods for creating, retrieving, and
 * modifying service option lists associated with subscriber indices.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CanceledServiceOptionLocal
{

    private static final Log _logger = LogFactoryUtil.getLog(CanceledServiceOptionLocal.class);
    Map<Long, List<Long>> serviceOptionIndices = new HashMap<>();
    private String _operationName = "";


    /**
     * Retrieves the complete map of service options indices for all subscribers.
     *
     * @return The map of subscriber indices to their respective list of service options.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<Long>> getServiceOptionsIndices()
    {
        _logger.debug("CanceledServiceOptionLocal getServiceOptionIndices: " + this.serviceOptionIndices);
        return this.serviceOptionIndices;
    }


    /**
     * Sets the entire map of service options indices for all subscribers.
     *
     * @param serviceOptionIndices The map of subscriber indices to their respective list
     *            of service options to set.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionIndices(Map<Long, List<Long>> serviceOptionIndices)
    {
        this.serviceOptionIndices = serviceOptionIndices;
    }


    /**
     * Adds a service option index to the list of service options for a specific
     * subscriber index. The method updates the service options map with the new item and
     * returns it.
     *
     * @param serviceOptionIndex The index of the service option to add.
     * @param subscriberIndex The index of the subscriber to which the service option
     *            should be added.
     * @return The updated map of subscriber indices to their list of service options
     *         after adding the new item.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Creates a new list of service options for the specified subscriber index and adds
     * it to the service options map. The method returns the updated service options map
     * including the newly added list.
     *
     * @param subscriberIndex The index of the subscriber for whom the service option list
     *            is to be created.
     * @return A map of subscriber indices to their newly created list of service options.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<Long>> createServiceOptionList(Long subscriberIndex)
    {
        List<Long> oldServiceOptionList = this.serviceOptionIndices.get(subscriberIndex);
        if (oldServiceOptionList == null || oldServiceOptionList.size() == 0)
            oldServiceOptionList = new ArrayList<>();
        this.serviceOptionIndices.put(subscriberIndex, oldServiceOptionList);
        return this.serviceOptionIndices;
    }


    /**
     * Gets the list of service options associated with a particular subscriber index.
     *
     * @param subscriberIndex The index of the subscriber whose service options are to be
     *            retrieved.
     * @return A list of service option indices associated with the specified subscriber
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<Long> getServiceOptionList(Long subscriberIndex)
    {
        return this.serviceOptionIndices.get(subscriberIndex);
    }


    /**
     * Retrieves the name of the operation that has been set for this class instance.
     *
     * @return The operation name as a string.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return this._operationName;
    }


    /**
     * Sets the name of the operation being performed by this class instance.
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
     * Removes the service option associated with the specified subscriber index from the
     * service options map. The method returns the updated map after the removal.
     *
     * @param subscriberIndex The index of the subscriber for which the service option
     *            should be removed.
     * @return A map of subscriber indices to their list of service options after the
     *         specified service option is removed.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, List<Long>> removeServiceOption(long subscriberIndex)
    {
        _logger.debug("before ServiceOption remove: " + this.serviceOptionIndices);
        if (this.serviceOptionIndices.get(Long.valueOf(subscriberIndex)) != null)
            this.serviceOptionIndices.remove(Long.valueOf(subscriberIndex));
        _logger.debug("after ServiceOption remove: " + this.serviceOptionIndices);
        return this.serviceOptionIndices;
    }
}