package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * The SubscriberServicesFactory class is a factory for creating new threads.
 *
 * It implements the ThreadFactory interface, providing a means to create new threads on
 * demand. This factory can be used for managing thread creation in multi-threaded
 * environments, ensuring that each thread is created with a consistent policy.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberServicesFactory implements ThreadFactory
{

    private Log logger_ = LogFactoryUtil.getLog(SubscriberServicesFactory.class);
    /**
     * An atomic integer used to generate unique identifiers for threads created by this
     * factory. It is initialized to 1 and is incremented each time a new thread is
     * created.
     *
     * @AIGeneratedComment.
     */
    private final AtomicInteger integer = new AtomicInteger(1);


    /**
     * Constructs a SubscriberServicesFactory with a specific thread count.
     *
     * This constructor initializes the factory with a thread count which might be used to
     * set a limit on the number of threads that can be created or managed by this
     * factory.
     *
     * @param threadCount The initial thread count for this factory.
     *
     * @AIGeneratedComment.
     */
    public SubscriberServicesFactory(int threadCount)
    {
        logger_.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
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
