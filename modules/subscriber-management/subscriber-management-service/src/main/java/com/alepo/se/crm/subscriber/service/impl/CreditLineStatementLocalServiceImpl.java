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

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.CreditLineStatementLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the credit line statement local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.CreditLineStatementLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.CreditLineStatement", service = AopService.class)
public class CreditLineStatementLocalServiceImpl extends CreditLineStatementLocalServiceBaseImpl
{

    public CreditLineStatement addCreditLineStatement(BankInstances subscriberBank, Date expiryDate, double creditLine, double charge,
            long transactionID) throws SystemException
    {
        String transactionId = String.valueOf(transactionID);
        CreditLineStatement creditLineStatement = createCreditLineStatement(CounterLocalServiceUtil.increment(CreditLineStatement.class.getName()));
        creditLineStatement.setPerformedBy(ContextHelperUtil.getActor());
        creditLineStatement.setTransactionDate(ContextHelperUtil.getContextDate());
        creditLineStatement.setExpiryDate(expiryDate);
        creditLineStatement.setCreditLine(creditLine);
        creditLineStatement.setCharge(charge);
        creditLineStatement.setTransactionID(transactionId);
        creditLineStatement.setReset(false);
        creditLineStatement.setSubscriberIndex(Long.parseLong(subscriberBank.getCrmSystemId()));
        creditLineStatement.setBankInstanceIndex(subscriberBank.getBankInstanceIndex());
        return CreditLineStatementLocalServiceUtil.addCreditLineStatement(creditLineStatement);
    }


    public void isActiveCreditLineExist(long subscriberIndex) throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("GETACTIVECREDITLINE");
        query = query.replace("@USERINDEX@", String.valueOf(subscriberIndex));
        Date date = ContextHelperUtil.getContextDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
        query = query.replace("@APPLICATION_DATE@", dbDate);
        List<Object> listOfActiveCreditLine = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        if (!listOfActiveCreditLine.isEmpty())
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_CREDIT_LINE);
        }
    }


    public List<Object> getActiveCreditLines(long subscriberIndex) throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("GETACTIVECREDITLINE");
        query = query.replace("@USERINDEX@", String.valueOf(subscriberIndex));
        Date date = ContextHelperUtil.getContextDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
        query = query.replace("@APPLICATION_DATE@", dbDate);
        List<Object> listOfActiveCreditLine = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        if (!listOfActiveCreditLine.isEmpty() && listOfActiveCreditLine.size() > 1)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_MULTIPLE_CREDIT_LINE);
        }
        return listOfActiveCreditLine;
    }


    /**
     * Return Non-recovered creditLineStatement for subscriber
     * 
     * @param subscriberIndex
     * @param isRecovered
     * @return CreditLineStatement
     * @throws SystemException
     */
    public CreditLineStatement getUnrecoveredCreditLine(long subscriberIndex, boolean isRecovered) throws SystemException, AlepoRollBackException
    {
        /* CreditLine will be fetched irrespective of CreditLineexpirydate */
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    public CreditLineStatement getNotExpiredRecoveredCreditLine(long subscriberIndex, boolean isRecovered, Date expiryDate)
            throws SystemException, AlepoRollBackException
    {
        /* CreditLine will be fetched irrespective of CreditLineexpirydate */
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered))
                .add(PropertyFactoryUtil.forName("expiryDate").gt(expiryDate));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    public CreditLineStatement getSubscribersCreditLineByTransactionId(long subscriberIndex, boolean isRecovered, String transactionId)
            throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered))
                .add(PropertyFactoryUtil.forName("transactionID").eq(transactionId));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    public void resetCreditLine(CreditLineStatement creditLine, String resetBy) throws PortalException, SystemException
    {
        creditLine.setReset(true);
        creditLine.setResetBy((resetBy.equalsIgnoreCase("") ? ContextHelperUtil.getActor() : resetBy));
        CreditLineStatementLocalServiceUtil.updateCreditLineStatement(creditLine);
    }


    /**
     * Return active creditLineStatement for subscriber bank
     * 
     * @param bankInstanceIndex
     * @return
     * @throws SystemException
     */
    public CreditLineStatement getCreditLine(long bankInstanceIndex) throws SystemException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(bankInstanceIndex))
                .add(PropertyFactoryUtil.forName("expiryDate").ge(new Date()));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }
}