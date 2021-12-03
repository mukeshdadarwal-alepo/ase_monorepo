/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailAsyncDBWriterThread;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadObject;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.log4j.MDC;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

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
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class AuditTrailPostListener implements DelegatePostOperationListener {

	private static Log _logger = LogFactoryUtil.getLog(AuditTrailPostListener.class);

	@Activate
	protected void activate(BundleContext bundleContext) {
		_logger.debug("OperationRestrictionListener.activate()");
		try {
			_delegateHandlerService.registerPostListener(this);
		} catch (Exception ex) {
			_logger.error("Error in executing post response", ex);
		}
	}

	@Reference
	private DelegateHandlerService _delegateHandlerService;

	private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());

	@Override
	public void processResponse(DelegateContext ctx, DelegateResponse response) {
		AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
		if (response.getStatusCode() == 0 && threadObect.getList().size() > 0) {
			String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
			Runnable thread = new AuditTrailAsyncDBWriterThread(AuditTrailThreadLocal.getThreadObect().getList(), ctx,
					requestId, UserObjectThreadLocal.getObject());
			executor.execute(thread);
		} else {
			_logger.warn("Skipping audit log writing :" + response.getStatusMessage());
			threadObect.clearList();
		}
	}

	private static class AsyncThreadFactory implements ThreadFactory {

		/** The integer. */
		private final AtomicInteger integer = new AtomicInteger(1);

		@Override
		public Thread newThread(Runnable runnable) {
			return new Thread(runnable,
					Thread.currentThread().getName() + "-AuditTrail-Thread-" + integer.getAndIncrement());
		}
	}

}
