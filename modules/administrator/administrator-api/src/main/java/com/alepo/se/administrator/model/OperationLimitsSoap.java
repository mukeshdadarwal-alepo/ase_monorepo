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
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class OperationLimitsSoap implements Serializable
{

    public static OperationLimitsSoap toSoapModel(OperationLimits model)
    {
        OperationLimitsSoap soapModel = new OperationLimitsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setOperationLimitIndex(model.getOperationLimitIndex());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        soapModel.setApplyLimitFor(model.getApplyLimitFor());
        soapModel.setRoleId(model.getRoleId());
        soapModel.setLimitType(model.getLimitType());
        soapModel.setLimitConfiguration(model.getLimitConfiguration());
        soapModel.setDescription(model.getDescription());
        return soapModel;
    }


    public static OperationLimitsSoap[] toSoapModels(OperationLimits[] models)
    {
        OperationLimitsSoap[] soapModels = new OperationLimitsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static OperationLimitsSoap[][] toSoapModels(OperationLimits[][] models)
    {
        OperationLimitsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new OperationLimitsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new OperationLimitsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static OperationLimitsSoap[] toSoapModels(List<OperationLimits> models)
    {
        List<OperationLimitsSoap> soapModels = new ArrayList<OperationLimitsSoap>(models.size());
        for (OperationLimits model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new OperationLimitsSoap[soapModels.size()]);
    }


    public OperationLimitsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _operationLimitIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setOperationLimitIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getOperationLimitIndex()
    {
        return _operationLimitIndex;
    }


    public void setOperationLimitIndex(long operationLimitIndex)
    {
        _operationLimitIndex = operationLimitIndex;
    }


    public long getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(long operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }


    public int getApplyLimitFor()
    {
        return _applyLimitFor;
    }


    public void setApplyLimitFor(int applyLimitFor)
    {
        _applyLimitFor = applyLimitFor;
    }


    public long getRoleId()
    {
        return _roleId;
    }


    public void setRoleId(long roleId)
    {
        _roleId = roleId;
    }


    public int getLimitType()
    {
        return _limitType;
    }


    public void setLimitType(int limitType)
    {
        _limitType = limitType;
    }


    public String getLimitConfiguration()
    {
        return _limitConfiguration;
    }


    public void setLimitConfiguration(String limitConfiguration)
    {
        _limitConfiguration = limitConfiguration;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }

    private long _companyId;
    private long _operationLimitIndex;
    private long _operationsEventIndex;
    private int _applyLimitFor;
    private long _roleId;
    private int _limitType;
    private String _limitConfiguration;
    private String _description;
}