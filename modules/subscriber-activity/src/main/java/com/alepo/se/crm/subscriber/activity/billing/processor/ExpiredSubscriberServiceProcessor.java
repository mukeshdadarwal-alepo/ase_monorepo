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


/**
 * Handles the processing of expired subscriber services.
 *
 * This class extends RequestProcessorAbstract to implement the processing of requests
 * related to subscribers whose services have expired. It is responsible for executing the
 * business logic associated with these types of requests and managing the workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ExpiredSubscriberServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ExpiredSubscriberServiceProcessor. This constructor initializes
     * the processor for handling expired subscriber services. It may throw an
     * AlepoCustomException if initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ExpiredSubscriberServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the delegate request using the provided context. This method is
     * responsible for handling the core business logic associated with delegate requests.
     * It utilizes the context information to perform necessary operations and returns a
     * response.
     *
     * @param ctx The context of the delegate request.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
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
