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
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.model.impl.UserBankLogImpl;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.UserBankLogLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the user bank log local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.UserBankLogLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLogLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.UserBankLog", service = AopService.class)
public class UserBankLogLocalServiceImpl extends UserBankLogLocalServiceBaseImpl
{

    /**
     * Adds the bank log to the user account.
     * 
     * @param userIndex the user index
     * @param balance the balance
     * @param bankTypeIndex the bank type index
     * @throws SystemException the system exception
     * @throws NoSuchOperationsEventException the no such operations event exception
     */
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setRemark(remark);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    public void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    /**
     * Calculates transaction type i.e 1(credit) and 2(debit).
     * 
     * @param transactionType
     * @return
     */
    private int calcualteType(String transactionType)
    {
        if (transactionType.equalsIgnoreCase("credit"))
        {
            return 1;
        }
        else
        {
            return 2;
        }
    }


    /**
     * Returns the list of audit bank log for a subscriber.
     * 
     * @param subcriber the subcriber
     * @return the audit bank list of subscriber
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<UserBankLog> getAuditBankListOfSubscriber(Subscriber subcriber)
    {
        String queryFetchBankLog = "SELECT USERBANKLOG.* FROM USERBANKLOG WHERE USERINDEX= " + subcriber.getSubscriberIndex();
        List userBankLogList = new ArrayList(0);
        Map<String, Class<?>> UserBankMap = new HashMap<String, Class<?>>();
        UserBankMap.put("USERBANKLOG", UserBankLogImpl.class);
        try
        {
            userBankLogList = CustomQueryLocalServiceUtil.queryResultSet(queryFetchBankLog, null, UserBankMap, null, 0, 9999);
        }
        catch (SystemException e)
        {
        }
        List<UserBankLog> userBankList = (List) userBankLogList;
        return userBankList;
    }
}