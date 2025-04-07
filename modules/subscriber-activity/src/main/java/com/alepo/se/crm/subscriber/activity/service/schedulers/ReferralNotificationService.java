package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * The ReferralNotificationService class is responsible for managing the notification
 * process when a user refers another individual to the service. It handles the creation
 * and sending of referral notifications, ensuring they are processed in a timely and
 * efficient manner.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ReferralNotificationService
{

    private final String REFEREAL_USERS_COUNT_QUERY_ID = "REFERRAL_SUBSCRIBER.COUNT";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private static ReferralNotificationService referralNotificationService;
    private int threadCount;


    /**
     * Constructs a new ReferralNotificationService with a fixed thread pool for
     * processing notifications. The thread pool size is determined by the provided
     * threadCount parameter.
     *
     * @param threadCount The number of threads to be used for processing notifications.
     *
     * @AIGeneratedComment.
     */
    public ReferralNotificationService(int threadCount)
    {
        this.threadCount = threadCount;
    }


    /**
     * Provides a singleton instance of the ReferralNotificationService with the specified
     * number of threads. This method ensures that the service is instantiated with a
     * fixed thread pool to handle concurrent processing of referral notifications.
     *
     * @param threadCount The number of threads to be used for processing notifications.
     * @return The singleton instance of the ReferralNotificationService.
     *
     * @AIGeneratedComment.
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
     * Processes referral notifications by sending out messages to the referred
     * individuals. This method is typically called when a user refers someone else to the
     * service, triggering a notification process that may involve sending emails or SMS
     * messages.
     *
     * @AIGeneratedComment.
     */
    public void processReferralNotification()
    {
        try
        {
            // Get count of all users who have referred at least one subscriber.
            String query = SqlQueriesUtil.getInstance().getQuery(REFEREAL_USERS_COUNT_QUERY_ID);
            long companyId = CompanyThreadLocal.getCompanyId();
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
                    executor.execute(new ReferralNotificationExecutor(i, threadCount, companyId));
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
