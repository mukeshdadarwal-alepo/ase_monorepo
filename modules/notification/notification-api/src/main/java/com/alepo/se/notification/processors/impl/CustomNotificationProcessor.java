/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: CustomNotificationProcessor.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class CustomNotificationProcessor extends notification class to create custom
 * notifications.
 */
@Component(service = Notification.class)
public class CustomNotificationProcessor extends Notification
{

    /** The Constant STATUS_MESSAGE. */
    private static final String STATUS_MESSAGE = "statusMessage";
    /** The Constant RESPONSEDATAITEMS. */
    private static final String RESPONSEDATAITEMS = "RESPONSEDATAITEMS";


    /*
     * Processes the trigger notification response.
     * 
     * @see com.alepo.notification.processors.vo.Notification#process()
     */
    public TriggerResponse process() throws TriggerProcessException
    {
        TriggerResponse response = null;
        logger.info("Custom Notification Process Started");
        try
        {
            response = new TriggerResponse();
            if (resultMap.containsKey("returnCode"))
            {
                if (String.valueOf(resultMap.get("returnCode")).equals("102"))
                {
                    response.setStatusCode(102);
                    if (resultMap.containsKey(STATUS_MESSAGE) && resultMap.get(STATUS_MESSAGE) != null)
                    {
                        response.setStatusMessage(
                                GetterUtil.get(String.valueOf(resultMap.get(STATUS_MESSAGE)), "Notification processed successfully"));
                    }
                    else
                    {
                        response.setStatusMessage("Notification processed successfully");
                    }
                    // putting key values into response
                    response = processResultMap(response, resultMap);
                }
                else
                {
                    response.setStatusCode(GetterUtil.getInteger((String) resultMap.get("returnCode"), 101));
                    response.setStatusMessage(GetterUtil.get(String.valueOf(resultMap.get(STATUS_MESSAGE)), "Failed to Notification  process"));
                }
            }
            else
            {
                response.setStatusCode(102);
                response.setStatusMessage("Notification processed successfully");
            }
        }
        catch (Exception e)
        {
            throw new TriggerProcessException(e.getMessage(), e);
        }
        logger.info("Custom Notification Process Completed");
        return response;
    }


    /**
     * Processes the result map.
     * 
     * @param response the response
     * @param resultMap the result map
     * @return the trigger response
     */
    @SuppressWarnings("unchecked")
    private TriggerResponse processResultMap(TriggerResponse response, Map<String, Object> resultMap)
    {
        if (resultMap.containsKey(RESPONSEDATAITEMS) && resultMap.get(RESPONSEDATAITEMS) != null && resultMap.get(RESPONSEDATAITEMS) instanceof Map)
        {
            Map<String, Object> responseKeyValues = (Map<String, Object>) resultMap.get(RESPONSEDATAITEMS);
            DataItem[] dataItems = new DataItem[responseKeyValues.size()];
            DataItem dataItem = new DataItem();
            int i = 0;
            for (Map.Entry<String, Object> entry : responseKeyValues.entrySet())
            {
                dataItem.setKey(entry.getKey());
                dataItem.setValue(String.valueOf(entry.getValue()));
                dataItems[i++] = dataItem;
            }
            response.setDataItems(dataItems);
        }
        return response;
    }
}