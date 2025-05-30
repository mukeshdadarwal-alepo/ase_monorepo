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
public class PortletFieldsTableSoap implements Serializable
{

    public static PortletFieldsTableSoap toSoapModel(PortletFieldsTable model)
    {
        PortletFieldsTableSoap soapModel = new PortletFieldsTableSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setId(model.getId());
        soapModel.setPortletName(model.getPortletName());
        soapModel.setControllName(model.getControllName());
        soapModel.setControllType(model.getControllType());
        soapModel.setControllKey(model.getControllKey());
        soapModel.setMandatory(model.isMandatory());
        soapModel.setSystemMandatory(model.isSystemMandatory());
        soapModel.setHidden(model.isHidden());
        soapModel.setDeployedOn(model.getDeployedOn());

        return soapModel;
    }


    public static PortletFieldsTableSoap[] toSoapModels(PortletFieldsTable[] models)
    {
        PortletFieldsTableSoap[] soapModels = new PortletFieldsTableSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PortletFieldsTableSoap[][] toSoapModels(PortletFieldsTable[][] models)
    {
        PortletFieldsTableSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PortletFieldsTableSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PortletFieldsTableSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PortletFieldsTableSoap[] toSoapModels(List<PortletFieldsTable> models)
    {
        List<PortletFieldsTableSoap> soapModels = new ArrayList<PortletFieldsTableSoap>(models.size());
        for (PortletFieldsTable model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PortletFieldsTableSoap[soapModels.size()]);
    }


    public PortletFieldsTableSoap()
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


    public String getPortletName()
    {
        return _portletName;
    }


    public void setPortletName(String portletName)
    {
        _portletName = portletName;
    }


    public String getControllName()
    {
        return _controllName;
    }


    public void setControllName(String controllName)
    {
        _controllName = controllName;
    }


    public String getControllType()
    {
        return _controllType;
    }


    public void setControllType(String controllType)
    {
        _controllType = controllType;
    }


    public String getControllKey()
    {
        return _controllKey;
    }


    public void setControllKey(String controllKey)
    {
        _controllKey = controllKey;
    }


    public boolean getMandatory()
    {
        return _mandatory;
    }


    public boolean isMandatory()
    {
        return _mandatory;
    }


    public void setMandatory(boolean mandatory)
    {
        _mandatory = mandatory;
    }


    public boolean getSystemMandatory()
    {
        return _systemMandatory;
    }


    public boolean isSystemMandatory()
    {
        return _systemMandatory;
    }


    public void setSystemMandatory(boolean systemMandatory)
    {
        _systemMandatory = systemMandatory;
    }


    public boolean getHidden()
    {
        return _hidden;
    }


    public boolean isHidden()
    {
        return _hidden;
    }


    public void setHidden(boolean hidden)
    {
        _hidden = hidden;
    }


    public String getDeployedOn()
    {
        return _deployedOn;
    }


    public void setDeployedOn(String deployedOn)
    {
        _deployedOn = deployedOn;
    }

    private long _companyId;
    private long _id;
    private String _portletName;
    private String _controllName;
    private String _controllType;
    private String _controllKey;
    private boolean _mandatory;
    private boolean _systemMandatory;
    private boolean _hidden;
    private String _deployedOn;
}