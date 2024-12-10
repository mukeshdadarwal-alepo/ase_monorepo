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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.SalesReturnDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SalesReturnDetailSoap implements Serializable
{

    public static SalesReturnDetailSoap toSoapModel(SalesReturnDetail model)
    {
        SalesReturnDetailSoap soapModel = new SalesReturnDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setReturnDetailIndex(model.getReturnDetailIndex());
        soapModel.setReturnIndex(model.getReturnIndex());
        soapModel.setDispatchOrderItemIndex(model.getDispatchOrderItemIndex());
        soapModel.setReason(model.getReason());
        soapModel.setRemark(model.getRemark());
        soapModel.setRefund(model.getRefund());
        return soapModel;
    }


    public static SalesReturnDetailSoap[] toSoapModels(SalesReturnDetail[] models)
    {
        SalesReturnDetailSoap[] soapModels = new SalesReturnDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SalesReturnDetailSoap[][] toSoapModels(SalesReturnDetail[][] models)
    {
        SalesReturnDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SalesReturnDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SalesReturnDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SalesReturnDetailSoap[] toSoapModels(List<SalesReturnDetail> models)
    {
        List<SalesReturnDetailSoap> soapModels = new ArrayList<SalesReturnDetailSoap>(models.size());
        for (SalesReturnDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SalesReturnDetailSoap[soapModels.size()]);
    }


    public SalesReturnDetailSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _returnDetailIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setReturnDetailIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getReturnDetailIndex()
    {
        return _returnDetailIndex;
    }


    public void setReturnDetailIndex(long returnDetailIndex)
    {
        _returnDetailIndex = returnDetailIndex;
    }


    public long getReturnIndex()
    {
        return _returnIndex;
    }


    public void setReturnIndex(long returnIndex)
    {
        _returnIndex = returnIndex;
    }


    public long getDispatchOrderItemIndex()
    {
        return _dispatchOrderItemIndex;
    }


    public void setDispatchOrderItemIndex(long dispatchOrderItemIndex)
    {
        _dispatchOrderItemIndex = dispatchOrderItemIndex;
    }


    public String getReason()
    {
        return _reason;
    }


    public void setReason(String reason)
    {
        _reason = reason;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public double getRefund()
    {
        return _refund;
    }


    public void setRefund(double refund)
    {
        _refund = refund;
    }

    private long _companyId;
    private long _returnDetailIndex;
    private long _returnIndex;
    private long _dispatchOrderItemIndex;
    private String _reason;
    private String _remark;
    private double _refund;
}