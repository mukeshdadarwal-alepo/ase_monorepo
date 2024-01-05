package com.alepo.delegate.processor.service;

import java.util.Arrays;
import java.util.List;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberManagementErrorKeys;
import com.alepo.delegate.service.facade.ServiceFacade;
import com.alepo.product.ase.model.Subscriber;


/**
 * This ValidateSubscriberServiceStateProcessor will not allow execution of delegation
 * operation if any of the service is in given state.
 */
public class ServiceStateCheckProcessor extends RequestProcessor
{

    public ServiceStateCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Validates the service state.
     * 
     * @param ctx the ctx
     */
    public DelegateResponse validateSubscriberServicesState(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            List<String> notAllowedStateList = Arrays.asList(getConfigurationParamName().split(","));
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            boolean checkContents = ServiceFacade.getInstance().checkForAvailableServiceState(subscriber, notAllowedStateList);
            if (checkContents)
            {
                logger_.info("Request is not allowed as subscriber has a service in the given any of the [" + notAllowedStateList + " ] state");
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_OPERATION_NOT_ALLOWED_IN_CURRENT_SERVICE_STATE,
                        notAllowedStateList.toString());
            }
            else
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateSubscriberServicesState(ctx);
    }
}
