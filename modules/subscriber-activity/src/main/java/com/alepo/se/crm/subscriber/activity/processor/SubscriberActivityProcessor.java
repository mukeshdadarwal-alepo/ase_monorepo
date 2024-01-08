/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED;
import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUBSCRIBER_NOT_EXIST;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.constants.SubscriberEvents;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberActivityProcessor is used to perform activities on the subscriber's
 * account.
 */
public class SubscriberActivityProcessor extends RequestProcessor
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
                throw new AlepoRollBackException(KEY_SUBSCRIBER_NOT_EXIST);
            }
            try
            {
                SubscriberEvents event = SubscriberEvents.fromString(ctx.getOperationCode());
                subscriber.trigger(event, ctx);
            }
            catch (IllegalArgumentException ex)
            {
                logger_.error("Event not defined in SubscriberEvents");
                throw new AlepoRollBackException(KEY_OPERATION_NOT_SUPPORTED, ctx.getOperationCode());
            }
            catch (RuntimeException ex)
            {
                throw ex.getCause();
            }
            if(!operation.equalsIgnoreCase("adjustBank")){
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
