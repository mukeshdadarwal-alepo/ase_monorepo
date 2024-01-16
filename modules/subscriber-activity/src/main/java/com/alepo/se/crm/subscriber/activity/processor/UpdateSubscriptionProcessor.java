/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class UpdateSubscriptionProcessor is used to update the services associated with a
 * subscription of the subscriber. If the Subscription Type is not configured in the
 * ConfigKey SubscriptionTagsForActivationWorkFlow then it will cancel the service real
 * time on SE , otherwise the request will be forwarded to external system like OMS
 * through provisioning.
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriptionProcessor extends RequestProcessorAbstract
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
