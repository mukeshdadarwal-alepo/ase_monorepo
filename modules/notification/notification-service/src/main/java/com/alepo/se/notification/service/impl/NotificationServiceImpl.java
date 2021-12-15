/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.notification.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.alepo.se.notification.messagebus.producer.MessageSenderServiceImpl;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.impl.Dispatcher;
import com.alepo.se.notification.processors.impl.EventProducerImpl;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.base.NotificationServiceBaseImpl;
import com.alepo.se.notification.utils.PropertiesUtil;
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
 * The implementation of the notification remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.notification.service.NotificationService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationServiceBaseImpl
 */
@Component(property = {"json.web.service.context.name=notification", "json.web.service.context.path=Notification"}, service = AopService.class)
public class NotificationServiceImpl extends NotificationServiceBaseImpl
{

    /** The Constant SEPERATOR. */
    public static final String SEPERATOR = "=============================================";
    private static String notificationPrefQuery = " select userIndex from UserNotificationPreferences where userIndex=[USERINDEX] and eventName='[EVENTNAME]'";


    /**
     * Instantiates a new notification service impl.
     */
    public NotificationServiceImpl()
    {
    }


    /**
     * Triggers the request.
     * 
     * @param events the events
     * @return the trigger response[]
     */
    public TriggerResponse[] trigger(TriggerRequest[] events)
    {
        TriggerResponse[] response = new TriggerResponse[events.length];
        LicenseValidator lic = LicenseValidator.getInstance();
        _log.info("eventName:  " + events[0].getEventName());
        // TODO: License Check should be removed from here
        try
        {
            lic.checklicenseForAfterExpirey();
        }
        catch (LicenseValidationException e1)
        {
            if (!events[0].getEventName().contains("LICENSEEXPIRATION_NOTIFICATION"))
            {
                TriggerResponse res = null;
                _log.error("failed to process message " + e1.getMessage());
                _log.debug(e1);
                res = new TriggerResponse();
                res.setStatusCode(100);
                res.setStatusMessage((new StringBuilder()).append(e1.getMessage()).toString());
                response[0] = res;
                return response;
            }
        }
        Map<String, String> notificationInstances = ConfUtil.getInstance().getKeyValues("[NotificationFW]", "admin.conf");
        notificationDisable = GetterUtil.getBoolean(notificationInstances.get("disable.notification.framework"), false);
        int i = 0;
        for (TriggerRequest event : events)
        {
            TriggerResponse res = new TriggerResponse();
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
                        res = dispatcher.dispatchEvent(request);
                        //messageSenderService.send(request, NotificationAPIKeys.DESTINATION_PARALLEL);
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
     * @param eventNo
     * @param statusMessage
     * @return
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
     * @param event
     * @return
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
                                    Class.forName("com.alepo.product.ase.model.Subscriber"));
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
     * Writes the response.
     * 
     * @param request the request
     * @param res the res
     */
    private void writeResponse(TriggerNotificationRequest request, TriggerResponse res)
    {
        StringBuilder builder = new StringBuilder();
        builder.append(SEPERATOR);
        builder.append("Response : " + request);
        builder.append("Request : " + res);
        builder.append(SEPERATOR);
        _log.info(builder.toString());
    }


    /**
     * Adds the system user in parameters.
     * 
     * @param event the event
     */
    @SuppressWarnings("unchecked")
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

    /** The _log. */
    private static final Log _log = LogFactoryUtil.getLog(NotificationServiceImpl.class);
    /** The transacted. */
    public static boolean transacted = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.transacted"));
    /** The persistent. */
    public static final boolean persistent = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.durable"));
    /** The notification disable. */
    public boolean notificationDisable = false;
    /** The subject. */
    public static final String subject = PropertiesUtil.getInstance().getString("activemq.queue.name");
    //
    @Reference
    private MessageSenderServiceImpl messageSenderService;
}