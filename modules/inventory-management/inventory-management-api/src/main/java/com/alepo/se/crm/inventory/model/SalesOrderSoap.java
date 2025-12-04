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
package com.alepo.se.crm.inventory.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.SalesOrderServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SalesOrderSoap implements Serializable
{

    public static SalesOrderSoap toSoapModel(SalesOrder model)
    {
        SalesOrderSoap soapModel = new SalesOrderSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSalesOrderIndex(model.getSalesOrderIndex());
        soapModel.setSalesOrderDate(model.getSalesOrderDate());
        soapModel.setCustomerName(model.getCustomerName());
        soapModel.setCustomerMobile(model.getCustomerMobile());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setSystemUserIndex(model.getSystemUserIndex());
        soapModel.setDispatched(model.isDispatched());
        return soapModel;
    }


    public static SalesOrderSoap[] toSoapModels(SalesOrder[] models)
    {
        SalesOrderSoap[] soapModels = new SalesOrderSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SalesOrderSoap[][] toSoapModels(SalesOrder[][] models)
    {
        SalesOrderSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SalesOrderSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SalesOrderSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SalesOrderSoap[] toSoapModels(List<SalesOrder> models)
    {
        List<SalesOrderSoap> soapModels = new ArrayList<SalesOrderSoap>(models.size());
        for (SalesOrder model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SalesOrderSoap[soapModels.size()]);
    }


    public SalesOrderSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _salesOrderIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSalesOrderIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSalesOrderIndex()
    {
        return _salesOrderIndex;
    }


    public void setSalesOrderIndex(long salesOrderIndex)
    {
        _salesOrderIndex = salesOrderIndex;
    }


    public Date getSalesOrderDate()
    {
        return _salesOrderDate;
    }


    public void setSalesOrderDate(Date salesOrderDate)
    {
        _salesOrderDate = salesOrderDate;
    }


    public String getCustomerName()
    {
        return _customerName;
    }


    public void setCustomerName(String customerName)
    {
        _customerName = customerName;
    }


    public String getCustomerMobile()
    {
        return _customerMobile;
    }


    public void setCustomerMobile(String customerMobile)
    {
        _customerMobile = customerMobile;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getSystemUserIndex()
    {
        return _systemUserIndex;
    }


    public void setSystemUserIndex(long systemUserIndex)
    {
        _systemUserIndex = systemUserIndex;
    }


    public boolean getDispatched()
    {
        return _dispatched;
    }


    public boolean isDispatched()
    {
        return _dispatched;
    }


    public void setDispatched(boolean dispatched)
    {
        _dispatched = dispatched;
    }

    private long _companyId;
    private long _salesOrderIndex;
    private Date _salesOrderDate;
    private String _customerName;
    private String _customerMobile;
    private long _affiliateIndex;
    private long _systemUserIndex;
    private boolean _dispatched;
}