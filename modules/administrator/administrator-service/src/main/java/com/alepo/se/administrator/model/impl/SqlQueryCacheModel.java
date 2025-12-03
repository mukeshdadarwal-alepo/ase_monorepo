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

import com.alepo.se.administrator.model.SqlQuery;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SqlQuery in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SqlQueryCacheModel implements CacheModel<SqlQuery>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SqlQueryCacheModel))
        {
            return false;
        }
        SqlQueryCacheModel sqlQueryCacheModel = (SqlQueryCacheModel) object;
        if (sqlid == sqlQueryCacheModel.sqlid)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, sqlid);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", sqlid=");
        sb.append(sqlid);
        sb.append(", queryid=");
        sb.append(queryid);
        sb.append(", sqlquery=");
        sb.append(sqlquery);
        sb.append(", databasetype=");
        sb.append(databasetype);
        sb.append(", description=");
        sb.append(description);
        sb.append(", exportEnabled=");
        sb.append(exportEnabled);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SqlQuery toEntityModel()
    {
        SqlQueryImpl sqlQueryImpl = new SqlQueryImpl();
        sqlQueryImpl.setCompanyId(companyId);
        sqlQueryImpl.setSqlid(sqlid);
        if (queryid == null)
        {
            sqlQueryImpl.setQueryid("");
        }
        else
        {
            sqlQueryImpl.setQueryid(queryid);
        }
        if (sqlquery == null)
        {
            sqlQueryImpl.setSqlquery("");
        }
        else
        {
            sqlQueryImpl.setSqlquery(sqlquery);
        }
        if (databasetype == null)
        {
            sqlQueryImpl.setDatabasetype("");
        }
        else
        {
            sqlQueryImpl.setDatabasetype(databasetype);
        }
        if (description == null)
        {
            sqlQueryImpl.setDescription("");
        }
        else
        {
            sqlQueryImpl.setDescription(description);
        }
        sqlQueryImpl.setExportEnabled(exportEnabled);
        sqlQueryImpl.resetOriginalValues();
        return sqlQueryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        sqlid = objectInput.readLong();
        queryid = objectInput.readUTF();
        sqlquery = objectInput.readUTF();
        databasetype = objectInput.readUTF();
        description = objectInput.readUTF();
        exportEnabled = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(sqlid);
        if (queryid == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryid);
        }
        if (sqlquery == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sqlquery);
        }
        if (databasetype == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(databasetype);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeBoolean(exportEnabled);
    }

    public long companyId;
    public long sqlid;
    public String queryid;
    public String sqlquery;
    public String databasetype;
    public String description;
    public boolean exportEnabled;
}