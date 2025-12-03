package com.alepo.se.crm.subscriber.activity.processor.service.delete;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * Represents the process of canceling each service in a delete operation.
 *
 * This class extends RequestProcessorAbstract to provide a concrete implementation for
 * canceling services. It is used when a delete operation is requested, ensuring that each
 * associated service is properly terminated.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelEachServiceInDelete extends RequestProcessorAbstract
{

    /**
     * Constructor for CancelEachServiceInDelete. Initializes the object and may throw an
     * AlepoCustomException if an error occurs during initialization. This could be
     * related to issues with system configuration or resource allocation that are
     * critical for the operation of this object.
     *
     * @throws AlepoCustomException if there is an initialization error.
     *
     * @AIGeneratedComment.
     */
    public CancelEachServiceInDelete() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is responsible
     * for handling the business logic associated with the request contained in the
     * DelegateContext. It performs necessary actions and generates a DelegateResponse
     * that encapsulates the result of the request processing.
     *
     * @param ctx The context of the delegate request containing data and state needed for
     *            processing.
     * @return The processed response encapsulated in a DelegateResponse object.
     *
     * @AIGeneratedComment.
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
            boolean isEsimService = servicesTransaction.isEsimService();
            ServiceFacade service = ServiceFacade.getInstance(ctx.getOperationCode());
            if (isEsimService)
            {
                service.validateEsimServiceCancellation(ctx, servicesTransaction);
            }
            // Cancel Service
            ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(servicesTransaction, (Subscriber) ctx.getValue(Subscriber.class.getName()),
                    serviceOptions, ctx.getDateStamp());
            //
            if (isEsimService)
            {
                service.handleEsimPostCancellation(ctx, servicesTransaction);
            }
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
