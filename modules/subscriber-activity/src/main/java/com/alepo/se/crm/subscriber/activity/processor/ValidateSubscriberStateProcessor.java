/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys;

import edu.emory.mathcs.backport.java.util.Arrays;


// TODO: Auto-generated Javadoc
/**
 * The class ValidateSubscriberStateProcessor allows to validate the existing subscriber's state.
 */
public class ValidateSubscriberStateProcessor extends RequestProcessor
{

    public ValidateSubscriberStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Validates the subscriber state.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse validateSubscriberState(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            List allowedStaeList = Arrays.asList(getConfigurationParamName().split(","));
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            if (allowedStaeList.contains(subscriber.getState().toString()))
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, subscriber.getState()
                        .toString());
            }
            else
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
            }
        }
        catch (NullPointerException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateSubscriberState(ctx);
    }
}
