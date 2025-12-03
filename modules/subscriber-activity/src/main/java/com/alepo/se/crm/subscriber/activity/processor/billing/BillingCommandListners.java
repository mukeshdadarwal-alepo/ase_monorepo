package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.alepo.se.workflow.handler.DelegateContext;


/**
 * The BillingCommandListeners interface defines a set of methods that are to be
 * implemented by classes that listen for and handle billing-related commands or events.
 *
 * Implementing classes will typically handle tasks such as processing billing commands,
 * updating account balances, and responding to billing-related notifications.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface BillingCommandListners
{

    void processAction(String command, BillingResponse billingExecutionStatus, DelegateContext ctx) throws AlepoCustomException;
}
