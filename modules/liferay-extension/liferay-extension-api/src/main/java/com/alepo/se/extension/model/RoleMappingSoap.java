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
package com.alepo.se.extension.model;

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
public class RoleMappingSoap implements Serializable
{

    public static RoleMappingSoap toSoapModel(RoleMapping model)
    {
        RoleMappingSoap soapModel = new RoleMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setMappingIndex(model.getMappingIndex());
        soapModel.setParentRole(model.getParentRole());
        soapModel.setChildRole(model.getChildRole());
        soapModel.setOtpEnabled(model.isOtpEnabled());
        soapModel.setOtpMethod(model.getOtpMethod());
        soapModel.setIpBindingType(model.getIpBindingType());
        soapModel.setIpBindingFrom(model.getIpBindingFrom());
        soapModel.setIpBindingTo(model.getIpBindingTo());
        soapModel.setStaticIps(model.getStaticIps());
        return soapModel;
    }


    public static RoleMappingSoap[] toSoapModels(RoleMapping[] models)
    {
        RoleMappingSoap[] soapModels = new RoleMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RoleMappingSoap[][] toSoapModels(RoleMapping[][] models)
    {
        RoleMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RoleMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RoleMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RoleMappingSoap[] toSoapModels(List<RoleMapping> models)
    {
        List<RoleMappingSoap> soapModels = new ArrayList<RoleMappingSoap>(models.size());
        for (RoleMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RoleMappingSoap[soapModels.size()]);
    }


    public RoleMappingSoap()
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


    public String getParentRole()
    {
        return _parentRole;
    }


    public void setParentRole(String parentRole)
    {
        _parentRole = parentRole;
    }


    public String getChildRole()
    {
        return _childRole;
    }


    public void setChildRole(String childRole)
    {
        _childRole = childRole;
    }


    public boolean getOtpEnabled()
    {
        return _otpEnabled;
    }


    public boolean isOtpEnabled()
    {
        return _otpEnabled;
    }


    public void setOtpEnabled(boolean otpEnabled)
    {
        _otpEnabled = otpEnabled;
    }


    public String getOtpMethod()
    {
        return _otpMethod;
    }


    public void setOtpMethod(String otpMethod)
    {
        _otpMethod = otpMethod;
    }


    public String getIpBindingType()
    {
        return _ipBindingType;
    }


    public void setIpBindingType(String ipBindingType)
    {
        _ipBindingType = ipBindingType;
    }


    public long getIpBindingFrom()
    {
        return _ipBindingFrom;
    }


    public void setIpBindingFrom(long ipBindingFrom)
    {
        _ipBindingFrom = ipBindingFrom;
    }


    public long getIpBindingTo()
    {
        return _ipBindingTo;
    }


    public void setIpBindingTo(long ipBindingTo)
    {
        _ipBindingTo = ipBindingTo;
    }


    public String getStaticIps()
    {
        return _staticIps;
    }


    public void setStaticIps(String staticIps)
    {
        _staticIps = staticIps;
    }

    private long _companyId;
    private long _mappingIndex;
    private String _parentRole;
    private String _childRole;
    private boolean _otpEnabled;
    private String _otpMethod;
    private String _ipBindingType;
    private long _ipBindingFrom;
    private long _ipBindingTo;
    private String _staticIps;
}