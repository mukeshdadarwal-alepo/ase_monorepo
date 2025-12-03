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
public class PortletFieldsPermissionSoap implements Serializable
{

    public static PortletFieldsPermissionSoap toSoapModel(PortletFieldsPermission model)
    {
        PortletFieldsPermissionSoap soapModel = new PortletFieldsPermissionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setId(model.getId());
        soapModel.setPortletFieldId(model.getPortletFieldId());
        soapModel.setRoleName(model.getRoleName());
        soapModel.setPermission(model.getPermission());
        soapModel.setPortletName(model.getPortletName());
        return soapModel;
    }


    public static PortletFieldsPermissionSoap[] toSoapModels(PortletFieldsPermission[] models)
    {
        PortletFieldsPermissionSoap[] soapModels = new PortletFieldsPermissionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PortletFieldsPermissionSoap[][] toSoapModels(PortletFieldsPermission[][] models)
    {
        PortletFieldsPermissionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PortletFieldsPermissionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PortletFieldsPermissionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PortletFieldsPermissionSoap[] toSoapModels(List<PortletFieldsPermission> models)
    {
        List<PortletFieldsPermissionSoap> soapModels = new ArrayList<PortletFieldsPermissionSoap>(models.size());
        for (PortletFieldsPermission model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PortletFieldsPermissionSoap[soapModels.size()]);
    }


    public PortletFieldsPermissionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _id;
    }


    public void setPrimaryKey(long pk)
    {
        setId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getId()
    {
        return _id;
    }


    public void setId(long id)
    {
        _id = id;
    }


    public long getPortletFieldId()
    {
        return _portletFieldId;
    }


    public void setPortletFieldId(long portletFieldId)
    {
        _portletFieldId = portletFieldId;
    }


    public String getRoleName()
    {
        return _roleName;
    }


    public void setRoleName(String roleName)
    {
        _roleName = roleName;
    }


    public String getPermission()
    {
        return _permission;
    }


    public void setPermission(String permission)
    {
        _permission = permission;
    }


    public String getPortletName()
    {
        return _portletName;
    }


    public void setPortletName(String portletName)
    {
        _portletName = portletName;
    }

    private long _companyId;
    private long _id;
    private long _portletFieldId;
    private String _roleName;
    private String _permission;
    private String _portletName;
}