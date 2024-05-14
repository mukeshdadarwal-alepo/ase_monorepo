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

import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PinHistoryLocalServiceUtil;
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
 * The extended model implementation for the PinHistory service. Represents a row in the
 * &quot;pinhistory&quot; database table, with each column mapped to a property of this
 * class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.PinHistory</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class PinHistoryImpl extends PinHistoryBaseImpl
{

    private static final Log log_ = LogFactoryUtil.getLog(PinHistoryImpl.class);
    private static final String dateTimeFormat = "yyyy-MM-dd HH:mm:ss.S";
    private static final int DAYS = 4;
    private static final int MONTHS = 5;


    public PinHistoryImpl()
    {
    }


    public static String getPinExpiry(Long subscriberIndex)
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
            List<PinHistory> userPinHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                    .sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(userPinHistoryList))
            {
                LocalDateTime updatedDate = userPinHistoryList.get(0).getUpdatedTimeStamp().toInstant().atZone(ZoneId.systemDefault())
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
