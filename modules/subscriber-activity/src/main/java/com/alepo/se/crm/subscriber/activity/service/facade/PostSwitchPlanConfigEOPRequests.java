package com.alepo.se.crm.subscriber.activity.service.facade;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.apache.commons.collections.CollectionUtils;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;


public final class PostSwitchPlanConfigEOPRequests
{

    private static final Log LOGGER = LogFactoryUtil.getLog(PostSwitchPlanConfigEOPRequests.class);
    private String SUBSCRIBER_COUNT_QUERY = "SWITCHPLANCONFIGEOP_SUBSCRIBER.COUNT";
    private static final int THREAD_POOL_SIZE = Runtime.getRuntime().availableProcessors();
    private final ExecutorService executorService;
    boolean isServiceRequestedForCancelation;


    private PostSwitchPlanConfigEOPRequests(boolean isRequestForCancelation)
    {
        this.isServiceRequestedForCancelation = isRequestForCancelation;
        this.executorService = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
    }


    public static PostSwitchPlanConfigEOPRequests getInstance(boolean isRequestForCancelation)
    {
        return new PostSwitchPlanConfigEOPRequests(isRequestForCancelation);
    }


    public void initiateEOPRequests(String queryId, int batchSize)
    {
        try
        {
            long startTime = System.currentTimeMillis();
            int totalEligibleSubscribers = getEligibleSubscriberCount();
            if (totalEligibleSubscribers > 0)
            {
                processEligibleSubscribersBatches(queryId, totalEligibleSubscribers, batchSize);
            }
            shutdownExecutorService();
            logExecutionTime(startTime);
        }
        catch (Exception e)
        {
            LOGGER.error("Error in initiating EOP requests: " + e.getMessage(), e);
        }
    }


    private int getEligibleSubscriberCount() throws Exception
    {
        if (!isServiceRequestedForCancelation)
        {
            SUBSCRIBER_COUNT_QUERY = "SWITCHPLANEOP_SUBSCRIBER.COUNT";
            LOGGER.info("SwitchPlanConfigEOP purchase/renew service request initiated");
        }
        String query = SqlQueriesUtil.getInstance().getQuery(SUBSCRIBER_COUNT_QUERY);
        List<Object> subscriberCount = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        if (CollectionUtils.isEmpty(subscriberCount))
        {
            LOGGER.info("SwitchPlanConfigEOP scheduler: No eligible subscribers found");
            return 0;
        }
        return Integer.parseInt(String.valueOf(subscriberCount.get(0)));
    }


    private void processEligibleSubscribersBatches(String queryId, int totalEligibleSubscribers, int batchSize)
    {
        for (int offset = 0; offset < totalEligibleSubscribers; offset += batchSize)
        {
            final int currentOffset = offset;
            long companyId = CompanyThreadLocal.getCompanyId();
            executorService.submit(() -> fetchAndProcessEligibleSubscribers(queryId, currentOffset, batchSize, companyId));
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void fetchAndProcessEligibleSubscribers(String queryId, int offset, int limit, long companyId)
    {
        CompanyThreadLocal.setCompanyId(companyId);
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        try
        {
            long startTime = System.currentTimeMillis();
            List<Object[]> eligibleSubscriberDetails = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(queryStr, null, null, null,
                    offset, limit);
            logFetchTime(startTime, eligibleSubscriberDetails.size());
            if (CollectionUtils.isEmpty(eligibleSubscriberDetails))
            {
                LOGGER.debug("No eligible subscriber records found for range: offset = " + offset + ", limit = " + limit);
                return;
            }
            for (Object[] subscriberDetail : eligibleSubscriberDetails)
            {
                processEligibleSubscriber(subscriberDetail);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error while fetching eligible subscribers from offset " + offset + " with limit " + limit, e);
        }
    }


    private void processEligibleSubscriber(Object[] subscriberDetail)
    {
        DelegateContext context = new DelegateContext();
        context.setValue("subscriberIndex", subscriberDetail[0]);
        context.setOperationCode("SwitchProductConfigEndOfPeriod");
        context.setValue("transactionId", UUID.randomUUID().toString());
        if (isServiceRequestedForCancelation)
        {
            context.setValue("cancelEOPRequest", true);
        }
        else
        {
            context.setValue("productIndex", subscriberDetail[1]);
            context.setValue("newProductIndex", subscriberDetail[2]);
            context.setValue("cancelEOPRequest", false);
        }
        DelegateResponse response = DelegateHandler.getInstance().process(context);
        LOGGER.debug("EOP processing response for subscriber with index " + subscriberDetail[0] + " got status " + response.getStatusCode());
    }


    private void shutdownExecutorService() throws InterruptedException
    {
        executorService.shutdown();
        if (!executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS))
        {
            LOGGER.warn("Executor service did not terminate in the specified time.");
        }
    }


    private void logExecutionTime(long startTime)
    {
        long endTime = System.currentTimeMillis();
        double elapsedSeconds = (endTime - startTime) / 1000.0;
        LOGGER.info("SwitchPlanConfigEOP Scheduler Execution completed in " + elapsedSeconds + " seconds");
    }


    private void logFetchTime(long startTime, int recordCount)
    {
        long endTime = System.currentTimeMillis();
        double elapsedSeconds = (endTime - startTime) / 1000.0;
        LOGGER.info("Fetched " + recordCount + " eligible subscriber records in " + elapsedSeconds + " seconds.");
    }
}