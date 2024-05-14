package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * A factory for creating invoice thread objects.
 */
public class SubscriberServicesFactory implements ThreadFactory
{

    private Log logger_ = LogFactoryUtil.getLog(SubscriberServicesFactory.class);
    /** The integer. */
    private final AtomicInteger integer = new AtomicInteger(1);


    /**
     * Instantiates a new invoice thread factory.
     */
    public SubscriberServicesFactory(int threadCount)
    {
        logger_.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
     */
    @Override
    public Thread newThread(Runnable runnable)
    {
        return new Thread(runnable, "Invoice-Thread-" + integer.getAndIncrement());
    }
}
