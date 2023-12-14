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

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.model.UserAccumulateDays;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.UserAccumulateDaysLocalServiceBaseImpl;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the user accumulate days local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.UserAccumulateDaysLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDaysLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.UserAccumulateDays",
	service = AopService.class
)
public class UserAccumulateDaysLocalServiceImpl
	extends UserAccumulateDaysLocalServiceBaseImpl {

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.UserAccumulateDaysLocalService#
     * logSubscriberAccumulateDays(java.lang.Long, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String)
     */
    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            String bankName) throws SystemException, NoSuchBankTypesException, NoSuchOperationsEventException
    {
        UserAccumulateDays userAccumulateDay = createAccumulateObject(subscriberIndex, transactionType, durationOption, duration);
        userAccumulateDay.setBankName(bankName);
        userAccumulateDay.setBankCategory(BankTypesLocalServiceUtil.getBankType(bankName).getBankCategory());
        return addAndRefresh(subscriberIndex, userAccumulateDay);
    }


    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            List<Long> adjustServices, String serviceIndifers) throws SystemException
    {
        UserAccumulateDays userAccumulateDay = createAccumulateObject(subscriberIndex, transactionType, durationOption, duration);
        userAccumulateDay.setServiceIndices(adjustServices.toString());
        userAccumulateDay.setServiceIdentifier(serviceIndifers);
        return addAndRefresh(subscriberIndex, userAccumulateDay);
    }


    private UserAccumulateDays addAndRefresh(Long subscriberIndex, UserAccumulateDays userAccumulateDay) throws SystemException
    {
        userAccumulateDay.setOperationEventIndex(ContextHelperUtil.getOpereationIndex());
        UserAccumulateDaysLocalServiceUtil.addUserAccumulateDays(userAccumulateDay);
        try
        {
            return this.userAccumulateDaysPersistence.findByUserAccumulateDays(subscriberIndex.intValue(), ContextHelperUtil.getContextDate());
        }
        catch (NoSuchUserAccumulateDaysException e)
        {
            return userAccumulateDay;
        }
    }


    private UserAccumulateDays createAccumulateObject(Long subscriberIndex, String transactionType, String durationOption, String duration)
            throws SystemException
    {
        UserAccumulateDays userAccumulateDay = createUserAccumulateDays(CounterLocalServiceUtil.increment(UserAccumulateDays.class.getName()));
        userAccumulateDay.setUserIndex(subscriberIndex.intValue());
        userAccumulateDay.setAdjustedOnDate(ContextHelperUtil.getContextDate());
        userAccumulateDay.setTransactionType(Integer.parseInt(transactionType.equalsIgnoreCase("Credit") ? "1" : "2"));
        userAccumulateDay.setAdminUser(DelegateHandlerThreadLocal.getThreadObect().getContext().getUser().getScreenName());
        userAccumulateDay.setComments("Manual Time Posting");
        userAccumulateDay = setchangeTime(userAccumulateDay, transactionType, durationOption, duration);
        return userAccumulateDay;
    }


    /**
     * Sets the change time depending on duration of the user accumulated days, months or minutes.
     * 
     * @param userAccumulateDay the user accumulate day
     * @param transactionType the transaction type
     * @param durationOption the duration option
     * @param duration the duration
     * @return the user accumulate days
     */
    private UserAccumulateDays setchangeTime(UserAccumulateDays userAccumulateDay, String transactionType, String durationOption, String duration)
    {
        int timeTochange = 0;
        if (durationOption.equalsIgnoreCase("Days"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(timeTochange);
            userAccumulateDay.setMonths(0);
            userAccumulateDay.setMinutes(0);
        }
        else if (durationOption.equalsIgnoreCase("Months"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(0);
            userAccumulateDay.setMonths(timeTochange);
            userAccumulateDay.setMinutes(0);
        }
        else if (durationOption.equalsIgnoreCase("Minutes"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(0);
            userAccumulateDay.setMonths(0);
            userAccumulateDay.setMinutes(timeTochange);
        }
        return userAccumulateDay;
    }
}