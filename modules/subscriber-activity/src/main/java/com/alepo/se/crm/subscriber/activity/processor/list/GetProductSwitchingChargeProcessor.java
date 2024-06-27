package com.alepo.se.crm.subscriber.activity.processor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The GetProductSwitchingChargeProcessor class is responsible for calculating the charges
 * associated with switching products.
 *
 * This class extends RequestProcessorAbstract and provides a specialized implementation
 * for handling product switching charge calculations. It overrides necessary methods to
 * process requests and calculate the appropriate fees.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetProductSwitchingChargeProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new GetProductSwitchingChargeProcessor. This constructor initializes
     * the processor and can throw an AlepoCustomException if there is an issue during the
     * initialization process.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public GetProductSwitchingChargeProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request based on the provided context. This method uses the
     * context information to determine the appropriate action and delegate the request to
     * the relevant processor.
     *
     * @param ctx The delegate context with necessary information for processing the
     *            request.
     * @return The response from the delegated processor.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        ProductSwitchChrageFacade facade = new ProductSwitchChrageFacade(ctx.getOperationCode());
        return facade.getProductSwitchingCharge(ctx);
    }
}
