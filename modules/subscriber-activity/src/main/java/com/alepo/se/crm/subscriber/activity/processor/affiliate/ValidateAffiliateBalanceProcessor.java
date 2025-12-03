package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * Handles the validation of affiliate balances as part of request processing. This class
 * extends RequestProcessorAbstract to provide specific implementations for affiliate
 * balance checks and validations within the request processing flow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAffiliateBalanceProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(ValidateAffiliateBalanceProcessor.class.getName());


    /**
     * Constructor for ValidateAffiliateBalanceProcessor. Initializes the processor,
     * potentially throwing an Exception if initialization fails or if prerequisites are
     * not met.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ValidateAffiliateBalanceProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method uses the context
     * provided to apply business logic and produce an appropriate DelegateResponse.
     *
     * @param ctx The DelegateContext containing all necessary information for processing
     *            the request.
     * @return The processed DelegateResponse based on the context provided.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return AffiliateManageBalanceFacade.getInstance(operation).checkAffiliateSubscriberBalance(ctx);
    }
}
