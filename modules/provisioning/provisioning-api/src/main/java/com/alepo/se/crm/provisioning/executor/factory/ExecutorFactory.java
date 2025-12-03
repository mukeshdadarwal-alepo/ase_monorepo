package com.alepo.se.crm.provisioning.executor.factory;

/**
 * The ExecutorFactory class serves as a factory for creating IExecutor instances.
 *
 * This class provides a centralized point of access to obtain executors with different
 * execution characteristics such as synchronous or asynchronous execution. It ensures
 * that the appropriate type of executor is provided based on the needs of the calling
 * code, promoting a clean separation of concerns and better manageability of executor
 * instances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExecutorFactory
{

    /**
     * Provides a singleton instance of an IExecutor based on the async parameter. If
     * async is true, returns an asynchronous executor suitable for non-blocking tasks. If
     * async is false, returns a synchronous executor for immediate execution of tasks.
     *
     * @param async A boolean flag indicating whether an asynchronous executor is
     *            requested.
     * @return An instance of IExecutor tailored to synchronous or asynchronous execution.
     *
     * @AIGeneratedComment.
     */
    public static IExecutor getInstance(boolean async)
    {
        return async ? new AsyncExecutor() : new SyncExecutor();
    }
}
