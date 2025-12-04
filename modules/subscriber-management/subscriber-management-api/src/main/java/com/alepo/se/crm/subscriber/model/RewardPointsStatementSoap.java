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
 * {@link com.alepo.se.crm.subscriber.service.http.RewardPointsStatementServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RewardPointsStatementSoap implements Serializable
{

    public static RewardPointsStatementSoap toSoapModel(RewardPointsStatement model)
    {
        RewardPointsStatementSoap soapModel = new RewardPointsStatementSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHistoryIndex(model.getHistoryIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setTransactionValue(model.getTransactionValue());
        soapModel.setTransactionType(model.getTransactionType());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        soapModel.setOfferName(model.getOfferName());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setComments(model.getComments());
        soapModel.setPaymentNumber(model.getPaymentNumber());
        return soapModel;
    }


    public static RewardPointsStatementSoap[] toSoapModels(RewardPointsStatement[] models)
    {
        RewardPointsStatementSoap[] soapModels = new RewardPointsStatementSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RewardPointsStatementSoap[][] toSoapModels(RewardPointsStatement[][] models)
    {
        RewardPointsStatementSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RewardPointsStatementSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RewardPointsStatementSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RewardPointsStatementSoap[] toSoapModels(List<RewardPointsStatement> models)
    {
        List<RewardPointsStatementSoap> soapModels = new ArrayList<RewardPointsStatementSoap>(models.size());
        for (RewardPointsStatement model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RewardPointsStatementSoap[soapModels.size()]);
    }


    public RewardPointsStatementSoap()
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


    public Long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public Long getTransactionValue()
    {
        return _transactionValue;
    }


    public void setTransactionValue(Long transactionValue)
    {
        _transactionValue = transactionValue;
    }


    public String getTransactionType()
    {
        return _transactionType;
    }


    public void setTransactionType(String transactionType)
    {
        _transactionType = transactionType;
    }


    public Long getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(Long operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }


    public String getOfferName()
    {
        return _offerName;
    }


    public void setOfferName(String offerName)
    {
        _offerName = offerName;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public Long getPaymentNumber()
    {
        return _paymentNumber;
    }


    public void setPaymentNumber(Long paymentNumber)
    {
        _paymentNumber = paymentNumber;
    }

    private long _companyId;
    private long _historyIndex;
    private Long _subscriberIndex;
    private Long _transactionValue;
    private String _transactionType;
    private Long _operationsEventIndex;
    private String _offerName;
    private Date _transactionDate;
    private Date _expiryDate;
    private String _performedBy;
    private String _comments;
    private Long _paymentNumber;
}