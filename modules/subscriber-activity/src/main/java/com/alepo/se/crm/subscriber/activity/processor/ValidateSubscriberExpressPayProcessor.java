package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the validation of express payments for subscribers.
 *
 * This class extends RequestProcessorAbstract to provide specific functionality for
 * validating subscriber express payments within the system. It includes methods to
 * process requests and fetch subscriber details as part of the validation workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberExpressPayProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ValidateSubscriberExpressPayProcessor.
     *
     * Initializes a new instance of the processor used for validation of subscriber
     * express payments. This constructor may throw an exception if there is an issue with
     * the setup or configuration required for the validation process.
     *
     * @throws Exception if there is a failure during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateSubscriberExpressPayProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for subscriber express payment validation.
     *
     * This method is the entry point for processing express payment requests. It utilizes
     * the DelegateContext to perform necessary validations and operations to ensure the
     * subscriber is eligible for express payment. The method may invoke other private
     * methods to perform specific sub-tasks as part of the overall processing logic.
     *
     * @param ctx The DelegateContext containing the request and environment data.
     * @return The DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return fetchSubscriberDetails(ctx);
    }


    /**
     * Fetches subscriber details from the context provided.
     *
     * This private method is used internally to retrieve subscriber details such as
     * account information and subscription status from the given DelegateContext. It is
     * used to support the main processRequest method by isolating the logic for fetching
     * subscriber-specific information.
     *
     * @param ctx The DelegateContext containing the necessary information to fetch
     *            subscriber details.
     * @return The fetched DelegateResponse containing subscriber details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse fetchSubscriberDetails(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        DelegateResponse subscriberIdResponse = new DelegateResponse();
        DelegateResponse msisdnResponse = new DelegateResponse();
        if ((!ctx.containsKey("subscriberId")) && (!ctx.containsKey("msisdn")))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberId/msisdn");
            return response;
        }
        else
        {
            subscriberIdResponse.setStatusKey("0", BasicErrorCodes.KEY_SUCCESS);
            msisdnResponse.setStatusKey("0", BasicErrorCodes.KEY_SUCCESS);
        }
        if (ctx.containsKey("subscriberId") && (!StringUtils.isEmpty((String) ctx.getValue("subscriberId"))))
        {
            subscriberIdResponse = SubscriberUtil.addSubscriberInContext(ctx);
        }
        if (ctx.containsKey("msisdn") && (!StringUtils.isEmpty((String) ctx.getValue("msisdn"))))
        {
            SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                    .getSubscriptionIdentifierByIdentifierKeyAndValue("msisdn", (String) ctx.getValue("msisdn"));
            if (subscriptionIdentifier != null)
            {
                ctx.setValue("subscriberIndex", subscriptionIdentifier.getSubscriberIndex());
                msisdnResponse = SubscriberUtil.addSubscriberInContext(ctx);
            }
            else
            {
                msisdnResponse.setStatusKey("0", BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        if (subscriberIdResponse.getStatusCode() == 0)
        {
            if (msisdnResponse.getStatusCode() == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
