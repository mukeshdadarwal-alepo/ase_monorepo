package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The ApproveSubscriberProcessor class is responsible for processing subscriber approval
 * requests.
 *
 * This class extends RequestProcessorAbstract, inheriting the ability to process generic
 * requests and providing specialized logic to handle approval operations. It may interact
 * with other systems to perform validations, update subscriber status, and trigger
 * related workflows.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ApproveSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ApproveSubscriberProcessor which initializes the necessary state.
     *
     * This constructor may throw an AlepoCustomException if an error occurs during
     * initialization, such as failure to set up connections or retrieve necessary
     * configuration.
     *
     * @throws AlepoCustomException if initialization fails due to a custom error
     *             condition.
     *
     * @AIGeneratedComment.
     */
    public ApproveSubscriberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method acts as a delegate to handle specific request processing logic, which
     * may include validating the request, performing business operations, and preparing
     * the appropriate response. The actual processing behavior is determined by the
     * context provided.
     *
     * @param ctx The context of the request, encapsulating necessary information for
     *            processing.
     * @return The response object resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        ApproveSubscriberFacade facade = ApproveSubscriberFacade.getInstance();
        try
        {
            facade.approveSubscriber(subscriber);
            facade.approveServices(ctx, subscriber);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_APPROVE_SUBSCRIBER, e.getMessage());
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
