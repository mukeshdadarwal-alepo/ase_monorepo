/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class ExpiredSubscriberServiceProcessor allows the processor to expire services associated with the subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class ExpiredSubscriberServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new expired subscriber service processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public ExpiredSubscriberServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


    /* (non-Javadoc)
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if (ctx.containsKey("serviceTransactionIndex"))
        {
            try
            {
                long serviceTransactionIndex = GetterUtil.getLong(ctx.getValue("serviceTransactionIndex") + "");
                ServiceFacade serviceFace = ServiceFacade.getInstance(ctx.getOperationCode());
                serviceFace.expireService(serviceTransactionIndex);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            catch (SystemException se)
            {
                logger_.error(se);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_EXPIRE_SERVICE);
                
            }
            catch (PortalException e)
            {
                logger_.error(e);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_EXPIRE_SERVICE);
            }
            catch (AlepoRollBackException e)
            {
                logger_.error(e);
                response.setStatus(operation, e);
            }
        }
        else
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_SERVICE_TO_EXPIRE);
        }
        return response;
    }
}
