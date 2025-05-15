package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.util.CollectionUtils;


/**
 * The PasswordExpiryNotificationService class manages the notification process for users
 * whose passwords are about to expire. It uses a multi-threaded approach to send out
 * alerts and ensure timely notification.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PasswordExpiryNotificationService
{

    private final String PASSWORD_EXPIRY_USERS_QUERY_ID = "PASSWORDHISTORY";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private static PasswordExpiryNotificationService passwordExpiryNotificationService;
    private int threadCount;


    /**
     * Constructs a new PasswordExpiryNotificationService with the specified number of
     * threads. This constructor initializes the service with the necessary resources to
     * handle password expiry notifications.
     *
     * @param threadCount The number of threads that the service will use for notification
     *            processing.
     *
     * @AIGeneratedComment.
     */
    public PasswordExpiryNotificationService(int threadCount)
    {
        this.threadCount = threadCount;
    }


    /**
     * Provides access to the singleton instance of PasswordExpiryNotificationService with
     * a specified number of threads. If an instance does not exist, it creates one with
     * the given thread count.
     *
     * @param threadCount The number of threads to be used by the service.
     * @return The singleton instance of PasswordExpiryNotificationService.
     *
     * @AIGeneratedComment.
     */
    public static PasswordExpiryNotificationService getInstance(int threadCount)
    {
        if (passwordExpiryNotificationService == null)
        {
            passwordExpiryNotificationService = new PasswordExpiryNotificationService(threadCount);
        }
        return passwordExpiryNotificationService;
    }


    /**
     * Executes the main processing logic for password expiry notifications. It handles
     * the retrieval of user accounts with upcoming password expirations and dispatches
     * notifications to inform users of the need to update their passwords.
     *
     * @AIGeneratedComment.
     */
    public void process()
    {
        try
        {
            List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
            if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
            {
                CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
                if (!customerPasswordPolicy.getNotificationEnabled())
                {
                    LOGGER.info("Notification disabled, existing");
                    return;
                }
                long validity = 0;
                if (customerPasswordPolicy.getValidityUnit() == CustomerPasswordPolicyDurationUnitEnum.MONTHS.value)
                {
                    validity = customerPasswordPolicy.getValidity() * 30;
                }
                else if (customerPasswordPolicy.getValidityUnit() == CustomerPasswordPolicyDurationUnitEnum.DAYS.value)
                {
                    validity = customerPasswordPolicy.getValidity();
                }
                LOGGER.info("Validity Days:" + validity);
                long notificationPeriod = 0;
                if (customerPasswordPolicy.getNotificationPeriodUnit() == CustomerPasswordPolicyDurationUnitEnum.DAYS.value)
                {
                    notificationPeriod = customerPasswordPolicy.getNotificationPeriod() * 24;
                }
                else if (customerPasswordPolicy.getNotificationPeriodUnit() == CustomerPasswordPolicyDurationUnitEnum.HOURS.value)
                {
                    notificationPeriod = customerPasswordPolicy.getNotificationPeriod();
                }
                LOGGER.info("Notification Period Hours:" + notificationPeriod);
                // int diff = validity - customerPasswordPolicy.getNotificationPeriod();
                LocalDateTime localDateTime = LocalDateTime.now().minusDays(validity).plusHours(notificationPeriod);
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                // updatedtimestamp <= current date + notification before - validity
                String query = SqlQueriesUtil.getInstance().getQuery(PASSWORD_EXPIRY_USERS_QUERY_ID);
                query = query.replace("SELECT_CLAUSE", "subscriberindex, max(updatedtimestamp)");
                query = query.replace("TIME_STAMP", "'" + localDateTime.format(dtf) + "'");
                LOGGER.info("Executing query:" + query);
                ExecutorService executor = Executors.newFixedThreadPool(threadCount);
                boolean execute = true;
                int page = 0;
                while (execute)
                {
                    List<Object[]> subscriberPasswordExpiry = (List) CustomQueryLocalServiceUtil.queryResultSet(query, page, threadCount);
                    LOGGER.debug("Count : " + subscriberPasswordExpiry.size() + " Offset:Limit : " + page + ":" + threadCount);
                    if (!CollectionUtils.isEmpty(subscriberPasswordExpiry))
                    {
                        executor.execute(
                                new PasswordExpiryNotificationExecutor(subscriberPasswordExpiry, validity, CompanyThreadLocal.getCompanyId()));
                        page = page + threadCount + 1;
                    }
                    else
                    {
                        execute = false;
                        LOGGER.info("Nothing left to process");
                    }
                }
                executor.shutdown();
            }
        }
        catch (SystemException e)
        {
            LOGGER.error("Error while fetching subscriber count");
            LOGGER.error(e);
        }
    }
}
