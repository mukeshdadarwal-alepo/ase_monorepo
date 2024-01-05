/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.action.utils;

import com.alepo.se.workflow.constants.Operations;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class AvailableServiceUtil provides information on the available services of a
 * subscriber.
 */
public class AvailableServiceUtil
{

    /** The Constant logger. */
    protected static final Log logger = LogFactoryUtil.getLog(AvailableServiceUtil.class.getName());


    /**
     * Returns the available service row map based on subscriber id, service name and
     * service option name.
     * 
     * @param subscriberId the subscriber id
     * @param serviceName the service name
     * @param serviceOptionName the service option name
     * @return the available service row map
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