package com.alepo.se.notification.processors.factory;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.messaging.MessageListener;

import org.apache.commons.lang.StringUtils;


/**
 * Listens for incoming notification messages and handles them.
 *
 * This class implements the MessageListener interface and defines the behavior for
 * receiving messages. It is typically used in messaging systems where it acts upon
 * messages as they arrive.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class NotificationMessageListener implements MessageListener
{

    private static Log _log = LogFactoryUtil.getLog(NotificationMessageListener.class);


    /**
     * Processes the received message and performs the necessary action.
     *
     * @param message The message object that contains the data to be processed.
     *
     * @AIGeneratedComment.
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
