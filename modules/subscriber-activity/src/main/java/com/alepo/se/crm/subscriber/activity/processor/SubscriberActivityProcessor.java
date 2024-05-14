/*
 * Alepo Copyright
 */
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
 * The class SubscriberActivityProcessor is used to perform activities on the subscriber's
 * account.
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberActivityProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new subscriber activity processor.
     *
     * @throws Exception the exception
     */
    public SubscriberActivityProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
     * Performs the action.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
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
