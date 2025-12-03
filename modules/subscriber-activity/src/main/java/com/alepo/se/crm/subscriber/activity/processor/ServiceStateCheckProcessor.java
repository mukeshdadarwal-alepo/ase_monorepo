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
 * The ServiceStateCheckProcessor class is responsible for processing requests related to
 * checking the state of subscriber services.
 *
 * This class extends RequestProcessorAbstract to inherit the basic request processing
 * capabilities while implementing additional logic to handle service state verification.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceStateCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a ServiceStateCheckProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configuration settings to
     * perform service state checks.
     *
     * @param configurationParam The configuration parameter used for initializing the
     *            processor.
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ServiceStateCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Validates the state of subscriber services based on the given context and provides
     * a DelegateResponse. This method checks the current state of services for a
     * subscriber and determines whether they are in a valid state.
     *
     * @param ctx The context containing subscriber information and service details.
     * @return The response indicating the validation result.
     *
     * @AIGeneratedComment.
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


    /**
     * Processes the incoming request and returns a DelegateResponse based on the context
     * provided. This method serves as the core logic for handling requests specific to
     * service state checking.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return The response object encapsulating the result of request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateSubscriberServicesState(ctx);
    }
}
