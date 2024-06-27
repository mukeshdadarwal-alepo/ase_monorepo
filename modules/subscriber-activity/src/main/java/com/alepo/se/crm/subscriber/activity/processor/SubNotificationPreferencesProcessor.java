package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.NoRecordFoundException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberNotificationPreferencesLocalServiceUtil;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The SubNotificationPreferencesProcessor class extends RequestProcessorAbstract to
 * process subscription notification preferences.
 *
 * This class is responsible for handling the business logic associated with subscription
 * notification preferences, such as updating preferences, sending notifications, and
 * interacting with other related systems.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubNotificationPreferencesProcessor extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(SubNotificationPreferencesProcessor.class);
    private Map<String, String> eventCategories;
    private AlepoRESTClient alepoRest = null;
    private AlepoRESTClient ffmClient = null;
    private ProvisioningTargets ffmProvisioningTarget;
    private String promotionalNotificationCategory;
    private String mauticUrl;
    private String promotionalNotChannels;
    private boolean isInitialized = false;


    /**
     * Constructs a SubNotificationPreferencesProcessor with the given configuration
     * parameter. The constructor initializes the processor with the necessary
     * configuration to handle subscription notifications.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException if the initialization fails due to configuration
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public SubNotificationPreferencesProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the request using the provided DelegateContext. This protected method is
     * intended to be called within the class or subclasses. It handles the business logic
     * specific to the request and returns a DelegateResponse.
     *
     * @param ctx The DelegateContext containing request-specific information.
     * @return The DelegateResponse resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        initialize();
        if (getConfigurationParamName().equals("Fetch"))
        {
            return fetchNotPreferencesFromMautic(ctx);
        }
        return updatePreferences(ctx);
    }


    /**
     * Initializes the component. This method is responsible for setting up the necessary
     * state or resources required for the component to function properly.
     *
     * @AIGeneratedComment.
     */
    private void initialize()
    {
        if (!isInitialized)
            try
            {
                promotionalNotificationCategory = ConfUtil.getInstance().getKeyValue("NotificationPreferences", "PromotionalNotificationCategory",
                        null);
                promotionalNotChannels = ConfUtil.getInstance().getKeyValue("NotificationPreferences", "promotionalNotificationChannels", null);
                eventCategories = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
                ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("CampaignApp");
                alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
                mauticUrl = provisioningTargets.getWebServiceEndPoint() + "contacts/";
                ffmProvisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("Mautic");
                ffmClient = ProvisioningHelper.getProvisioningRestClient(ffmProvisioningTarget);
                isInitialized = true;
            }
            catch (SystemException | NoSuchProvisioningTargetsException e)
            {
                logger_.debug("failed to initialize SubNotificationPreferencesProcessor: " + e.getMessage());
            }
    }


    /**
     * Fetches notification preferences from Mautic using the delegate context. This
     * method retrieves user-specific preferences for notifications from the Mautic
     * marketing automation system.
     *
     * @param ctx The delegate context that provides the necessary information for
     *            fetching preferences.
     * @return A DelegateResponse object containing the fetched notification preferences.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse fetchNotPreferencesFromMautic(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        Subscriber sub = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String mauticId = String.valueOf(sub.getMauticId());
        try
        {
            RestResponse res = fetchMauticPreferences(mauticId);
            logger_.info("rest response code from mautic:" + res.getStatusCode());
            String[] allChs = promotionalNotChannels.split(StringPool.COMMA);
            Map<String, JSONObject> map = new HashMap<String, JSONObject>();
            for (String channel : allChs)
            {
                JSONObject newObj = JSONFactoryUtil.createJSONObject();
                newObj.put("isNotificationEnabled", true);
                newObj.put("channel", channel);
                newObj.put("category", promotionalNotificationCategory);
                map.put(channel, newObj);
            }
            JSONArray arr = JSONFactoryUtil.createJSONArray();
            if (null != res)
                arr = res.getResponseObject().getJSONObject("contact").getJSONArray("doNotContact");
            for (int i = 0; i < arr.length(); i++)
            {
                String ch = arr.getJSONObject(i).getString("channel");
                JSONObject Obj = map.get(ch);
                Obj.remove("isNotificationEnabled");
                Obj.put("isNotificationEnabled", false);
            }
            boolean isAPIUser = RoleBasedAccessUtility.getInstance().hasRole("API", ctx.getUser().getUserId());
            if (isAPIUser)
            {
                response.setValue("mauticPreferences", map.values());
            }
            else
            {
                response.setValue("mauticPreferences", map);
            }
        }
        catch (NoRecordFoundException e)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (JSONException e)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        catch (Exception e)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        return response;
    }


    /**
     * Fetches the Mautic preferences for a given Mautic ID. This method communicates with
     * Mautic to retrieve the preferences associated with the specified ID.
     *
     * @param mauticId The Mautic ID for which preferences are to be fetched.
     * @return A RestResponse object containing the fetched preferences.
     * @throws NoRecordFoundException If no preferences are found for the given Mautic ID.
     *
     * @AIGeneratedComment.
     */
    private RestResponse fetchMauticPreferences(String mauticId) throws NoRecordFoundException
    {
        RestResponse res = null;
        if (null != mauticId && StringUtils.isNotBlank(mauticId) && !"null".equalsIgnoreCase(mauticId))
        {
            res = alepoRest.get(mauticUrl + mauticId);
        }
        if (res == null || (res != null && res.getStatusCode() != 200))
        {
            throw new NoRecordFoundException();
        }
        return res;
    }


    /**
     * Updates the preferences stored in the delegate context. This method returns a
     * response that includes the result of the update operation.
     *
     * @param ctx The delegate context containing the preferences to be updated.
     * @return A DelegateResponse object containing the outcome of the update operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse updatePreferences(DelegateContext ctx)
    {
        logger_.debug("Update Subscriber Notification Preferences process started..");
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
        SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
        ctx.setValue("changedAttributes", changedAttributes);
        ctx.setValue("originalAttributes", originalAttributes);
        ctx.setValue("isCustomHistoryLogging", true);
        try
        {
            if (ctx.containsKey("notificationPreferences"))
            {
                parseAndprocessPreferences(ctx);
            }
            else
            {
                processPreferences(ctx);
            }
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_FAILED_TO_UPDATE_NOTIFICATION_PREFERENCES);
        }
        return response;
    }


    /**
     * Processes the preferences defined within the delegate context. This method is a
     * high-level operation that handles the application of user preferences.
     *
     * @param ctx The delegate context that contains the user preferences to be processed.
     * @throws SystemException If there is a system-level exception during the operation.
     * @throws PortalException If there is a portal-level exception during the operation.
     * @throws JSONException If there is an error in processing the JSON data.
     *
     * @AIGeneratedComment.
     */
    private void processPreferences(DelegateContext ctx) throws SystemException, PortalException, JSONException
    {
        long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
        String eventsTodelete = ctx.getStringValue("eventsTodelete");
        String eventsToAdd = ctx.getStringValue("eventsToAdd");
        String mauticPreferences = ctx.getStringValue("mauticPreferences");
        Subscriber sub = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (StringUtils.isNotBlank(eventsTodelete))
        {
            logger_.debug("Processing Notification Preferences to delete which subscriber have selected  to send :" + eventsTodelete);
            for (String eventName : eventsTodelete.split(StringPool.COMMA))
            {
                processSubNotificationDelete(eventName, subscriberIndex, ctx);
            }
        }
        if (StringUtils.isNotBlank(eventsToAdd))
        {
            logger_.debug("Processing Notification Preferences to add which subscriber have selected not to send :" + eventsToAdd);
            for (String eventName : eventsToAdd.split(StringPool.COMMA))
            {
                processSubNotificationAdd(eventName, subscriberIndex, ctx);
            }
        }
        if (StringUtils.isNotBlank(mauticPreferences))
        {
            JSONArray arr = JSONFactoryUtil.createJSONArray(mauticPreferences);
            processMauticPreferences(arr, sub);
        }
    }


    /**
     * Parses and processes the preferences data within the delegate context. This method
     * is responsible for extracting preference information and applying it accordingly.
     *
     * @param ctx The delegate context containing the preferences data to be processed.
     * @throws JSONException If there is an error in parsing the preferences data.
     * @throws SystemException If there is a system-level exception during the operation.
     * @throws PortalException If there is a portal-level exception during the processing.
     *
     * @AIGeneratedComment.
     */
    private void parseAndprocessPreferences(DelegateContext ctx) throws JSONException, SystemException, PortalException
    {
        long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
        JSONArray jarr = JSONFactoryUtil.createJSONArray(ctx.getStringValue("notificationPreferences"));
        Subscriber sub = (Subscriber) ctx.getValue(Subscriber.class.getName());
        JSONArray arr = JSONFactoryUtil.createJSONArray();
        for (int i = 0; i < jarr.length(); i++)
        {
            JSONObject obj = jarr.getJSONObject(i);
            if (obj.has("category") && obj.getString("category").equals(promotionalNotificationCategory))
            {
                arr.put(obj);
            }
            else if (obj.getBoolean("isNotificationEnabled"))
            {
                processSubNotificationDelete(obj.getString("eventName"), subscriberIndex, ctx);
            }
            else
            {
                processSubNotificationAdd(obj.getString("eventName"), subscriberIndex, ctx);
            }
        }
        if (arr.length() > 0)
            processMauticPreferences(arr, sub);
    }


    /**
     * Processes the Mautic preferences for a subscriber based on the provided JSON array.
     * This method interprets the JSON data and applies the preferences to the
     * subscriber's profile.
     *
     * @param jArr The JSON array containing preference data from Mautic.
     * @param sub The subscriber object to which the preferences will be applied.
     * @throws JSONException If there is an error in parsing the JSON data.
     * @throws NoSuchProvisioningTargetsException If the provisioning target does not
     *             exist.
     * @throws SystemException If there is a system-level exception during the operation.
     *
     * @AIGeneratedComment.
     */
    private void processMauticPreferences(JSONArray jArr, Subscriber sub) throws JSONException, NoSuchProvisioningTargetsException, SystemException
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        obj.put("definition", "MauticUpdateUserId");
        obj.put("userId", sub.getSubscriberId());
        obj.put("mauticid", sub.getMauticId());
        obj.put("mauticPreferences", jArr.toString());
        obj.put("transactionId", UUID.randomUUID());
        ffmClient.postFFM(ffmProvisioningTarget.getWebServiceEndPoint(), obj);
    }


    /**
     * Processes the addition of a subscription notification for a given event and
     * subscriber. This method ensures that the subscriber is notified for the specified
     * event.
     *
     * @param eventName The event name that triggers the addition of the notification.
     * @param subscriberIndex The subscriber's index to whom the notification should be
     *            added.
     * @param ctx The delegate context with necessary information for processing the
     *            notification.
     * @throws SystemException If there is a system-level exception during the operation.
     * @throws PortalException If there is a portal-level exception during the operation.
     *
     * @AIGeneratedComment.
     */
    private void processSubNotificationAdd(String eventName, long subscriberIndex, DelegateContext ctx) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesLocalServiceUtil.addSubNotificationPreferences(eventName, subscriberIndex);
        updateOperationsHistoryData(ctx, true, eventName);
    }


    /**
     * Processes the deletion of a subscription notification based on the event name and
     * subscriber index. It handles the necessary backend operations to remove
     * notifications for a subscriber.
     *
     * @param eventName The name of the event triggering the notification deletion.
     * @param subscriberIndex The index identifying the subscriber within the system.
     * @param ctx The delegate context containing relevant data for the operation.
     * @throws SystemException If there is a system-level exception during the operation.
     * @throws PortalException If there is a portal-level exception during the operation.
     *
     * @AIGeneratedComment.
     */
    private void processSubNotificationDelete(String eventName, long subscriberIndex, DelegateContext ctx) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesLocalServiceUtil.deleteSubNotificationPreferences(eventName, subscriberIndex);
        updateOperationsHistoryData(ctx, false, eventName);
    }


    /**
     * Updates the operations history data with the given event. This method is used to
     * record the history of operations performed in the system, such as adding or
     * removing an event.
     *
     * @param ctx The delegate context containing relevant data for the operation.
     * @param isAdd A flag indicating whether the operation is an addition (true) or
     *            deletion (false).
     * @param eventName The name of the event to be recorded in the operations history.
     * @throws PortalException If there is a portal-level exception during the operation.
     * @throws SystemException If there is a system-level exception during the operation.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void updateOperationsHistoryData(DelegateContext ctx, boolean isAdd, String eventName) throws PortalException, SystemException
    {
        SortedMap<String, Object> changedAttributes = (SortedMap<String, Object>) ctx.getValue("changedAttributes");
        SortedMap<String, Object> originalAttributes = (SortedMap<String, Object>) ctx.getValue("originalAttributes");
        Map valueMap = new HashMap<String, String>();
        Event event = EventLocalServiceUtil.getEvent(eventName);
        EventType type = EventTypeLocalServiceUtil.getEventType(event.getEventtype());
        valueMap.put("Channel", type.getTypename());
        valueMap.put("Event Preference value", isAdd);
        valueMap.put("Event Category", eventCategories.get(event.getEventCategory() + ""));
        originalAttributes.put(event.getDisplayName(), valueMap.toString().replaceAll(StringPool.COMMA, StringPool.PIPE));
        valueMap.remove("Event Preference value");
        valueMap.put("Event Preference value", !isAdd);
        changedAttributes.put(event.getDisplayName(), valueMap.toString().replaceAll(StringPool.COMMA, StringPool.PIPE));
    }
}
