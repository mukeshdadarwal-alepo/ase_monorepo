package com.alepo.se.crm.subscriber.activity.processor.service.cancel;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The CancelSubscriptionProcessor class is responsible for handling the cancellation of
 * subscriptions. It extends RequestProcessorAbstract to inherit the processing framework
 * and implements the necessary logic to cancel a subscription within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelSubscriptionProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for CancelSubscriptionProcessor. It initializes the processor and
     * throws an exception if the initialization fails due to system-specific constraints
     * or configurations.
     *
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public CancelSubscriptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is intended to
     * be overridden by subclasses to implement custom business logic specific to the
     * request.
     *
     * @param ctx The context of the delegate request, containing necessary data.
     * @return The response resulting from processing the request.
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
            if (servicefacade.isExternalCancellationRequired(subscriptionType) && ctx.isInternal())
            {
                List<ServicesTransactions> servicesTransactionList = ServicesTransactionsLocalServiceUtil
                        .getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, ServiceState.ACTIVE.getIntValue());
                for (ServicesTransactions servicesTransaction : servicesTransactionList)
                {
                    servicefacade.initiateExternalProvisioning(servicesTransaction, null, ctx);
                }
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_REQUEST_INITIATED_TO_OMS);
            }
            else
            {
                servicefacade.cancelSubscriberService(ctx);
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            }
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
