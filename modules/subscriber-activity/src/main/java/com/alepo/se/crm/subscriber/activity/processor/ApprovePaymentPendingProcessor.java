/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
public class ApprovePaymentPendingProcessor extends RequestProcessor
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public ApprovePaymentPendingProcessor() throws Exception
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
        return approvePaymentPending(ctx);
    }


    /**
     * Fetches the subscriber details.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse approvePaymentPending(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            SubscriberLocalServiceUtil.revokePaymentPendingInCaseOfOnboarding(subscriber);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId");
        }
        return response;
    }
}
