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


/**
 * Manages the generation of batch invoices for multiple accounts or transactions. This
 * class follows the Singleton design pattern to ensure that only one instance manages the
 * invoice generation process throughout the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BatchInvoiceGenerator
{

    private static Log logger = LogFactoryUtil.getLog(BatchInvoiceGenerator.class);
    private final int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);


    private static int getThreadCount()
    {
        return GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);
    }


    /**
     * Private constructor to prevent instantiation from outside the class. This is a part
     * of the Singleton pattern which ensures that the BatchInvoiceGenerator class can
     * only be instantiated within the class itself.
     *
     * @AIGeneratedComment.
     */
    private BatchInvoiceGenerator()
    {
    }


    /**
     * Provides a global point of access to the single instance of the
     * BatchInvoiceGenerator class. This method implements the Singleton pattern to ensure
     * that only one instance of the BatchInvoiceGenerator is created and used throughout
     * the application.
     *
     * @return The single instance of BatchInvoiceGenerator.
     *
     * @AIGeneratedComment.
     */
    public static BatchInvoiceGenerator getInstance()
    {
        return new BatchInvoiceGenerator();
    }


    /**
     * Initiates the process of generating invoices. This method is responsible for
     * setting up the necessary parameters and starting the invoice generation threads.
     *
     * @AIGeneratedComment.
     */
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
            /**
             * Initializes a StringBuilder instance for constructing strings efficiently.
             *
             * @AIGeneratedComment.
             */
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.NEW_LINE + "Min Count :" + minCount + StringPool.NEW_LINE);
            builder.append("Max Count :" + maxCount + StringPool.NEW_LINE);
            builder.append("Per Thread Invoices :" + perThreadInvoices + StringPool.NEW_LINE);
            builder.append("Number Of Threads :" + threadCount);
            logger.info(builder.toString());
            generateInvoices(perThreadInvoices, minCount, maxCount);
        }
    }


    /**
     * Initiates the invoice generation process for a specified range and distribution
     * across threads.
     *
     * @param perThreadInvoices The number of invoices to be generated per thread.
     * @param minCount The minimum invoice count to start generation from.
     * @param maxCount The maximum invoice count up to which generation should occur.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Extracts the maximum count value from the invoice generation statistics.
     *
     * @param invoiceGenerationStats The list of objects containing the statistical data.
     * @return The maximum count value extracted from the statistics.
     *
     * @AIGeneratedComment.
     */
    private long getMaxCountFromStats(List<Object> invoiceGenerationStats)
    {
        Object[] countObj = (Object[]) invoiceGenerationStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[1]), 0);
    }


    /**
     * Extracts the minimum count value from the invoice generation statistics.
     *
     * @param invoiceGenerationStats The list of objects containing the statistical data.
     * @return The minimum count value extracted from the statistics.
     *
     * @AIGeneratedComment.
     */
    private long getMinCountFromStats(List<Object> invoiceGenerationStats)
    {
        Object[] countObj = (Object[]) invoiceGenerationStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[0]), 0);
    }


    /**
     * Retrieves statistics related to the invoice generation process.
     *
     * @return A List of Objects containing statistical data about invoice generation.
     *
     * @AIGeneratedComment.
     */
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
     * The InvoiceThreadFactory class is a static inner class that implements the
     * ThreadFactory interface. It is used to create new threads for a specific purpose,
     * such as generating invoices.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class InvoiceThreadFactory implements ThreadFactory
    {

        /**
         * An AtomicInteger to keep track of the next thread number.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Constructor for the InvoiceThreadFactory which initializes a new instance.
         *
         * @AIGeneratedComment.
         */
        public InvoiceThreadFactory()
        {
            logger.info("Initialized Provisioning ExecutorService with [" + getThreadCount() + "] threads");
        }


        /**
         * Creates a new thread using the provided Runnable object.
         *
         * @param runnable The Runnable object to be executed by the new thread.
         * @return The newly created thread.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "Invoice-Thread-" + integer.getAndIncrement());
        }
    }
}
