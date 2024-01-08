/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class AddSubscriberService extends the request processor class to add services to the subscriber's account.
 */
public class PurchaseServiceProcessor extends RequestProcessor
{

    /**
     * Instantiates the object
     * 
     * @throws Exception the exception
     */
    public PurchaseServiceProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * The processRequest method is used to purchase the service.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            serviceFacade.purchaseServices(ctx);
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
            // SER-3848
            if (ctx.getOperationCode().equals("addSubscriber") && e.getErrorKey().equals("INVALID_REQUIRED_TOKENS"))
            {
                ctx.setValue("Message", response.getStatusMessage());
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        return response;
    }
}