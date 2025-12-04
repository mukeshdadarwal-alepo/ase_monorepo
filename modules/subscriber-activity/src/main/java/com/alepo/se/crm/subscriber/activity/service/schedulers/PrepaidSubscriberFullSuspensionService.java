package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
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


/**
 * Manages the full suspension of services for prepaid subscribers.
 *
 * This class is responsible for coordinating the suspension process, including counting
 * affected subscribers, extracting their details, and executing the suspension in a
 * multi-threaded environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PrepaidSubscriberFullSuspensionService
{

    private Log logger_ = LogFactoryUtil.getLog(PrepaidSubscriberFullSuspensionService.class);
    Integer prepaidAccountFullSuspensionAfterDays = Integer
            .parseInt(ConfUtil.getInstance().getKeyValue("Misc", "prepaidAccountFullSuspensionAfterDays", "admin.conf"));
    ExecutorService executor;
    DateFormat dateFormat;
    Date schedulerRunOn;
    int threadCount;
    String queryId;


    /**
     * Constructs a new PrepaidSubscriberFullSuspensionService with the given thread count
     * to process suspensions.
     *
     * @param threadCount The number of threads that will be used for processing
     *            suspensions.
     *
     * @AIGeneratedComment.
     */
    public PrepaidSubscriberFullSuspensionService(int threadCount)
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
     * Provides a singleton instance of PrepaidSubscriberFullSuspensionService with the
     * specified number of threads.
     *
     * @param threadCount The number of threads to be used by the service.
     * @return An instance of PrepaidSubscriberFullSuspensionService.
     *
     * @AIGeneratedComment.
     */
    public static PrepaidSubscriberFullSuspensionService getInstance(int threadCount)
    {
        return new PrepaidSubscriberFullSuspensionService(threadCount);
    }


    /**
     * Extracts the necessary data for suspending prepaid subscribers using the specified
     * query IDs.
     *
     * @param queryId The query ID used to extract the subscriber data.
     * @param countQueryId The query ID used to count the number of affected subscribers.
     *
     * @AIGeneratedComment.
     */
    public void extract(String queryId, String countQueryId)
    {
        try
        {
            this.queryId = queryId;
            startSuspendPrepaidSubscribers(countQueryId);
        }
        catch (Exception e1)
        {
            e1.printStackTrace();
            logger_.error(e1);
        }
    }


    /**
     * Initiates the suspension process for prepaid subscribers by identifying the
     * services based on the provided count query ID.
     *
     * @param countQueryId The query ID used to count the subscribers whose services need
     *            to be suspended.
     *
     * @AIGeneratedComment.
     */
    public void startSuspendPrepaidSubscribers(String countQueryId)
    {
        List<Object> suspendPrepaidSubscriberServicesStatus = getSuspendPrepaidSubscribersServicesStatus(countQueryId);
        if (suspendPrepaidSubscriberServicesStatus.isEmpty())
        {
            logger_.error("Not Stats retrieved for expiring services");
        }
        else
        {
            int maxCount = GetterUtil.getInteger(String.valueOf(suspendPrepaidSubscriberServicesStatus));
            suspendPrepaidSubscriberServices(threadCount, maxCount);
        }
    }


    /**
     * Suspends services for prepaid subscribers in batches based on the specified records
     * per thread and maximum count.
     *
     * @param perThreadRecords The number of records each thread should handle during
     *            suspension.
     * @param maxCount The maximum number of subscriber services to suspend.
     * @throws SuspensionException if suspension process fails.
     *
     * @AIGeneratedComment.
     */
    private void suspendPrepaidSubscriberServices(int perThreadRecords, int maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new SubscriberServicesFactory(threadCount));
        logger_.info("Max qualified count of services for subscribers are " + maxCount);
        if (maxCount > 0)
        {
            for (int i = 0; i < maxCount; i += perThreadRecords)
            {
                executor.execute(new SuspendPrepaidSubscriberServiceExecuter(i, perThreadRecords, schedulerRunOn, queryId,
                        prepaidAccountFullSuspensionAfterDays, CompanyThreadLocal.getCompanyId()));
            }
        }
        executor.shutdown();
    }


    /**
     * Retrieves a list of prepaid subscriber services to be suspended based on the count
     * query ID.
     *
     * @param countQueryId The query ID used to count the number of services to be
     *            suspended.
     * @return A list of services that match the criteria for suspension.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getSuspendPrepaidSubscribersServicesStatus(String countQueryId)
    {
        List<Object> prepaidSubscriberServicesList = new ArrayList<Object>();
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(countQueryId);
            query = query + " " + prepaidAccountFullSuspensionAfterDays + " day";
            logger_.info("Executing Query : " + countQueryId + " : " + query);
            prepaidSubscriberServicesList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
        }
        return prepaidSubscriberServicesList;
    }
}
