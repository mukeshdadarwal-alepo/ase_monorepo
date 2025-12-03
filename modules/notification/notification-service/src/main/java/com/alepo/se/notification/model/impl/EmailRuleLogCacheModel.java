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

import com.alepo.se.notification.model.EmailRuleLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing EmailRuleLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EmailRuleLogCacheModel implements CacheModel<EmailRuleLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EmailRuleLogCacheModel))
        {
            return false;
        }
        EmailRuleLogCacheModel emailRuleLogCacheModel = (EmailRuleLogCacheModel) object;
        if (emailRuleLogIndex == emailRuleLogCacheModel.emailRuleLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, emailRuleLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", emailRuleLogIndex=");
        sb.append(emailRuleLogIndex);
        sb.append(", executionTime=");
        sb.append(executionTime);
        sb.append(", ruleName=");
        sb.append(ruleName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EmailRuleLog toEntityModel()
    {
        EmailRuleLogImpl emailRuleLogImpl = new EmailRuleLogImpl();
        emailRuleLogImpl.setCompanyId(companyId);
        emailRuleLogImpl.setEmailRuleLogIndex(emailRuleLogIndex);
        if (executionTime == Long.MIN_VALUE)
        {
            emailRuleLogImpl.setExecutionTime(null);
        }
        else
        {
            emailRuleLogImpl.setExecutionTime(new Date(executionTime));
        }
        if (ruleName == null)
        {
            emailRuleLogImpl.setRuleName("");
        }
        else
        {
            emailRuleLogImpl.setRuleName(ruleName);
        }
        emailRuleLogImpl.resetOriginalValues();
        return emailRuleLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        emailRuleLogIndex = objectInput.readLong();
        executionTime = objectInput.readLong();
        ruleName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(emailRuleLogIndex);
        objectOutput.writeLong(executionTime);
        if (ruleName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleName);
        }
    }

    public long companyId;
    public long emailRuleLogIndex;
    public long executionTime;
    public String ruleName;
}