/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBProcessorImpl.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.exception.custom.DBServiceException;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerRequest;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.alepo.se.notification.service.NotificationObjLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class DBProcessorImpl contains the utility methods to manage DB operations which
 * are used for interacting with notification events.
 */
public final class DBProcessorImpl implements DBProcessor
{

    /** The obj. */
    private static DBProcessor obj = new DBProcessorImpl();
    /** The _log. */
    private static final Log _log = LogFactoryUtil.getLog(DBProcessorImpl.class);


    /**
     * Instantiates a new DB processor impl.
     */
    private DBProcessorImpl()
    {
    }


    /**
     * Returns the single instance of DB processor impl.
     * 
     * @return single instance of DBProcessorImpl
     */
    public static DBProcessor getInstance()
    {
        return obj;
    }


    /*
     * Returns the event.
     * 
     * @see com.alepo.notification.processors.intf.DBProcessor#getEvent(
     * TriggerNotificationRequest )
     */
    public Notification getEvent(TriggerNotificationRequest trigger) throws DBServiceException
    {
        try
        {
            // if trigger request contains userindex || prefered language
            Event event = getNotificationEvent(trigger.getRequest());
            if (event == null)
            {
                throw new DBServiceException(
                        new StringBuilder().append("No Event Configured for this event name : eventName - ")
                                .append(trigger.getRequest().getEventName()).toString(),
                        new Exception(new StringBuilder().append("No Event Configured for this event name : eventName - ")
                                .append(trigger.getRequest().getEventName()).toString()));
            }
            else
            {
                EventType type = EventTypeLocalServiceUtil.getEventType(event.getEventtype());
                Notification notObj = (Notification) Class.forName(type.getClassname()).newInstance();
                notObj.setRequest(trigger.getRequest());
                notObj.setNotificationId(trigger.getNotificationId());
                notObj.setEvent(event);
                notObj.setEventType(type);
                _log.info(new StringBuilder().append("Noticiation Object returned for class ").append(type.getClassname()).toString());
                return notObj;
            }
        }
        catch (Exception e)
        {
            throw new DBServiceException(e.getMessage(), e);
        }
    }


    /**
     * Returns the notification event.
     * 
     * @param request the request
     * @return the notification event
     * @throws Exception the exception
     */
    private Event getNotificationEvent(TriggerRequest request) throws Exception
    {
        Event event = null;
        try
        {
            String preferredLanguage = getPreferredLanguage(request);
            _log.info("Notification preferred language is " + preferredLanguage);
            if (preferredLanguage != null)
            {
                event = EventLocalServiceUtil.getEvent(request.getEventName() + "_" + preferredLanguage);
            }
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception ex)
        {
            _log.debug("No language specific event present, returning default event");
        }
        if (event == null)
        {
            event = EventLocalServiceUtil.getEvent(request.getEventName());
        }
        return event;
    }


    /**
     * Returns the preferred language based on request.
     * 
     * @param request the request
     * @return the preferred language
     */
    private String getPreferredLanguage(TriggerRequest request)
    {
        try
        {
            if (request != null)
            {
                String preferredLanguageUser = null;
                String preferredLanguageRequest = null;
                DataItem[] dataItems = request.getDataItems();
                for (DataItem items : dataItems)
                {
                    if (items.getKey() != null && items.getKey().equalsIgnoreCase("userIndex"))
                    {
                        preferredLanguageUser = getUserPerferredLanguage(items.getValue());
                    }
                    else if (items.getKey() != null && items.getKey().equalsIgnoreCase("eventPreferredLanguage"))
                    {
                        preferredLanguageRequest = GetterUtil.getString(items.getValue());
                    }
                }
                return getPerferredLanguage(preferredLanguageRequest, preferredLanguageUser);
            }
        }
        catch (RuntimeException ex)
        {
            _log.error("faild to retrive preferred language");
            throw ex;
        }
        catch (Exception ex)
        {
            _log.error("faild to retrive preferred language");
        }
        return null;
    }


    /**
     * Returns the preferred language based on preferred language request and preferred
     * language user.
     *
     * @param preferredLanguageRequest the preferred language request
     * @param preferredLanguageUser the preferred language user
     * @return the perferred language
     */
    private String getPerferredLanguage(String preferredLanguageRequest, String preferredLanguageUser)
    {
        String perferferredLanguage = "";
        if (StringUtils.isNotBlank(preferredLanguageRequest))
        {
            perferferredLanguage = preferredLanguageRequest;
        }
        if (StringUtils.isNotBlank(preferredLanguageUser))
        {
            perferferredLanguage = preferredLanguageUser;
        }
        return perferferredLanguage;
    }


    /**
     * Returns the user preferred language.
     *
     * @param userIndex the user index
     * @return the user perferred language
     * @throws IllegalArgumentException the illegal argument exception
     * @throws SecurityException the security exception
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
     */
    private String getUserPerferredLanguage(String userIndex) throws IllegalArgumentException, SecurityException, ClassNotFoundException,
            IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        if (StringUtils.isNotBlank(userIndex))
        {
            Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("userIndex", GetterUtil.getLong(userIndex),
                    Class.forName("com.alepo.product.ase.model.SubscriberDetail"));
            Object value = UIHelper.getValue(objectByColumnFilter, "language");
            if (value != null)
            {
                return String.valueOf(value);
            }
        }
        return StringPool.BLANK;
    }


    /*
     * Returns the failed events.
     * 
     * @see com.alepo.notification.processors.intf.DBProcessor#getFailedEvents(int, int)
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List getFailedEvents(int start, int end) throws DBServiceException
    {
        List list = new ArrayList();
        try
        {
            DynamicQuery query = NotificationObjLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("retryCount")
                            .le(GetterUtil.getInteger(PropertiesUtil.getInstance().getString("notification.event.maxretry"), 0)))
                    .add(PropertyFactoryUtil.forName("responseCode").eq(100)).add(PropertyFactoryUtil.forName("sync").ne(true));
            query.setLimit(start, end);
            List eventList = NotificationObjLocalServiceUtil.dynamicQuery(query);
            TriggerRequest request = new TriggerRequest();
            StringBuilder log = new StringBuilder("requested object === ");
            TriggerNotificationRequest event;
            for (Iterator i$ = eventList.iterator(); i$.hasNext(); list.add(event))
            {
                event = TriggerNotificationRequest.createTriggerNotificationRequest();
                NotificationObj obj = (NotificationObj) i$.next();
                request.deserialize(obj.getSerializedObj());
                _log.info(log.append(request.toXmlString()).toString());
                event.setNotificationId(obj.getNotificationId());
                event.setRequest(request);
            }
        }
        catch (SystemException e)
        {
            _log.error(e.getMessage(), e);
        }
        _log.info("Server Startup retrieved " + list.size() + " failed events to process");
        return list;
    }
}