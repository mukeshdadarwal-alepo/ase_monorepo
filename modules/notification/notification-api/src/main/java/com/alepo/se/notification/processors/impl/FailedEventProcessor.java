// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: FailedEventProcessor.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.service.NotificationObjLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;


/**
 * The FailedEventProcessor class manages the processing of failed events in a separate
 * thread.
 *
 * This class extends the Thread class, allowing it to run concurrently and handle the
 * retry logic for events that failed to process correctly. It encapsulates the
 * functionality for managing and processing these events, ensuring they are either
 * processed successfully or logged for further investigation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class FailedEventProcessor extends Thread
{

    /**
     * Maintains a list of failed event notifications that require processing. This static
     * field acts as a buffer for events that were not processed successfully and need to
     * be retried or handled accordingly.
     *
     * @AIGeneratedComment.
     */
    private static List<TriggerNotificationRequest> failedEvents = new ArrayList<>();
    private static long retryTimeOut;
    private static int maxRetry;
    private static int start;
    private static int retrymin;
    private static Log _log = LogFactoryUtil.getLog(FailedEventProcessor.class);
    private static FailedEventProcessor instance;


    /**
     * Private constructor for the FailedEventProcessor class. This constructor prevents
     * direct instantiation from outside the class, ensuring that the class is only
     * created through the provided factory methods or internally.
     *
     * @AIGeneratedComment.
     */
    private FailedEventProcessor()
    {
    }


    /**
     * The entry point for the thread execution. This method contains the logic that is
     * executed when the thread starts, which typically includes the main processing loop
     * for event handling.
     *
     * @AIGeneratedComment.
     */
    public void run()
    {
        processFailedEvents();
    }


    /**
     * Initiates the processing of events. This static method starts the event processing
     * loop, handling any setup required before events can be processed.
     *
     * @AIGeneratedComment.
     */
    public static void startProcessing()
    {
        retryTimeOut = 60000L;
        retrymin = GetterUtil.getInteger(PropertiesUtil.getInstance().getString("notification.event.failedretrytime.min"), 2);
        retryTimeOut = retrymin * 1000L * 60;
        _log.info("notification.event.failedretrytime.min == " + retrymin);
        maxRetry = GetterUtil.getInteger(PropertiesUtil.getInstance().getString("notification.event.maxretry"), 4);
        _log.info("notification.event.maxretry == " + maxRetry);
        if (maxRetry > 1)
        {
            instance = new FailedEventProcessor();
            instance.start();
        }
    }


    /**
     * Iterates over the collection of failed events and processes them. This static
     * method is a part of the event handling system and is responsible for managing the
     * retry logic for events that did not process successfully.
     *
     * @AIGeneratedComment.
     */
    public static void processFailedEvents()
    {
        EventProducerIntf producer = ConsumerObjectFactory.getEventProducer();
        /**
         * Initializes a new StringBuilder instance with default capacity. This instance
         * is used to construct strings through append operations.
         *
         * @AIGeneratedComment.
         */
        StringBuilder builder = new StringBuilder();
        try
        {
            do
            {
                _log.debug("loop started to process failed events");
                DBProcessor db = ProcessorObjectFactory.getDBProcessor();
                try
                {
                    failedEvents = db.getFailedEvents(start, start + 1000);
                    if (failedEvents.isEmpty())
                    {
                        start = 0;
                    }
                    else
                    {
                        start = start + failedEvents.size();
                    }
                    _log.debug(builder.append("Failed event processor retrieved ").append(failedEvents.size()).append(" instances").toString());
                }
                catch (Exception e)
                {
                    _log.error(e.getMessage(), e);
                }
                _log.info("Failed events contains " + failedEvents.size() + " events");
                synchronized (failedEvents)
                {
                    processFailEvent(producer);
                }
                failedEvents.clear();
                _log.info("loop finished to process failed events");
                try
                {
                    Thread.sleep(retryTimeOut);
                }
                catch (InterruptedException e)
                {
                    _log.info("failed processor loop terminated");
                    _log.error(e.getMessage(), e);
                }
            }
            while (true);
        }
        catch (Throwable t)
        {
            _log.info("Error occured while executing failed loop");
            _log.error(t);
        }
    }


    /**
     * Processes a failed event by notifying the given event producer. This method is
     * intended to be called when an event cannot be processed successfully.
     *
     * @param producer The event producer interface to notify about the failure.
     *
     * @AIGeneratedComment.
     */
    private static void processFailEvent(EventProducerIntf producer)
    {
        Date currentDate = AjaxHelper.getCurrentDateTime();
        /**
         * Initializes a new StringBuilder instance with default capacity. This instance
         * is used to construct strings through append operations.
         *
         * @AIGeneratedComment.
         */
        StringBuilder builder = new StringBuilder();
        Iterator i$ = failedEvents.iterator();
        do
        {
            if (!i$.hasNext())
            {
                break;
            }
            TriggerNotificationRequest event = (TriggerNotificationRequest) i$.next();
            try
            {
                long notificationId = event.getNotificationId();
                NotificationObj obj = NotificationObjLocalServiceUtil.getNotificationObj(notificationId);
                Date lastProcessed = obj.getLastProcessDate();
                Calendar cal = Calendar.getInstance();
                cal.setTime(lastProcessed);
                cal.add(12, retrymin);
                Date timeToProcess = cal.getTime();
                if (obj.getRetryCount() < maxRetry && timeToProcess.before(currentDate))
                {
                    _log.debug(builder.append("Failed processor publishing notification with id :").append(event.getNotificationId()).toString());
                    producer.publish(event);
                }
            }
            catch (Exception e)
            {
                _log.error(e.getMessage(), e);
            }
        }
        while (true);
    }
}