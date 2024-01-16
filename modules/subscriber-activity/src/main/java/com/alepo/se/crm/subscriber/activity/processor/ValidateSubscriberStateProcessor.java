/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import java.util.Arrays;
import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class ValidateSubscriberStateProcessor allows to validate the existing subscriber's state.
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberStateProcessor extends RequestProcessorAbstract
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
