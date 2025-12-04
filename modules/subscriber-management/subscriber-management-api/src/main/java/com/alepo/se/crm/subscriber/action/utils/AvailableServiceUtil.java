package com.alepo.se.crm.subscriber.action.utils;

import com.alepo.se.workflow.constants.Operations;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


/**
 * The AvailableServiceUtil class provides utility methods for accessing and manipulating
 * available service data. It includes functionality to retrieve service options for
 * subscribers based on service names and option names. This class is typically used in
 * contexts where service configuration and options need to be fetched dynamically.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AvailableServiceUtil
{

    protected static final Log logger = LogFactoryUtil.getLog(AvailableServiceUtil.class.getName());


    /**
     * Retrieves an array of maps representing the available service rows for a given
     * subscriber, service name, and service option name. Each map in the array
     * corresponds to a row with the key-value pairs representing the column data of that
     * row. This method is typically used to fetch configuration data or options available
     * to a subscriber for a specific service.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @param serviceName The name of the service.
     * @param serviceOptionName The name of the service option.
     * @return An array of maps, where each map represents a row with service data.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, String>[] getAvailableServiceRowMap(String subscriberId, String serviceName, String serviceOptionName)
    {
        Map<String, String>[] rowMap = new Map[0];
        DelegateContext context = new DelegateContext();
        context.setOperationCode(Operations.GET_SUBSCRIBERS_AVAILABLE_SERVICES);
        context.setValue("subscriberId", subscriberId);
        context.setValue("serviceName", serviceName);
        context.setValue("serviceOptionName", serviceOptionName);
        DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context);
        logger.debug("delegateResponse getStatusCode : " + delegateResponse.getStatusCode());
        if (delegateResponse.getStatusCode() == 0)
        {
            if (delegateResponse.getKeyparamMap().size() != 0)
            {
                Map<String, Object> responseMap = delegateResponse.getKeyparamMap();
                if (responseMap.containsKey("rowMap"))
                {
                    rowMap = (Map<String, String>[]) responseMap.get("rowMap");
                    logger.debug("rowmap size---" + rowMap.length);
                }
            }
        }
        return rowMap;
    }
}