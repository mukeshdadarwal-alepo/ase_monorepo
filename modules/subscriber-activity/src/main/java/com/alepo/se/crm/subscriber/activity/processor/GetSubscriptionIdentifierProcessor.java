package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * Represents a processor dedicated to retrieving subscription identifiers.
 *
 * This class extends RequestProcessorAbstract, indicating it is a specialized form of a
 * request processor that deals with the intricacies of subscription identification within
 * the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetSubscriptionIdentifierProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetSubscriptionIdentifierProcessor. Initializes a new instance of
     * the processor which is responsible for obtaining subscription identifiers. It may
     * throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public GetSubscriptionIdentifierProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method acts as a core
     * business logic handler that interprets the context of the request and formulates an
     * appropriate response based on the business rules and data provided.
     *
     * @param ctx The context of the delegate request, containing all necessary
     *            information to process the request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        SubscriptionIdentifierFacade facade = new SubscriptionIdentifierFacade(ctx.getOperationCode());
        return facade.getServiceIdentifier(ctx);
    }
}
