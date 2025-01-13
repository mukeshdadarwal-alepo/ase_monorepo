package com.alepo.se.crm.pg.directdebit;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


public class DirectDebitService
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(DirectDebitService.class);
    /** The thread count. */
    private Date date;


    private static int getThreadCount()
    {
        return GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);
    }


    private DirectDebitService()
    {
        date = new Date();
    }


    public static DirectDebitService getInstance()
    {
        return new DirectDebitService();
    }


    public void startDebitProcess()
    {
        List<Object> directDebitStats = getDirectDebitStats();
        if (directDebitStats.isEmpty())
        {
            logger.error("No Stats retrieved for processing direct debit, skipping operation.");
        }
        else
        {
            long minCount = getMinCountFromStats(directDebitStats);
            long maxCount = getMaxCountFromStats(directDebitStats);
            int perThreadTransaction = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "NumberOfInvoicePerThreads", ""), 500);
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.NEW_LINE + "Min Count :" + minCount + StringPool.NEW_LINE);
            builder.append("Max Count :" + maxCount + StringPool.NEW_LINE);
            builder.append("Per Thread Debit Transaction :" + perThreadTransaction + StringPool.NEW_LINE);
            builder.append("Number Of Threads :" + getThreadCount());
            logger.info(builder.toString());
            processDirectDebit(perThreadTransaction, minCount, maxCount);
        }
    }


    private void processDirectDebit(long perThreadInvoices, long minCount, long maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(getThreadCount(), new DirectDebitThreadFactory());
        if (minCount > 0 && maxCount > 0)
        {
            for (long i = minCount; i <= maxCount; i += perThreadInvoices)
            {
                executor.execute(new DirectDebitThread(i, ((i - 1) + perThreadInvoices), date));
            }
        }
        executor.shutdown();
    }


    private long getMaxCountFromStats(List<Object> invoiceGenerationStats)
    {
        Object[] countObj = (Object[]) invoiceGenerationStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[1]), 0);
    }


    private long getMinCountFromStats(List<Object> invoiceGenerationStats)
    {
        Object[] countObj = (Object[]) invoiceGenerationStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[0]), 0);
    }


    private List<Object> getDirectDebitStats()
    {
        List<Object> billList = new ArrayList<Object>();
        try
        {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            String endDate = AjaxHelper.getDbDateFormat(calendar.getTime());
            calendar.add(Calendar.MONTH, -1);
            String startDate = AjaxHelper.getDbDateFormat(calendar.getTime());
            logger.info("DirectDebitStats ---- startDate : " + startDate + " endDate: " + endDate);
            String queryId = "DIRECTDEBITINVOICES.COUNTS";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            query = query.replace("[startDate]", startDate);
            query = query.replace("[endDate]", endDate);
            logger.info("Executing Query : " + queryId + " : " + query);
            billList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        return billList;
    }

    /**
     * A factory for creating invoice thread objects.
     */
    private static class DirectDebitThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new invoice thread factory.
         */
        public DirectDebitThreadFactory()
        {
            logger.info("Initialized DirectDebitThreadFactory Service with [" + getThreadCount() + "] threads");
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "DirectDebitThreadFactory-" + integer.getAndIncrement());
        }
    }
}