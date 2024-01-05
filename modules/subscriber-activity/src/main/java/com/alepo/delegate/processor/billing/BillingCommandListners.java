/*
 * Alepo Copyright
 */
package com.alepo.delegate.processor.billing;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.billing.BillingResponse;
import com.alepo.delegate.handler.DelegateContext;


// TODO: Auto-generated Javadoc
/**
 * This is the interface for BillingCommandListners.
 */
public interface BillingCommandListners
{

    /**
     * Processes the action.
     *
     * @param command the command
     * @param billingExecutionStatus the billing execution status
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    void processAction(String command, BillingResponse billingExecutionStatus, DelegateContext ctx) throws AlepoCustomException;
}
