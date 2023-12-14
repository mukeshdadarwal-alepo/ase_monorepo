package com.alepo.se.crm.billing.invoice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


public class BatchInvoiceGenerator
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(BatchInvoiceGenerator.class);
    /** The thread count. */
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);


    private BatchInvoiceGenerator()
    {
    }


    public static BatchInvoiceGenerator getInstance()
    {
        return new BatchInvoiceGenerator();
    }


    public void startInvoiceGenerations()
    {
        List<Object> invoiceGenerationStats = getInvoiceGenerationStats();
        if (invoiceGenerationStats.isEmpty())
        {
            logger.error("Not Stats retrieved for generating invoices, skipping generation of invoices. please check query");
        }
        else
        {
            long minCount = getMinCountFromStats(invoiceGenerationStats);
            long maxCount = getMaxCountFromStats(invoiceGenerationStats);
            int perThreadInvoices = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "NumberOfInvoicePerThreads", ""), 500);
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.NEW_LINE + "Min Count :" + minCount + StringPool.NEW_LINE);
            builder.append("Max Count :" + maxCount + StringPool.NEW_LINE);
            builder.append("Per Thread Invoices :" + perThreadInvoices + StringPool.NEW_LINE);
            builder.append("Number Of Threads :" + threadCount);
            logger.info(builder.toString());
            generateInvoices(perThreadInvoices, minCount, maxCount);
        }
    }


    private void generateInvoices(long perThreadInvoices, long minCount, long maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new InvoiceThreadFactory());
        if (minCount > 0 && maxCount > 0)
        {
            for (long i = minCount; i <= maxCount; i += perThreadInvoices)
            {
                executor.execute(new InvoiceGeneratorThread(i, ((i - 1) + perThreadInvoices)));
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


    private List<Object> getInvoiceGenerationStats()
    {
        List<Object> billList = new ArrayList<Object>();
        try
        {
            String queryId = "BATCHINVOICESGENERATION.COUNTS";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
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
    private static class InvoiceThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new invoice thread factory.
         */
        public InvoiceThreadFactory()
        {
            logger.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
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
