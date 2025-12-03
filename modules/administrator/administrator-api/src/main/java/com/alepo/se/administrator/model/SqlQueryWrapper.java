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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SqlQuery}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SqlQuery
 * @generated
 */
public class SqlQueryWrapper extends BaseModelWrapper<SqlQuery> implements ModelWrapper<SqlQuery>, SqlQuery
{

    public SqlQueryWrapper(SqlQuery sqlQuery)
    {
        super(sqlQuery);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("sqlid", getSqlid());
        attributes.put("queryid", getQueryid());
        attributes.put("sqlquery", getSqlquery());
        attributes.put("databasetype", getDatabasetype());
        attributes.put("description", getDescription());
        attributes.put("exportEnabled", isExportEnabled());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long sqlid = (Long) attributes.get("sqlid");
        if (sqlid != null)
        {
            setSqlid(sqlid);
        }
        String queryid = (String) attributes.get("queryid");
        if (queryid != null)
        {
            setQueryid(queryid);
        }
        String sqlquery = (String) attributes.get("sqlquery");
        if (sqlquery != null)
        {
            setSqlquery(sqlquery);
        }
        String databasetype = (String) attributes.get("databasetype");
        if (databasetype != null)
        {
            setDatabasetype(databasetype);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Boolean exportEnabled = (Boolean) attributes.get("exportEnabled");
        if (exportEnabled != null)
        {
            setExportEnabled(exportEnabled);
        }
    }


    /**
     * Returns the company ID of this sql query.
     *
     * @return the company ID of this sql query
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the databasetype of this sql query.
     *
     * @return the databasetype of this sql query
     */
    @Override
    public String getDatabasetype()
    {
        return model.getDatabasetype();
    }


    /**
     * Returns the description of this sql query.
     *
     * @return the description of this sql query
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the export enabled of this sql query.
     *
     * @return the export enabled of this sql query
     */
    @Override
    public boolean getExportEnabled()
    {
        return model.getExportEnabled();
    }


    /**
     * Returns the primary key of this sql query.
     *
     * @return the primary key of this sql query
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the queryid of this sql query.
     *
     * @return the queryid of this sql query
     */
    @Override
    public String getQueryid()
    {
        return model.getQueryid();
    }


    /**
     * Returns the sqlid of this sql query.
     *
     * @return the sqlid of this sql query
     */
    @Override
    public long getSqlid()
    {
        return model.getSqlid();
    }


    /**
     * Returns the sqlquery of this sql query.
     *
     * @return the sqlquery of this sql query
     */
    @Override
    public String getSqlquery()
    {
        return model.getSqlquery();
    }


    /**
     * Returns <code>true</code> if this sql query is export enabled.
     *
     * @return <code>true</code> if this sql query is export enabled; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isExportEnabled()
    {
        return model.isExportEnabled();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this sql query.
     *
     * @param companyId the company ID of this sql query
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the databasetype of this sql query.
     *
     * @param databasetype the databasetype of this sql query
     */
    @Override
    public void setDatabasetype(String databasetype)
    {
        model.setDatabasetype(databasetype);
    }


    /**
     * Sets the description of this sql query.
     *
     * @param description the description of this sql query
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets whether this sql query is export enabled.
     *
     * @param exportEnabled the export enabled of this sql query
     */
    @Override
    public void setExportEnabled(boolean exportEnabled)
    {
        model.setExportEnabled(exportEnabled);
    }


    /**
     * Sets the primary key of this sql query.
     *
     * @param primaryKey the primary key of this sql query
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the queryid of this sql query.
     *
     * @param queryid the queryid of this sql query
     */
    @Override
    public void setQueryid(String queryid)
    {
        model.setQueryid(queryid);
    }


    /**
     * Sets the sqlid of this sql query.
     *
     * @param sqlid the sqlid of this sql query
     */
    @Override
    public void setSqlid(long sqlid)
    {
        model.setSqlid(sqlid);
    }


    /**
     * Sets the sqlquery of this sql query.
     *
     * @param sqlquery the sqlquery of this sql query
     */
    @Override
    public void setSqlquery(String sqlquery)
    {
        model.setSqlquery(sqlquery);
    }


    @Override
    protected SqlQueryWrapper wrap(SqlQuery sqlQuery)
    {
        return new SqlQueryWrapper(sqlQuery);
    }
}