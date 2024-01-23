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
 * The class WSCLoginProcessor extends a request processor class to perform the WSC login operation. 
 */
@Component(service = RequestProcessorAbstract.class)
public class WSCLoginProcessor extends RequestProcessorAbstract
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
