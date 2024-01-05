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

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.CreditTransferHistory;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.CreditTransferHistoryLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the credit transfer history local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistoryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.CreditTransferHistory", service = AopService.class)
public class CreditTransferHistoryLocalServiceImpl extends CreditTransferHistoryLocalServiceBaseImpl
{

    protected final static Log logger = LogFactoryUtil.getLog(CreditTransferHistoryLocalServiceImpl.class.getName());


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.CreditTransferHistoryLocalService#
     * createTransferHistory(long, long, long, double, java.lang.String)
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments) throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance) throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        creditTransferHistory.setTransferFee(transferFee);
        creditTransferHistory.setDataAllowance(dataAllowance);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance, String gifterSubscriptionIdentifier, String gifteeSubscriptionIdentifier)
            throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        creditTransferHistory.setTransferFee(transferFee);
        creditTransferHistory.setDataAllowance(dataAllowance);
        creditTransferHistory.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        creditTransferHistory.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    public double getTotalBalanceTransferredToday(long sourceSubIndex, long bankTypeIndex) throws SystemException
    {
        String query = "select sum(BALANCETRANSFERRED) from credittransferhistory where SOURCESUBSCRIBERINDEX =" + sourceSubIndex
                + " and BANKTYPEINDEX=" + bankTypeIndex + " and cast(TRANSACTIONDATE as date)  = cast(now() as date)";
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null)
        {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }
    
    public double getTotalBalanceTransferredThisMonth(long sourceSubIndex, long bankTypeIndex, String startDate,
            String endDate) throws SystemException {
        String query = "select sum(BALANCETRANSFERRED) from credittransferhistory where SOURCESUBSCRIBERINDEX ="
                + sourceSubIndex + " and BANKTYPEINDEX=" + bankTypeIndex
                + " and (cast(TRANSACTIONDATE as date) between '" + startDate + "' and '" + endDate + "')";
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null) {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }
    
    public double getTotalBalanceTransferredThisBillingCycle(long sourceSubIndex, long bankTypeIndex, String startDate,
            String endDate) throws SystemException {
        String query = "select sum(BALANCETRANSFERRED) from credittransferhistory where SOURCESUBSCRIBERINDEX ="
                + sourceSubIndex + " and BANKTYPEINDEX=" + bankTypeIndex
                + " and (cast(TRANSACTIONDATE as date) between '" + startDate + "' and '" + endDate + "')";
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null) {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }
}