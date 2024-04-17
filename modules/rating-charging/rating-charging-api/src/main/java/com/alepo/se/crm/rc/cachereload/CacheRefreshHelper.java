package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;


@Component(service = CacheRefreshHelper.class)
public class CacheRefreshHelper
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(CacheRefreshHelper.class);


    /**
     * Sends the delayed request.
     *
     * @param command the command
     * @param params the params
     */
    public void sendDelayedRequest(String command, String params)
    {
        Thread runnableObj = new Thread()
        {

            private String command;
            private String params;


            @Override
            public void run()
            {
                long timeout = GetterUtil.getLong(ConfUtil.get("cache.refresh.timeout.millis"));
                try
                {
                    if (timeout == 0)
                    {
                        timeout = 30000;
                    }
                    Thread.sleep(timeout);
                }
                catch (Exception ignored)
                {
                }
                sendRefreshCommand();
            }


            private void sendRefreshCommand()
            {
                boolean status = CacheReloadClient.getInstance().sendCacheRefreshRequest(getCommand(), getParams());
                if (status)
                {
                    logger.info("Command :" + getCommand() + " sent to server nodes with param " + getParams());
                }
                else
                {
                    logger.error("Failed to send Command :" + getCommand() + " to server nodes with param " + getParams());
                }
            }


            public Thread setCommandParam(String command, String params)
            {
                this.command = command;
                this.params = params;
                return this;
            }


            public String getCommand()
            {
                return command;
            }


            public String getParams()
            {
                return params;
            }
        }.setCommandParam(command, params);
        int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "CacheRefreshThreads", "admin.conf"), 10);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new CacheRefreshHelper.CacheRefreshThreadFactory(threadCount));
        executor.execute(runnableObj);
    }

    public static class CacheRefreshThreadFactory implements ThreadFactory
    {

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
}
