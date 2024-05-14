package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.util.CollectionUtils;


public class PasswordExpiryNotificationService
{

    private final String PASSWORD_EXPIRY_USERS_QUERY_ID = "PASSWORDHISTORY";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private static PasswordExpiryNotificationService passwordExpiryNotificationService;
    private int threadCount;


    public PasswordExpiryNotificationService(int threadCount)
    {
        this.threadCount = threadCount;
    }


    public static PasswordExpiryNotificationService getInstance(int threadCount)
    {
        if (passwordExpiryNotificationService == null)
        {
            passwordExpiryNotificationService = new PasswordExpiryNotificationService(threadCount);
        }
        return passwordExpiryNotificationService;
    }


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
                        executor.execute(new PasswordExpiryNotificationExecutor(subscriberPasswordExpiry, validity));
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
