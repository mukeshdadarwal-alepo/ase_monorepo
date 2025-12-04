package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.billing.service.base.ProvisioningTransactionLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningTransactionLocalServiceImpl class provides the local service
 * implementation for managing ProvisioningTransaction objects. It extends the
 * ProvisioningTransactionLocalServiceBaseImpl to utilize common functionality and defines
 * additional business logic specific to provisioning transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.ProvisioningTransaction", service = AopService.class)
public class ProvisioningTransactionLocalServiceImpl extends ProvisioningTransactionLocalServiceBaseImpl
{

    /**
     * Retrieves a list of ProvisioningTransaction objects associated with a given invoice
     * number. This method is used to fetch transactions that are linked to a specific
     * billing cycle.
     *
     * @param invoiceNo The invoice number used to identify the billing cycle.
     * @return A List of ProvisioningTransaction objects associated with the provided
     *         invoice number.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if there is a rollback condition encountered.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo) throws SystemException, AlepoRollBackException
    {
        List<ProvisioningTransaction> provisioningTransactions = provisioningTransactionPersistence.findByBillIndex(invoiceNo,
                CompanyThreadLocal.getCompanyId());
        if (provisioningTransactions.isEmpty())
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_FAILED_TO_FETCH_PROVISIONING_TRANSACTION, invoiceNo.toString());
        }
        provisioningTransactions = orderProvisiongTransctions(provisioningTransactions);
        return provisioningTransactions;
    }


    /**
     * Orders a list of ProvisioningTransaction objects according to a predefined set of
     * rules. The ordering logic is specific to the business requirements and is
     * implemented internally.
     *
     * @param provisioningTransactions The list of ProvisioningTransaction objects to be
     *            ordered.
     * @return A new List of ProvisioningTransaction objects, ordered according to the
     *         implemented logic.
     *
     * @AIGeneratedComment.
     */
    protected List<ProvisioningTransaction> orderProvisiongTransctions(List<ProvisioningTransaction> provisioningTransactions)
    {
        List<ProvisioningTransaction> cancelProvisioningTransactions = new ArrayList<ProvisioningTransaction>();
        List<ProvisioningTransaction> purchaseProvisioningTransactions = new ArrayList<ProvisioningTransaction>();
        List<ProvisioningTransaction> renewProvisioningTransactions = new ArrayList<ProvisioningTransaction>();
        for (ProvisioningTransaction provisioningTransaction : provisioningTransactions)
        {
            if (provisioningTransaction.getOperationName().equalsIgnoreCase("expireSubscriberService")
                    || provisioningTransaction.getOperationName().equalsIgnoreCase("cancelServiceEOP")
                    || provisioningTransaction.getOperationName().equalsIgnoreCase("cancelFixedValidityService"))
            {
                cancelProvisioningTransactions.add(provisioningTransaction);
            }
            else if (provisioningTransaction.getOperationName().equalsIgnoreCase("RenewSubscriberService"))
            {
                renewProvisioningTransactions.add(provisioningTransaction);
            }
            else
            {
                purchaseProvisioningTransactions.add(provisioningTransaction);
            }
        }
        cancelProvisioningTransactions.addAll(purchaseProvisioningTransactions);
        cancelProvisioningTransactions.addAll(renewProvisioningTransactions);
        return cancelProvisioningTransactions;
    }
}
