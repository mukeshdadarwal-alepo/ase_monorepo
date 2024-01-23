/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.delete;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CancelEachServiceInDelete is used to cancel the existing services of a subscriber one by one. 
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelEachServiceInDelete extends RequestProcessorAbstract
{

    /**
     * Instantiates a new cancel service.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public CancelEachServiceInDelete() throws AlepoCustomException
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
        try
        {
            ServiceRequest serviceRequestObject = (ServiceRequest) ctx.getValue("serviceRequestObject");
            logger_.debug("serviceRequestObject :" + serviceRequestObject);
            Long serviceTransactionIndex = GetterUtil.getLong(serviceRequestObject.getServiceTransactionIndex());
            // Get ServicesTransactions by serviceTransactionIndex
            ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            // Get ServiceOptions by ServiceOptionName
            ServiceOptions serviceOptions = servicesTransaction.fetchServiceOption();
            // Setting required values in context for billing and next processors
            ctx.setValue(ServicesTransactions.class.getName(), servicesTransaction);
            ctx.setValue(ServiceOptions.class.getName(), serviceOptions);
            ctx.setValue("serviceIndex", String.valueOf(servicesTransaction.getServiceIndex()));
            ctx.setValue("servicesTransactionIndex", String.valueOf(servicesTransaction.getServiceTransactionIndex()));
            ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(servicesTransaction, (Subscriber) ctx.getValue(Subscriber.class.getName()),
                    serviceOptions, ctx.getDateStamp());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException se)
        {
            logger_.error("Error Occurred while cancelling service" + se);
            response.setStatus(new AlepoCustomException(operation, se));
        }
        catch (PortalException pe)
        {
            logger_.error(pe);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_SERVICE, pe.getMessage());
        }
        catch (SystemException se)
        {
            logger_.error(se);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_SERVICE, se.getMessage());
        }
        return response;
    }
}
