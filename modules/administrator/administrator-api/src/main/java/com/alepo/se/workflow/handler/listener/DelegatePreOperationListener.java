/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;

import org.osgi.annotation.versioning.ProviderType;

// TODO: Auto-generated Javadoc
/**
 * This is the interface for DelegatePreOperationListener.
 */
@ProviderType
public interface DelegatePreOperationListener {

	/**
	 * Processes the context.
	 *
	 * @param ctx the ctx
	 * @throws AlepoCustomException the alepo custom exception
	 */
	void processContext(DelegateContext ctx) throws AlepoCustomException;
}
