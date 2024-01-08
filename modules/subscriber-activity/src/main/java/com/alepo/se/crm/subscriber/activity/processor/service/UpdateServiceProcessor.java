/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


/**
 * The class UpdateServiceProcessor is used to update the single or multiple services of a
 * subscriber.
 */
public class UpdateServiceProcessor extends RequestProcessor
{

    /**
     * Instantiates a new updated service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public UpdateServiceProcessor() throws AlepoCustomException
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
        DelegateResponse response = getNewResponseObject();
        ServiceFacade servicefacade = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            servicefacade.updateService(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.trace(e);
            response.setStatus(operation, e);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}
