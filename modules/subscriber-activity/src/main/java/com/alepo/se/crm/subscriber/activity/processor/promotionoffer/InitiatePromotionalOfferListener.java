package com.alepo.se.crm.subscriber.activity.processor.promotionoffer;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.handler.listener.DelegatePostOperationListener;
import com.alepo.se.crm.subscriber.activity.listener.operations.OperationHistoryListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class InitiatePromotionalOfferListener implements DelegatePostOperationListener {

	private static Log logger = LogFactoryUtil.getLog(InitiatePromotionalOfferListener.class);
	private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());

	@Override
	public void processResponse(DelegateContext ctx, DelegateResponse response) {
		String operation = ctx.getOperationCode();
		if (response.getStatusCode() == 0 && ("addSubscriber".equals(operation) || "SwitchProduct".equals(operation)
				|| "purchaseService".equals(operation))) {
			logger.info("Calling InitiatePromotionalOfferListener");
			InitiatePromotionalOfferProcessor initPromoOffer = new InitiatePromotionalOfferProcessor(ctx);
			executor.execute(initPromoOffer);
		}
	}

	/**
	 * Registers the listeners.
	 */
	public void registerListeners() {
		logger.debug("registerListeners Rollback called");
		DelegateHandler.getInstance().registerPostListener(this);
	}

	private static class AsyncThreadFactory implements ThreadFactory {

		private final AtomicInteger integer = new AtomicInteger(1);

		@Override
		public Thread newThread(Runnable runnable) {
			return new Thread(runnable,
					Thread.currentThread().getName() + "-InitiatePromotionalOffer-Thread-" + integer.getAndIncrement());
		}
	}

}
