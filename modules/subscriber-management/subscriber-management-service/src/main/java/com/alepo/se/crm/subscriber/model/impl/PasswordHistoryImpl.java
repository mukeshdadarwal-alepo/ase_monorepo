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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;


/**
 * The extended model implementation for the PasswordHistory service. Represents a row in
 * the &quot;passwordhistory&quot; database table, with each column mapped to a property
 * of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.PasswordHistory</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class PasswordHistoryImpl extends PasswordHistoryBaseImpl
{

    private static final Log log_ = LogFactoryUtil.getLog(PasswordHistoryImpl.class);
    private static final String dateTimeFormat = "yyyy-MM-dd HH:mm:ss.S";
    private static final int DAYS = 4;
    private static final int MONTHS = 5;


    public PasswordHistoryImpl()
    {
    }


    public String enryptPassword(String password_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedPassword = algo.encrypt(password_);
            if (encryptedPassword != null && !encryptedPassword.equals(algo.getAlgoConstantString()))
            {
                return encryptedPassword;
            }
        }
        catch (Exception e)
        {
        }
        return null;
    }


    public String decryptPassword(String password_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(password_);
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public static String getPasswordExpiry(Long subscriberIndex)
    {
        int validity = 0;
        String expiryDate = null;
        try
        {
            List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
            if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
            {
                CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
                if (customerPasswordPolicy.getValidityUnit() == MONTHS)
                {
                    validity = customerPasswordPolicy.getValidity() * 30;
                }
                else if (customerPasswordPolicy.getValidityUnit() == DAYS)
                {
                    validity = customerPasswordPolicy.getValidity();
                }
            }
            List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                    .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(userPasswordHistoryList))
            {
                LocalDateTime updatedDate = userPasswordHistoryList.get(0).getUpdatedTimeStamp().toInstant().atZone(ZoneId.systemDefault())
                        .toLocalDateTime();
                LocalDateTime expiryDateTime = updatedDate.plusDays(validity);
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern(dateTimeFormat);
                expiryDate = expiryDateTime.format(dtf);
            }
        }
        catch (SystemException e)
        {
            log_.error("Error while fetching customer password history data :");
            log_.error(e);
        }
        return expiryDate;
    }
}
