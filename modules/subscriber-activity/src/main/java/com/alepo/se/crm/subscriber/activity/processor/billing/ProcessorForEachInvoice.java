package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.billing.service.ProvisioningTransactionLocalServiceUtil;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.subscriber.activity.billing.helper.BatchBillingUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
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
 * The ProcessorForEachInvoice class extends RequestProcessorAbstract to provide
 * functionality for processing each invoice individually.
 *
 * This class is responsible for handling the business logic associated with invoice
 * processing, including fetching related transactions, provisioning services, and
 * handling exceptions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ProcessorForEachInvoice extends RequestProcessorAbstract
{

    /**
     * Constructor for ProcessorForEachInvoice. Initializes a new instance of the
     * processor for handling invoice-related operations.
     * 
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ProcessorForEachInvoice() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request within the delegate context. This method serves as an entry
     * point for processing a business request and typically orchestrates various tasks
     * such as validation, transaction processing, and response generation.
     * 
     * @param ctx The delegate context containing the request details and related data.
     * @return A DelegateResponse object that encapsulates the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response = processProvisioningTransactions(ctx);
            CanceledInventoriesThreadLocal.reset();
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
            CanceledInventoriesThreadLocal.reset();
        }
        catch (SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_PROCESS_INVOICE, e.getMessage());
            CanceledInventoriesThreadLocal.reset();
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(operation, e);
            CanceledInventoriesThreadLocal.reset();
        }
        return response;
    }


    /**
     * Processes the provisioning transactions within the given delegate context. This
     * method handles the logic for processing each transaction, applying business rules,
     * and updating system state.
     * 
     * @param ctx The delegate context containing the transactions and environmental data.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    protected DelegateResponse processProvisioningTransactions(DelegateContext ctx)
            throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        String invoiceNo = (String) ctx.getValue("invoiceNo");
        logger_.debug(" Invoice Number to process::" + invoiceNo);
        String billingDate = (String) ctx.getValue("BillingDate");
        logger_.debug("billing Date " + billingDate);
        List<ProvisioningTransaction> provisioningTransactions = getProvisioningTransactions(invoiceNo);
        for (ProvisioningTransaction provisioningTransaction : provisioningTransactions)
        {
            DelegateResponse delegateResponse = BatchBillingUtil.invokeOperation(provisioningTransaction, billingDate);
            if (delegateResponse.getStatusCode() != 0)
            {
                return delegateResponse;
            }
        }
        try
        {
            if (!provisioningTransactions.isEmpty() && provisioningTransactions.get(0) != null)
            {
                ctx.setValue("billIndex", invoiceNo);
                ctx.setValue(Subscriber.class.getName(),
                        SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(provisioningTransactions.get(0).getSubscriberIndex() + "")));
            }
        }
        catch (PortalException e)
        {
            logger_.warn(e);
        }
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Retrieves a list of provisioning transactions associated with a given invoice
     * number. This method is used to fetch all the transactions that need to be
     * provisioned for a particular invoice.
     * 
     * @param invoiceNo The invoice number for which the provisioning transactions are to
     *            be retrieved.
     * @return A list of ProvisioningTransaction objects.
     * @throws SystemException If a system error occurs during the retrieval process.
     * @throws AlepoRollBackException If a transactional rollback is required due to an
     *             error.
     *
     * @AIGeneratedComment.
     */
    protected List<ProvisioningTransaction> getProvisioningTransactions(String invoiceNo) throws SystemException, AlepoRollBackException
    {
        return ProvisioningTransactionLocalServiceUtil.getProvisioningTransactionsWithBillIndex(Long.parseLong(invoiceNo));
    }
}
