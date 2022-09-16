/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: Dispatcher.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.notification.constants.NotificationErrorKeys;
import com.alepo.se.notification.exception.NoSuchNotificationObjException;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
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
 * The class Dispatcher dispatches the notifications to the subscriber.
 */
// FailedEventProcessor
public final class Dispatcher
{

    /** The _log. */
    private final static Log _log = LogFactoryUtil.getLog(Dispatcher.class);
    /** The producer. */
    EventProducerIntf producer = ConsumerObjectFactory.getEventProducer();
    /** The rate limiter map. */
    private final Map<String, RateLimiter> rateLimiterMap = new HashMap<String, RateLimiter>();
    /** The obj. */
    private static Dispatcher obj = new Dispatcher();


    /**
     * Instantiates a new dispatcher.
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
     * Returns the single instance of dispatcher.
     * 
     * @return single instance of Dispatcher
     */
    public static Dispatcher getInstance()
    {
        return obj;
    }


    /**
     * Dispatches the event.
     * 
     * @param eventObj the event obj
     * @return the trigger response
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
     * Returns the notification id.
     *
     * @param notificationObj1 the notification obj1
     * @param response the response
     * @return the notification id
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