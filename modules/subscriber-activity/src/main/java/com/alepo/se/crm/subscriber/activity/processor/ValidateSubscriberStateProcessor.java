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


/**
 * The ValidateSubscriberStateProcessor class extends RequestProcessorAbstract to provide
 * specific implementations for validating subscriber states in requests. It utilizes
 * configuration parameters to tailor the validation process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberStateProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ValidateSubscriberStateProcessor with the specified configuration
     * parameter. The constructor may throw an AlepoCustomException if the configuration
     * parameter is invalid or if there is an issue with the processor initialization.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateSubscriberStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Validates the state of a subscriber based on the context provided. This method
     * checks the subscriber's status and determines if the subscriber is eligible for the
     * requested operation.
     *
     * @param ctx The context containing subscriber information for validation.
     * @return A DelegateResponse object with the result of the validation check.
     *
     * @AIGeneratedComment.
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
                response.setStatusKey(operation, SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE,
                        subscriber.getState().toString());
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


    /**
     * Processes a delegate request using the provided context.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateSubscriberState(ctx);
    }
}
