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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CustomerPasswordPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerPasswordPolicy
 * @generated
 */
public class CustomerPasswordPolicyWrapper extends BaseModelWrapper<CustomerPasswordPolicy>
        implements
            CustomerPasswordPolicy,
            ModelWrapper<CustomerPasswordPolicy>
{

    public CustomerPasswordPolicyWrapper(CustomerPasswordPolicy customerPasswordPolicy)
    {
        super(customerPasswordPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("policyIndex", getPolicyIndex());
        attributes.put("pattern", getPattern());
        attributes.put("uniquePasswordCount", getUniquePasswordCount());
        attributes.put("validity", getValidity());
        attributes.put("validityUnit", getValidityUnit());
        attributes.put("lockout", isLockout());
        attributes.put("retryAttempts", getRetryAttempts());
        attributes.put("lockoutDuration", getLockoutDuration());
        attributes.put("lockoutDurationUnit", getLockoutDurationUnit());
        attributes.put("notificationEnabled", isNotificationEnabled());
        attributes.put("notificationPeriod", getNotificationPeriod());
        attributes.put("notificationPeriodUnit", getNotificationPeriodUnit());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long policyIndex = (Long) attributes.get("policyIndex");
        if (policyIndex != null)
        {
            setPolicyIndex(policyIndex);
        }
        String pattern = (String) attributes.get("pattern");
        if (pattern != null)
        {
            setPattern(pattern);
        }
        Integer uniquePasswordCount = (Integer) attributes.get("uniquePasswordCount");
        if (uniquePasswordCount != null)
        {
            setUniquePasswordCount(uniquePasswordCount);
        }
        Integer validity = (Integer) attributes.get("validity");
        if (validity != null)
        {
            setValidity(validity);
        }
        Integer validityUnit = (Integer) attributes.get("validityUnit");
        if (validityUnit != null)
        {
            setValidityUnit(validityUnit);
        }
        Boolean lockout = (Boolean) attributes.get("lockout");
        if (lockout != null)
        {
            setLockout(lockout);
        }
        Integer retryAttempts = (Integer) attributes.get("retryAttempts");
        if (retryAttempts != null)
        {
            setRetryAttempts(retryAttempts);
        }
        Integer lockoutDuration = (Integer) attributes.get("lockoutDuration");
        if (lockoutDuration != null)
        {
            setLockoutDuration(lockoutDuration);
        }
        Integer lockoutDurationUnit = (Integer) attributes.get("lockoutDurationUnit");
        if (lockoutDurationUnit != null)
        {
            setLockoutDurationUnit(lockoutDurationUnit);
        }
        Boolean notificationEnabled = (Boolean) attributes.get("notificationEnabled");
        if (notificationEnabled != null)
        {
            setNotificationEnabled(notificationEnabled);
        }
        Integer notificationPeriod = (Integer) attributes.get("notificationPeriod");
        if (notificationPeriod != null)
        {
            setNotificationPeriod(notificationPeriod);
        }
        Integer notificationPeriodUnit = (Integer) attributes.get("notificationPeriodUnit");
        if (notificationPeriodUnit != null)
        {
            setNotificationPeriodUnit(notificationPeriodUnit);
        }
    }


    /**
     * Returns the company ID of this customer password policy.
     *
     * @return the company ID of this customer password policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the lockout of this customer password policy.
     *
     * @return the lockout of this customer password policy
     */
    @Override
    public boolean getLockout()
    {
        return model.getLockout();
    }


    /**
     * Returns the lockout duration of this customer password policy.
     *
     * @return the lockout duration of this customer password policy
     */
    @Override
    public int getLockoutDuration()
    {
        return model.getLockoutDuration();
    }


    /**
     * Returns the lockout duration unit of this customer password policy.
     *
     * @return the lockout duration unit of this customer password policy
     */
    @Override
    public int getLockoutDurationUnit()
    {
        return model.getLockoutDurationUnit();
    }


    /**
     * Returns the notification enabled of this customer password policy.
     *
     * @return the notification enabled of this customer password policy
     */
    @Override
    public boolean getNotificationEnabled()
    {
        return model.getNotificationEnabled();
    }


    /**
     * Returns the notification period of this customer password policy.
     *
     * @return the notification period of this customer password policy
     */
    @Override
    public int getNotificationPeriod()
    {
        return model.getNotificationPeriod();
    }


    /**
     * Returns the notification period unit of this customer password policy.
     *
     * @return the notification period unit of this customer password policy
     */
    @Override
    public int getNotificationPeriodUnit()
    {
        return model.getNotificationPeriodUnit();
    }


    /**
     * Returns the pattern of this customer password policy.
     *
     * @return the pattern of this customer password policy
     */
    @Override
    public String getPattern()
    {
        return model.getPattern();
    }


    /**
     * Returns the policy index of this customer password policy.
     *
     * @return the policy index of this customer password policy
     */
    @Override
    public long getPolicyIndex()
    {
        return model.getPolicyIndex();
    }


    /**
     * Returns the primary key of this customer password policy.
     *
     * @return the primary key of this customer password policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the retry attempts of this customer password policy.
     *
     * @return the retry attempts of this customer password policy
     */
    @Override
    public int getRetryAttempts()
    {
        return model.getRetryAttempts();
    }


    /**
     * Returns the unique password count of this customer password policy.
     *
     * @return the unique password count of this customer password policy
     */
    @Override
    public int getUniquePasswordCount()
    {
        return model.getUniquePasswordCount();
    }


    /**
     * Returns the validity of this customer password policy.
     *
     * @return the validity of this customer password policy
     */
    @Override
    public int getValidity()
    {
        return model.getValidity();
    }


    /**
     * Returns the validity unit of this customer password policy.
     *
     * @return the validity unit of this customer password policy
     */
    @Override
    public int getValidityUnit()
    {
        return model.getValidityUnit();
    }


    /**
     * Returns <code>true</code> if this customer password policy is lockout.
     *
     * @return <code>true</code> if this customer password policy is lockout;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isLockout()
    {
        return model.isLockout();
    }


    /**
     * Returns <code>true</code> if this customer password policy is notification enabled.
     *
     * @return <code>true</code> if this customer password policy is notification enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isNotificationEnabled()
    {
        return model.isNotificationEnabled();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this customer password policy.
     *
     * @param companyId the company ID of this customer password policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this customer password policy is lockout.
     *
     * @param lockout the lockout of this customer password policy
     */
    @Override
    public void setLockout(boolean lockout)
    {
        model.setLockout(lockout);
    }


    /**
     * Sets the lockout duration of this customer password policy.
     *
     * @param lockoutDuration the lockout duration of this customer password policy
     */
    @Override
    public void setLockoutDuration(int lockoutDuration)
    {
        model.setLockoutDuration(lockoutDuration);
    }


    /**
     * Sets the lockout duration unit of this customer password policy.
     *
     * @param lockoutDurationUnit the lockout duration unit of this customer password
     *            policy
     */
    @Override
    public void setLockoutDurationUnit(int lockoutDurationUnit)
    {
        model.setLockoutDurationUnit(lockoutDurationUnit);
    }


    /**
     * Sets whether this customer password policy is notification enabled.
     *
     * @param notificationEnabled the notification enabled of this customer password
     *            policy
     */
    @Override
    public void setNotificationEnabled(boolean notificationEnabled)
    {
        model.setNotificationEnabled(notificationEnabled);
    }


    /**
     * Sets the notification period of this customer password policy.
     *
     * @param notificationPeriod the notification period of this customer password policy
     */
    @Override
    public void setNotificationPeriod(int notificationPeriod)
    {
        model.setNotificationPeriod(notificationPeriod);
    }


    /**
     * Sets the notification period unit of this customer password policy.
     *
     * @param notificationPeriodUnit the notification period unit of this customer
     *            password policy
     */
    @Override
    public void setNotificationPeriodUnit(int notificationPeriodUnit)
    {
        model.setNotificationPeriodUnit(notificationPeriodUnit);
    }


    /**
     * Sets the pattern of this customer password policy.
     *
     * @param pattern the pattern of this customer password policy
     */
    @Override
    public void setPattern(String pattern)
    {
        model.setPattern(pattern);
    }


    /**
     * Sets the policy index of this customer password policy.
     *
     * @param policyIndex the policy index of this customer password policy
     */
    @Override
    public void setPolicyIndex(long policyIndex)
    {
        model.setPolicyIndex(policyIndex);
    }


    /**
     * Sets the primary key of this customer password policy.
     *
     * @param primaryKey the primary key of this customer password policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the retry attempts of this customer password policy.
     *
     * @param retryAttempts the retry attempts of this customer password policy
     */
    @Override
    public void setRetryAttempts(int retryAttempts)
    {
        model.setRetryAttempts(retryAttempts);
    }


    /**
     * Sets the unique password count of this customer password policy.
     *
     * @param uniquePasswordCount the unique password count of this customer password
     *            policy
     */
    @Override
    public void setUniquePasswordCount(int uniquePasswordCount)
    {
        model.setUniquePasswordCount(uniquePasswordCount);
    }


    /**
     * Sets the validity of this customer password policy.
     *
     * @param validity the validity of this customer password policy
     */
    @Override
    public void setValidity(int validity)
    {
        model.setValidity(validity);
    }


    /**
     * Sets the validity unit of this customer password policy.
     *
     * @param validityUnit the validity unit of this customer password policy
     */
    @Override
    public void setValidityUnit(int validityUnit)
    {
        model.setValidityUnit(validityUnit);
    }


    @Override
    protected CustomerPasswordPolicyWrapper wrap(CustomerPasswordPolicy customerPasswordPolicy)
    {
        return new CustomerPasswordPolicyWrapper(customerPasswordPolicy);
    }
}