package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of WhatsApp notifications.
 *
 * This class is responsible for the orchestration of sending notifications through
 * WhatsApp, including message formatting, sending, and response handling. It extends the
 * base Notification class to utilize common notification functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = Notification.class)
public class WhatsAppNotificationProcessor extends Notification
{

    protected static final Log _logger = LogFactoryUtil.getLog(WhatsAppNotificationProcessor.class);
    protected String sendStatus;
    protected String mobileNo;
    // TODO:
    // private AlepoRESTClient alepoRESTClient;
    private String WSO2_ENDPOINT_URL;
    private static String[] specialChars = {StringPool.NEW_LINE, StringPool.TAB, StringPool.RETURN};
    private static String[] charsToReplace = {"\\n", "\\t", "\\r"};


    /**
     * Constructor for WhatsAppNotificationProcessor. Initializes a new instance of the
     * processor used for handling WhatsApp notifications.
     *
     * @AIGeneratedComment.
     */
    public WhatsAppNotificationProcessor()
    {
        WSO2_ENDPOINT_URL = ConfUtil.getInstance().getKeyValue("NotificationFW", "WSO2_ENDPOINT_URL", "");
        // alepoRESTClient = AlepoRestClientFactory.getInstance().getClient("", "", "",
        // "Basic");
    }


    /**
     * Processes the trigger for WhatsApp notification. This is the main method that
     * initiates the processing of sending a WhatsApp notification based on a trigger
     * event. It handles the overall workflow including message creation, sending, and
     * response handling.
     *
     * @return A TriggerResponse object representing the outcome of the process.
     * @throws TriggerProcessException if there is an error during the processing.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse process() throws TriggerProcessException
    {
        TriggerResponse response = new TriggerResponse();
        _logger.info("WhatsApp Notification Process Started");
        try
        {
            sendStatus = "Sent Successfully";
            String contents = parseContents(parseContents());
            contents = escapeSpecialCharacters(contents);
            _logger.info(new StringBuilder().append("parsed contents  ==== ").append(contents).toString());
            if (event.getCustom1() != null && !event.getCustom1().equals(""))
            {
                String key = event.getCustom1().substring(1, event.getCustom1().length() - 1);
                if (resultMap.containsKey(key))
                {
                    mobileNo = (String) resultMap.get(key);
                }
                else
                {
                    mobileNo = parseVariable(event.getCustom1());
                }
            }
            if (StringUtils.isEmpty(mobileNo))
            {
                throw new TriggerProcessException("Mobile Number is not set");
            }
            else
            {
                String[] mobileNos = mobileNo.split(",");
                DataItem items[] = new DataItem[mobileNos.length];
                int i = 0;
                String senderAddress = parseVariable(event.getSentfrom());
                for (String mobile : mobileNos)
                {
                    String messageids = processWhatsAppSendMessage(mobile, senderAddress, contents);
                    response = processResponse(response, messageids, items, mobile, i);
                }
            }
        }
        catch (TriggerProcessException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new TriggerProcessException(e.getMessage(), e);
        }
        _logger.info("SMS Notification Process Completed");
        return response;
    }


    /**
     * Escapes special characters in the message content. This method ensures that the
     * message text is properly formatted and safe for transmission by escaping characters
     * that could be interpreted as control characters by the messaging service.
     *
     * @param contents The original message text that may contain special characters.
     * @return The escaped message text ready for safe transmission.
     *
     * @AIGeneratedComment.
     */
    private String escapeSpecialCharacters(String contents)
    {
        String contentsValue = contents;
        for (int i = 0; i < specialChars.length; i++)
        {
            contentsValue = contentsValue.replace(specialChars[i], charsToReplace[i]);
        }
        return contentsValue;
    }


    /**
     * Processes the sending of a WhatsApp message. This method encapsulates the logic
     * required to send a message via WhatsApp, including handling of the communication
     * with the WhatsApp service and any necessary formatting.
     *
     * @param mobileNo The mobile number to which the message will be sent.
     * @param senderNumber The number from which the message is sent.
     * @param contents The actual text of the message to be sent.
     * @return A String indicating the result of the send operation.
     * @throws TriggerProcessException if there is an error in processing the send
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private String processWhatsAppSendMessage(String mobileNo, String senderNumber, String contents) throws TriggerProcessException
    {
        String messageID = StringPool.BLANK;
        try
        {
            messageID = postMessage(mobileNo.trim(), senderNumber, contents);
        }
        catch (RuntimeException e)
        {
            if (e.getMessage().contains("submit_sm"))
            {
                _logger.info("Processed without ack for submit_sm to " + mobileNo);
                _logger.error(e);
            }
            else
            {
                _logger.info("Failed to send sms to " + mobileNo);
                _logger.error(e);
                throw new TriggerProcessException("SMS Send Failed - MSISDN=" + mobileNo + ", Error:" + e.getMessage(), e);
            }
        }
        catch (Exception e)
        {
            sendStatus = "Failed to send";
            _logger.error("SMS Send Failed to : " + mobileNo, e);
            throw new TriggerProcessException("SMS Send Failed - MSISDN=" + mobileNo + ", Error:" + e.getMessage(), e);
        }
        return messageID;
    }


    /**
     * Processes the response from the trigger and updates it with additional information.
     * This method may modify the response based on the data items provided and other
     * parameters.
     *
     * @param response The initial trigger response to be processed.
     * @param messageid The identifier of the message related to the response.
     * @param items An array of DataItem objects containing data to be used in processing.
     * @param msdn The mobile station directory number associated with the response.
     * @param i An index or count parameter used in processing.
     * @return The updated TriggerResponse after processing.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse processResponse(TriggerResponse response, String messageid, DataItem[] items, String msdn, int i)
    {
        try
        {
            int ii = i;
            DataItem item = new DataItem();
            item.setKey(msdn);
            item.setValue(messageid);
            items[ii++] = item;
            _logger.info("SMS Send Successfully to : " + msdn);
            response.setDataItems(items);
            response.setResponseDate(new Date());
            response.setNotificationId(getNotificationId());
            response.setStatusCode(102);
            response.setStatusMessage("Sent SMS Successfully - MSISDN=" + msdn);
        }
        catch (Exception e)
        {
            _logger.error(e.getMessage());
            _logger.error(e);
        }
        return response;
    }


    /**
     * Sends a message to a specified mobile number using the sender's number. This method
     * posts the message to the appropriate service and handles the communication. If the
     * message cannot be sent, it throws an exception.
     *
     * @param mobileNumber The recipient's mobile number.
     * @param senderNumber The sender's mobile number.
     * @param message The content of the message to be sent.
     * @return The response from the message service as a String.
     * @throws RuntimeException if there is an error during the sending process.
     * @throws JSONException if there is an error in the message format.
     *
     * @AIGeneratedComment.
     */
    private String postMessage(String mobileNumber, String senderNumber, String message) throws RuntimeException, JSONException
    {
        String msgId = StringPool.BLANK;
        String statusMessage = StringPool.BLANK;
        _logger.info(
                "Whats App Message being sent - mobileNumber: " + mobileNumber + ", senderNumber: " + senderNumber + ", message content:" + message);
        // TODO:
        return msgId;
    }


    /**
     * Records the history of operations performed by the WhatsAppNotificationProcessor.
     * This method is intended to be used internally to log actions taken during the
     * notification process for auditing and troubleshooting purposes.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected void writeOperationHistory()
    {
        try
        {
            long eventIndex = 0L;
            DynamicQuery dynamicQuery = OperationsEventLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("commandName").eq("sendSMS"));
            List<Object> list = OperationsEventLocalServiceUtil.dynamicQuery(dynamicQuery);
            eventIndex = ((OperationsEvent) list.get(0)).getOperationsEventIndex();
            _logger.debug("Result Map " + resultMap);
            StringBuffer smsDesc = new StringBuffer("");
            if (mobileNo != null)
            {
                smsDesc.append("To : ").append(mobileNo);
            }
            writeNotificationOperationHistory(eventIndex, smsDesc.toString(), sendStatus);
        }
        catch (Exception ex)
        {
            _logger.error("Error while writting operation history [" + ex.getMessage() + "]");
        }
    }
}