package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;


/**
 * Implements the password history logic specific to the system. This class extends
 * PasswordHistoryBaseImpl to provide concrete implementations of password history
 * management, including tracking password changes, enforcing password history policies,
 * and other related functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PasswordHistoryImpl extends PasswordHistoryBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.PasswordHistory} instead.
     */

    private static final Log log_ = LogFactoryUtil.getLog(PasswordHistoryImpl.class);
    private static final String dateTimeFormat = "yyyy-MM-dd HH:mm:ss.S";
    private static final int DAYS = 4;
    private static final int MONTHS = 5;


    /**
     * Constructor for PasswordHistoryImpl. Initializes a new instance of the
     * PasswordHistoryImpl class, setting up any necessary internal structures or initial
     * state.
     *
     * @AIGeneratedComment.
     */
    public PasswordHistoryImpl()
    {
    }


    /**
     * Encrypts the provided plaintext password and returns the encrypted version. This
     * method uses the system's encryption algorithm configured for password security to
     * convert a plaintext password into a secure, encrypted form.
     *
     * @param password_ The plaintext password to be encrypted.
     * @return The encrypted password.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Decrypts the provided encrypted password and returns the plaintext version. This
     * method uses the system's decryption algorithm configured for password security to
     * convert an encrypted password back into its original plaintext form.
     *
     * @param password_ The encrypted password to be decrypted.
     * @return The decrypted plaintext password.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the password expiry date for a given subscriber index. This method takes
     * the subscriber's index and computes the date on which the subscriber's password is
     * set to expire. The expiration logic is based on predefined system settings or
     * policies.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the password
     *            expiry date is to be calculated.
     * @return A String representing the calculated password expiry date.
     *
     * @AIGeneratedComment.
     */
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
            PasswordHistory userPasswordHistory = getLatestPasswordHistory(subscriberIndex);
            log_.info("latest Password History Index : " + userPasswordHistory.getPasswordHistoryIndex());
            if (userPasswordHistory != null)
            {
                LocalDateTime updatedDate = userPasswordHistory.getUpdatedTimeStamp().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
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


    /**
     * Alternative method that returns the latest PasswordHistory object instead of just
     * the expiry date Useful when you need more information from the password history
     * record
     * 
     * @param subscriberIndex The subscriber index to search for
     * @return The latest PasswordHistory object, or null if none found
     */
    private static PasswordHistory getLatestPasswordHistory(long subscriberIndex)
    {
        try
        {
            DynamicQuery dynamicQuery = PasswordHistoryLocalServiceUtil.dynamicQuery();
            dynamicQuery.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
            dynamicQuery.add(PropertyFactoryUtil.forName("companyId").eq(CompanyThreadLocal.getCompanyId()));
            dynamicQuery.addOrder(OrderFactoryUtil.desc("updatedTimeStamp"));
            dynamicQuery.setLimit(0, 1);
            List<PasswordHistory> latestPasswordHistoryList = PasswordHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (!CollectionUtils.isEmpty(latestPasswordHistoryList))
            {
                return latestPasswordHistoryList.get(0);
            }
        }
        catch (SystemException e)
        {
            log_.error("Error while fetching latest password history for subscriberIndex: " + subscriberIndex, e);
        }
        return null;
    }
}
