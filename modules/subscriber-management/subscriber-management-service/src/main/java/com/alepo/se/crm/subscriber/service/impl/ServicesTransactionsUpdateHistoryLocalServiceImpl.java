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

import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.ServicesTransactionsUpdateHistoryLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the services transactions update history local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory", service = AopService.class)
public class ServicesTransactionsUpdateHistoryLocalServiceImpl extends ServicesTransactionsUpdateHistoryLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsUpdateHistoryLocalServiceImpl.class);


    @Override
    public ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
            throws SystemException
    {
        ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory = super.addServicesTransactionsUpdateHistory(
                servicesTransactionsUpdateHistory);
        return getTransactionHistoryFromDB(addServicesTransactionsUpdateHistory);
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory)
            throws SystemException
    {
        DynamicQuery query = ServicesTransactionsUpdateHistoryLocalServiceUtil.dynamicQuery();
        query.add(RestrictionsFactoryUtil.eq("serviceTransactionIndex", addServicesTransactionsUpdateHistory.getServiceTransactionIndex()));
        query.addOrder(OrderFactoryUtil.desc("historyIndex"));
        List results = dynamicQuery(query, 0, 1);
        return ((List<ServicesTransactionsUpdateHistory>) results).get(0);
    }


    public ServicesTransactions createServicesTransactionsUpdateHistory(ServicesTransactions transaction)
    {
        try
        {
            logger.info("Creating history for servicesTransaction index before updating " + transaction.getServiceTransactionIndex());
            long historyIndex = CounterLocalServiceUtil.increment(ServicesTransactionsUpdateHistory.class.getName());
            ServicesTransactionsUpdateHistory historyObj = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .createServicesTransactionsUpdateHistory(historyIndex);
            historyObj.setServiceOptionIndex(transaction.getServiceOptionIndex());
            historyObj.setServiceIndex(transaction.getServiceIndex());
            UIHelper.copyBean(historyObj, transaction, new String[]{});
            historyObj.setPrimaryKey(historyIndex);
            ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .addServicesTransactionsUpdateHistory(historyObj);
            transaction.setLastHistoryIndex(addServicesTransactionsUpdateHistory.getHistoryIndex());
            return transaction;
        }
        catch (SystemException sception)
        {
            LogFactoryUtil.getLog(ServicesTransactionsUpdateHistory.class).debug(sception);
        }
        return transaction;
    }
}