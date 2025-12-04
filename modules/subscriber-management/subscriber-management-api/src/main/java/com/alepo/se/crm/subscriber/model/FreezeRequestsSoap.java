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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.FreezeRequestsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class FreezeRequestsSoap implements Serializable
{

    public static FreezeRequestsSoap toSoapModel(FreezeRequests model)
    {
        FreezeRequestsSoap soapModel = new FreezeRequestsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setFreezeRequestIndex(model.getFreezeRequestIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setFreezeRequestDate(model.getFreezeRequestDate());
        soapModel.setStartFreezeDate(model.getStartFreezeDate());
        soapModel.setEndFreezeDate(model.getEndFreezeDate());
        soapModel.setUnFreezeRequestDate(model.getUnFreezeRequestDate());
        soapModel.setStatus(model.getStatus());
        soapModel.setProcessingFee(model.getProcessingFee());
        soapModel.setOperationComments(model.getOperationComments());
        soapModel.setUnFreezeComments(model.getUnFreezeComments());
        soapModel.setResponseCode(model.getResponseCode());
        soapModel.setResponseMessage(model.getResponseMessage());
        return soapModel;
    }


    public static FreezeRequestsSoap[] toSoapModels(FreezeRequests[] models)
    {
        FreezeRequestsSoap[] soapModels = new FreezeRequestsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static FreezeRequestsSoap[][] toSoapModels(FreezeRequests[][] models)
    {
        FreezeRequestsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new FreezeRequestsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new FreezeRequestsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static FreezeRequestsSoap[] toSoapModels(List<FreezeRequests> models)
    {
        List<FreezeRequestsSoap> soapModels = new ArrayList<FreezeRequestsSoap>(models.size());
        for (FreezeRequests model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new FreezeRequestsSoap[soapModels.size()]);
    }


    public FreezeRequestsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _freezeRequestIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setFreezeRequestIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getFreezeRequestIndex()
    {
        return _freezeRequestIndex;
    }


    public void setFreezeRequestIndex(long freezeRequestIndex)
    {
        _freezeRequestIndex = freezeRequestIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public Date getFreezeRequestDate()
    {
        return _freezeRequestDate;
    }


    public void setFreezeRequestDate(Date freezeRequestDate)
    {
        _freezeRequestDate = freezeRequestDate;
    }


    public Date getStartFreezeDate()
    {
        return _startFreezeDate;
    }


    public void setStartFreezeDate(Date startFreezeDate)
    {
        _startFreezeDate = startFreezeDate;
    }


    public Date getEndFreezeDate()
    {
        return _endFreezeDate;
    }


    public void setEndFreezeDate(Date endFreezeDate)
    {
        _endFreezeDate = endFreezeDate;
    }


    public Date getUnFreezeRequestDate()
    {
        return _unFreezeRequestDate;
    }


    public void setUnFreezeRequestDate(Date unFreezeRequestDate)
    {
        _unFreezeRequestDate = unFreezeRequestDate;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public double getProcessingFee()
    {
        return _processingFee;
    }


    public void setProcessingFee(double processingFee)
    {
        _processingFee = processingFee;
    }


    public String getOperationComments()
    {
        return _operationComments;
    }


    public void setOperationComments(String operationComments)
    {
        _operationComments = operationComments;
    }


    public String getUnFreezeComments()
    {
        return _unFreezeComments;
    }


    public void setUnFreezeComments(String unFreezeComments)
    {
        _unFreezeComments = unFreezeComments;
    }


    public String getResponseCode()
    {
        return _responseCode;
    }


    public void setResponseCode(String responseCode)
    {
        _responseCode = responseCode;
    }


    public String getResponseMessage()
    {
        return _responseMessage;
    }


    public void setResponseMessage(String responseMessage)
    {
        _responseMessage = responseMessage;
    }

    private long _companyId;
    private long _freezeRequestIndex;
    private long _subscriberIndex;
    private Date _freezeRequestDate;
    private Date _startFreezeDate;
    private Date _endFreezeDate;
    private Date _unFreezeRequestDate;
    private int _status;
    private double _processingFee;
    private String _operationComments;
    private String _unFreezeComments;
    private String _responseCode;
    private String _responseMessage;
}