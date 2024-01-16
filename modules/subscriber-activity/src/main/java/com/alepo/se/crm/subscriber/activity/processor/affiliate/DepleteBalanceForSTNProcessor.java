/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class DepleteBalanceForSTNProcessor provides information on balance and indicates
 * that the balance is nearing depletion.
 */
@Component(service = RequestProcessorAbstract.class)
public class DepleteBalanceForSTNProcessor extends RequestProcessorAbstract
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
