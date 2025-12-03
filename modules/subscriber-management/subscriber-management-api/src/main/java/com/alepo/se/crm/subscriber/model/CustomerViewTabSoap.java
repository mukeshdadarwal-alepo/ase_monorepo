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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.CustomerViewTabServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CustomerViewTabSoap implements Serializable
{

    public static CustomerViewTabSoap toSoapModel(CustomerViewTab model)
    {
        CustomerViewTabSoap soapModel = new CustomerViewTabSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTabIndex(model.getTabIndex());
        soapModel.setTabName(model.getTabName());
        soapModel.setPortletId(model.getPortletId());
        soapModel.setCmd(model.getCmd());
        soapModel.setActive(model.isActive());
        return soapModel;
    }


    public static CustomerViewTabSoap[] toSoapModels(CustomerViewTab[] models)
    {
        CustomerViewTabSoap[] soapModels = new CustomerViewTabSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CustomerViewTabSoap[][] toSoapModels(CustomerViewTab[][] models)
    {
        CustomerViewTabSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CustomerViewTabSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CustomerViewTabSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CustomerViewTabSoap[] toSoapModels(List<CustomerViewTab> models)
    {
        List<CustomerViewTabSoap> soapModels = new ArrayList<CustomerViewTabSoap>(models.size());
        for (CustomerViewTab model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CustomerViewTabSoap[soapModels.size()]);
    }


    public CustomerViewTabSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _tabIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTabIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTabIndex()
    {
        return _tabIndex;
    }


    public void setTabIndex(long tabIndex)
    {
        _tabIndex = tabIndex;
    }


    public String getTabName()
    {
        return _tabName;
    }


    public void setTabName(String tabName)
    {
        _tabName = tabName;
    }


    public String getPortletId()
    {
        return _portletId;
    }


    public void setPortletId(String portletId)
    {
        _portletId = portletId;
    }


    public String getCmd()
    {
        return _cmd;
    }


    public void setCmd(String cmd)
    {
        _cmd = cmd;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }

    private long _companyId;
    private long _tabIndex;
    private String _tabName;
    private String _portletId;
    private String _cmd;
    private boolean _active;
}