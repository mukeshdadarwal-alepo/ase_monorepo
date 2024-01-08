/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.constants.ServiceState;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.vo.ServiceRequest;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.vo.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateSubscriptionProcessor is used to update the services associated with a
 * subscription of the subscriber. If the Subscription Type is not configured in the
 * ConfigKey SubscriptionTagsForActivationWorkFlow then it will cancel the service real
 * time on SE , otherwise the request will be forwarded to external system like OMS
 * through provisioning.
 */
public class UpdateSubscriptionProcessor extends RequestProcessor
{

    /**
     * Instantiates a new cancel service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public UpdateSubscriptionProcessor() throws AlepoCustomException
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
