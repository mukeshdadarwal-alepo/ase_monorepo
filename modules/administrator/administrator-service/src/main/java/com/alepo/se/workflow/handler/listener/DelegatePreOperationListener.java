/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener;

import com.alepo.se.utils.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;

// TODO: Auto-generated Javadoc
/**
 * This is the interface for DelegatePreOperationListener.
 */
public interface DelegatePreOperationListener {

	/**
	 * Processes the context.
	 *
	 * @param ctx the ctx
	 * @throws AlepoCustomException the alepo custom exception
	 */
	void processContext(DelegateContext ctx) throws AlepoCustomException;
}
