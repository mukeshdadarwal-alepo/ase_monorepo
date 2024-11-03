package com.alepo.se.notification.processors;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.notification.constants.NotificationErrorKeys;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of notification events.
 *
 * The NotificationEventProcessor class extends the RequestProcessorAbstract to process
 * events related to notifications. It manages the workflow of extracting event data,
 * processing the request, and formulating a response.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class NotificationEventProcessor extends RequestProcessorAbstract
{

    JSONObject obj = JSONFactoryUtil.createJSONObject();
    boolean ignoreError_;
    boolean isSync_;
    List<String> contextCopyParamsList;
    final protected static Log _logger = LogFactoryUtil.getLog(NotificationEventProcessor.class);
    String eventName_;
    /**
     * A static list of parameter names related to subscribers. This list is used to
     * extract subscriber-specific information from the context during request processing.
     *
     * @AIGeneratedComment.
     */
    private static final List<String> subscriberParams = new ArrayList<String>()
    {

        private static final long serialVersionUID = 1L;
        {
            add("subscriberId");
            add("subscriberIndex");
            add("userIndex");
            add("userId");
        }
    };
    // skipping event name configuration
    String elements = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "SkippingNotificationForEvents");


    /**
     * Constructs a NotificationEventProcessor with the specified request input keys. This
     * constructor allows for the customization of input keys used during request
     * processing.
     *
     * @param requestInputKeys A comma-separated string of input keys to be used by the
     *            processor.
     * @throws Exception if the processor fails to initialize with the provided keys.
     *
     * @AIGeneratedComment.
     */
    public NotificationEventProcessor(String requestInputKeys) throws Exception
    {
        super(null, false);
        String contextCopyParams = null;
        String[] parseKeys = null;
        if (requestInputKeys.contains("|"))
        {
            parseKeys = requestInputKeys.split("\\|");
            contextCopyParams = GetterUtil.getString(getProperty(parseKeys[0]));
            eventName_ = GetterUtil.getString(parseKeys[1]);
            if (parseKeys[1] != null)
            {
                ignoreError_ = GetterUtil.getBoolean(parseKeys[2]);
            }
            if (parseKeys[2] != null)
            {
                isSync_ = GetterUtil.getBoolean(parseKeys[3]);
            }
        }
        if (StringUtils.isEmpty(contextCopyParams))
        {
            _logger.error("\"Context copy \" parameter not found in Properties [" + parseKeys[0] + "]");
            throw new AlepoCustomException("\"Context copy \" parameter not found in Properties [" + parseKeys[0] + "]");
        }
        contextCopyParamsList = Arrays.asList(contextCopyParams.split(","));
        logger_.debug("ignoreError_::: " + ignoreError_);
        logger_.debug("isSync_::: " + isSync_);
        logger_.debug("contextCopyParams::: " + contextCopyParams);
    }


    /**
     * Default constructor for NotificationEventProcessor. Initializes the processor with
     * default settings.
     *
     * @throws Exception if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public NotificationEventProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Extracts the event name from the provided DelegateContext. The event name is used
     * to identify the type of request to process.
     *
     * @param ctx The DelegateContext containing the event information.
     * @return The event name as a String.
     *
     * @AIGeneratedComment.
     */
    private String getEventName(DelegateContext ctx)
    {
        String eventName = "";
        if (eventName_.contains("ctx."))
        {
            eventName = GetterUtil.getString(String.valueOf(ctx.getValue(eventName_.replace("ctx.", ""), eventName_.replace("ctx.", ""))));
        }
        else if (eventName_.startsWith("config."))
        {
            String[] groupKey = eventName_.replace("config.", "").split("\\.");
            eventName = ConfUtil.getInstance().getKeyValue(groupKey[0], groupKey[1], "");
        }
        else
        {
            eventName = eventName_;
        }
        return eventName;
    }


    /**
     * Processes the incoming request based on the DelegateContext provided. This method
     * serves as the main entry point for handling request processing, delegating to
     * specific methods based on the context's content.
     *
     * @param ctx The DelegateContext containing information about the request to be
     *            processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String eventName = getEventName(ctx);
        if (StringUtils.isBlank(eventName))
        {
            response.setStatusKey(operation, NotificationErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "eventName");
            return response;
        }
        if (ctx.containsKey("skipEmail"))
        {
            response.setStatusKey(operation, NotificationErrorKeys.KEY_SUCCESS);
            return response;
        }
        if (ctx.containsKey("skippingNotifications") && (elements.contains(eventName)))
        {
            response.setStatusKey(operation, NotificationErrorKeys.KEY_SUCCESS);
            return response;
        }
        boolean isSync = GetterUtil.getBoolean(String.valueOf(ctx.getValue("isSync", String.valueOf(isSync_))));
        logger_.debug("Invoking Notification F/W for Event: " + eventName);
        try
        {
            TriggerRequest[] request = new TriggerRequest[1];
            request[0] = getTriggerRequest(ctx, eventName, isSync);
            TriggerResponse[] respArray = NotificationServiceUtil.trigger(request);
            if (respArray != null && respArray.length > 0)
            {
                logger_.debug("Response array lenght is: " + respArray.length);
                logger_.debug("Response code from notification is: " + respArray[0].getStatusCode());
                obj.put("statusCode", respArray[0].getStatusCode());
                response = getResponseFromStatusCode(respArray[0].getDataItems(), respArray[0].getStatusCode(), eventName);
            }
            return response;
        }
        catch (Throwable e)
        {
            logger_.error(e.getCause(), e);
        }
        finally
        {
            if (ignoreError_)
            {
                response.setStatusKey(operation, NotificationErrorKeys.KEY_SUCCESS);
            }
        }
        return response;
    }


    /**
     * Creates a DelegateResponse based on the given status code and event name. This
     * method uses the provided data items and status code to construct an appropriate
     * response for the event processing outcome.
     *
     * @param dataItems An array of DataItems to be included in the response.
     * @param statusCode The HTTP status code representing the result of the event
     *            processing.
     * @param eventName The name of the event that was processed.
     * @return A DelegateResponse object encapsulating the result of the event processing.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getResponseFromStatusCode(DataItem[] dataItems, int statusCode, String eventName)
    {
        DelegateResponse response = getNewResponseObject();
        if (statusCode == 102)
        {
            if (dataItems != null)
            {
                for (DataItem item : dataItems)
                {
                    if (item != null)
                    {
                        response.setValue(item.getKey(), item.getValue());
                    }
                }
            }
            response.setStatusKey(operation, NotificationErrorKeys.KEY_SUCCESS);
        }
        else if (statusCode == 100)
        {
            response.setStatusKey(operation, NotificationErrorKeys.KEY_EVENT_PROCESSING_FAILED, eventName);
        }
        else
        {
            response.setStatusKey(operation, NotificationErrorKeys.KEY_UNKNOWN_ERROR, eventName);
        }
        return response;
    }


    /**
     * Constructs a TriggerRequest object for a specified event, using the provided
     * DelegateContext. The isSync flag determines whether the request should be processed
     * synchronously or asynchronously.
     *
     * @param ctx The DelegateContext with data to be included in the TriggerRequest.
     * @param eventName The name of the event that triggers the request.
     * @param isSync A boolean flag indicating if the request is to be processed
     *            synchronously (true) or asynchronously (false).
     * @return A TriggerRequest object populated with the necessary information from the
     *         context.
     *
     * @AIGeneratedComment.
     */
    private TriggerRequest getTriggerRequest(DelegateContext ctx, String eventName, boolean isSync)
    {
        int priority = GetterUtil.getInteger(String.valueOf(ctx.getValue("priority", "4")));
        long timeToLive = GetterUtil.getLong(String.valueOf(ctx.getValue("timeToLive", "0")));
        TriggerRequest notif = new TriggerRequest();
        notif.setEventName(eventName);
        notif.setPriority(priority);
        notif.setTimeToLive(timeToLive);
        notif.setSync(isSync);
        List<DataItem> dataItems = new ArrayList<DataItem>();
        DataItem initiator = new DataItem();
        initiator.setKey("Initiator");
        initiator.setValue(getInitiatorName(ctx));
        dataItems.add(initiator);
        Map<String, Object> keyParams = ctx.getKeyparamMap();
        // add subscriber related data in dataitems
        addSubscriberParamsInRequest(ctx, contextCopyParamsList, dataItems);
        // copy context parameters into dataitems
        for (String paramName : contextCopyParamsList)
        {
            DataItem item = new DataItem();
            if (paramName.contains("="))
            {
                String[] params = paramName.split("=", -1);
                if (keyParams.containsKey(params[0]) && keyParams.get(params[0]) != null)
                {
                    item.setKey(params[1]);
                    item.setValue(String.valueOf(keyParams.get(params[0])));
                    dataItems.add(item);
                }
            }
            else
            {
                if (keyParams.containsKey(paramName) && keyParams.get(paramName) != null)
                {
                    item.setKey(paramName);
                    item.setValue(String.valueOf(keyParams.get(paramName)));
                    dataItems.add(item);
                }
            }
        }
        notif.setDataItems(dataItems.toArray(new DataItem[dataItems.size()]));
        return notif;
    }


    /**
     * Adds subscriber parameters from the context to the data item list for the request.
     * This method iterates through the contextCopyParamsList and retrieves corresponding
     * values from the DelegateContext to populate the dataItems list with subscriber
     * information.
     *
     * @param ctx The DelegateContext containing the subscriber parameters.
     * @param contextCopyParamsList A list of parameter names to be copied from the
     *            context.
     * @param dataItems The list of DataItems where the subscriber parameters will be
     *            added.
     *
     * @AIGeneratedComment.
     */
    private void addSubscriberParamsInRequest(DelegateContext ctx, List<String> contextCopyParamsList, List<DataItem> dataItems)
    {
        boolean isPresent = subscriberParams.parallelStream().anyMatch(param -> {
            if (contextCopyParamsList.contains(param))
            {
                return true;
            }
            return false;
        });
        if (isPresent)
            return;
        subscriberParams.forEach(param -> {
            if (ctx.containsKey(param))
            {
                DataItem item = new DataItem();
                item.setKey(param);
                item.setValue(ctx.getStringValue(param));
                dataItems.add(item);
            }
        });
    }


    /**
     * Retrieves the name of the initiator from the given DelegateContext.
     *
     * @param ctx The DelegateContext containing the initiator's information.
     * @return The name of the initiator as a String.
     *
     * @AIGeneratedComment.
     */
    private String getInitiatorName(DelegateContext ctx)
    {
        if (ctx.getSource().equalsIgnoreCase(StringPoolExt.WSRC_SUBSYSTEM))
        {
            return String.valueOf(ctx.getValue("subscriberId"));
        }
        return ctx.getUser().getScreenName();
    }
}
