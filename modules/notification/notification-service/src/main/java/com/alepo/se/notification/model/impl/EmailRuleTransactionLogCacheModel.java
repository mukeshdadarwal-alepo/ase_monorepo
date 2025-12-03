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
package com.alepo.se.notification.model.impl;

import com.alepo.se.notification.model.EmailRuleTransactionLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing EmailRuleTransactionLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EmailRuleTransactionLogCacheModel implements CacheModel<EmailRuleTransactionLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EmailRuleTransactionLogCacheModel))
        {
            return false;
        }
        EmailRuleTransactionLogCacheModel emailRuleTransactionLogCacheModel = (EmailRuleTransactionLogCacheModel) object;
        if (emailRuleTransactionLogIndex == emailRuleTransactionLogCacheModel.emailRuleTransactionLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, emailRuleTransactionLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", emailRuleTransactionLogIndex=");
        sb.append(emailRuleTransactionLogIndex);
        sb.append(", emailRuleLogIndex=");
        sb.append(emailRuleLogIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", emailEvent=");
        sb.append(emailEvent);
        sb.append(", smsEvent=");
        sb.append(smsEvent);
        sb.append(", failureReason=");
        sb.append(failureReason);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EmailRuleTransactionLog toEntityModel()
    {
        EmailRuleTransactionLogImpl emailRuleTransactionLogImpl = new EmailRuleTransactionLogImpl();
        emailRuleTransactionLogImpl.setCompanyId(companyId);
        emailRuleTransactionLogImpl.setEmailRuleTransactionLogIndex(emailRuleTransactionLogIndex);
        emailRuleTransactionLogImpl.setEmailRuleLogIndex(emailRuleLogIndex);
        if (userIndex == null)
        {
            emailRuleTransactionLogImpl.setUserIndex("");
        }
        else
        {
            emailRuleTransactionLogImpl.setUserIndex(userIndex);
        }
        if (emailEvent == null)
        {
            emailRuleTransactionLogImpl.setEmailEvent("");
        }
        else
        {
            emailRuleTransactionLogImpl.setEmailEvent(emailEvent);
        }
        if (smsEvent == null)
        {
            emailRuleTransactionLogImpl.setSmsEvent("");
        }
        else
        {
            emailRuleTransactionLogImpl.setSmsEvent(smsEvent);
        }
        if (failureReason == null)
        {
            emailRuleTransactionLogImpl.setFailureReason("");
        }
        else
        {
            emailRuleTransactionLogImpl.setFailureReason(failureReason);
        }
        emailRuleTransactionLogImpl.resetOriginalValues();
        return emailRuleTransactionLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        emailRuleTransactionLogIndex = objectInput.readLong();
        emailRuleLogIndex = objectInput.readLong();
        userIndex = objectInput.readUTF();
        emailEvent = objectInput.readUTF();
        smsEvent = objectInput.readUTF();
        failureReason = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(emailRuleTransactionLogIndex);
        objectOutput.writeLong(emailRuleLogIndex);
        if (userIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userIndex);
        }
        if (emailEvent == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(emailEvent);
        }
        if (smsEvent == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(smsEvent);
        }
        if (failureReason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(failureReason);
        }
    }

    public long companyId;
    public long emailRuleTransactionLogIndex;
    public long emailRuleLogIndex;
    public String userIndex;
    public String emailEvent;
    public String smsEvent;
    public String failureReason;
}