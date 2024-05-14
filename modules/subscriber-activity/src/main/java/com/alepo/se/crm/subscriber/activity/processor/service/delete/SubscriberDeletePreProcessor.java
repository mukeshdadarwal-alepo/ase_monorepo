/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.delete;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * The class SubscriberDeletePreProcessor extends an request processor class to validate
 * and cancel the services of a subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberDeletePreProcessor extends RequestProcessorAbstract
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
