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
package com.alepo.se.extension.model.impl;

import com.alepo.se.extension.model.PortletFieldsTable;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PortletFieldsTable in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PortletFieldsTableCacheModel implements CacheModel<PortletFieldsTable>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PortletFieldsTableCacheModel))
        {
            return false;
        }
        PortletFieldsTableCacheModel portletFieldsTableCacheModel = (PortletFieldsTableCacheModel) object;
        if (id == portletFieldsTableCacheModel.id)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, id);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", id=");
        sb.append(id);
        sb.append(", portletName=");
        sb.append(portletName);
        sb.append(", controllName=");
        sb.append(controllName);
        sb.append(", controllType=");
        sb.append(controllType);
        sb.append(", controllKey=");
        sb.append(controllKey);
        sb.append(", mandatory=");
        sb.append(mandatory);
        sb.append(", systemMandatory=");
        sb.append(systemMandatory);
        sb.append(", hidden=");
        sb.append(hidden);
        sb.append(", deployedOn=");
        sb.append(deployedOn);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PortletFieldsTable toEntityModel()
    {
        PortletFieldsTableImpl portletFieldsTableImpl = new PortletFieldsTableImpl();
        portletFieldsTableImpl.setCompanyId(companyId);
        portletFieldsTableImpl.setId(id);
        if (portletName == null)
        {
            portletFieldsTableImpl.setPortletName("");
        }
        else
        {
            portletFieldsTableImpl.setPortletName(portletName);
        }
        if (controllName == null)
        {
            portletFieldsTableImpl.setControllName("");
        }
        else
        {
            portletFieldsTableImpl.setControllName(controllName);
        }
        if (controllType == null)
        {
            portletFieldsTableImpl.setControllType("");
        }
        else
        {
            portletFieldsTableImpl.setControllType(controllType);
        }
        if (controllKey == null)
        {
            portletFieldsTableImpl.setControllKey("");
        }
        else
        {
            portletFieldsTableImpl.setControllKey(controllKey);
        }
        portletFieldsTableImpl.setMandatory(mandatory);
        portletFieldsTableImpl.setSystemMandatory(systemMandatory);
        portletFieldsTableImpl.setHidden(hidden);
        if (deployedOn == null)
        {
            portletFieldsTableImpl.setDeployedOn("");
        }
        else
        {
            portletFieldsTableImpl.setDeployedOn(deployedOn);
        }
        portletFieldsTableImpl.resetOriginalValues();
        return portletFieldsTableImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        id = objectInput.readLong();
        portletName = objectInput.readUTF();
        controllName = objectInput.readUTF();
        controllType = objectInput.readUTF();
        controllKey = objectInput.readUTF();
        mandatory = objectInput.readBoolean();
        systemMandatory = objectInput.readBoolean();
        hidden = objectInput.readBoolean();
        deployedOn = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(id);
        if (portletName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(portletName);
        }
        if (controllName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(controllName);
        }
        if (controllType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(controllType);
        }
        if (controllKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(controllKey);
        }
        objectOutput.writeBoolean(mandatory);
        objectOutput.writeBoolean(systemMandatory);
        objectOutput.writeBoolean(hidden);
        if (deployedOn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deployedOn);
        }
    }

    public long companyId;
    public long id;
    public String portletName;
    public String controllName;
    public String controllType;
    public String controllKey;
    public boolean mandatory;
    public boolean systemMandatory;
    public boolean hidden;
    public String deployedOn;
}