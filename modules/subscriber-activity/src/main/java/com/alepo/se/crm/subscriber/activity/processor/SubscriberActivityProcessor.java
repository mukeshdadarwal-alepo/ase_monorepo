package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of subscriber activities.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * subscriber-related actions, such as subscription management and activity tracking. It
 * encapsulates the business logic for processing requests that pertain to subscriber
 * activities within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberActivityProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the SubscriberActivityProcessor. The constructor may
     * set up necessary state or perform initialization tasks required for the processor
     * to function correctly.
     *
     * @throws Exception if an initialization failure occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriberActivityProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated in the DelegateContext and produces a
     * response. This method acts as an orchestrator, invoking the appropriate actions and
     * handling the request lifecycle, ultimately returning the result of the request
     * processing.
     *
     * @param ctx The DelegateContext containing all the information related to the
     *            request to be processed.
     * @return The DelegateResponse resulting from the processing of the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            performAction(ctx);
            if (PipelineOperationsConstants.POSTAMOUNT.equals(ctx.getOperationCode()))
            {
                logger_.info("setting paymentNumber" + ctx.getValue("paymentNumber"));
                response.setValue("paymentNumber", ctx.getValue("paymentNumber"));
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_POSTPAYMENT_KEYSUCCESS, ctx.getStringValue("paymentNumber"));
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getErrorMessage());
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Executes the action defined within the DelegateContext. This method is responsible
     * for the core business logic execution associated with a delegate's action. It may
     * interact with various services and components to fulfill the action's requirements.
     *
     * @param ctx The DelegateContext containing necessary information to perform the
     *            action.
     * @throws AlepoCustomException if an error occurs during the action execution.
     *
     * @AIGeneratedComment.
     */
    public void performAction(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            if (subscriber == null)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_EXIST);
            }
            try
            {
                SubscriberEvents event = SubscriberEvents.fromString(ctx.getOperationCode());
                subscriber.trigger(event, ctx);
            }
            catch (IllegalArgumentException ex)
            {
                logger_.error("Event not defined in SubscriberEvents");
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_OPERATION_NOT_SUPPORTED, ctx.getOperationCode());
            }
            catch (RuntimeException ex)
            {
                if (ex instanceof AlepoRollBackException)
                {
                    throw ex;
                }
                throw ex.getCause();
            }
            if (!operation.equalsIgnoreCase("adjustBank"))
            {
                ctx.setValue("newObject", subscriber);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            logger_.debug(e);
            throw new AlepoCustomException(operation, e.getErrorMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            logger_.debug(e);
            throw new AlepoCustomException(operation, e);
        }
        catch (Throwable e)
        {
            logger_.error(e.getMessage());
            logger_.debug(e);
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
    }
}
