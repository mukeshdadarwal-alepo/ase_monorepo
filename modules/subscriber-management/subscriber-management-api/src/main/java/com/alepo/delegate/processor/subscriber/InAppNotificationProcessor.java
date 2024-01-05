package com.alepo.se.crm.subscriber.activity.processor;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.notification.processors.exception.TriggerProcessException;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


public class InAppNotificationProcessor extends Notification
{

    /** The logger */
    private static final Log logger = LogFactoryUtil.getLog(InAppNotificationProcessor.class);
    /**
     * The special characters array
     */
    private static String[] specialChars = {StringPool.NEW_LINE, StringPool.TAB, StringPool.RETURN};
    /**
     * The special characters replacement array
     */
    private static String[] charsToReplace = {"\\n", "\\t", "\\r"};
    /** The alepoRESTClient */
    private AlepoRESTClient alepoRESTClient;


    public InAppNotificationProcessor()
    {
        String username = ConfUtil.getInstance().getKeyValue("Selfcare", "inAppNotificationUser", "");
        String password = ConfUtil.getInstance().getKeyValue("Selfcare", "inAppNotificationPassword", "");
        alepoRESTClient = AlepoRestClientFactory.getInstance().getClient(username, password, "", "Basic");
    }


    /**
     * Method to process the notification event.
     */
    @Override
    protected TriggerResponse process() throws TriggerProcessException
    {
        TriggerResponse response = new TriggerResponse();
        logger.info("In App Notification Process Started");
        try
        {
            String restURL = event.getCustom1();
            Map<String, String> notificationDataMap = new HashMap<String, String>();
            notificationDataMap.put("title", escapeSpecialCharacters(parseContents(event.getSentfrom())));
            notificationDataMap.put("content", escapeSpecialCharacters(parseContents(event.getContents())));
            notificationDataMap.put("iconUrl", event.getCustom2());
            notificationDataMap.put("additionalInfo", event.getCustom3());
            notificationDataMap.put("externalEventId", event.getCustom4());
            Map<String, Object> dataMap = getDataItemsMap();
            notificationDataMap.put("subscriberId", dataMap.containsKey("SUBSCRIBERID") ? dataMap.get("SUBSCRIBERID").toString() : StringPool.BLANK);
            notificationDataMap.put("systemUserId",
                    dataMap.containsKey("AFFILIATESYSTEMUSERID") ? dataMap.get("AFFILIATESYSTEMUSERID").toString() : StringPool.BLANK);
            if (dataMap.containsKey("AFFILIATESYSTEMUSERID"))
            {
                if (StringUtils.isBlank(notificationDataMap.get("systemUserId")))
                {
                    throw new Exception("Affiliate's System User Id is not present in request.");
                }
                Map<String, String> authenticationParams = ConfUtil.getConfiguration("admin", "", "mPOS");
                alepoRESTClient = AlepoRestClientFactory.getInstance().getClient(authenticationParams.get("inAppNotificationUser"),
                        authenticationParams.get("inAppNotificationPassword"), "", "Basic");
                logger.info("Sending In App Notification to the affiliate's system user with user Id " + notificationDataMap.get("systemUserId")
                        + " on the url " + restURL);
            }
            else if (StringUtils.isBlank(notificationDataMap.get("subscriberId")))
            {
                throw new Exception("Subscriber Id is not present in request.");
            }
            else
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(notificationDataMap.get("subscriberId"));
                notificationDataMap.put("subscriberIndex", subscriber.getSubscriberIndex().toString());
                logger.info("Sending In App Notification to the subscriber with subscriber Id " + notificationDataMap.get("subscriberId")
                        + " on the url " + restURL);
            }
            postNotification(restURL, notificationDataMap);
        }
        catch (Exception e)
        {
            logger.error("Error while posting the Notification event ", e);
            throw new TriggerProcessException(e.getMessage(), e);
        }
        logger.info("In App Notification Process Completed");
        return response;
    }


    /**
     * Method to post a notification.
     *
     * @param restURL The URL where the notification will be posted.
     * @param notificationDataMap A map containing the notification data.
     * @return A response message indicating the status of the post operation.
     * @throws JSONException If there is an error during JSON processing.
     */
    private String postNotification(String restURL, Map<String, String> notificationDataMap) throws JSONException
    {
        String msgId = StringPool.BLANK;
        String statusMessage = StringPool.BLANK;
        logger.info("API body parameters are as follows");
        for (Map.Entry<String, String> entry : notificationDataMap.entrySet())
        {
            if (entry.getValue() != null && !StringUtils.isBlank(entry.getValue()))
            {
                logger.info("Adding parameter " + entry.getKey() + " with value " + entry.getValue());
                alepoRESTClient.addParameter(entry.getKey(), entry.getValue());
            }
        }
        RestResponse restResponse = alepoRESTClient.post(restURL);
        int statusCode = restResponse == null ? 202 : restResponse.getStatusCode();
        if (statusCode == 200 || statusCode == 201 || statusCode == 202 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
            logger.info("Operation successful : " + statusMessage + " and status code : " + statusCode);
            msgId = "success";
        }
        else if (statusCode == 400)
        {
            logger.error("statusCode : " + statusCode + ", statusMessage : " + statusMessage);
        }
        else if (statusCode == 401)
        {
            logger.error("statusCode : " + statusCode + ", statusMessage : " + statusMessage);
        }
        else if (statusCode == 404)
        {
            logger.error("statusCode : " + statusCode + ", statusMessage : " + statusMessage);
        }
        else
        {
            logger.error("statusCode : " + statusCode + ", statusMessage : " + statusMessage);
        }
        return msgId;
    }


    /**
     * append back slash to encode newline like chars
     * 
     * @param contents the contents.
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
}