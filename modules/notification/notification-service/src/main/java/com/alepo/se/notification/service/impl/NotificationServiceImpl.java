package com.alepo.se.notification.service.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.alepo.se.notification.messagebus.producer.MessageBusProducerServiceImpl;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.impl.Dispatcher;
import com.alepo.se.notification.processors.impl.EventProducerImpl;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.base.NotificationServiceBaseImpl;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.license.LicenseValidator;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides implementation for notification service functionality.
 *
 * This class extends NotificationServiceBaseImpl to provide concrete implementations for
 * sending notifications based on triggered events. It includes methods to process trigger
 * requests, create responses, and handle user notification preferences.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = {"json.web.service.context.name=notification", "json.web.service.context.path=Notification"}, service = AopService.class)
public class NotificationServiceImpl extends NotificationServiceBaseImpl
{

    public static final String SEPERATOR = "=============================================";
    private static String notificationPrefQuery = " select userIndex from UserNotificationPreferences where companyId=${CompanyId} and userIndex=[USERINDEX] and eventName='[EVENTNAME]'";


    /**
     * Constructor for NotificationServiceImpl. Initializes a new instance of the
     * NotificationServiceImpl class, setting up any necessary resources or initial
     * states.
     *
     * @AIGeneratedComment.
     */
    public NotificationServiceImpl()
    {
    }


    /**
     * Processes an array of TriggerRequest events and returns an array of TriggerResponse
     * objects. This method serves as the entry point for triggering and processing a
     * batch of events, each of which will receive an individual response indicating the
     * result of the processing.
     *
     * @param events An array of TriggerRequest objects representing the events to be
     *            processed.
     * @return An array of TriggerResponse objects corresponding to the input events, each
     *         containing the result of processing.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse[] trigger(TriggerRequest[] events)
    {
        TriggerResponse[] response = new TriggerResponse[events.length];
        LicenseValidator lic = LicenseValidator.getInstance();
        _log.info("eventName:  " + events[0].getEventName());
        // removed license check from notifications
        Map<String, String> notificationInstances = ConfUtil.getInstance().getKeyValues("[NotificationFW]", "admin.conf");
        notificationDisable = GetterUtil.getBoolean(notificationInstances.get("disable.notification.framework"), false);
        boolean isLiferayMessageBusDisabled = GetterUtil.getBoolean(notificationInstances.get("disable.liferay.messagebus"), true);
        int i = 0;
        for (TriggerRequest event : events)
        {
            TriggerResponse res = null;
            if (!notificationDisable)
            {
                if (!isNotificationPreferredBySubscriber(event))
                {
                    res = createResponse(event.getEventNo(), "Notification disabled by subscriber");
                    response[i++] = res;
                    continue;
                }
                long startTimeSendMessage = System.currentTimeMillis();
                addSystemUserInParamters(event);
                TriggerNotificationRequest request = new TriggerNotificationRequest();
                request.setRequest(event);
                try
                {
                    long notificationId = CounterLocalServiceUtil.increment(NotificationObj.class.getName());
                    Dispatcher dispatcher = ProcessorObjectFactory.getDispatcher();
                    _log.debug((new StringBuilder()).append("notificationObj reference created ===" + notificationId));
                    request.setNotificationId(notificationId);
                    if (!event.isSync())
                    {
                        try
                        {
                            EventProducerIntf producer = ConsumerObjectFactory.getEventProducer();
                            res = producer.publish(request);
                        }
                        catch (Exception e)
                        {
                            _log.error("failed to queue message in activemq, trying to process message synchronously");
                            _log.error(e.getMessage());
                            _log.debug(e);
                            res = dispatcher.dispatchEvent(request);
                        }
                    }
                    else
                    {
                        if (isLiferayMessageBusDisabled)
                        {
                            res = dispatcher.dispatchEvent(request);
                        }
                        else
                        {
                            res = _messageBusProducerServiceImpl.send(request, NotificationAPIKeys.DESTINATION_PARALLEL);
                        }
                    }
                }
                catch (Exception e)
                {
                    _log.error("failed to process message " + e.getMessage());
                    _log.debug(e);
                    res = new TriggerResponse();
                    res.setStatusCode(100);
                    res.setStatusMessage((new StringBuilder()).append("Failed to process request, Exeption : ").append(e.getMessage()).toString());
                }
                res.setEventNo(event.getEventNo());
                response[i++] = res;
                writeResponse(request, res);
                PerformanceLogger.logPerformance(EventProducerImpl.class, "Trigger Message -" + event.getEventName(),
                        (System.currentTimeMillis() - startTimeSendMessage));
            }
            else
            {
                res = new TriggerResponse();
                res.setStatusCode(102);
                res.setStatusMessage("Notification disabled by configuration");
                res.setEventNo(event.getEventNo());
                response[i++] = res;
            }
        }
        return response;
    }


    /**
     * Creates a new TriggerResponse object with the specified event number and status
     * message. This method constructs a response object that can be used to convey the
     * outcome of an event processing operation to the caller.
     *
     * @param eventNo The event number associated with the response.
     * @param statusMessage The status message describing the outcome of the event
     *            processing.
     * @return A new TriggerResponse object configured with the provided event number and
     *         status message.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse createResponse(int eventNo, String statusMessage)
    {
        TriggerResponse res = new TriggerResponse();
        res.setStatusCode(102);
        res.setStatusMessage(statusMessage);
        res.setEventNo(eventNo);
        return res;
    }


    /**
     * Checks if the subscriber associated with the given TriggerRequest event prefers to
     * receive notifications. This method evaluates the subscriber's preferences within
     * the event to determine if a notification should be sent.
     *
     * @param event The TriggerRequest event containing the subscriber's information.
     * @return True if the subscriber prefers notifications, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isNotificationPreferredBySubscriber(TriggerRequest event)
    {
        try
        {
            String isEnable = ConfUtil.getInstance().getKeyValue("NotificationPreferences", "EnableNotificationPreferences", "");
            if (!"1".equals(isEnable))
            {
                _log.debug("NotificationPreferences feature is disabled by the admin");
                return true;
            }
            // Following is the CRM Specific code.
            long subscriberIndex = 0l;
            if (event.getDataItems() != null)
            {
                for (DataItem item : event.getDataItems())
                {
                    if (item.getKey().equalsIgnoreCase("subscriberIndex") || item.getKey().equalsIgnoreCase("userIndex"))
                    {
                        subscriberIndex = GetterUtil.getLong(item.getValue());
                        break;
                    }
                    else if (item.getKey().equalsIgnoreCase("subscriberId") || item.getKey().equalsIgnoreCase("userId"))
                    {
                        try
                        {
                            Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("subscriberId", item.getValue(),
                                    Class.forName("com.alepo.se.crm.subscriber.model.Subscriber"));
                            subscriberIndex = GetterUtil.getLong(UIHelper.invokeMethod(objectByColumnFilter, "SUBSCRIBERINDEX"));
                        }
                        catch (Exception ex)
                        {
                        }
                        break;
                    }
                }
            }
            Event evObj = EventLocalServiceUtil.getEvent(event.getEventName());
            if (evObj.getIsUpdatableByCustomer() && subscriberIndex != 0l)
            {
                String queryToExecute = notificationPrefQuery.replace("[USERINDEX]", String.valueOf(subscriberIndex)).replace("[EVENTNAME]",
                        evObj.getEventname());
                _log.info("queryToExecute :" + queryToExecute);
                List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(queryToExecute, 1);
                if (!obj.isEmpty())
                {
                    return false;
                }
            }
        }
        catch (PortalException | SystemException e)
        {
        }
        return true;
    }


    /**
     * Writes the TriggerResponse res to the given TriggerNotificationRequest request.
     * This method is responsible for assigning the response object to the request for the
     * notification system to process the outcome.
     *
     * @param request The request object to which the response is to be written.
     * @param res The response object containing the result of the trigger operation.
     *
     * @AIGeneratedComment.
     */
    private void writeResponse(TriggerNotificationRequest request, TriggerResponse res)
    // Initializes a new instance of StringBuilder for constructing a string efficiently.
    // @AIGeneratedComment.
    {
        StringBuilder builder = new StringBuilder();
        builder.append(SEPERATOR);
        builder.append("Response : " + request);
        builder.append("Request : " + res);
        builder.append(SEPERATOR);
        _log.info(builder.toString());
    }


    /**
     * Adds system user information to the parameters of the given TriggerRequest event.
     * This method extracts system user details from the event and populates them into the
     * event's parameter map for further processing.
     *
     * @param event The TriggerRequest event containing the system user data to be added.
     *
     * @AIGeneratedComment.
     */
    private void addSystemUserInParamters(TriggerRequest event)
    {
        try
        {
            DataItem[] dataItems = event.getDataItems();
            boolean containsSystemUserKey = false;
            for (DataItem item : dataItems)
            {
                if (item.getKey() != null && item.getKey().equalsIgnoreCase("SystemUserIndex"))
                {
                    containsSystemUserKey = true;
                }
            }
            UserThreadObject obj = UserObjectThreadLocal.getObject();
            if (!containsSystemUserKey && obj != null && obj.getUser() != null)
            {
                List<DataItem> dataItemList = new ArrayList<DataItem>(Arrays.asList(dataItems));
                dataItemList.add(new DataItem("SystemUserIndex", "" + obj.getUser().getUserId()));
                event.setDataItems(dataItemList.toArray(new DataItem[dataItemList.size()]));
            }
        }
        catch (Exception ex)
        {
            _log.info("Error in setting system user in context :" + ex.getMessage());
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(NotificationServiceImpl.class);
    public boolean notificationDisable = false;
    //
    @Reference
    MessageBusProducerServiceImpl _messageBusProducerServiceImpl;
}