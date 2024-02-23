package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.NoRecordFoundException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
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
 * @author hussain.rana
 * 
 *         Add / Deletes /Fetches subscriber notification preferences from
 *         subscriberNotificationPreferences Table
 * 
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class SubNotificationPreferencesProcessor extends RequestProcessorAbstract
{

    /** The logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(SubNotificationPreferencesProcessor.class);
    private static Map<String, String> eventCategories;
    private static AlepoRESTClient alepoRest = null;
    private static AlepoRESTClient ffmClient = null;
    private static ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);
    private static ProvisioningTargets ffmProvisioningTarget = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);
    private static String promotionalNotificationCategory;
    private static String mauticUrl;
    private static String promotionalNotChannels;
    private static boolean isInitialized = false;


    public SubNotificationPreferencesProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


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


    private void initialize()
    {
        if (!isInitialized)
            try
            {
                promotionalNotificationCategory = ConfUtil.getInstance().getKeyValue("NotificationPreferences", "PromotionalNotificationCategory",
                        null);
                promotionalNotChannels = ConfUtil.getInstance().getKeyValue("NotificationPreferences", "promotionalNotificationChannels", null);
                eventCategories = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
                provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("CampaignApp");
                // TODO: resolve compilation issues
                // alepoRest =
                // ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
                mauticUrl = provisioningTargets.getWebServiceEndPoint() + "contacts/";
                ffmProvisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("Mautic");
                // TODO: resolve compilation issues
                // ffmClient =
                // ProvisioningHelper.getProvisioningRestClient(ffmProvisioningTarget);
                isInitialized = true;
            }
            catch (SystemException | NoSuchProvisioningTargetsException e)
            {
                logger_.debug("failed to initialize SubNotificationPreferencesProcessor: " + e.getMessage());
            }
    }


    /**
     * fetches list of channel preferences from mautic
     * 
     * @param ctx
     * @return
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
     * @param ctx
     * @return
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
     * @param ctx
     * @throws SystemException
     * @throws PortalException
     * @throws JSONException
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
     * @param ctx
     * @throws JSONException
     * @throws SystemException
     * @throws PortalException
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
     * invoke update subscriber mautic preferences call to FFM
     * 
     * @param jArr
     * @param sub
     * @throws JSONException
     * @throws NoSuchProvisioningTargetsException
     * @throws SystemException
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


    private void processSubNotificationAdd(String eventName, long subscriberIndex, DelegateContext ctx) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesLocalServiceUtil.addSubNotificationPreferences(eventName, subscriberIndex);
        updateOperationsHistoryData(ctx, true, eventName);
    }


    private void processSubNotificationDelete(String eventName, long subscriberIndex, DelegateContext ctx) throws SystemException, PortalException
    {
        SubscriberNotificationPreferencesLocalServiceUtil.deleteSubNotificationPreferences(eventName, subscriberIndex);
        updateOperationsHistoryData(ctx, false, eventName);
    }


    /**
     * custom operation history logging
     * 
     * @param ctx
     * @param isAdd
     * @param eventName
     * @throws PortalException
     * @throws SystemException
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
