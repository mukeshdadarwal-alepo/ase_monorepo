package com.alepo.delegate.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.delegate.processor.base.SubscriberManagementErrorKeys;
import com.alepo.product.ase.model.Subscriber;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class SelfcareForceLogOutInAppNotificationProcessor extends RequestProcessorAbstract
{
	/** The logger */
	private static final Log logger = LogFactoryUtil.getLog(SelfcareForceLogOutInAppNotificationProcessor.class);
	
	public SelfcareForceLogOutInAppNotificationProcessor() throws AlepoCustomException {

		super(null, false);
	}
	
	protected DelegateResponse processRequest(DelegateContext ctx)
	{
		DelegateResponse response = DelegateResponse.createResponse();
		response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
		
		Subscriber oldSubscriberObject = (Subscriber) ctx.getValue("oldObject");
		Subscriber newSubscriberObject = (Subscriber) ctx.getValue("newObject");
		
		boolean oldEnableSelfCare = oldSubscriberObject.getEnableSelfCare();
		boolean newEnableSelfCare = newSubscriberObject.getEnableSelfCare();
		
		if(oldEnableSelfCare && !newEnableSelfCare)
		{
			logger.info("Selfcare is disabled from enabled");

			DelegateContext Notificationctx = new DelegateContext();
			Notificationctx.setValue("subscriberId", newSubscriberObject.getSubscriberId());
			Notificationctx.setValue("subscriberIndex", newSubscriberObject.getSubscriberIndex());
			Notificationctx.setOperationCode("sendInAppNotificationForForceSelfcareLogout");
			
			logger.info("-------sendInAppNotificationForForceSelfcareLogout------------");
			DelegateResponse notificationResponse = DelegateHandler.getInstance().process(Notificationctx);
			logger.debug("Response:" + notificationResponse.getStatusCode() + ">>"
					+ notificationResponse.getStatusMessage());
			
		}
		return response;
	}
}
