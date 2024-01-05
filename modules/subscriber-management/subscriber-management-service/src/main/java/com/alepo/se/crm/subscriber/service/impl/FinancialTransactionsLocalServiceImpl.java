/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;
import com.alepo.se.crm.subscriber.service.base.FinancialTransactionsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the financial transactions local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactionsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.FinancialTransactions", service = AopService.class)
public class FinancialTransactionsLocalServiceImpl extends FinancialTransactionsLocalServiceBaseImpl
{

    public FinancialTransactions createFinancialTransactions(long financialTransactionIndex)
    {
        return financialTransactionsPersistence.create(financialTransactionIndex);
    }


    public void addFinancialTransactions(Date createDate, long operationEventIndex, double total, long transactionType, long subscriberIndex,
            String performBy, double balance, double totalInPreferredCurrency, String remark, long referenceNumber)
            throws SystemException, NoSuchOperationsEventException
    {
        FinancialTransactions FinancialTransactions = createFinancialTransactions(
                CounterLocalServiceUtil.increment(FinancialTransactions.class.getName()));
        FinancialTransactions.setCreateDate(createDate);
        FinancialTransactions.setOperationEventIndex(operationEventIndex);
        FinancialTransactions.setTotal(total);
        FinancialTransactions.setTransType(transactionType);
        FinancialTransactions.setSubscriberIndex(subscriberIndex);
        FinancialTransactions.setPerformedBy(performBy);
        FinancialTransactions.setBalance(balance);
        FinancialTransactions.setTotalInPreferredCurrency(totalInPreferredCurrency);
        FinancialTransactions.setRemark(remark);
        FinancialTransactions.setReference(referenceNumber);
        FinancialTransactions.setIsActive(true);
        FinancialTransactions.setLastUpdateDate(new Date());
        super.addFinancialTransactions(FinancialTransactions);
    }
}