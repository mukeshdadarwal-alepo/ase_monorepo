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
 * The class AllocateSharedInventoryProcessor is used to update all services sharing same
 * paired inventory.
 */
public class AllocateSharedInventoryProcessor extends RequestProcessor
{

    /**
     * Instantiates a new updated service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public AllocateSharedInventoryProcessor() throws AlepoCustomException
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
        try
        {
            ServiceFacade serviceFacade = ServiceFacade.getInstance();
            serviceFacade.allocateSharedInventory(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getErrorMessage());
            response.setStatus(operation, e);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}
