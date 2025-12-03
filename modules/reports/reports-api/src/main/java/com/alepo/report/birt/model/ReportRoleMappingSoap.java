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
package com.alepo.report.birt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ReportRoleMappingSoap implements Serializable
{

    public static ReportRoleMappingSoap toSoapModel(ReportRoleMapping model)
    {
        ReportRoleMappingSoap soapModel = new ReportRoleMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setMappingIndex(model.getMappingIndex());
        soapModel.setReportIndex(model.getReportIndex());
        soapModel.setRoleId(model.getRoleId());
        return soapModel;
    }


    public static ReportRoleMappingSoap[] toSoapModels(ReportRoleMapping[] models)
    {
        ReportRoleMappingSoap[] soapModels = new ReportRoleMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ReportRoleMappingSoap[][] toSoapModels(ReportRoleMapping[][] models)
    {
        ReportRoleMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ReportRoleMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ReportRoleMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ReportRoleMappingSoap[] toSoapModels(List<ReportRoleMapping> models)
    {
        List<ReportRoleMappingSoap> soapModels = new ArrayList<ReportRoleMappingSoap>(models.size());
        for (ReportRoleMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ReportRoleMappingSoap[soapModels.size()]);
    }


    public ReportRoleMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _mappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getMappingIndex()
    {
        return _mappingIndex;
    }


    public void setMappingIndex(long mappingIndex)
    {
        _mappingIndex = mappingIndex;
    }


    public long getReportIndex()
    {
        return _reportIndex;
    }


    public void setReportIndex(long reportIndex)
    {
        _reportIndex = reportIndex;
    }


    public long getRoleId()
    {
        return _roleId;
    }


    public void setRoleId(long roleId)
    {
        _roleId = roleId;
    }

    private long _companyId;
    private long _mappingIndex;
    private long _reportIndex;
    private long _roleId;
}