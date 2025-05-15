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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.OperationLimits;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing OperationLimits in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OperationLimitsCacheModel implements CacheModel<OperationLimits>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof OperationLimitsCacheModel))
        {
            return false;
        }
        OperationLimitsCacheModel operationLimitsCacheModel = (OperationLimitsCacheModel) object;
        if (operationLimitIndex == operationLimitsCacheModel.operationLimitIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, operationLimitIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", operationLimitIndex=");
        sb.append(operationLimitIndex);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", applyLimitFor=");
        sb.append(applyLimitFor);
        sb.append(", roleId=");
        sb.append(roleId);
        sb.append(", limitType=");
        sb.append(limitType);
        sb.append(", limitConfiguration=");
        sb.append(limitConfiguration);
        sb.append(", description=");
        sb.append(description);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public OperationLimits toEntityModel()
    {
        OperationLimitsImpl operationLimitsImpl = new OperationLimitsImpl();
        operationLimitsImpl.setCompanyId(companyId);
        operationLimitsImpl.setOperationLimitIndex(operationLimitIndex);
        operationLimitsImpl.setOperationsEventIndex(operationsEventIndex);
        operationLimitsImpl.setApplyLimitFor(applyLimitFor);
        operationLimitsImpl.setRoleId(roleId);
        operationLimitsImpl.setLimitType(limitType);
        if (limitConfiguration == null)
        {
            operationLimitsImpl.setLimitConfiguration("");
        }
        else
        {
            operationLimitsImpl.setLimitConfiguration(limitConfiguration);
        }
        if (description == null)
        {
            operationLimitsImpl.setDescription("");
        }
        else
        {
            operationLimitsImpl.setDescription(description);
        }
        operationLimitsImpl.resetOriginalValues();
        return operationLimitsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        operationLimitIndex = objectInput.readLong();
        operationsEventIndex = objectInput.readLong();
        applyLimitFor = objectInput.readInt();
        roleId = objectInput.readLong();
        limitType = objectInput.readInt();
        limitConfiguration = objectInput.readUTF();
        description = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(operationLimitIndex);
        objectOutput.writeLong(operationsEventIndex);
        objectOutput.writeInt(applyLimitFor);
        objectOutput.writeLong(roleId);
        objectOutput.writeInt(limitType);
        if (limitConfiguration == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(limitConfiguration);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
    }

    public long companyId;
    public long operationLimitIndex;
    public long operationsEventIndex;
    public int applyLimitFor;
    public long roleId;
    public int limitType;
    public String limitConfiguration;
    public String description;
}