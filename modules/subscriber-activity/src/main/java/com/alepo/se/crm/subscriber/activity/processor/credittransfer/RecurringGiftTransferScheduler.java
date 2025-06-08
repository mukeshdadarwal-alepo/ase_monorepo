package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * Manages the scheduling and execution of recurring gift transfers.
 *
 * This class is responsible for orchestrating the timing and processing of recurring
 * gifts in the system. It utilizes a thread pool to manage the execution of transfer
 * tasks based on a specified schedule.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RecurringGiftTransferScheduler
{

    private final String QUERY_ID = "RECURRINGGIFTSUBSCRIBERS";
    private static Log logger = LogFactoryUtil.getLog(RecurringGiftTransferScheduler.class);
    private static RecurringGiftTransferScheduler recurringGiftTransferScheduler;
    private int threadCount;


    /**
     * Constructs a new RecurringGiftTransferScheduler with the specified number of
     * threads. This constructor initializes the scheduler with the given thread count,
     * setting up the necessary resources for operation. If initialization fails, an
     * AlepoCustomException is thrown.
     *
     * @param threadCount The number of threads that the scheduler will use to process
     *            transfers.
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             scheduler.
     *
     * @AIGeneratedComment.
     */
    public RecurringGiftTransferScheduler(int threadCount) throws AlepoCustomException
    {
        this.threadCount = threadCount;
    }


    /**
     * Provides access to the singleton instance of the RecurringGiftTransferScheduler
     * with the specified thread count. If an instance does not already exist, it is
     * created with the given thread count. If creation fails, an AlepoCustomException is
     * thrown.
     *
     * @param threadCount The number of threads to be used for processing the recurring
     *            gift transfers.
     * @return The singleton instance of the RecurringGiftTransferScheduler.
     * @throws AlepoCustomException If there is an error while creating the instance.
     *
     * @AIGeneratedComment.
     */
    public static RecurringGiftTransferScheduler getInstance(int threadCount) throws AlepoCustomException
    {
        if (recurringGiftTransferScheduler == null)
            recurringGiftTransferScheduler = new RecurringGiftTransferScheduler(threadCount);
        return recurringGiftTransferScheduler;
    }


    /**
     * Calculates the gifting date by adding the specified number of days in advance to
     * the current date. This private method is used internally to determine the date on
     * which the gift should be transferred.
     *
     * @param numberOFDayInAdvance The number of days to add to the current date to
     *            calculate the gifting date.
     * @return The calculated gifting date as a String.
     *
     * @AIGeneratedComment.
     */
    private String getGiftingDate(int numberOFDayInAdvance)
    {
        Date giftingDate = BillingHelper.getStartOfDay(AjaxHelper.getCurrentDateTime(), numberOFDayInAdvance);
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(giftingDate);
    }


    /**
     * Executes the transfer of recurring gifts based on the specified number of days in
     * advance. This method triggers the gift transfer process for all eligible entities
     * that are set to recur within the given number of days.
     *
     * @param numberOFDayInAdvance The number of days in advance to consider for
     *            triggering the gift transfer.
     *
     * @AIGeneratedComment.
     */
    public void executeRecurringGiftTransfer(int numberOFDayInAdvance)
    {
        try
        {
            String expiryDate = getGiftingDate(numberOFDayInAdvance);
            String query = SqlQueriesUtil.getInstance().getQuery(QUERY_ID);
            query = query.replace("SELECT_CLAUSE", "COUNT(*)");
            query = query.replace("[EXPIRYDATE]", "'" + expiryDate + "'");
            logger.info("Executing query:" + query);
            List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String countString = String.valueOf(count.get(0));
            logger.debug("Count :" + countString);
            Integer maxCount = Integer.valueOf(countString);
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += threadCount)
                {
                    executor.execute(new RecurringGiftTransferExecutor(i, threadCount, expiryDate, CompanyThreadLocal.getCompanyId()));
                }
            }
            executor.shutdown();
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching subscriber count", e);
        }
    }
}
