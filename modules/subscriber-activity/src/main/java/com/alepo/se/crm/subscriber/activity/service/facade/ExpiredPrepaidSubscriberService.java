package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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


    public static ExpiredPrepaidSubscriberService getInstance(int threadCount)
    {
        return new ExpiredPrepaidSubscriberService(threadCount);
    }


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


    public void startExpirePrepaidSubscribers(String countQueryId)
    {
        List<Object> prepaidSubscriberServicesStatus = getPrepaidSubscriberServicesStatus(countQueryId);
        if (prepaidSubscriberServicesStatus.isEmpty())
        {
            logger_.error("Not Stats retrieved for expiring services");
        }
        else
        {
            int maxCount = GetterUtil.getInteger(String.valueOf(prepaidSubscriberServicesStatus));
            expirePrepaidSubscriberServices(threadCount, maxCount);
        }
    }


    private void expirePrepaidSubscriberServices(int perThreadRecords, int maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new SubscriberServicesFactory());
        logger_.info("Max qualified count of services for subscribers are " + maxCount);
        if (maxCount > 0)
        {
            for (int i = 0; i < maxCount; i += perThreadRecords)
            {
                executor.execute(new ExpirePrepaidSubscriberServiceExecutor(i, perThreadRecords, schedulerRunOn, queryId));
            }
        }
        executor.shutdown();
    }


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
            logger_.debug(ex);
        }
        return prepaidSubscriberServicesList;
    }

    /**
     * A factory for creating invoice thread objects.
     */
    private class SubscriberServicesFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);

        /**
         * Instantiates a new invoice thread factory.
         */
        public SubscriberServicesFactory()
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
}
