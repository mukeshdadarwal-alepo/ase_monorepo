package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The UnBlockServiceProcessor class handles the unblocking of services.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * processing unblock service requests. It encapsulates the logic required to unblock
 * services for a user and ensures that all necessary steps are taken in a consistent and
 * reliable manner.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UnBlockServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UnBlockServiceProcessor. Initializes a new instance of the service
     * processor which is capable of handling unblock service requests. It may perform any
     * necessary setup and checks required before processing requests.
     *
     * @throws AlepoCustomException If an initialization error occurs.
     *
     * @AIGeneratedComment.
     */
    public UnBlockServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service request based on the provided DelegateContext. This
     * method is responsible for handling the business logic associated with the service
     * request. The implementation will typically involve interacting with other services
     * or components to fulfill the request and construct a DelegateResponse.
     *
     * @param ctx The context of the delegate containing data related to the request.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceFacade facade = ServiceFacade.getInstance();
        try
        {
            long serviceTransactionIndex = GetterUtil.getLong((String) ctx.getValue("serviceTransactionIndex"), 0);
            facade.unBlockService(serviceTransactionIndex);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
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
