// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: Dispatcher.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.notification.constants.NotificationErrorKeys;
import com.alepo.se.notification.exception.NoSuchNotificationObjException;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.alepo.se.notification.service.NotificationObjLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.google.common.util.concurrent.RateLimiter;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.InetAddress;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


// Referenced classes of package com.alepo.notification.processors.impl:
/**
 * Manages the dispatching of notifications to appropriate handlers.
 *
 * This final class is responsible for orchestrating the notification dispatch process,
 * which includes rate limiting, queuing, and invoking notification handlers. It utilizes
 * a singleton design pattern to ensure a single point of dispatching within the
 * application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
// FailedEventProcessor
public final class Dispatcher
{

    private final static Log _log = LogFactoryUtil.getLog(Dispatcher.class);
    EventProducerIntf producer = ConsumerObjectFactory.getEventProducer();
    /**
     * A map to hold rate limiters for different notification types.
     *
     * This map is used to store and retrieve RateLimiter objects associated with specific
     * keys, allowing the Dispatcher to rate limit notifications as required.
     *
     * @AIGeneratedComment.
     */
    private final Map<String, RateLimiter> rateLimiterMap = new HashMap<String, RateLimiter>();
    /**
     * The singleton instance of the Dispatcher class.
     *
     * This static variable holds the single instance of the Dispatcher that is created
     * when the class is loaded.
     *
     * @AIGeneratedComment.
     */
    private static Dispatcher obj = new Dispatcher();


    /**
     * Private constructor for Dispatcher to prevent instantiation from outside the class.
     *
     * This constructor is part of the singleton pattern implementation and is meant to be
     * called only from within the getInstance() method to create a single Dispatcher
     * instance.
     *
     * @AIGeneratedComment.
     */
    private Dispatcher()
    {
        _log.info("Initializing throttling for event type");
        try
        {
            List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
            for (EventType type : types)
            {
                double eventThrottle = GetterUtil.getDouble(PropertiesUtil.getInstance().getString("THROTTLE." + type.getTypename()));
                if (eventThrottle != 0.0)
                {
                    _log.info("Event throttle is set for " + type.getTypename() + " (" + eventThrottle + " / seconds");
                    final RateLimiter rateLimiter = RateLimiter.create(eventThrottle);
                    rateLimiterMap.put(type.getTypename(), rateLimiter);
                }
            }
        }
        catch (Throwable ex)
        {
            _log.info("Failed to initialize throttling");
        }
    }


    /**
     * Provides the singleton instance of the Dispatcher class.
     *
     * This method ensures that only one instance of the Dispatcher is created and used
     * throughout the application, following the singleton design pattern.
     *
     * @return The single instance of the Dispatcher class.
     *
     * @AIGeneratedComment.
     */
    public static Dispatcher getInstance()
    {
        return obj;
    }


    /**
     * Processes the given TriggerNotificationRequest and dispatches the event.
     *
     * This method handles the logic of triggering notifications based on the event
     * details provided. It may involve rate limiting, notification delivery, and response
     * tracking.
     *
     * @param eventObj The TriggerNotificationRequest object containing event details for
     *            dispatch.
     * @return A TriggerResponse indicating the outcome of the dispatch operation.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse dispatchEvent(TriggerNotificationRequest eventObj)
    {
        TriggerResponse response = new TriggerResponse();
        NotificationObj notificationObj1 = null;
        try
        {
            try
            {
                try
                {
                    notificationObj1 = NotificationObjLocalServiceUtil.getNotificationObj(eventObj.getNotificationId());
                }
                catch (NoSuchNotificationObjException ex)
                {
                    _log.debug("New Notification created...");
                    NotificationObj notificationObj = NotificationObjLocalServiceUtil.createNotificationObj(eventObj.getNotificationId());
                    // notificationObj.setNotificationId(eventObj.getNotificationId());
                    notificationObj.setContents(eventObj.getRequest().toXmlString());
                    notificationObj.setCreatedDate(new Date());
                    notificationObj.setSerializedObj(eventObj.getRequest().serialize());
                    notificationObj.setEventName(eventObj.getRequest().getEventName());
                    notificationObj.setSync(eventObj.getRequest().isSync());
                    notificationObj.setTimetolive(eventObj.getRequest().getTimeToLive());
                    notificationObj1 = NotificationObjLocalServiceUtil.updateNotificationObj(notificationObj);
                }
                if (notificationObj1 == null)
                {
                    throw new AlepoCustomException("dispatchEvent", NotificationErrorKeys.KEY_FAILD_TO_TRIGGER);
                }
            }
            catch (AlepoCustomException ex)
            {
                _log.error(ex.getMessage(), ex);
                response.setStatusCode(100);
                response.setStatusMessage("Exception : " + ex.getMessage());
                return response;
            }
            DBProcessor dBProcessor = ProcessorObjectFactory.getDBProcessor();
            Notification notification = dBProcessor.getEvent(eventObj);
            // setup throttling here...
            long startTime = System.currentTimeMillis();
            EventType eventType = notification.getEventType();
            notificationObj1.setEventTypeIndex(eventType.getEventtypeid());
            if (rateLimiterMap.containsKey(eventType.getTypename()))
            {
                RateLimiter rateLimiter = rateLimiterMap.get(eventType.getTypename());
                if (rateLimiter != null)
                {
                    rateLimiter.acquire(1);
                }
            }
            long totalTimeInProcessingEvent = System.currentTimeMillis() - startTime;
            _log.info("Total Processing Time:" + totalTimeInProcessingEvent + " ms.");
            response = notification.processEvent();
        }
        catch (RuntimeException e)
        {
            response.setStatusCode(100);
            response.setStatusMessage(new StringBuilder().append(e.getMessage()).toString());
            _log.error(e.getMessage());
            _log.debug(e);
        }
        catch (Exception e)
        {
            response.setStatusCode(100);
            response.setStatusMessage(new StringBuilder().append(e.getMessage()).toString());
            _log.error(e.getMessage());
            _log.debug(e);
        }
        response = getNotificationId(notificationObj1, response);
        return response;
    }


    /**
     * Retrieves the notification ID from the given NotificationObj and updates the
     * provided TriggerResponse.
     *
     * @param notificationObj1 The NotificationObj containing the notification details.
     * @param response The TriggerResponse to be updated with the notification ID.
     * @return The updated TriggerResponse with the notification ID set.
     *
     * @AIGeneratedComment.
     */
    private TriggerResponse getNotificationId(NotificationObj notificationObj1, TriggerResponse response)
    {
        try
        {
            String hostInfo = "";
            try
            {
                InetAddress addr = InetAddress.getLocalHost();
                hostInfo = "[HostName = " + addr.getHostName() + ", Host Address = " + addr.getHostAddress() + "]";
            }
            catch (Throwable th)
            {
                _log.error("host lookup failed");
                _log.debug(th);
            }
            if (notificationObj1 != null)
            {
                notificationObj1.setResponseCode(response.getStatusCode());
                notificationObj1.setResponseString(GetterUtil.getString(response.getStatusMessage()) + hostInfo);
                notificationObj1.setLastProcessDate(new Date());
                notificationObj1.setRetryCount(notificationObj1.getRetryCount() + 1);
                NotificationObjLocalServiceUtil.updateNotificationObj(notificationObj1);
                response.setNotificationId(notificationObj1.getNotificationId());
            }
            if (GetterUtil.getString(response.getStatusMessage()).equalsIgnoreCase("null"))
            {
                response.setStatusMessage("");
            }
        }
        catch (Exception ex)
        {
            _log.debug("Fail to update response in database", ex);
            _log.error(ex.getMessage());
        }
        return response;
    }
}