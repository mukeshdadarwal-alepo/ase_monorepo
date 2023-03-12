package com.alepo.se.crm.provisioning.executor.factory;

public class ExecutorFactory
{

    public static IExecutor getInstance(boolean async)
    {
        return async ? new AsyncExecutor() : new SyncExecutor();
    }
}
