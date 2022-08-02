/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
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


// TODO: Auto-generated Javadoc
/**
 * The class SMSNotificationProcessor extends Notification class to send SMS notifications
 * to the subscriber.
 */
@Component(service = Notification.class)
public class WhatsAppNotificationProcessor extends Notification
{

    protected static final Log _logger = LogFactoryUtil.getLog(WhatsAppNotificationProcessor.class);
    /** The send status. */
    protected String sendStatus;
    /** The mobile no. */
    protected String mobileNo;
    /** The alepoRESTClient */
    // TODO:
    // private AlepoRESTClient alepoRESTClient;
    private String WSO2_ENDPOINT_URL;
    /**
     * The special characters array
     */
    private static String[] specialChars = {StringPool.NEW_LINE, StringPool.TAB, StringPool.RETURN};
    /**
     * The special characters replacement array
     */
    private static String[] charsToReplace = {"\\n", "\\t", "\\r"};


    /**
     * Instantiates a new WhatsApp notification processor.
     */
    public WhatsAppNotificationProcessor()
    {
        WSO2_ENDPOINT_URL = ConfUtil.getInstance().getKeyValue("NotificationFW", "WSO2_ENDPOINT_URL", "");
        // alepoRESTClient = AlepoRestClientFactory.getInstance().getClient("", "", "",
        // "Basic");
    }


    /*
     * Processes the trigger response.
     * 
     * @see com.alepo.notification.processors.vo.Notification#process()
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
     * append back slash to encode newline like chars
     * 
     * @param contents
     * @return escaped special characters string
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
     * Returns the message ids.
     *
     * @param mobileNo the msdn
     * @param senderNumber the sender address
     * @param contents the contents
     * @return the message ids
     * @throws TriggerProcessException the trigger process exception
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
     * Processes the response.
     *
     * @param response the response
     * @param messageids the messageids
     * @param items the items
     * @param msdn the msdn
     * @param i the i
     * @return the trigger response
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
     * Submits the SMS.
     * 
     * @param mobileNumber the msisdn
     * @param senderNumber the sender addr
     * @param message the message
     * @return the string
     * @throws JSONException
     */
    private String postMessage(String mobileNumber, String senderNumber, String message) throws RuntimeException, JSONException
    {
        String msgId = StringPool.BLANK;
        String statusMessage = StringPool.BLANK;
        _logger.info(
                "Whats App Message being sent - mobileNumber: " + mobileNumber + ", senderNumber: " + senderNumber + ", message content:" + message);
        // TODO:
        /*
         * alepoRESTClient.addParameter("mobileNumber", mobileNumber);
         * alepoRESTClient.addParameter("message", message); RestResponse restResponse =
         * alepoRESTClient.post(WSO2_ENDPOINT_URL + "/whatsapp/postmessage"); int
         * statusCode = restResponse.getStatusCode(); if (statusCode == 200 || statusCode
         * == 201 || statusCode == 202 || statusCode == 0) { statusMessage =
         * GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
         * _logger.debug("Operation successful : " + statusMessage + " restResponse :" +
         * restResponse.getResponseObject().getString("sid")); msgId =
         * GetterUtil.getString(restResponse.getResponseObject().getString("sid"),
         * StringPool.BLANK); } else if (statusCode == 400) {
         * _logger.error("statusCode : " + statusCode + ", statusMessage : " +
         * statusMessage); } else if (statusCode == 401) { _logger.error("statusCode : " +
         * statusCode + ", statusMessage : " + statusMessage); } else if (statusCode ==
         * 404) { _logger.error("statusCode : " + statusCode + ", statusMessage : " +
         * statusMessage); } else { _logger.error("statusCode : " + statusCode +
         * ", statusMessage : " + statusMessage); }
         */
        return msgId;
    }


    /*
     * Writes the operation history.
     * 
     * @see com.alepo.notification.processors.vo.Notification#writeOperationHistory()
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