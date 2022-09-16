/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.osgi.annotation.versioning.ProviderType;


/**
 * This is the interface for DelegatePostOperationListener.
 */
@ProviderType
public interface DelegatePostOperationListener
{

    /**
     * Processes the response.
     * 
     * @param ctx the ctx
     * @param response the response
     */
    void processResponse(DelegateContext ctx, DelegateResponse response);
}
