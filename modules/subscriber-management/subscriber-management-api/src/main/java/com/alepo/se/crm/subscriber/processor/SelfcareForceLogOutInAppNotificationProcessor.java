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


/**
 * Handles the processing of in-app force logout notifications for selfcare applications.
 * This class extends the RequestProcessorAbstract and is responsible for implementing the
 * logic to process requests that require users to be forcefully logged out from the
 * application, typically for security reasons or when a session is invalidated.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SelfcareForceLogOutInAppNotificationProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(SelfcareForceLogOutInAppNotificationProcessor.class);


    /**
     * Constructor for SelfcareForceLogOutInAppNotificationProcessor. Initializes the
     * processor and ensures that any necessary setup is performed. Throws an
     * AlepoCustomException if the initialization encounters any issues.
     *
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public SelfcareForceLogOutInAppNotificationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response based on the context
     * provided. The method utilizes the DelegateContext to access necessary data and
     * apply business logic to create a DelegateResponse object that encapsulates the
     * result of the request processing.
     *
     * @param ctx The context of the delegate request containing data and state
     *            information.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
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