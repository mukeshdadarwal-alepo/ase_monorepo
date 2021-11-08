/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.utils.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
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
public class OperationRestrictionListener implements DelegatePreOperationListener {

	private static Log _logger = LogFactoryUtil.getLog(DelegateHandler.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.alepo.delegate.handler.listener.DelegatePreOperationListener#
	 * processContext(com.alepo.delegate.handler.DelegateContext)
	 */
	@Override
	public void processContext(DelegateContext ctx) throws AlepoCustomException {
		// TODO:
		// RestrictionUtil.getInstance().isAllowed(ctx);
		_logger.info("In OperationRestrictionListener...");
	}
}
