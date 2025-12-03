package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.log4j.MDC;


/**
 * The AsyncExecutor class implements the IExecutor interface to provide asynchronous
 * execution capabilities. It is responsible for managing the execution of tasks in a
 * non-blocking manner, allowing the system to handle concurrent operations effectively.
 * This class is typically used to execute provisioning commands asynchronously, improving
 * system throughput and responsiveness.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AsyncExecutor implements IExecutor
{

    private static Log logger = LogFactoryUtil.getLog(AsyncExecutor.class);
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Provision", "ProvisioningThread", "admin.conf"), 20);
    private static ExecutorService executor = Executors.newFixedThreadPool(threadCount, new AsyncProvisioningThreadFactory());


    /**
     * Executes a list of provisioning commands contained within a ProvisioningList
     * object. This method iterates over the list of commands and executes them
     * individually. It is typically used to process batch or bulk provisioning commands
     * efficiently.
     *
     * @param commandList The list of provisioning commands to be executed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void execute(ProvisioningList commandList)
    {
        try
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            AsyncProvisioningThreadExecutor execturorThread = new AsyncProvisioningThreadExecutor(commandList, requestId,
                    TokenObjectThreadLocal.getObject(), UserObjectThreadLocal.getObject(), ServiceContextThreadLocal.getServiceContext());
            executor.execute(execturorThread);
        }
        catch (RuntimeException ex)
        {
            logger.error(ex);
        }
    }

    /**
     * The AsyncProvisioningThreadFactory is a static inner class that implements the
     * ThreadFactory interface. It is designed to create new threads for asynchronous
     * provisioning tasks, providing a unique identifier for each thread.
     *
     * @AIGeneratedComment.
     */
    private static class AsyncProvisioningThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer used to generate unique identifiers for threads created by
         * the AsyncProvisioningThreadFactory. The integer is initialized to 1 and is
         * incremented with each thread creation to ensure uniqueness.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Constructor for AsyncProvisioningThreadFactory. Initializes a new instance of
         * the thread factory used for creating threads for asynchronous provisioning
         * tasks.
         *
         * @AIGeneratedComment.
         */
        public AsyncProvisioningThreadFactory()
        {
            logger.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
        }


        /**
         * Creates a new Thread for a given Runnable task. This method is used to create
         * threads that are managed by the AsyncProvisioningThreadFactory. It assigns a
         * unique identifier to each thread for easier management and debugging.
         *
         * @param runnable The Runnable instance that the new thread will execute.
         * @return A newly created Thread that is ready to execute the provided Runnable.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-Provisioning-Thread-" + integer.getAndIncrement());
        }
    }


    /**
     * Executes a provisioning command using the provided ProvisioningCommandVO object.
     * This method is responsible for handling the execution logic of a single
     * provisioning command. It may involve communicating with external systems, updating
     * databases, or other provisioning-related activities.
     *
     * @param provisioningCommandVO The provisioning command value object containing all
     *            necessary data for execution.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void execute(ProvisioningCommandVO provisioningCommandVO)
    {
        logger.info("Not implemented yet!");
    }
}
