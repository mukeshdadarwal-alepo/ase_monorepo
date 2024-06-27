package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The ValidateSubscriptionIdentifierProcessor class extends the RequestProcessorAbstract
 * to provide functionality for validating subscription identifiers.
 *
 * This class processes requests related to subscription identifier validation and ensures
 * that the identifiers conform to the required format and exist within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriptionIdentifierProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ValidateSubscriptionIdentifierProcessor. Initializes a new instance
     * of the processor which can validate subscription identifiers. This constructor may
     * throw an exception if initialization fails.
     *
     * @throws Exception If there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateSubscriptionIdentifierProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Handles the incoming request by processing the DelegateContext. This method is the
     * entry point for processing requests in the ValidateSubscriptionIdentifierProcessor.
     * It delegates the actual validation logic to the private
     * ValidateSubscriptionIdentifierProcessor method.
     *
     * @param ctx The DelegateContext containing the request details.
     * @return A DelegateResponse with the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return ValidateSubscriptionIdentifierProcessor(ctx);
    }


    /**
     * Processes the DelegateContext to validate the subscription identifier. This private
     * method is used internally by the processor to ensure that the subscription
     * identifier in the context is valid.
     *
     * @param ctx The DelegateContext containing the subscription identifier to validate.
     * @return The result of the validation wrapped in a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse ValidateSubscriptionIdentifierProcessor(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (ctx.containsKey("identifierName") && ctx.containsKey("identifierVal"))
        {
            try
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriptionIdentifierByIdentifierKeyAndValue(ctx.getStringValue("identifierName"), ctx.getStringValue("identifierVal"));
                if (null == subscriptionIdentifier)
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVENTORY_ISSUE, ctx.getStringValue("identifierName"));
                    return response;
                }
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriptionIdentifier.getSubscriberIndex());
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVENTORY_ISSUE, ctx.getStringValue("identifierName"));
            }
        }
        return response;
    }
}
