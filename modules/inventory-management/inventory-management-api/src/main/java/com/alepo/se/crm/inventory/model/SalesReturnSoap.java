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
 * {@link com.alepo.se.crm.inventory.service.http.SalesReturnServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SalesReturnSoap implements Serializable
{

    public static SalesReturnSoap toSoapModel(SalesReturn model)
    {
        SalesReturnSoap soapModel = new SalesReturnSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setReturnIndex(model.getReturnIndex());
        soapModel.setDispatchOrderIndex(model.getDispatchOrderIndex());
        soapModel.setRefundTotal(model.getRefundTotal());
        soapModel.setDateOfReturn(model.getDateOfReturn());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setDownloadFilePath(model.getDownloadFilePath());
        return soapModel;
    }


    public static SalesReturnSoap[] toSoapModels(SalesReturn[] models)
    {
        SalesReturnSoap[] soapModels = new SalesReturnSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SalesReturnSoap[][] toSoapModels(SalesReturn[][] models)
    {
        SalesReturnSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SalesReturnSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SalesReturnSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SalesReturnSoap[] toSoapModels(List<SalesReturn> models)
    {
        List<SalesReturnSoap> soapModels = new ArrayList<SalesReturnSoap>(models.size());
        for (SalesReturn model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SalesReturnSoap[soapModels.size()]);
    }


    public SalesReturnSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _returnIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setReturnIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getReturnIndex()
    {
        return _returnIndex;
    }


    public void setReturnIndex(long returnIndex)
    {
        _returnIndex = returnIndex;
    }


    public long getDispatchOrderIndex()
    {
        return _dispatchOrderIndex;
    }


    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        _dispatchOrderIndex = dispatchOrderIndex;
    }


    public double getRefundTotal()
    {
        return _refundTotal;
    }


    public void setRefundTotal(double refundTotal)
    {
        _refundTotal = refundTotal;
    }


    public Date getDateOfReturn()
    {
        return _dateOfReturn;
    }


    public void setDateOfReturn(Date dateOfReturn)
    {
        _dateOfReturn = dateOfReturn;
    }


    public long getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(long performedBy)
    {
        _performedBy = performedBy;
    }


    public String getDownloadFilePath()
    {
        return _downloadFilePath;
    }


    public void setDownloadFilePath(String downloadFilePath)
    {
        _downloadFilePath = downloadFilePath;
    }

    private long _companyId;
    private long _returnIndex;
    private long _dispatchOrderIndex;
    private double _refundTotal;
    private Date _dateOfReturn;
    private long _performedBy;
    private String _downloadFilePath;
}