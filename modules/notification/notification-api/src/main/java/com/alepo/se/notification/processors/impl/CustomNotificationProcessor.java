// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: CustomNotificationProcessor.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * CustomNotificationProcessor class extends the Notification class to provide specialized
 * processing for notification triggers.
 *
 * This class is designed to handle specific business logic associated with the processing
 * of notification triggers. It may include methods for handling various types of
 * notifications and their corresponding triggers, and it extends the base Notification
 * class to reuse and enhance its functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = Notification.class)
public class CustomNotificationProcessor extends Notification
{

    private static final String STATUS_MESSAGE = "statusMessage";
    private static final String RESPONSEDATAITEMS = "RESPONSEDATAITEMS";


    /**
     * Initiates the processing of triggers for notifications.
     *
     * This method is the entry point for processing triggers in the
     * CustomNotificationProcessor. It handles the overall workflow, which may include
     * retrieving data, applying business rules, and generating TriggerResponse objects.
     * If processing fails, a TriggerProcessException is thrown.
     *
     * @return A TriggerResponse object containing the results of the processing.
     * @throws TriggerProcessException If an error occurs during the trigger processing.
     *
     * @AIGeneratedComment.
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
     * Processes a given result map and updates the provided TriggerResponse accordingly.
     *
     * This method takes a TriggerResponse object and a map of results, then applies
     * business logic to update the response based on the contents of the result map. It
     * is intended for internal use within the CustomNotificationProcessor class.
     *
     * @param response The initial TriggerResponse to be updated.
     * @param resultMap The map containing results that will be used to update the
     *            response.
     * @return An updated TriggerResponse object reflecting changes made according to the
     *         result map.
     *
     * @AIGeneratedComment.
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