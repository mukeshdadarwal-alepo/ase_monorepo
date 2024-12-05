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
 * {@link com.alepo.se.crm.subscriber.service.http.CreditTransferHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CreditTransferHistorySoap implements Serializable
{

    public static CreditTransferHistorySoap toSoapModel(CreditTransferHistory model)
    {
        CreditTransferHistorySoap soapModel = new CreditTransferHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHistoryIndex(model.getHistoryIndex());
        soapModel.setSourceSubscriberIndex(model.getSourceSubscriberIndex());
        soapModel.setDestSubscriberIndex(model.getDestSubscriberIndex());
        soapModel.setTransferFee(model.getTransferFee());
        soapModel.setDataAllowance(model.getDataAllowance());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setBalanceTransferred(model.getBalanceTransferred());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setRemark(model.getRemark());
        soapModel.setComments(model.getComments());
        soapModel.setGifterSubscriptionIdentifier(model.getGifterSubscriptionIdentifier());
        soapModel.setGifteeSubscriptionIdentifier(model.getGifteeSubscriptionIdentifier());
        return soapModel;
    }


    public static CreditTransferHistorySoap[] toSoapModels(CreditTransferHistory[] models)
    {
        CreditTransferHistorySoap[] soapModels = new CreditTransferHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CreditTransferHistorySoap[][] toSoapModels(CreditTransferHistory[][] models)
    {
        CreditTransferHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CreditTransferHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CreditTransferHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CreditTransferHistorySoap[] toSoapModels(List<CreditTransferHistory> models)
    {
        List<CreditTransferHistorySoap> soapModels = new ArrayList<CreditTransferHistorySoap>(models.size());
        for (CreditTransferHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CreditTransferHistorySoap[soapModels.size()]);
    }


    public CreditTransferHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _historyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getHistoryIndex()
    {
        return _historyIndex;
    }


    public void setHistoryIndex(long historyIndex)
    {
        _historyIndex = historyIndex;
    }


    public Long getSourceSubscriberIndex()
    {
        return _sourceSubscriberIndex;
    }


    public void setSourceSubscriberIndex(Long sourceSubscriberIndex)
    {
        _sourceSubscriberIndex = sourceSubscriberIndex;
    }


    public Long getDestSubscriberIndex()
    {
        return _destSubscriberIndex;
    }


    public void setDestSubscriberIndex(Long destSubscriberIndex)
    {
        _destSubscriberIndex = destSubscriberIndex;
    }


    public Double getTransferFee()
    {
        return _transferFee;
    }


    public void setTransferFee(Double transferFee)
    {
        _transferFee = transferFee;
    }


    public Double getDataAllowance()
    {
        return _dataAllowance;
    }


    public void setDataAllowance(Double dataAllowance)
    {
        _dataAllowance = dataAllowance;
    }


    public Long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(Long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public Double getBalanceTransferred()
    {
        return _balanceTransferred;
    }


    public void setBalanceTransferred(Double balanceTransferred)
    {
        _balanceTransferred = balanceTransferred;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public String getGifterSubscriptionIdentifier()
    {
        return _gifterSubscriptionIdentifier;
    }


    public void setGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier)
    {
        _gifterSubscriptionIdentifier = gifterSubscriptionIdentifier;
    }


    public String getGifteeSubscriptionIdentifier()
    {
        return _gifteeSubscriptionIdentifier;
    }


    public void setGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier)
    {
        _gifteeSubscriptionIdentifier = gifteeSubscriptionIdentifier;
    }

    private long _companyId;
    private long _historyIndex;
    private Long _sourceSubscriberIndex;
    private Long _destSubscriberIndex;
    private Double _transferFee;
    private Double _dataAllowance;
    private Long _bankTypeIndex;
    private Double _balanceTransferred;
    private Date _transactionDate;
    private String _remark;
    private String _comments;
    private String _gifterSubscriptionIdentifier;
    private String _gifteeSubscriptionIdentifier;
}