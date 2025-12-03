package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;


/**
 * The UpdateSubscriptionProcessor class handles the processing of subscription update
 * requests.
 *
 * This class extends the RequestProcessorAbstract to provide specific implementations for
 * updating subscription-related information. It is responsible for orchestrating the
 * workflow involved in the update process, including validation, persistence, and
 * notification.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriptionProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UpdateSubscriptionProcessor.
     *
     * Initializes a new instance of the UpdateSubscriptionProcessor class, setting up
     * necessary state and resources. It may throw an AlepoCustomException if an
     * initialization error occurs.
     *
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public UpdateSubscriptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method is designed to handle request processing logic specific to delegate
     * contexts. It is intended to be overridden by subclasses to provide concrete
     * implementation.
     *
     * @param ctx The delegate context containing request data.
     * @return The response object after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceFacade servicefacade = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            String subscriptionType = ctx.getStringValue("subscriptionType");
            long subscriptionIdentifierIndex = GetterUtil.getLong(ctx.getStringValue("subscriptionIdentifierIndex"));
            List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
            if (servicefacade.isExternalActivationRequired(subscriptionType))
            {
                List<ServicesTransactions> servicesTransactionList = ServicesTransactionsLocalServiceUtil
                        .getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, ServiceState.ACTIVE.getIntValue());
                for (ServicesTransactions servicesTransaction : servicesTransactionList)
                {
                    servicefacade.initiateExternalProvisioning(servicesTransaction, serviceRequests.get(0), ctx);
                }
            }
            else
            {
                servicefacade.updateService(ctx);
            }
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
