package com.alepo.se.crm.rc.cachereload;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


public class CacheRefreshThreadFactory implements ThreadFactory
{

    private static final Log logger = LogFactoryUtil.getLog(CacheRefreshThreadFactory.class);
    /** The integer. */
    private final AtomicInteger integer = new AtomicInteger(1);
    //
    int threadCount = 0;


    /**
     * Instantiates a new provisioning cache refresh thread factory.
     */
    public CacheRefreshThreadFactory(int threadCount)
    {
        this.threadCount = threadCount;
        logger.info("Initialized CacheRefreshThreadFactory with [" + threadCount + "] threads");
    }


    /*
     * (non-Javadoc)
     *
     * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
     */
    @Override
    public Thread newThread(Runnable runnable)
    {
        return new Thread(runnable, Thread.currentThread().getName() + "-Cache-Refresh-Thread-" + integer.getAndIncrement());
    }
}
