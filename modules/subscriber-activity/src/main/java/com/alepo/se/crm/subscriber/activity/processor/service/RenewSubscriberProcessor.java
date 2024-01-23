/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_NO_SERVICE_TO_RENEW;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_RENEW_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class RenewSubscriberProcessor extends a request processor class to renew the services associated with the subscriber. 
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class RenewSubscriberProcessor extends RequestProcessorAbstract
{

    // Class name AutoRenewSubscriberService
    /**
     * Instantiates a new renew subscriber processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public RenewSubscriberProcessor() throws AlepoCustomException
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
        if (ctx.containsKey("serviceTransactionIndex"))
        {
            try
            {
                ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
                serviceFacade.processRenewSubscriberService(ctx);
                if (ctx.containsKey(Subscriber.class.getName()))
                {
                    ctx.setValue("newObject", ctx.getValue(Subscriber.class.getName()));
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            catch (AlepoRollBackException e)
            {
                logger_.error(e);
                response.setStatus(new AlepoCustomException(ctx.getOperationCode(), e));
            }
            catch (SystemException e)
            {
                logger_.error(e);
                response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
            }
            catch (PortalException e)
            {
                logger_.error(e);
                response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
            }
        }
        else
        {
            response.setStatusKey(operation, KEY_NO_SERVICE_TO_RENEW);
        }
        return response;
    }
}
