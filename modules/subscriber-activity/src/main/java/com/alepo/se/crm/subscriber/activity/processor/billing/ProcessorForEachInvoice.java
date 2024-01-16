/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ProcessorForEachInvoice allows the request processor object to perform invoice operations.
 */
@Component(service = RequestProcessorAbstract.class)
public class ProcessorForEachInvoice extends RequestProcessorAbstract
{

    /**
     * Instantiates a new processor for each invoice.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public ProcessorForEachInvoice() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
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
     * Creates the context and invokes provisioning transaction operations.
     * 
     * @param ctx the ctx
     * @return the delegate response
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws AlepoCustomException the alepo custom exception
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
     * Processes the invoice.
     * 
     * @param invoiceNo the invoice no
     * @return the list
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    protected List<ProvisioningTransaction> getProvisioningTransactions(String invoiceNo) throws SystemException, AlepoRollBackException
    {
        return ProvisioningTransactionLocalServiceUtil.getProvisioningTransactionsWithBillIndex(Long.parseLong(invoiceNo));
    }
}
