/*
 * Alepo Copyright
 */
package com.alepo.delegate.processor.add.service;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberActivityErrorKeys;
import com.alepo.delegate.service.facade.ServiceFacade;
import com.alepo.product.ase.NoSuchServiceOptionsException;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class ValidateForCancelServiceProcessor is used to validate and cancel the existing service option under the same service for a subscriber.
 */
public class ValidateForCancelServiceProcessor extends RequestProcessor
{

    /**
     * Instantiates a new validation to cancel the service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public ValidateForCancelServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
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
        DelegateResponse response = getNewResponseObject();
        ServiceFacade service = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            service.processForCancelOldService(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        catch (NoSuchServiceOptionsException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        return response;
    }
}
