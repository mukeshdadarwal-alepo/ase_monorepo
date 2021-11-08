/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.utils.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

// TODO: Auto-generated Javadoc
/**
 * The class BeanShellExecutionProcessor extends a request processor abstract
 * class to initialize and execute the bean shell operation.
 */
public class BeanShellExecutionProcessor extends RequestProcessorAbstract {

	/** The bean shell script. */

	/**
	 * Instantiates a new bean shell execution processor.
	 * 
	 * @param beanShellScript the bean shell script
	 * @throws Exception the exception
	 */
	public BeanShellExecutionProcessor(String beanShellScript) throws AlepoCustomException {
		super(null, false);
		// TODO:
		throw new AlepoCustomException("");
	}

	/*
	 * Processes the request.
	 * 
	 * @see
	 * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com
	 * .alepo .delegate.handler.DelegateContext)
	 */
	public DelegateResponse processRequest(DelegateContext ctx) {
		DelegateResponse response = getNewResponseObject();
		try {
		} catch (Exception e) {
			logger_.error(e.getCause(), e);
			response.setStatusKey(operation, AdminErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
		}
		return response;
	}
}
