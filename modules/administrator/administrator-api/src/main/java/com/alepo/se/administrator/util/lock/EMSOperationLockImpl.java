package com.alepo.se.administrator.util.lock;

import com.alepo.se.workflow.handler.DelegateContext;

import org.osgi.service.component.annotations.Component;


/**
 * The class CustomerOperationLockService is used to create the lock object and lock the
 * operation service for a customer.
 */
@Component(property = {"service.ranking:Integer=10"}, service = OperationLockService.class)
public class EMSOperationLockImpl implements OperationLockService
{

    /** The instance. */
    private static EMSOperationLockImpl instance = new EMSOperationLockImpl();


    /**
     * Instantiates a new customer operation lock service.
     */
    private EMSOperationLockImpl()
    {
    }


    /**
     * Returns the single instance of customer operation lock service.
     *
     * @return single instance of CustomerOperationLockService
     */
    protected static EMSOperationLockImpl getInstance()
    {
        return instance;
    }


    /**
     * Creates the lock object.
     *
     * @param ctx the ctx
     */
    @Override
    public void createLockObject(DelegateContext ctx)
    {
        // Not implemented , in absence of usecase
    }


    /**
     * Returns the user operation lock.
     *
     * @param ctx the ctx
     * @return the user operation lock
     */
    @Override
    public void getUserOperationLock(DelegateContext ctx)
    {
        // Not implemented , in absence of usecase
    }
}
