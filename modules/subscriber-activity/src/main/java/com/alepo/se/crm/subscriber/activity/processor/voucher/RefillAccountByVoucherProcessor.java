package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class RefillAccountByVoucherProcessor is used to refill the subscriber's account by using vouchers.
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillAccountByVoucherProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new voucher processor to refill account.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public RefillAccountByVoucherProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
