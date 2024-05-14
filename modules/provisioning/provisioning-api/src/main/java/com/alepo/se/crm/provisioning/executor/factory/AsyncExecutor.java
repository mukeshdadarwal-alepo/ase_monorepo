package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.log4j.MDC;


public class AsyncExecutor implements IExecutor
{

    private static Log logger = LogFactoryUtil.getLog(AsyncExecutor.class);
    /** The thread count. */
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Provision", "ProvisioningThread", "admin.conf"), 20);
    /** The executor. */
    private static ExecutorService executor = Executors.newFixedThreadPool(threadCount, new AsyncProvisioningThreadFactory());


    @Override
    public void execute(ProvisioningList commandList)
    {
        try
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            AsyncProvisioningThreadExecutor execturorThread = new AsyncProvisioningThreadExecutor(commandList, requestId,
                    TokenObjectThreadLocal.getObject());
            executor.execute(execturorThread);
        }
        catch (RuntimeException ex)
        {
            logger.error(ex);
        }
    }

    /**
     * Creates the provisioning thread object.
     */
    private static class AsyncProvisioningThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new provisioning thread factory.
         */
        public AsyncProvisioningThreadFactory()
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
            return new Thread(runnable, Thread.currentThread().getName() + "-Provisioning-Thread-" + integer.getAndIncrement());
        }
    }


    @Override
    public void execute(ProvisioningCommandVO provisioningCommandVO)
    {
        logger.info("Not implemented yet!");
    }
}
