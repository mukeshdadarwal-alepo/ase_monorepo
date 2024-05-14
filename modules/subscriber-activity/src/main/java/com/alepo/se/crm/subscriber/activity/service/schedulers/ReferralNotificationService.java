package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * Service class to send out notification for referral bonus. Call
 * {@link ReferralNotificationService#getInstance getInstance} method to get a singleton
 * instance of this class. Used to spawn {@code threadCount} number of threads for
 * parallel processing of Referral notification using
 * {@link ReferralNotificationExecutor}.
 * 
 * @author vijesh.kirodian
 *
 */
public class ReferralNotificationService
{

    private final String REFEREAL_USERS_COUNT_QUERY_ID = "REFERRAL_SUBSCRIBER.COUNT";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private static ReferralNotificationService referralNotificationService;
    private int threadCount;


    public ReferralNotificationService(int threadCount)
    {
        this.threadCount = threadCount;
    }


    /**
     * Get a singleton instance for {@link ReferralNotificationService} class.
     * 
     * @param threadCount number of threads needed for parallel processing of
     *            {@link ReferralNotificationExecutor}.
     * @return singleton instance of this class {@link ReferralNotificationService}.
     */
    public static ReferralNotificationService getInstance(int threadCount)
    {
        if (referralNotificationService == null)
        {
            referralNotificationService = new ReferralNotificationService(threadCount);
        }
        return referralNotificationService;
    }


    /**
     * Send notification for eligible subscribers.
     */
    public void processReferralNotification()
    {
        try
        {
            // Get count of all users who have referred at least one subscriber.
            String query = SqlQueriesUtil.getInstance().getQuery(REFEREAL_USERS_COUNT_QUERY_ID);
            List<Object> subscriberCount = (List<Object>) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String countString = String.valueOf(subscriberCount.get(0));
            LOGGER.debug("Count :" + countString);
            Integer maxCount = Integer.valueOf(countString);
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += threadCount)
                {
                    // for every threadcount number of subscribers, spawn a new thread for
                    // processing in parallel.
                    executor.execute(new ReferralNotificationExecutor(i, threadCount));
                }
            }
            executor.shutdown();
        }
        catch (SystemException e)
        {
            LOGGER.error("Error while fetching subscriber count for mautic update");
            LOGGER.error(e.getMessage());
        }
    }
}
