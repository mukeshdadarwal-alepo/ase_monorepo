package com.alepo.se.workflow.handler.listener;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The DelegatePostOperationListener interface defines the contract for callback methods
 * after certain operations.
 *
 * Implementations of this interface are expected to provide logic that will be executed
 * after a specific operation is completed. This is commonly used in scenarios where
 * post-processing or additional actions are required once an operation such as a data
 * update, user action, or network call has concluded.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface DelegatePostOperationListener
{

    void processResponse(DelegateContext ctx, DelegateResponse response);
}
