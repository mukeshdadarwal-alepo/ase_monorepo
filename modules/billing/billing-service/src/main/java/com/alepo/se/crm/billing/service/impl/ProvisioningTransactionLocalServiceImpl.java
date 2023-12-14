/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.billing.service.base.ProvisioningTransactionLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the provisioning transaction local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.ProvisioningTransactionLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.ProvisioningTransaction",
	service = AopService.class
)
public class ProvisioningTransactionLocalServiceImpl
	extends ProvisioningTransactionLocalServiceBaseImpl {

    /**
     * Returns the list of provisioning transaction from provisioning transaction table on the basis of an invoice Number. Returns null if no provisioning
     * transactions exist against the invoice number.
     * 
     * @param invoiceNo the invoice no
     * @return the provisioning transactions with bill index
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public List<ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo) throws SystemException, AlepoRollBackException
    {
        List<ProvisioningTransaction> provisioningTransactions = provisioningTransactionPersistence.findByBillIndex(invoiceNo);
        if (provisioningTransactions.isEmpty())
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_FAILED_TO_FETCH_PROVISIONING_TRANSACTION, invoiceNo.toString());
        }
        provisioningTransactions = orderProvisiongTransctions(provisioningTransactions);
        return provisioningTransactions;
    }


    /**
     * Orders the provisioning transactions such that the cancel or expire requests are processed first.
     * 
     * @param provisioningTransactions
     * @return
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