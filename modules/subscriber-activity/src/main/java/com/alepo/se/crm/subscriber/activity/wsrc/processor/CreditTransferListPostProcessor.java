package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class CreditTransferListPostProcessor extends a request processor class to process and list the credit transfer for a subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class CreditTransferListPostProcessor extends RequestProcessorAbstract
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
