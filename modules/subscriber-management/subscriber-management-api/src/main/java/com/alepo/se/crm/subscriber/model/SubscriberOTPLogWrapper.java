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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberOTPLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLog
 * @generated
 */
public class SubscriberOTPLogWrapper extends BaseModelWrapper<SubscriberOTPLog> implements ModelWrapper<SubscriberOTPLog>, SubscriberOTPLog
{

    public SubscriberOTPLogWrapper(SubscriberOTPLog subscriberOTPLog)
    {
        super(subscriberOTPLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("logIndex", getLogIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("emailOrMobile", getEmailOrMobile());
        attributes.put("eventDate", getEventDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("resendAttempts", getResendAttempts());
        attributes.put("invalidAttempts", getInvalidAttempts());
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
        Long logIndex = (Long) attributes.get("logIndex");
        if (logIndex != null)
        {
            setLogIndex(logIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String emailOrMobile = (String) attributes.get("emailOrMobile");
        if (emailOrMobile != null)
        {
            setEmailOrMobile(emailOrMobile);
        }
        Date eventDate = (Date) attributes.get("eventDate");
        if (eventDate != null)
        {
            setEventDate(eventDate);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        Integer resendAttempts = (Integer) attributes.get("resendAttempts");
        if (resendAttempts != null)
        {
            setResendAttempts(resendAttempts);
        }
        Integer invalidAttempts = (Integer) attributes.get("invalidAttempts");
        if (invalidAttempts != null)
        {
            setInvalidAttempts(invalidAttempts);
        }
    }


    /**
     * Returns the company ID of this subscriber otp log.
     *
     * @return the company ID of this subscriber otp log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the email or mobile of this subscriber otp log.
     *
     * @return the email or mobile of this subscriber otp log
     */
    @Override
    public String getEmailOrMobile()
    {
        return model.getEmailOrMobile();
    }


    /**
     * Returns the event date of this subscriber otp log.
     *
     * @return the event date of this subscriber otp log
     */
    @Override
    public Date getEventDate()
    {
        return model.getEventDate();
    }


    /**
     * Returns the expiry date of this subscriber otp log.
     *
     * @return the expiry date of this subscriber otp log
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the invalid attempts of this subscriber otp log.
     *
     * @return the invalid attempts of this subscriber otp log
     */
    @Override
    public int getInvalidAttempts()
    {
        return model.getInvalidAttempts();
    }


    /**
     * Returns the log index of this subscriber otp log.
     *
     * @return the log index of this subscriber otp log
     */
    @Override
    public long getLogIndex()
    {
        return model.getLogIndex();
    }


    /**
     * Returns the primary key of this subscriber otp log.
     *
     * @return the primary key of this subscriber otp log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the resend attempts of this subscriber otp log.
     *
     * @return the resend attempts of this subscriber otp log
     */
    @Override
    public int getResendAttempts()
    {
        return model.getResendAttempts();
    }


    /**
     * Returns the subscriber index of this subscriber otp log.
     *
     * @return the subscriber index of this subscriber otp log
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscriber otp log.
     *
     * @param companyId the company ID of this subscriber otp log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the email or mobile of this subscriber otp log.
     *
     * @param emailOrMobile the email or mobile of this subscriber otp log
     */
    @Override
    public void setEmailOrMobile(String emailOrMobile)
    {
        model.setEmailOrMobile(emailOrMobile);
    }


    /**
     * Sets the event date of this subscriber otp log.
     *
     * @param eventDate the event date of this subscriber otp log
     */
    @Override
    public void setEventDate(Date eventDate)
    {
        model.setEventDate(eventDate);
    }


    /**
     * Sets the expiry date of this subscriber otp log.
     *
     * @param expiryDate the expiry date of this subscriber otp log
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the invalid attempts of this subscriber otp log.
     *
     * @param invalidAttempts the invalid attempts of this subscriber otp log
     */
    @Override
    public void setInvalidAttempts(int invalidAttempts)
    {
        model.setInvalidAttempts(invalidAttempts);
    }


    /**
     * Sets the log index of this subscriber otp log.
     *
     * @param logIndex the log index of this subscriber otp log
     */
    @Override
    public void setLogIndex(long logIndex)
    {
        model.setLogIndex(logIndex);
    }


    /**
     * Sets the primary key of this subscriber otp log.
     *
     * @param primaryKey the primary key of this subscriber otp log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the resend attempts of this subscriber otp log.
     *
     * @param resendAttempts the resend attempts of this subscriber otp log
     */
    @Override
    public void setResendAttempts(int resendAttempts)
    {
        model.setResendAttempts(resendAttempts);
    }


    /**
     * Sets the subscriber index of this subscriber otp log.
     *
     * @param subscriberIndex the subscriber index of this subscriber otp log
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected SubscriberOTPLogWrapper wrap(SubscriberOTPLog subscriberOTPLog)
    {
        return new SubscriberOTPLogWrapper(subscriberOTPLog);
    }
}