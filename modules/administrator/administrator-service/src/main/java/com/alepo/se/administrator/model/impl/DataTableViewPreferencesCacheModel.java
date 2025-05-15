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

import com.alepo.se.administrator.model.DataTableViewPreferences;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing DataTableViewPreferences in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class DataTableViewPreferencesCacheModel implements CacheModel<DataTableViewPreferences>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof DataTableViewPreferencesCacheModel))
        {
            return false;
        }
        DataTableViewPreferencesCacheModel dataTableViewPreferencesCacheModel = (DataTableViewPreferencesCacheModel) object;
        if (dataTableViewPreferencesPK.equals(dataTableViewPreferencesCacheModel.dataTableViewPreferencesPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, dataTableViewPreferencesPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", plId=");
        sb.append(plId);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", tableId=");
        sb.append(tableId);
        sb.append(", hiddenColumns=");
        sb.append(hiddenColumns);
        sb.append(", searchColumns=");
        sb.append(searchColumns);
        sb.append(", columnOrder=");
        sb.append(columnOrder);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public DataTableViewPreferences toEntityModel()
    {
        DataTableViewPreferencesImpl dataTableViewPreferencesImpl = new DataTableViewPreferencesImpl();
        dataTableViewPreferencesImpl.setCompanyId(companyId);
        dataTableViewPreferencesImpl.setPlId(plId);
        dataTableViewPreferencesImpl.setUserId(userId);
        if (tableId == null)
        {
            dataTableViewPreferencesImpl.setTableId("");
        }
        else
        {
            dataTableViewPreferencesImpl.setTableId(tableId);
        }
        if (hiddenColumns == null)
        {
            dataTableViewPreferencesImpl.setHiddenColumns("");
        }
        else
        {
            dataTableViewPreferencesImpl.setHiddenColumns(hiddenColumns);
        }
        if (searchColumns == null)
        {
            dataTableViewPreferencesImpl.setSearchColumns("");
        }
        else
        {
            dataTableViewPreferencesImpl.setSearchColumns(searchColumns);
        }
        if (columnOrder == null)
        {
            dataTableViewPreferencesImpl.setColumnOrder("");
        }
        else
        {
            dataTableViewPreferencesImpl.setColumnOrder(columnOrder);
        }
        dataTableViewPreferencesImpl.resetOriginalValues();
        return dataTableViewPreferencesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        plId = objectInput.readLong();
        userId = objectInput.readLong();
        tableId = objectInput.readUTF();
        hiddenColumns = objectInput.readUTF();
        searchColumns = objectInput.readUTF();
        columnOrder = objectInput.readUTF();
        dataTableViewPreferencesPK = new DataTableViewPreferencesPK(plId, userId, tableId);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(plId);
        objectOutput.writeLong(userId);
        if (tableId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tableId);
        }
        if (hiddenColumns == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(hiddenColumns);
        }
        if (searchColumns == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(searchColumns);
        }
        if (columnOrder == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(columnOrder);
        }
    }

    public long companyId;
    public long plId;
    public long userId;
    public String tableId;
    public String hiddenColumns;
    public String searchColumns;
    public String columnOrder;
    public transient DataTableViewPreferencesPK dataTableViewPreferencesPK;
}