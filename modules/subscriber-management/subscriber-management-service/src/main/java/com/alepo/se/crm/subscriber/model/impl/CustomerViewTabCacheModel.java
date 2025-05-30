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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.CustomerViewTab;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CustomerViewTab in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomerViewTabCacheModel implements CacheModel<CustomerViewTab>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CustomerViewTabCacheModel))
        {
            return false;
        }
        CustomerViewTabCacheModel customerViewTabCacheModel = (CustomerViewTabCacheModel) object;
        if (tabIndex == customerViewTabCacheModel.tabIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, tabIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", tabIndex=");
        sb.append(tabIndex);
        sb.append(", tabName=");
        sb.append(tabName);
        sb.append(", portletId=");
        sb.append(portletId);
        sb.append(", cmd=");
        sb.append(cmd);
        sb.append(", active=");
        sb.append(active);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CustomerViewTab toEntityModel()
    {
        CustomerViewTabImpl customerViewTabImpl = new CustomerViewTabImpl();
        customerViewTabImpl.setCompanyId(companyId);
        customerViewTabImpl.setTabIndex(tabIndex);
        if (tabName == null)
        {
            customerViewTabImpl.setTabName("");
        }
        else
        {
            customerViewTabImpl.setTabName(tabName);
        }
        if (portletId == null)
        {
            customerViewTabImpl.setPortletId("");
        }
        else
        {
            customerViewTabImpl.setPortletId(portletId);
        }
        if (cmd == null)
        {
            customerViewTabImpl.setCmd("");
        }
        else
        {
            customerViewTabImpl.setCmd(cmd);
        }
        customerViewTabImpl.setActive(active);
        customerViewTabImpl.resetOriginalValues();
        return customerViewTabImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        tabIndex = objectInput.readLong();
        tabName = objectInput.readUTF();
        portletId = objectInput.readUTF();
        cmd = objectInput.readUTF();
        active = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(tabIndex);
        if (tabName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tabName);
        }
        if (portletId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(portletId);
        }
        if (cmd == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cmd);
        }
        objectOutput.writeBoolean(active);
    }

    public long companyId;
    public long tabIndex;
    public String tabName;
    public String portletId;
    public String cmd;
    public boolean active;
}