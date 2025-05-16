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
 * This class is a wrapper for {@link PasswordHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PasswordHistory
 * @generated
 */
public class PasswordHistoryWrapper extends BaseModelWrapper<PasswordHistory> implements ModelWrapper<PasswordHistory>, PasswordHistory
{

    public PasswordHistoryWrapper(PasswordHistory passwordHistory)
    {
        super(passwordHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("passwordHistoryIndex", getPasswordHistoryIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("password", getPassword());
        attributes.put("updatedTimeStamp", getUpdatedTimeStamp());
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
        Long passwordHistoryIndex = (Long) attributes.get("passwordHistoryIndex");
        if (passwordHistoryIndex != null)
        {
            setPasswordHistoryIndex(passwordHistoryIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String password = (String) attributes.get("password");
        if (password != null)
        {
            setPassword(password);
        }
        Date updatedTimeStamp = (Date) attributes.get("updatedTimeStamp");
        if (updatedTimeStamp != null)
        {
            setUpdatedTimeStamp(updatedTimeStamp);
        }
    }


    /**
     * Decrypts the provided encrypted password and returns the plaintext version. This
     * method uses the system's decryption algorithm configured for password security to
     * convert an encrypted password back into its original plaintext form.
     *
     * @param password_ The encrypted password to be decrypted.
     * @return The decrypted plaintext password. @AIGeneratedComment.
     */
    @Override
    public String decryptPassword(String password_)
    {
        return model.decryptPassword(password_);
    }


    /**
     * Encrypts the provided plaintext password and returns the encrypted version. This
     * method uses the system's encryption algorithm configured for password security to
     * convert a plaintext password into a secure, encrypted form.
     *
     * @param password_ The plaintext password to be encrypted.
     * @return The encrypted password. @AIGeneratedComment.
     */
    @Override
    public String enryptPassword(String password_)
    {
        return model.enryptPassword(password_);
    }


    /**
     * Returns the company ID of this password history.
     *
     * @return the company ID of this password history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the password of this password history.
     *
     * @return the password of this password history
     */
    @Override
    public String getPassword()
    {
        return model.getPassword();
    }


    /**
     * Returns the password history index of this password history.
     *
     * @return the password history index of this password history
     */
    @Override
    public long getPasswordHistoryIndex()
    {
        return model.getPasswordHistoryIndex();
    }


    /**
     * Returns the primary key of this password history.
     *
     * @return the primary key of this password history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this password history.
     *
     * @return the subscriber index of this password history
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the updated time stamp of this password history.
     *
     * @return the updated time stamp of this password history
     */
    @Override
    public Date getUpdatedTimeStamp()
    {
        return model.getUpdatedTimeStamp();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this password history.
     *
     * @param companyId the company ID of this password history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the password of this password history.
     *
     * @param password the password of this password history
     */
    @Override
    public void setPassword(String password)
    {
        model.setPassword(password);
    }


    /**
     * Sets the password history index of this password history.
     *
     * @param passwordHistoryIndex the password history index of this password history
     */
    @Override
    public void setPasswordHistoryIndex(long passwordHistoryIndex)
    {
        model.setPasswordHistoryIndex(passwordHistoryIndex);
    }


    /**
     * Sets the primary key of this password history.
     *
     * @param primaryKey the primary key of this password history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this password history.
     *
     * @param subscriberIndex the subscriber index of this password history
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the updated time stamp of this password history.
     *
     * @param updatedTimeStamp the updated time stamp of this password history
     */
    @Override
    public void setUpdatedTimeStamp(Date updatedTimeStamp)
    {
        model.setUpdatedTimeStamp(updatedTimeStamp);
    }


    @Override
    protected PasswordHistoryWrapper wrap(PasswordHistory passwordHistory)
    {
        return new PasswordHistoryWrapper(passwordHistory);
    }
}