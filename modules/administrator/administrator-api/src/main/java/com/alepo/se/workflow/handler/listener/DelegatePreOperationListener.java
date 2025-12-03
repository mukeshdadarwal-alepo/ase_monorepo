package com.alepo.se.workflow.handler.listener;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The DelegatePreOperationListener interface defines the contract for pre-operation
 * callback methods.
 *
 * Implementations of this interface are intended to be used for intercepting and
 * performing actions prior to the main operation in a delegated processing workflow. This
 * allows for pre-validation, logging, or modification of context before the primary logic
 * is executed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface DelegatePreOperationListener
{

    void processContext(DelegateContext ctx) throws AlepoCustomException;
}
