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
 * {@link com.alepo.se.crm.subscriber.service.http.RecurringGiftTransferServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RecurringGiftTransferSoap implements Serializable
{

    public static RecurringGiftTransferSoap toSoapModel(RecurringGiftTransfer model)
    {
        RecurringGiftTransferSoap soapModel = new RecurringGiftTransferSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecurringGiftTransferIndex(model.getRecurringGiftTransferIndex());
        soapModel.setGifterSubscriptionIdentifier(model.getGifterSubscriptionIdentifier());
        soapModel.setGifterSubscriberIndex(model.getGifterSubscriberIndex());
        soapModel.setGifteeSubscriptionIdentifier(model.getGifteeSubscriptionIdentifier());
        soapModel.setGifteeSubscriberIndex(model.getGifteeSubscriberIndex());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setAmountToTransfer(model.getAmountToTransfer());
        soapModel.setUnit(model.getUnit());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setCustominfo1(model.getCustominfo1());
        soapModel.setCustominfo2(model.getCustominfo2());
        soapModel.setAccType(model.getAccType());
        soapModel.setComments(model.getComments());
        return soapModel;
    }


    public static RecurringGiftTransferSoap[] toSoapModels(RecurringGiftTransfer[] models)
    {
        RecurringGiftTransferSoap[] soapModels = new RecurringGiftTransferSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RecurringGiftTransferSoap[][] toSoapModels(RecurringGiftTransfer[][] models)
    {
        RecurringGiftTransferSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RecurringGiftTransferSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RecurringGiftTransferSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RecurringGiftTransferSoap[] toSoapModels(List<RecurringGiftTransfer> models)
    {
        List<RecurringGiftTransferSoap> soapModels = new ArrayList<RecurringGiftTransferSoap>(models.size());
        for (RecurringGiftTransfer model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RecurringGiftTransferSoap[soapModels.size()]);
    }


    public RecurringGiftTransferSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recurringGiftTransferIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRecurringGiftTransferIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecurringGiftTransferIndex()
    {
        return _recurringGiftTransferIndex;
    }


    public void setRecurringGiftTransferIndex(long recurringGiftTransferIndex)
    {
        _recurringGiftTransferIndex = recurringGiftTransferIndex;
    }


    public String getGifterSubscriptionIdentifier()
    {
        return _gifterSubscriptionIdentifier;
    }


    public void setGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier)
    {
        _gifterSubscriptionIdentifier = gifterSubscriptionIdentifier;
    }


    public long getGifterSubscriberIndex()
    {
        return _gifterSubscriberIndex;
    }


    public void setGifterSubscriberIndex(long gifterSubscriberIndex)
    {
        _gifterSubscriberIndex = gifterSubscriberIndex;
    }


    public String getGifteeSubscriptionIdentifier()
    {
        return _gifteeSubscriptionIdentifier;
    }


    public void setGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier)
    {
        _gifteeSubscriptionIdentifier = gifteeSubscriptionIdentifier;
    }


    public long getGifteeSubscriberIndex()
    {
        return _gifteeSubscriberIndex;
    }


    public void setGifteeSubscriberIndex(long gifteeSubscriberIndex)
    {
        _gifteeSubscriberIndex = gifteeSubscriberIndex;
    }


    public long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public long getAmountToTransfer()
    {
        return _amountToTransfer;
    }


    public void setAmountToTransfer(long amountToTransfer)
    {
        _amountToTransfer = amountToTransfer;
    }


    public String getUnit()
    {
        return _unit;
    }


    public void setUnit(String unit)
    {
        _unit = unit;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getCustominfo1()
    {
        return _Custominfo1;
    }


    public void setCustominfo1(String Custominfo1)
    {
        _Custominfo1 = Custominfo1;
    }


    public String getCustominfo2()
    {
        return _Custominfo2;
    }


    public void setCustominfo2(String Custominfo2)
    {
        _Custominfo2 = Custominfo2;
    }


    public String getAccType()
    {
        return _accType;
    }


    public void setAccType(String accType)
    {
        _accType = accType;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }

    private long _companyId;
    private long _recurringGiftTransferIndex;
    private String _gifterSubscriptionIdentifier;
    private long _gifterSubscriberIndex;
    private String _gifteeSubscriptionIdentifier;
    private long _gifteeSubscriberIndex;
    private long _bankTypeIndex;
    private long _amountToTransfer;
    private String _unit;
    private Date _transactionDate;
    private String _Custominfo1;
    private String _Custominfo2;
    private String _accType;
    private String _comments;
}