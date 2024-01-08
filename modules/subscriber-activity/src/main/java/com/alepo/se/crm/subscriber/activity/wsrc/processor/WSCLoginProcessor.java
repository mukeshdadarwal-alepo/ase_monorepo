/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


// TODO: Auto-generated Javadoc
/**
 * The class WSCLoginProcessor extends a request processor class to perform the WSC login operation. 
 */
public class WSCLoginProcessor extends RequestProcessor
{

    /**
     * Instantiates a new WSC login processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public WSCLoginProcessor() throws AlepoCustomException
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
        SubscriberLoginFacade loginFacade = new SubscriberLoginFacade(ctx);
        return loginFacade.processLogin();
    }
}
