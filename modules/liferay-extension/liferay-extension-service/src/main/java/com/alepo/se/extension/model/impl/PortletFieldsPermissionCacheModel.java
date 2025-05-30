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

import com.alepo.se.extension.model.PortletFieldsPermission;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PortletFieldsPermission in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PortletFieldsPermissionCacheModel implements CacheModel<PortletFieldsPermission>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PortletFieldsPermissionCacheModel))
        {
            return false;
        }
        PortletFieldsPermissionCacheModel portletFieldsPermissionCacheModel = (PortletFieldsPermissionCacheModel) object;
        if (id == portletFieldsPermissionCacheModel.id)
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
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", id=");
        sb.append(id);
        sb.append(", portletFieldId=");
        sb.append(portletFieldId);
        sb.append(", roleName=");
        sb.append(roleName);
        sb.append(", permission=");
        sb.append(permission);
        sb.append(", portletName=");
        sb.append(portletName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PortletFieldsPermission toEntityModel()
    {
        PortletFieldsPermissionImpl portletFieldsPermissionImpl = new PortletFieldsPermissionImpl();
        portletFieldsPermissionImpl.setCompanyId(companyId);
        portletFieldsPermissionImpl.setId(id);
        portletFieldsPermissionImpl.setPortletFieldId(portletFieldId);
        if (roleName == null)
        {
            portletFieldsPermissionImpl.setRoleName("");
        }
        else
        {
            portletFieldsPermissionImpl.setRoleName(roleName);
        }
        if (permission == null)
        {
            portletFieldsPermissionImpl.setPermission("");
        }
        else
        {
            portletFieldsPermissionImpl.setPermission(permission);
        }
        if (portletName == null)
        {
            portletFieldsPermissionImpl.setPortletName("");
        }
        else
        {
            portletFieldsPermissionImpl.setPortletName(portletName);
        }
        portletFieldsPermissionImpl.resetOriginalValues();
        return portletFieldsPermissionImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        id = objectInput.readLong();
        portletFieldId = objectInput.readLong();
        roleName = objectInput.readUTF();
        permission = objectInput.readUTF();
        portletName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(id);
        objectOutput.writeLong(portletFieldId);
        if (roleName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(roleName);
        }
        if (permission == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(permission);
        }
        if (portletName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(portletName);
        }
    }

    public long companyId;
    public long id;
    public long portletFieldId;
    public String roleName;
    public String permission;
    public String portletName;
}