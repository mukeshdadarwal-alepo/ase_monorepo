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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.SqlQueryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SqlQuerySoap implements Serializable
{

    public static SqlQuerySoap toSoapModel(SqlQuery model)
    {
        SqlQuerySoap soapModel = new SqlQuerySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSqlid(model.getSqlid());
        soapModel.setQueryid(model.getQueryid());
        soapModel.setSqlquery(model.getSqlquery());
        soapModel.setDatabasetype(model.getDatabasetype());
        soapModel.setDescription(model.getDescription());
        soapModel.setExportEnabled(model.isExportEnabled());
        return soapModel;
    }


    public static SqlQuerySoap[] toSoapModels(SqlQuery[] models)
    {
        SqlQuerySoap[] soapModels = new SqlQuerySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SqlQuerySoap[][] toSoapModels(SqlQuery[][] models)
    {
        SqlQuerySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SqlQuerySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SqlQuerySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SqlQuerySoap[] toSoapModels(List<SqlQuery> models)
    {
        List<SqlQuerySoap> soapModels = new ArrayList<SqlQuerySoap>(models.size());
        for (SqlQuery model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SqlQuerySoap[soapModels.size()]);
    }


    public SqlQuerySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _sqlid;
    }


    public void setPrimaryKey(long pk)
    {
        setSqlid(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSqlid()
    {
        return _sqlid;
    }


    public void setSqlid(long sqlid)
    {
        _sqlid = sqlid;
    }


    public String getQueryid()
    {
        return _queryid;
    }


    public void setQueryid(String queryid)
    {
        _queryid = queryid;
    }


    public String getSqlquery()
    {
        return _sqlquery;
    }


    public void setSqlquery(String sqlquery)
    {
        _sqlquery = sqlquery;
    }


    public String getDatabasetype()
    {
        return _databasetype;
    }


    public void setDatabasetype(String databasetype)
    {
        _databasetype = databasetype;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public boolean getExportEnabled()
    {
        return _exportEnabled;
    }


    public boolean isExportEnabled()
    {
        return _exportEnabled;
    }


    public void setExportEnabled(boolean exportEnabled)
    {
        _exportEnabled = exportEnabled;
    }

    private long _companyId;
    private long _sqlid;
    private String _queryid;
    private String _sqlquery;
    private String _databasetype;
    private String _description;
    private boolean _exportEnabled;
}