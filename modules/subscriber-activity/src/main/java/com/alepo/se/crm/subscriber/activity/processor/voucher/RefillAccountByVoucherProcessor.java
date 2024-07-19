package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The RefillAccountByVoucherProcessor class handles the processing of account refill
 * requests using vouchers.
 *
 * This class extends RequestProcessorAbstract, inheriting its methods to manage request
 * processing cycles. It specializes in the logic required to process voucher-based
 * refills, including validation and application of the voucher to the appropriate
 * account.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillAccountByVoucherProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for RefillAccountByVoucherProcessor. Initializes a new instance of the
     * processor which is responsible for refilling accounts using vouchers. It may throw
     * an exception if there is an issue during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public RefillAccountByVoucherProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method handles the
     * specifics of processing a delegate request within the context provided. It is
     * expected to perform operations like validating the request, executing the business
     * logic, and preparing the response object.
     *
     * @param ctx The delegate context containing request data and other relevant
     *            information.
     * @return The processed response for the delegate request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            RefillAccountFacade facade = new RefillAccountFacade(ctx.getOperationCode());
            response = facade.refillWithPhysicalVoucher(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred in refilling with " + e);
            response.setStatus(e);
        }
        return response;
    }
}
