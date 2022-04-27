/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.messaging.MessageListener;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class NotificationMessageListener receives notification message events. The class
 * that is interested in processing a notification message event implements this interface
 * and the object created with that class is registered with a component using the
 * component's <code>addNotificationMessageListener<code> method. When the notification
 * message event occurs, that object's appropriate method is invoked.
 * 
 * @see NotificationMessageEvent
 */
public class NotificationMessageListener implements MessageListener
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(NotificationMessageListener.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.messaging.MessageListener#receive(com.liferay.
     * portal. kernel.messaging.Message)
     */
    @Override
    public void receive(Message message)
    {
        try
        {
            _log.debug("Notification Recieved Message " + message);
            JSONObject jsonObj = JSONFactoryUtil.createJSONObject(String.valueOf(message.getPayload()));
            if (jsonObj.keySet().size() == 0 && message.getValues().entrySet().size() != 0)
            {
                jsonObj = JSONFactoryUtil.createJSONObject(message.getValues());
            }
            String eventIdentifier = jsonObj.getString("EventId");
            _log.info("Event Id Recived " + eventIdentifier);
            String jobName = jsonObj.getString("jobName").equalsIgnoreCase(StringPool.BLANK)
                    ? jsonObj.getString("JOB_NAME")
                    : jsonObj.getString("jobName");
            String eventProcessingClass = jsonObj.getString("EventProcessingClass");
            if (StringUtils.isEmpty(eventProcessingClass))
            {
                throw new Exception("Invalid Message Recieved, no processing class specified");
            }
            else
            {
                _log.info("Processor class for processing message :" + eventProcessingClass);
                ScheduledEventProcessor processor = (ScheduledEventProcessor) Class.forName(eventProcessingClass).newInstance();
                processor.processScheduledEvent(eventIdentifier, jobName);
            }
        }
        catch (Exception ex)
        {
            _log.error(ex);
        }
    }
}
