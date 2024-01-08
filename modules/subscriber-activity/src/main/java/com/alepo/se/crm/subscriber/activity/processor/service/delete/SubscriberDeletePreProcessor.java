/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.delete;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.vo.ServiceRequest;
import com.alepo.product.ase.vo.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberDeletePreProcessor extends an request processor class to validate and cancel the services of a subscriber.
 */
public class SubscriberDeletePreProcessor extends RequestProcessor
{

    /**
     * Instantiates a new subscriber delete pre processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public SubscriberDeletePreProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /* (non-Javadoc)
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return createDeleteSubscriberContext(ctx);
    }


    /**
     * Creates the delete subscriber context.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse createDeleteSubscriberContext(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            List<ServiceRequest> serviceRequestList = ServiceRequestUtil.processContextForDeleteSubscriber(ctx);
            ctx.setValue(Iterable.class.getName(), serviceRequestList);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, e.getErrorKey());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIELD_TO_FETCH_SERVICES_FOR_CANCEL_IN_DELETE);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIELD_TO_FETCH_SERVICES_FOR_CANCEL_IN_DELETE);
        }
        return response;
    }
}
