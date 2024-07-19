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
 * Represents a processor that handles start-on-first-connect requests.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * processing start-on-first-connect scenarios. It is designed to handle initialization
 * and request processing for such cases.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class StartOnFirstConnectProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for StartOnFirstConnectProcessor.
     *
     * Initializes a new instance of the StartOnFirstConnectProcessor which extends
     * RequestProcessorAbstract. It may throw an AlepoCustomException if an initialization
     * error occurs.
     *
     * @throws AlepoCustomException if there is a failure during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public StartOnFirstConnectProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the given delegate context.
     *
     * This protected method is part of the request handling workflow where it takes the
     * context of the request and performs the necessary business logic. It returns a
     * DelegateResponse object representing the result of the request processing.
     *
     * @param ctx The delegate context containing information about the request.
     * @return The response object encapsulating the outcome of the processed request.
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
            facade.startOnFirstConnect(subscriber);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException | SystemException e)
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
