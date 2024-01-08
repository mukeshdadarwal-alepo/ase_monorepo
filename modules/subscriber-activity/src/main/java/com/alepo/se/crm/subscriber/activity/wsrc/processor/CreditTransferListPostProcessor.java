package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


// TODO: Auto-generated Javadoc
/**
 * The class CreditTransferListPostProcessor extends a request processor class to process and list the credit transfer for a subscriber.
 */
public class CreditTransferListPostProcessor extends RequestProcessor
{

    /**
     * Instantiates a new credit transfer list post processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public CreditTransferListPostProcessor() throws AlepoCustomException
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
        CreditTransferListFacade facade = new CreditTransferListFacade();
        return facade.getTransferHistoryList(ctx);
    }
}
