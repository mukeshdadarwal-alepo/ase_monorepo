/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.listener.impl;

import com.alepo.se.crm.provisioning.executor.ProvisioningCommandExecutor;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningExecutorListener provides information on provisioning
 * executor events. This class processes the provisioning executor event and
 * implements this interface. The object created with this class is registered
 * with a component using the component's
 * <code>addProvisioningExecutorListener<code> method and when the provisioning
 * executor event occurs, that object's appropriate method is invoked.
 * 
 * @see ProvisioningExecutorEvent
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class ProvisioningExecutorListener implements DelegatePostOperationListener {

	/** The _log. */
	private static Log logger = LogFactoryUtil.getLog(ProvisioningExecutorListener.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.alepo.delegate.handler.listener.DelegatePostOperationListener#
	 * processResponse( com.alepo.delegate.handler.DelegateContext,
	 * com.alepo.delegate.handler.DelegateResponse)
	 */
	@Override
	public void processResponse(DelegateContext ctx, DelegateResponse response) {
		try {
			ProvisioningCommandExecutor executor = new ProvisioningCommandExecutor();
			executor.processCommand(response.getStatusCode());
		} catch (RuntimeException ex) {
			logger.error("Failed to execute provisioning queue ::" + ex.getMessage());
			logger.debug(ex);
		}
	}

	/**
	 * Registers the listeners.
	 *
	 * @throws Exception the exception
	 */
	public void registerListeners() throws Exception {
		logger.debug("registerListeners Rollback called");
		DelegateHandler.getInstance().registerPostListener(this);
	}
}
