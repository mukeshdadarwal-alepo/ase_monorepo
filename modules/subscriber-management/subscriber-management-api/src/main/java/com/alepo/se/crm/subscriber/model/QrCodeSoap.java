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
 * {@link com.alepo.se.crm.subscriber.service.http.QrCodeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class QrCodeSoap implements Serializable
{

    public static QrCodeSoap toSoapModel(QrCode model)
    {
        QrCodeSoap soapModel = new QrCodeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setQrCodeIndex(model.getQrCodeIndex());
        soapModel.setGenerateDate(model.getGenerateDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setSentTime(model.getSentTime());
        soapModel.setStatus(model.getStatus());
        soapModel.setQrcodeString(model.getQrcodeString());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setEntity(model.getEntity());
        soapModel.setEntityIndex(model.getEntityIndex());
        return soapModel;
    }


    public static QrCodeSoap[] toSoapModels(QrCode[] models)
    {
        QrCodeSoap[] soapModels = new QrCodeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static QrCodeSoap[][] toSoapModels(QrCode[][] models)
    {
        QrCodeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new QrCodeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new QrCodeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static QrCodeSoap[] toSoapModels(List<QrCode> models)
    {
        List<QrCodeSoap> soapModels = new ArrayList<QrCodeSoap>(models.size());
        for (QrCode model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new QrCodeSoap[soapModels.size()]);
    }


    public QrCodeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _qrCodeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setQrCodeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getQrCodeIndex()
    {
        return _qrCodeIndex;
    }


    public void setQrCodeIndex(long qrCodeIndex)
    {
        _qrCodeIndex = qrCodeIndex;
    }


    public Date getGenerateDate()
    {
        return _generateDate;
    }


    public void setGenerateDate(Date generateDate)
    {
        _generateDate = generateDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public Date getSentTime()
    {
        return _sentTime;
    }


    public void setSentTime(Date sentTime)
    {
        _sentTime = sentTime;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public String getQrcodeString()
    {
        return _qrcodeString;
    }


    public void setQrcodeString(String qrcodeString)
    {
        _qrcodeString = qrcodeString;
    }


    public Long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getEntity()
    {
        return _entity;
    }


    public void setEntity(String entity)
    {
        _entity = entity;
    }


    public Long getEntityIndex()
    {
        return _entityIndex;
    }


    public void setEntityIndex(Long entityIndex)
    {
        _entityIndex = entityIndex;
    }

    private long _companyId;
    private long _qrCodeIndex;
    private Date _generateDate;
    private Date _expiryDate;
    private Date _sentTime;
    private int _status;
    private String _qrcodeString;
    private Long _subscriberIndex;
    private String _entity;
    private Long _entityIndex;
}