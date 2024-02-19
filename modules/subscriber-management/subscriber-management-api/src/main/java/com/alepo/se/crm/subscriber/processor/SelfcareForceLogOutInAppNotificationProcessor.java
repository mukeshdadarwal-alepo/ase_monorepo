package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class SelfcareForceLogOutInAppNotificationProcessor extends RequestProcessorAbstract
{

    /** The logger */
    private static final Log logger = LogFactoryUtil.getLog(SelfcareForceLogOutInAppNotificationProcessor.class);


    public SelfcareForceLogOutInAppNotificationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
        if (ctx.getValue("oldObject") instanceof Subscriber)
        {
            Subscriber oldSubscriberObject = (Subscriber) ctx.getValue("oldObject");
            Subscriber newSubscriberObject = (Subscriber) ctx.getValue("newObject");
            boolean oldEnableSelfCare = oldSubscriberObject.getEnableSelfCare();
            boolean newEnableSelfCare = newSubscriberObject.getEnableSelfCare();
            if (oldEnableSelfCare && !newEnableSelfCare)
            {
                logger.info("Selfcare is disabled from enabled");
                DelegateContext Notificationctx = new DelegateContext();
                Notificationctx.setValue("subscriberId", newSubscriberObject.getSubscriberId());
                Notificationctx.setValue("subscriberIndex", newSubscriberObject.getSubscriberIndex());
                Notificationctx.setOperationCode("sendInAppNotificationForForceSelfcareLogout");
                logger.info("-------sendInAppNotificationForForceSelfcareLogout------------");
                DelegateResponse notificationResponse = DelegateHandler.getInstance().process(Notificationctx);
                logger.debug("Response:" + notificationResponse.getStatusCode() + ">>" + notificationResponse.getStatusMessage());
            }
        }
        return response;
    }
}