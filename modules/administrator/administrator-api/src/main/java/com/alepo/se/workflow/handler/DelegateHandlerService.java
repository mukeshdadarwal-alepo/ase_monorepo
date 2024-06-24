package com.alepo.se.workflow.handler;

import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.alepo.se.workflow.service.executor.PipelineOperationExecutor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The DelegateHandlerService interface defines the contract for services that handle
 * delegation logic.
 *
 * Implementations of this interface are responsible for processing various types of
 * delegation requests, such as assigning tasks or responsibilities from one entity to
 * another. The interface is designed to be flexible enough to support different
 * delegation models and workflows.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface DelegateHandlerService
{

    public DelegateResponse process(DelegateContext ctx);


    public DelegateResponse process(DelegateContext ctx, String operation);


    public void putDelegates(String operationName, PipelineOperationExecutor pipelineOperationExecutor);


    public void registerPreListener(DelegatePreOperationListener delegatePreOperationListener);


    public void registerPostListener(DelegatePostOperationListener delegatePostOperationListener);
}