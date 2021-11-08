/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

// TODO: Auto-generated Javadoc
/**
 * The class OperationRestrictionListener receives operation restriction events.
 * The class that is interested in processing a operation restriction event
 * implements this interface and the object created with that class is
 * registered with a component using the component's
 * <code>addOperationRestrictionListener<code> method. When the operation
 * restriction event occurs, that object's appropriate method is invoked.
 *
 * @see OperationRestrictionEvent
 */
public class AuditTrailPostListener implements DelegatePostOperationListener {

	private static Log logger = LogFactoryUtil.getLog(AuditTrailPostListener.class);

	@Override
	public void processResponse(DelegateContext ctx, DelegateResponse response) {
		logger.warn("Skipping audit log writing :" + response.getStatusMessage());
	}

	/**
	 * Registers the listeners.
	 *
	 * @throws Exception the exception
	 */
	public void registerListeners() throws Exception {
		logger.debug("registerListeners called");
		// DelegateHandler.getInstance().registerPostListener(this);
	}

}
