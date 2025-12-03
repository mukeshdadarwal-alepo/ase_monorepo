// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBProcessorImpl.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.se.notification.exception.custom.DBServiceException;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.intf.DBProcessor;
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


/**
 * Provides a final implementation of the DBProcessor interface. This class serves as a
 * concrete class for database operations, ensuring that all methods defined in the
 * DBProcessor interface are implemented with the specific logic required to interact with
 * the database.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class DBProcessorImpl implements DBProcessor
{

    /**
     * Static initializer for the singleton instance of DBProcessor. Instantiates a new
     * DBProcessorImpl and assigns it to 'obj'.
     *
     * @AIGeneratedComment.
     */
    private static DBProcessor obj = new DBProcessorImpl();
    private static final Log _log = LogFactoryUtil.getLog(DBProcessorImpl.class);


    /**
     * Private constructor for DBProcessorImpl to prevent instantiation. Ensures that
     * DBProcessorImpl is a singleton by controlling the instantiation process.
     *
     * @AIGeneratedComment.
     */
    private DBProcessorImpl()
    {
    }


    /**
     * Provides a global access point to the singleton instance of the DBProcessor.
     *
     * @return The single instance of DBProcessor.
     *
     * @AIGeneratedComment.
     */
    public static DBProcessor getInstance()
    {
        return obj;
    }


    /**
     * Fetches the notification event based on the provided trigger notification request.
     *
     * @param trigger The trigger notification request containing criteria for the event
     *            retrieval.
     * @return The Notification object of the retrieved event.
     * @throws DBServiceException If there is an issue with database access or other
     *             related errors.
     *
     * @AIGeneratedComment.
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
     * Retrieves the event associated with a notification trigger request.
     *
     * @param request The trigger request containing the event's identifying information.
     * @return The Event object corresponding to the request.
     * @throws Exception If there is an error processing the request or retrieving the
     *             event.
     *
     * @AIGeneratedComment.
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
     * Extracts the preferred language from a trigger request.
     *
     * @param request The trigger request containing language preference information.
     * @return The preferred language specified in the request.
     *
     * @AIGeneratedComment.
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
     * Determines the preferred language by evaluating the requested language against the
     * user's set language.
     *
     * @param preferredLanguageRequest The language preference requested for a particular
     *            operation or session.
     * @param preferredLanguageUser The user's stored language preference.
     * @return The determined preferred language to be used.
     *
     * @AIGeneratedComment.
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
     * Gets the preferred language of a user based on the user's index.
     *
     * @param userIndex The index of the user for which to retrieve the preferred
     *            language.
     * @return The preferred language of the user.
     * @throws IllegalArgumentException If the provided userIndex is not valid.
     * @throws SecurityException If a security violation is detected.
     * @throws ClassNotFoundException If the user class cannot be found.
     *
     * @AIGeneratedComment.
     */
    private String getUserPerferredLanguage(String userIndex) throws IllegalArgumentException, SecurityException, ClassNotFoundException,
            IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        if (StringUtils.isNotBlank(userIndex))
        {
            Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("userIndex", GetterUtil.getLong(userIndex),
                    Class.forName("com.alepo.se.crm.subscriber.model.SubscriberDetail"));
            Object value = UIHelper.getValue(objectByColumnFilter, "language");
            if (value != null)
            {
                return String.valueOf(value);
            }
        }
        return StringPool.BLANK;
    }


    /**
     * Retrieves a list of failed events from the database within the specified range.
     *
     * @param start The start index from where to begin retrieving failed events.
     * @param end The end index up to which to retrieve failed events.
     * @return A list of failed events within the specified range.
     * @throws DBServiceException If there is a database access error or other errors.
     *
     * @AIGeneratedComment.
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
            /**
             * Initializes a StringBuilder with a predefined message format for logging
             * requested objects.
             *
             * @AIGeneratedComment.
             */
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