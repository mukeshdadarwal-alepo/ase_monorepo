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

import com.alepo.se.administrator.model.OperationsEvent;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing OperationsEvent in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OperationsEventCacheModel implements CacheModel<OperationsEvent>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof OperationsEventCacheModel))
        {
            return false;
        }
        OperationsEventCacheModel operationsEventCacheModel = (OperationsEventCacheModel) object;
        if (operationsEventIndex == operationsEventCacheModel.operationsEventIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, operationsEventIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", commandName=");
        sb.append(commandName);
        sb.append(", displayEventName=");
        sb.append(displayEventName);
        sb.append(", fieldsUpdated=");
        sb.append(fieldsUpdated);
        sb.append(", entityClass=");
        sb.append(entityClass);
        sb.append(", isCommentable=");
        sb.append(isCommentable);
        sb.append(", relative=");
        sb.append(relative);
        sb.append(", rolesLimit=");
        sb.append(rolesLimit);
        sb.append(", rollBackSupported=");
        sb.append(rollBackSupported);
        sb.append(", fieldPermissionKey=");
        sb.append(fieldPermissionKey);
        sb.append(", operationHistorySupported=");
        sb.append(operationHistorySupported);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public OperationsEvent toEntityModel()
    {
        OperationsEventImpl operationsEventImpl = new OperationsEventImpl();
        operationsEventImpl.setCompanyId(companyId);
        operationsEventImpl.setOperationsEventIndex(operationsEventIndex);
        if (commandName == null)
        {
            operationsEventImpl.setCommandName("");
        }
        else
        {
            operationsEventImpl.setCommandName(commandName);
        }
        if (displayEventName == null)
        {
            operationsEventImpl.setDisplayEventName("");
        }
        else
        {
            operationsEventImpl.setDisplayEventName(displayEventName);
        }
        if (fieldsUpdated == null)
        {
            operationsEventImpl.setFieldsUpdated("");
        }
        else
        {
            operationsEventImpl.setFieldsUpdated(fieldsUpdated);
        }
        if (entityClass == null)
        {
            operationsEventImpl.setEntityClass("");
        }
        else
        {
            operationsEventImpl.setEntityClass(entityClass);
        }
        operationsEventImpl.setIsCommentable(isCommentable);
        operationsEventImpl.setRelative(relative);
        if (rolesLimit == null)
        {
            operationsEventImpl.setRolesLimit("");
        }
        else
        {
            operationsEventImpl.setRolesLimit(rolesLimit);
        }
        operationsEventImpl.setRollBackSupported(rollBackSupported);
        if (fieldPermissionKey == null)
        {
            operationsEventImpl.setFieldPermissionKey("");
        }
        else
        {
            operationsEventImpl.setFieldPermissionKey(fieldPermissionKey);
        }
        operationsEventImpl.setOperationHistorySupported(operationHistorySupported);
        operationsEventImpl.resetOriginalValues();
        return operationsEventImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        operationsEventIndex = objectInput.readLong();
        commandName = objectInput.readUTF();
        displayEventName = objectInput.readUTF();
        fieldsUpdated = objectInput.readUTF();
        entityClass = objectInput.readUTF();
        isCommentable = objectInput.readBoolean();
        relative = objectInput.readBoolean();
        rolesLimit = objectInput.readUTF();
        rollBackSupported = objectInput.readBoolean();
        fieldPermissionKey = objectInput.readUTF();
        operationHistorySupported = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(operationsEventIndex);
        if (commandName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(commandName);
        }
        if (displayEventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(displayEventName);
        }
        if (fieldsUpdated == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldsUpdated);
        }
        if (entityClass == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(entityClass);
        }
        objectOutput.writeBoolean(isCommentable);
        objectOutput.writeBoolean(relative);
        if (rolesLimit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rolesLimit);
        }
        objectOutput.writeBoolean(rollBackSupported);
        if (fieldPermissionKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldPermissionKey);
        }
        objectOutput.writeBoolean(operationHistorySupported);
    }

    public long companyId;
    public long operationsEventIndex;
    public String commandName;
    public String displayEventName;
    public String fieldsUpdated;
    public String entityClass;
    public boolean isCommentable;
    public boolean relative;
    public String rolesLimit;
    public boolean rollBackSupported;
    public String fieldPermissionKey;
    public boolean operationHistorySupported;
}