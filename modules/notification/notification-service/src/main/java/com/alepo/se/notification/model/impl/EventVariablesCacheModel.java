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

import com.alepo.se.notification.model.EventVariables;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing EventVariables in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EventVariablesCacheModel implements CacheModel<EventVariables>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EventVariablesCacheModel))
        {
            return false;
        }
        EventVariablesCacheModel eventVariablesCacheModel = (EventVariablesCacheModel) object;
        if (variableName.equals(eventVariablesCacheModel.variableName))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, variableName);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", variableName=");
        sb.append(variableName);
        sb.append(", executeScript=");
        sb.append(executeScript);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EventVariables toEntityModel()
    {
        EventVariablesImpl eventVariablesImpl = new EventVariablesImpl();
        eventVariablesImpl.setCompanyId(companyId);
        if (variableName == null)
        {
            eventVariablesImpl.setVariableName("");
        }
        else
        {
            eventVariablesImpl.setVariableName(variableName);
        }
        if (executeScript == null)
        {
            eventVariablesImpl.setExecuteScript("");
        }
        else
        {
            eventVariablesImpl.setExecuteScript(executeScript);
        }
        eventVariablesImpl.resetOriginalValues();
        return eventVariablesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        variableName = objectInput.readUTF();
        executeScript = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (variableName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(variableName);
        }
        if (executeScript == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(executeScript);
        }
    }

    public long companyId;
    public String variableName;
    public String executeScript;
}