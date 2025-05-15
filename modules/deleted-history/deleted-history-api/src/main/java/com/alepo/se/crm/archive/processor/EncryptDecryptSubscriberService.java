package com.alepo.se.crm.archive.processor;

import com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;


@Component
public class EncryptDecryptSubscriberService
{

    private Log logger = LogFactoryUtil.getLog(EncryptDecryptSubscriberService.class);
    int threadCount;
    String column;


    public EncryptDecryptSubscriberService()
    {
    }


    /**
     * @param threadCount
     * @param column
     */
    public EncryptDecryptSubscriberService(int threadCount, String column)
    {
        try
        {
            this.threadCount = threadCount;
            this.column = column;
        }
        catch (Exception e)
        {
            logger.error("Error in creating object " + e);
        }
    }


    /**
     * @param threadCount
     * @param column
     * @return
     */
    public static EncryptDecryptSubscriberService getInstance(int threadCount, String column)
    {
        return new EncryptDecryptSubscriberService(threadCount, column);
    }


    /**
     * 
     */
    public void updateSubscriberInfo()
    {
        try
        {
            encryptDecryptSubscriberInfoService(threadCount, column);
        }
        catch (Exception e1)
        {
            e1.printStackTrace();
            logger.error(e1);
        }
    }


    /**
     * @param perThreadRecords
     * @param column
     */
    private void encryptDecryptSubscriberInfoService(int perThreadRecords, String column)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new SubscriberDetailsFactory());
        try
        {
            int maxCount = SubscriberDetailLocalServiceUtil.getSubscriberDetailsCount() > SubscriberDetailHistoryLocalServiceUtil
                    .getSubscriberDetailHistoriesCount()
                            ? SubscriberDetailLocalServiceUtil.getSubscriberDetailsCount()
                            : SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistoriesCount();
            logger.info("Maximum qualified count of subscribers are : " + maxCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += perThreadRecords)
                {
                    executor.execute(new EncryptDecryptSubscriberInfoServiceExecutor(i, perThreadRecords, column, CompanyThreadLocal.getCompanyId()));
                }
            }
            executor.shutdown();
        }
        catch (SystemException e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
    }

    /**
     * A factory for creating invoice thread objects.
     */
    private class SubscriberDetailsFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new subscriber Details thread factory.
         */
        public SubscriberDetailsFactory()
        {
            logger.info("Initialized Subscriber Details with [" + threadCount + "] threads");
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "user-thread-" + integer.getAndIncrement());
        }
    }
}