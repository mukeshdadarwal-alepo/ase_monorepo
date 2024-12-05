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
package com.alepo.se.administrator.model;

import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.DataTableViewPreferencesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DataTableViewPreferencesSoap implements Serializable
{

    public static DataTableViewPreferencesSoap toSoapModel(DataTableViewPreferences model)
    {
        DataTableViewPreferencesSoap soapModel = new DataTableViewPreferencesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlId(model.getPlId());
        soapModel.setUserId(model.getUserId());
        soapModel.setTableId(model.getTableId());
        soapModel.setHiddenColumns(model.getHiddenColumns());
        soapModel.setSearchColumns(model.getSearchColumns());
        soapModel.setColumnOrder(model.getColumnOrder());
        return soapModel;
    }


    public static DataTableViewPreferencesSoap[] toSoapModels(DataTableViewPreferences[] models)
    {
        DataTableViewPreferencesSoap[] soapModels = new DataTableViewPreferencesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static DataTableViewPreferencesSoap[][] toSoapModels(DataTableViewPreferences[][] models)
    {
        DataTableViewPreferencesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new DataTableViewPreferencesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new DataTableViewPreferencesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static DataTableViewPreferencesSoap[] toSoapModels(List<DataTableViewPreferences> models)
    {
        List<DataTableViewPreferencesSoap> soapModels = new ArrayList<DataTableViewPreferencesSoap>(models.size());
        for (DataTableViewPreferences model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new DataTableViewPreferencesSoap[soapModels.size()]);
    }


    public DataTableViewPreferencesSoap()
    {
    }


    public DataTableViewPreferencesPK getPrimaryKey()
    {
        return new DataTableViewPreferencesPK(_plId, _userId, _tableId);
    }


    public void setPrimaryKey(DataTableViewPreferencesPK pk)
    {
        setPlId(pk.plId);
        setUserId(pk.userId);
        setTableId(pk.tableId);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlId()
    {
        return _plId;
    }


    public void setPlId(long plId)
    {
        _plId = plId;
    }


    public long getUserId()
    {
        return _userId;
    }


    public void setUserId(long userId)
    {
        _userId = userId;
    }


    public String getTableId()
    {
        return _tableId;
    }


    public void setTableId(String tableId)
    {
        _tableId = tableId;
    }


    public String getHiddenColumns()
    {
        return _hiddenColumns;
    }


    public void setHiddenColumns(String hiddenColumns)
    {
        _hiddenColumns = hiddenColumns;
    }


    public String getSearchColumns()
    {
        return _searchColumns;
    }


    public void setSearchColumns(String searchColumns)
    {
        _searchColumns = searchColumns;
    }


    public String getColumnOrder()
    {
        return _columnOrder;
    }


    public void setColumnOrder(String columnOrder)
    {
        _columnOrder = columnOrder;
    }

    private long _companyId;
    private long _plId;
    private long _userId;
    private String _tableId;
    private String _hiddenColumns;
    private String _searchColumns;
    private String _columnOrder;
}