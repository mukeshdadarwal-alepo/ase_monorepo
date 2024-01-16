package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import java.util.Arrays;
import java.util.List;


/**
 * This ValidateSubscriberServiceStateProcessor will not allow execution of delegation
 * operation if any of the service is in given state.
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceStateCheckProcessor extends RequestProcessorAbstract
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
