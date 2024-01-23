/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class BankInstanceListPostProcessor extends a request processor class to list the bank instances.
 */
@Component(service = RequestProcessorAbstract.class)
public class BankInstanceListPostProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new bank instance list post processor.
     * 
     * @throws Exception the exception
     */
    public BankInstanceListPostProcessor() throws AlepoCustomException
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
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        BankInstanceListFacade facade = new BankInstanceListFacade();
        return facade.getBankInstanceList(ctx);
    }
}
