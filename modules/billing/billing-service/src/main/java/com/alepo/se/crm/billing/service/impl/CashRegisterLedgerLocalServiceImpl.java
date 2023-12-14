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
package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.model.CashRegisterLedger;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalServiceUtil;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.CashRegisterLedgerLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the cash register ledger local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.billing.service.CashRegisterLedgerLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedgerLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.CashRegisterLedger", service = AopService.class)
public class CashRegisterLedgerLocalServiceImpl extends CashRegisterLedgerLocalServiceBaseImpl
{

    public void logCashRegisterLedger(Long cashRegisterIndex, double amount, String transactionType, String remarks, String adjustmentType,
            String screenName, String operation, Integer reference, int paymentMethod, String number, double changeReturn)
            throws SystemException, PortalException
    {
        CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
        CashRegisterLedger cashRegisterLedger = CashRegisterLedgerLocalServiceUtil
                .createCashRegisterLedger(CounterLocalServiceUtil.increment(CashRegisterLedger.class.getName()));
        cashRegisterLedger.setCashRegisterIndex(cashRegister.getPrimaryKey());
        cashRegisterLedger.setBalance(cashRegister.getCurrentBalance());
        cashRegisterLedger.setTransactionBy(screenName);
        cashRegisterLedger.setTransactionDate(new Date());
        cashRegisterLedger.setTransactionType(transactionType);
        cashRegisterLedger.setTransactionValue(amount);
        cashRegisterLedger.setRemarks(remarks);
        cashRegisterLedger.setAdjustmentType(adjustmentType);
        cashRegisterLedger.setOperation(operation);
        cashRegisterLedger.setReference(reference);
        cashRegisterLedger.setPaymentMethod(paymentMethod);
        cashRegisterLedger.setNumber(number);
        cashRegisterLedger.setChangeReturned(changeReturn);
        CashRegisterLedgerLocalServiceUtil.addCashRegisterLedger(cashRegisterLedger);
    }
}
