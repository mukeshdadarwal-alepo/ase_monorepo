/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class AddSubscriberService extends the request processor class to add services to the subscriber's account.
 */
@Component(service = RequestProcessorAbstract.class)
public class PurchaseServiceProcessor extends RequestProcessorAbstract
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
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
            // SER-3848
            if (ctx.getOperationCode().equals("addSubscriber") && e.getErrorKey().equals("INVALID_REQUIRED_TOKENS"))
            {
                ctx.setValue("Message", response.getStatusMessage());
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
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