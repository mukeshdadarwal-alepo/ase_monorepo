package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;


/**
 * The CacheRefreshHelper class provides functionality to refresh and maintain the cache
 * data.
 *
 * It includes methods to clear stale data, load fresh data from the source, and ensure
 * that the cache remains up-to-date. This class is typically used in scenarios where the
 * application relies on cached data for performance, and the integrity of this data is
 * critical.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = CacheRefreshHelper.class)
public class CacheRefreshHelper
{

    private static final Log logger = LogFactoryUtil.getLog(CacheRefreshHelper.class);

    /**
     * Schedules a cache refresh operation to be executed after a delay. The specific
     * command and parameters are set for the operation.
     *
     * @param command The cache refresh command to be executed.
     * @param params The parameters to be used along with the command.
     *
     * @AIGeneratedComment.
     */
    public void sendDelayedRequest(String command, String params)
    {
        // Get the current companyId from the calling thread
        long companyId = CompanyThreadLocal.getCompanyId();
        Thread runnableObj = new Thread()
        {

            private String command;
            private String params;
            private long companyId;

            /**
             * The core method that is executed when the thread starts. It triggers the
             * cache refresh logic by sending the appropriate command.
             *
             * @AIGeneratedComment.
             */
            @Override
            public void run()
            {
                // Set the companyId in the new thread context
                CompanyThreadLocal.setCompanyId(companyId);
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


            /**
             * Sends the cache refresh command using the current command and parameters.
             * This method is intended to be called internally to initiate the cache
             * refresh process.
             *
             * @AIGeneratedComment.
             */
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


            /**
             * Sets the command and parameters for the cache refresh operation and returns
             * the thread that will execute it.
             *
             * @param command The command to set for the cache refresh operation.
             * @param params The parameters to accompany the command.
             * @param companyId The company ID associated with the command.
             * @return The thread that is prepared to execute the cache refresh operation
             *         with the given command and parameters.
             *
             * @AIGeneratedComment.
             */
            public Thread setCommandParam(String command, String params, long companyId)
            {
                this.command = command;
                this.params = params;
                this.companyId = companyId;
                return this;
            }


            /**
             * Retrieves the command to be used for the cache refresh operation.
             *
             * @return A string representing the cache refresh command.
             *
             * @AIGeneratedComment.
             */
            public String getCommand()
            {
                return command;
            }


            /**
             * Retrieves the parameters associated with the cache refresh command.
             *
             * @return A string containing the parameters for the cache refresh command.
             *
             * @AIGeneratedComment.
             */
            public String getParams()
            {
                return params;
            }
        }.setCommandParam(command, params, companyId);
        int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "CacheRefreshThreads", "admin.conf"), 10);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new CacheRefreshHelper.CacheRefreshThreadFactory(threadCount));
        executor.execute(runnableObj);
    }

    /**
     * The CacheRefreshThreadFactory is a static inner class that implements the
     * ThreadFactory interface. It is responsible for creating new threads for cache
     * refresh operations, ensuring each thread has a unique identifier.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    public static class CacheRefreshThreadFactory implements ThreadFactory
    {

        /**
         * An AtomicInteger to keep track of the next thread ID. It is initialized to 1
         * and is incremented with each thread created by the CacheRefreshThreadFactory.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);
        //
        int threadCount = 0;

        /**
         * Constructs a new CacheRefreshThreadFactory with the specified initial thread
         * count. This count is used to assign a unique ID to each thread created by this
         * factory.
         *
         * @param threadCount The initial count to use for thread IDs.
         *
         * @AIGeneratedComment.
         */
        public CacheRefreshThreadFactory(int threadCount)
        {
            this.threadCount = threadCount;
            logger.info("Initialized CacheRefreshThreadFactory with [" + threadCount + "] threads");
        }


        /**
         * Creates a new thread to run the given Runnable task.
         *
         * @param runnable The Runnable task to be executed in the new thread.
         * @return The newly created thread.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-Cache-Refresh-Thread-" + integer.getAndIncrement());
        }
    }
}
