package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the depletion of balance for Subscriber Telephone Numbers (STNs). This class
 * extends the RequestProcessorAbstract to provide specific implementations for processing
 * STN-related requests, particularly focusing on balance management. It is responsible
 * for orchestrating the steps involved in depleting the balance as part of service usage
 * or other scenarios.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DepleteBalanceForSTNProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new DepleteBalanceForSTNProcessor instance. Initializes any necessary
     * resources or configurations needed for balance depletion processing. May throw an
     * exception if initialization fails or required resources are unavailable.
     *
     * @throws Exception if there is an error during the processor's initialization.
     *
     * @AIGeneratedComment.
     */
    public DepleteBalanceForSTNProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request within the given delegate context. This method
     * handles the specific logic required to deplete the balance for an STN (Subscriber
     * Telephone Number). It ensures that the context contains all necessary information
     * and then delegates the balance depletion task.
     *
     * @param ctx The delegate context containing the request and environment data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return AffiliateManageBalanceFacade.getInstance(operation).debitAffiliateSubscriberBalance(ctx);
    }
}
