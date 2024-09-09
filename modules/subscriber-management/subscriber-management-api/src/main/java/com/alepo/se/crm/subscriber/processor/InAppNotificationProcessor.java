package com.alepo.se.crm.subscriber.processor;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import org.osgi.service.component.annotations.Component;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;


/**
 * The InAppNotificationProcessor class extends the base Notification class to provide
 * specific functionalities for processing in-app notifications. This class is designed to
 * handle various aspects of in-app notification logic, such as preparing notification
 * content, managing delivery, and processing user interactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */



@Component(service = Notification.class)
public class InAppNotificationProcessor extends Notification
{

    private static final Log logger = LogFactoryUtil.getLog(InAppNotificationProcessor.class);
    private static String[] specialChars = {StringPool.NEW_LINE, StringPool.TAB, StringPool.RETURN};
    private static String[] charsToReplace = {"\\n", "\\t", "\\r"};
    private AlepoRESTClient alepoRESTClient;


    /**
     * Constructor for InAppNotificationProcessor. Initializes a new instance of the
     * processor which is responsible for handling in-app notifications. This may involve
     * setting up any necessary state or resources required for the notification
     * processing.
     *
     * @AIGeneratedComment.
     */
    public InAppNotificationProcessor()
    {
        String username = ConfUtil.getInstance().getKeyValue("Selfcare", "inAppNotificationUser", "");
        String password = ConfUtil.getInstance().getKeyValue("Selfcare", "inAppNotificationPassword", "");
        alepoRESTClient = AlepoRestClientFactory.getInstance().getClient(username, password, "", "Basic");
    }


    /**
     * Processes the trigger for the in-app notification. This method is the core of the
     * notification processing logic, where it determines the actions to be taken when a
     * trigger is activated. It may involve sending notifications, updating records, or
     * any other business logic associated with the trigger event.
     *
     * @return A TriggerResponse object containing the results of the trigger processing.
     * @throws TriggerProcessException If there is an error in processing the trigger,
     *             encapsulating the issue that occurred.
     *
     * @AIGeneratedComment.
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
            notificationDataMap.put("body", escapeSpecialCharacters(parseContents(event.getContents())));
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
                notificationDataMap.put("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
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
     * Sends a notification to the specified REST URL using the provided notification data
     * map. This method constructs a JSON object from the map and posts it to the given
     * URL. It handles JSON-related exceptions that might occur during the process.
     *
     * @param restURL The REST endpoint URL where the notification will be posted.
     * @return A string response from the server after the notification is posted
     *         successfully.
     * @param notificationDataMap A map containing notification data to be sent.
     * @throws JSONException If an error occurs while constructing the JSON payload or
     *             parsing the response.
     *
     * @AIGeneratedComment.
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
     * Escapes special characters in the given string contents to ensure that it can be
     * safely included in JSON or XML payloads. This method is typically used to prepare
     * data for network transmission or storage where special characters might need to be
     * escaped to maintain data integrity.
     *
     * @param contents The string that may contain special characters to be escaped.
     * @return A new string with special characters escaped.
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
}