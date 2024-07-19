package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The SendPasswordLinkProcessor class handles the processing of sending password reset
 * links to users.
 *
 * This class extends RequestProcessorAbstract and is responsible for the specific
 * business logic related to generating and sending password reset instructions to the
 * user's email. It may interact with user management and email services to accomplish its
 * tasks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SendPasswordLinkProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SendPasswordLinkProcessor. Initializes a new instance of the
     * SendPasswordLinkProcessor class, setting up necessary components for processing. It
     * may throw an AlepoCustomException if initialization fails due to system-specific
     * errors.
     *
     * @throws AlepoCustomException If there are errors during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public SendPasswordLinkProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response. This method is intended to
     * be overridden by subclasses to implement specific request processing logic. It uses
     * the provided DelegateContext to access request details and to construct the
     * appropriate response.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            String otcToken = (String) ctx.getValue("otcToken");
            String resetURL = (String) ctx.getValue("resetURL");
            System.out.println("resetURL" + resetURL);
            subscriber.setCustomField10(otcToken);
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_APPROVE_SUBSCRIBER, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(ctx.getOperationCode(), e);
        }
        return response;
    }
}
