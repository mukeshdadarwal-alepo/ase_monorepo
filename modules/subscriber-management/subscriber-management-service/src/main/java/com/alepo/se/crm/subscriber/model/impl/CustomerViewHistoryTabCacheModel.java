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

import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CustomerViewHistoryTab in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomerViewHistoryTabCacheModel implements CacheModel<CustomerViewHistoryTab>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CustomerViewHistoryTabCacheModel))
        {
            return false;
        }
        CustomerViewHistoryTabCacheModel customerViewHistoryTabCacheModel = (CustomerViewHistoryTabCacheModel) object;
        if (tabIndex == customerViewHistoryTabCacheModel.tabIndex)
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
        StringBundler sb = new StringBundler(11);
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CustomerViewHistoryTab toEntityModel()
    {
        CustomerViewHistoryTabImpl customerViewHistoryTabImpl = new CustomerViewHistoryTabImpl();
        customerViewHistoryTabImpl.setCompanyId(companyId);
        customerViewHistoryTabImpl.setTabIndex(tabIndex);
        if (tabName == null)
        {
            customerViewHistoryTabImpl.setTabName("");
        }
        else
        {
            customerViewHistoryTabImpl.setTabName(tabName);
        }
        if (portletId == null)
        {
            customerViewHistoryTabImpl.setPortletId("");
        }
        else
        {
            customerViewHistoryTabImpl.setPortletId(portletId);
        }
        if (cmd == null)
        {
            customerViewHistoryTabImpl.setCmd("");
        }
        else
        {
            customerViewHistoryTabImpl.setCmd(cmd);
        }
        customerViewHistoryTabImpl.resetOriginalValues();
        return customerViewHistoryTabImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        tabIndex = objectInput.readLong();
        tabName = objectInput.readUTF();
        portletId = objectInput.readUTF();
        cmd = objectInput.readUTF();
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
    }

    public long companyId;
    public long tabIndex;
    public String tabName;
    public String portletId;
    public String cmd;
}