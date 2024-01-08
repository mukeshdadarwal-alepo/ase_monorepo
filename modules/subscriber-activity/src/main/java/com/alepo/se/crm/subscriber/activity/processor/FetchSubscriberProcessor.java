/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the subscriber details.  
 */
public class FetchSubscriberProcessor extends RequestProcessor
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public FetchSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /* (non-Javadoc)
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return fetchSubscriberDetails(ctx); 
    }


    /**
     * Fetches the subscriber details.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse fetchSubscriberDetails(DelegateContext ctx)
    {
        return SubscriberUtil.addSubscriberInContext(ctx);
    }
}
