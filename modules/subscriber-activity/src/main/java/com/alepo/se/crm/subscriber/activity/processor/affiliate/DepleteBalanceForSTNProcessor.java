/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


// TODO: Auto-generated Javadoc
/**
 * The class DepleteBalanceForSTNProcessor provides information on balance and indicates
 * that the balance is nearing depletion.
 */
public class DepleteBalanceForSTNProcessor extends RequestProcessor
{

    /**
     * Instantiates a new deplete balance for stn processor.
     * 
     * @throws Exception the exception
     */
    public DepleteBalanceForSTNProcessor() throws Exception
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
        return AffiliateManageBalanceFacade.getInstance(operation).debitAffiliateSubscriberBalance(ctx);
    }
}
