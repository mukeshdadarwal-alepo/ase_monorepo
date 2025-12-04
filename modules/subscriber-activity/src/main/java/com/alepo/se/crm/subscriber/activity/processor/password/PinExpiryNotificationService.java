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
 * The PinExpiryNotificationService class handles the logic for sending notifications
 * about expiring PINs. It manages a pool of threads that perform the checking of PINs and
 * the dispatch of notifications when PINs are nearing expiry.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PinExpiryNotificationService
{

    private final String PIN_EXPIRY_USERS_QUERY_ID = "PINHISTORY";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private static PinExpiryNotificationService pinExpiryNotificationService;
    private int threadCount;


    /**
     * Constructs a new PinExpiryNotificationService with the specified number of threads.
     * This constructor initializes the service with a thread pool of the given size.
     *
     * @param threadCount The number of threads to be used by the service.
     *
     * @AIGeneratedComment.
     */
    public PinExpiryNotificationService(int threadCount)
    {
        this.threadCount = threadCount;
    }


    /**
     * Retrieves the singleton instance of PinExpiryNotificationService with the specified
     * number of threads. This method ensures that the service is instantiated with the
     * given thread count for concurrent processing.
     *
     * @param threadCount The number of threads to be used by the service.
     * @return The singleton instance of PinExpiryNotificationService.
     *
     * @AIGeneratedComment.
     */
    public static PinExpiryNotificationService getInstance(int threadCount)
    {
        if (pinExpiryNotificationService == null)
        {
            pinExpiryNotificationService = new PinExpiryNotificationService(threadCount);
        }
        return pinExpiryNotificationService;
    }


    /**
     * Processes the notifications for PIN expiry. This method should be called to
     * initiate the process of checking PINs for expiry and sending notifications
     * accordingly.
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
                String query = SqlQueriesUtil.getInstance().getQuery(PIN_EXPIRY_USERS_QUERY_ID);
                query = query.replace("SELECT_CLAUSE", "subscriberindex, max(updatedtimestamp)");
                query = query.replace("TIME_STAMP", "'" + localDateTime.format(dtf) + "'");
                LOGGER.info("Executing query:" + query);
                ExecutorService executor = Executors.newFixedThreadPool(threadCount);
                boolean execute = true;
                int page = 0;
                while (execute)
                {
                    List<Object[]> subscriberPinExpiry = (List) CustomQueryLocalServiceUtil.queryResultSet(query, page, threadCount);
                    LOGGER.debug("Count : " + subscriberPinExpiry.size() + " Offset:Limit : " + page + ":" + threadCount);
                    if (!CollectionUtils.isEmpty(subscriberPinExpiry))
                    {
                        executor.execute(new PinExpiryNotificationExecutor(subscriberPinExpiry, validity, CompanyThreadLocal.getCompanyId()));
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
