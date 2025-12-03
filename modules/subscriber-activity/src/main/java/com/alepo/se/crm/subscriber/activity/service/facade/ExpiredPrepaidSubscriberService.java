package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * Manages the services for expired prepaid subscribers.
 *
 * This class is responsible for handling operations related to subscribers with prepaid
 * plans that have expired. It may include functionalities such as notifying subscribers
 * about their service expiration, updating subscriber status, and processing renewals or
 * removals of expired accounts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExpiredPrepaidSubscriberService
{

    private Log logger_ = LogFactoryUtil.getLog(ExpiredPrepaidSubscriberService.class);
    ProvisioningTargets provisioningTarget;
    AlepoRESTClient alepoRest;
    ExecutorService executor;
    DateFormat dateFormat;
    Date schedulerRunOn;
    int threadCount;
    String queryId;


    /**
     * Constructs an instance of ExpiredPrepaidSubscriberService with the specified number
     * of threads.
     *
     * @param threadCount The number of threads that the service will use to process
     *            tasks.
     *
     * @AIGeneratedComment.
     */
    public ExpiredPrepaidSubscriberService(int threadCount)
    {
        try
        {
            this.threadCount = threadCount;
            executor = Executors.newFixedThreadPool(threadCount);
            dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            schedulerRunOn = new Date();
        }
        catch (Exception e)
        {
            logger_.error("Error in creating object " + e);
        }
    }


    /**
     * Retrieves a singleton instance of ExpiredPrepaidSubscriberService configured with
     * the specified number of threads.
     *
     * @param threadCount The number of threads to be used by the service.
     * @return The singleton instance of ExpiredPrepaidSubscriberService.
     *
     * @AIGeneratedComment.
     */
    public static ExpiredPrepaidSubscriberService getInstance(int threadCount)
    {
        return new ExpiredPrepaidSubscriberService(threadCount);
    }


    /**
     * Extracts data for processing based on the provided query ID and count query ID.
     *
     * @param queryId The query ID used to extract the data.
     * @param countQueryId The count query ID used to determine the size of the data set.
     *
     * @AIGeneratedComment.
     */
    public void extract(String queryId, String countQueryId)
    {
        try
        {
            this.queryId = queryId;
            startExpirePrepaidSubscribers(countQueryId);
        }
        catch (Exception e1)
        {
            e1.printStackTrace();
            logger_.error(e1);
        }
    }


    /**
     * Initiates the process of expiring prepaid subscribers using the provided count
     * query ID.
     *
     * @param countQueryId The count query ID to identify which subscribers to expire.
     *
     * @AIGeneratedComment.
     */
    public void startExpirePrepaidSubscribers(String countQueryId)
    {
        List<Object> prepaidSubscriberServicesStatus = getPrepaidSubscriberServicesStatus(countQueryId);
        if (prepaidSubscriberServicesStatus.isEmpty())
        {
            logger_.error("Not Stats retrieved for expiring services");
        }
        else
        {
            int maxCount = GetterUtil.getInteger(prepaidSubscriberServicesStatus.get(0));
            expirePrepaidSubscriberServices(threadCount, maxCount);
        }
    }


    /**
     * Expires prepaid subscriber services based on the number of records per thread and
     * the maximum count.
     *
     * @param perThreadRecords The number of records each thread should process.
     * @param maxCount The maximum number of records to process.
     *
     * @AIGeneratedComment.
     */
    private void expirePrepaidSubscriberServices(int perThreadRecords, int maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new SubscriberServicesFactory());
        logger_.info("Max qualified count of services for subscribers are " + maxCount);
        if (maxCount > 0)
        {
            for (int i = 0; i < maxCount; i += perThreadRecords)
            {
                executor.execute(
                        new ExpirePrepaidSubscriberServiceExecutor(i, perThreadRecords, schedulerRunOn, queryId, CompanyThreadLocal.getCompanyId()));
            }
        }
        executor.shutdown();
    }


    /**
     * Retrieves the status of prepaid subscriber services based on the provided count
     * query ID.
     *
     * @param countQueryId The ID of the count query used to fetch the status.
     * @return A list of objects representing the status of prepaid subscriber services.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getPrepaidSubscriberServicesStatus(String countQueryId)
    {
        List<Object> prepaidSubscriberServicesList = new ArrayList<Object>();
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(countQueryId);
            logger_.info("Executing Query : " + countQueryId + " : " + query);
            prepaidSubscriberServicesList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
        }
        return prepaidSubscriberServicesList;
    }

    /**
     * The SubscriberServicesFactory is a private inner class that implements
     * ThreadFactory. It is responsible for creating new threads for handling subscriber
     * services.
     *
     * @AIGeneratedComment.
     */
    private class SubscriberServicesFactory implements ThreadFactory
    {

        /**
         * An AtomicInteger used for maintaining the next thread number. It is initialized
         * to 1 and is incremented each time a new thread is created.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Constructs an instance of SubscriberServicesFactory. This factory is used to
         * create new threads for processing subscriber services.
         *
         * @AIGeneratedComment.
         */
        public SubscriberServicesFactory()
        {
            logger_.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
        }


        /**
         * Creates a new Thread for a given Runnable task.
         *
         * @param runnable The Runnable task to be executed in the new thread.
         * @return The newly created Thread object.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "Invoice-Thread-" + integer.getAndIncrement());
        }
    }
}
