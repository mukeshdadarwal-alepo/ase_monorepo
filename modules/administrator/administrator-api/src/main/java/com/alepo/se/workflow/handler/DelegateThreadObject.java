/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler;

import java.util.concurrent.atomic.AtomicInteger;


// TODO: Auto-generated Javadoc
/**
 * The class DelegateThreadObject is used to set and return the delegate response status.
 */
public class DelegateThreadObject
{

    /** The context. */
    private DelegateContext context;
    
    /** The response_. */
    private DelegateResponse response_;
    
    /** The error response. */
    private DelegateResponse errorResponse;
    
    /** The recurrence_. */
    private AtomicInteger recurrence_ = new AtomicInteger(0);


    /**
     * Returns the context.
     *
     * @return the context
     */
    public DelegateContext getContext()
    {
        return context;
    }


    /**
     * Sets the context.
     *
     * @param context the new context
     */
    public void setContext(DelegateContext context)
    {
        this.context = context;
    }


    /**
     * Returns the response.
     *
     * @return the response
     */
    public DelegateResponse getResponse()
    {
        return response_;
    }


    /**
     * Sets the response.
     *
     * @param response the new response
     */
    public void setResponse(DelegateResponse response)
    {
        this.response_ = response;
    }


    /**
     * Increments the recurrence.
     */
    public void incrementRecurrence()
    {
        recurrence_.incrementAndGet();
    }


    /**
     * Decrements the recurrence.
     */
    public void decrementRecurrence()
    {
        recurrence_.decrementAndGet();
    }


    /**
     * Returns the recurrence.
     *
     * @return the recurrence
     */
    public int getRecurrence()
    {
        return recurrence_.get();
    }


    /**
     * Checks whether it is in a initial state.
     *
     * @return true, if is initial state
     */
    public boolean isInitialState()
    {
        return (recurrence_.get() <= 0);
    }


    /**
     * Resets.
     */
    public void reset()
    {
        context = null;
        response_ = null;
        recurrence_ = new AtomicInteger(0);
    }


    /**
     * Sets the error response.
     *
     * @param errorResponse the new error response
     */
    public void setErrorResponse(DelegateResponse errorResponse)
    {
        this.errorResponse = errorResponse;
    }


    /**
     * Returns the error response.
     *
     * @return the error response
     */
    public DelegateResponse getErrorResponse()
    {
        return errorResponse;
    }
}
