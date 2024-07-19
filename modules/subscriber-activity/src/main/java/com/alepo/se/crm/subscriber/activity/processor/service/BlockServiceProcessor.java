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
 * The BlockServiceProcessor class extends the RequestProcessorAbstract to provide
 * specific implementations for processing service blockage requests. It is designed to
 * handle the various aspects of blocking services, such as validating requests, updating
 * account statuses, and communicating with other system components.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BlockServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for BlockServiceProcessor. Initializes a new instance of the processor
     * which is capable of handling service blockage requests. It may throw an exception
     * if the initialization encounters issues.
     *
     * @throws AlepoCustomException If there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public BlockServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service request using the provided delegate context. This
     * method is responsible for handling the request's lifecycle and ensuring that the
     * appropriate response is generated based on the context's data.
     *
     * @param ctx The delegate context containing data and state necessary for processing
     *            the request.
     * @return The response object representing the outcome of the request processing.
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
            facade.blockService(serviceTransactionIndex);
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
