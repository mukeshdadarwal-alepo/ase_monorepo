/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: FailedEventProcessor.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.processors.factory.ConsumerObjectFactory;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.service.NotificationObjLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The Class FailedEventProcessor is used to process the failed events and retry a failed event, if occurred using the retry mechanism.
 */
public final class FailedEventProcessor extends Thread
{

    /** The failed events. */
    private static List<TriggerNotificationRequest> failedEvents = new ArrayList<>();
    /** The retry time out. */
    private static long retryTimeOut;
    /** The max retry. */
    private static int maxRetry;
    /** The start. */
    private static int start;
    /** The retrymin. */
    private static int retrymin;
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(FailedEventProcessor.class);
    /** The instance. */
    private static FailedEventProcessor instance;


    /**
     * Instantiates a new failed event processor.
     */
    private FailedEventProcessor()
    {
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Thread#run()
     */
    public void run()
    {
        processFailedEvents();
    }


    /**
     * Starts the processing.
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
     * Processes the failed events.
     */
    public static void processFailedEvents()
    {
        EventProducerIntf producer = ConsumerObjectFactory.getEventProducer();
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
     * Processes the failed event.
     *
     * @param producer the producer
     */
    private static void processFailEvent(EventProducerIntf producer)
    {
        Date currentDate = new Date();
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