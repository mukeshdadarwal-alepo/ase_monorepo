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
 * The PinHistoryImpl class represents the implementation of the PIN history management
 * functionality. It extends the PinHistoryBaseImpl class to provide concrete
 * implementation for managing PIN history records. This class is typically used in the
 * context of user authentication systems where tracking of PIN usage and history is
 * required.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PinHistoryImpl extends PinHistoryBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.PinHistory} instead.
     */

    private static final Log log_ = LogFactoryUtil.getLog(PinHistoryImpl.class);
    private static final String dateTimeFormat = "yyyy-MM-dd HH:mm:ss.S";
    private static final int DAYS = 4;
    private static final int MONTHS = 5;


    /**
     * Constructor for PinHistoryImpl, initializes a new instance of the PinHistoryImpl
     * class. This constructor is typically used to create a new PinHistoryImpl object
     * before setting its properties.
     *
     * @AIGeneratedComment.
     */
    public PinHistoryImpl()
    {
    }


    /**
     * Calculates and returns the expiration date of a PIN for a given subscriber index.
     * The method uses the subscriberIndex to look up the associated PIN information and
     * determine the expiration date based on the PIN's creation date and validity period.
     *
     * @param subscriberIndex The unique index of the subscriber whose PIN expiry date is
     *            to be retrieved.
     * @return A String representing the expiration date of the subscriber's PIN.
     *
     * @AIGeneratedComment.
     */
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
