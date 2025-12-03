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
 * {@link com.alepo.se.crm.inventory.service.http.AirtimeReversalsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AirtimeReversalsSoap implements Serializable
{

    public static AirtimeReversalsSoap toSoapModel(AirtimeReversals model)
    {
        AirtimeReversalsSoap soapModel = new AirtimeReversalsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAirtimeReversalIndex(model.getAirtimeReversalIndex());
        soapModel.setSalesOrderIndex(model.getSalesOrderIndex());
        soapModel.setDispatchOrderDetailIndex(model.getDispatchOrderDetailIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setSystemUserIndex(model.getSystemUserIndex());
        soapModel.setSerialNumber(model.getSerialNumber());
        soapModel.setTransactionDate(model.getTransactionDate());
        soapModel.setComments(model.getComments());
        soapModel.setDebitedFrom(model.getDebitedFrom());
        soapModel.setCreditedTo(model.getCreditedTo());
        soapModel.setGlCode(model.getGlCode());
        soapModel.setRemark(model.getRemark());
        soapModel.setRewardPoints(model.getRewardPoints());
        return soapModel;
    }


    public static AirtimeReversalsSoap[] toSoapModels(AirtimeReversals[] models)
    {
        AirtimeReversalsSoap[] soapModels = new AirtimeReversalsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AirtimeReversalsSoap[][] toSoapModels(AirtimeReversals[][] models)
    {
        AirtimeReversalsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AirtimeReversalsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AirtimeReversalsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AirtimeReversalsSoap[] toSoapModels(List<AirtimeReversals> models)
    {
        List<AirtimeReversalsSoap> soapModels = new ArrayList<AirtimeReversalsSoap>(models.size());
        for (AirtimeReversals model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AirtimeReversalsSoap[soapModels.size()]);
    }


    public AirtimeReversalsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _airtimeReversalIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAirtimeReversalIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAirtimeReversalIndex()
    {
        return _airtimeReversalIndex;
    }


    public void setAirtimeReversalIndex(long airtimeReversalIndex)
    {
        _airtimeReversalIndex = airtimeReversalIndex;
    }


    public long getSalesOrderIndex()
    {
        return _salesOrderIndex;
    }


    public void setSalesOrderIndex(long salesOrderIndex)
    {
        _salesOrderIndex = salesOrderIndex;
    }


    public long getDispatchOrderDetailIndex()
    {
        return _dispatchOrderDetailIndex;
    }


    public void setDispatchOrderDetailIndex(long dispatchOrderDetailIndex)
    {
        _dispatchOrderDetailIndex = dispatchOrderDetailIndex;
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


    public String getSerialNumber()
    {
        return _serialNumber;
    }


    public void setSerialNumber(String serialNumber)
    {
        _serialNumber = serialNumber;
    }


    public Date getTransactionDate()
    {
        return _transactionDate;
    }


    public void setTransactionDate(Date transactionDate)
    {
        _transactionDate = transactionDate;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public long getDebitedFrom()
    {
        return _debitedFrom;
    }


    public void setDebitedFrom(long debitedFrom)
    {
        _debitedFrom = debitedFrom;
    }


    public long getCreditedTo()
    {
        return _creditedTo;
    }


    public void setCreditedTo(long creditedTo)
    {
        _creditedTo = creditedTo;
    }


    public int getGlCode()
    {
        return _glCode;
    }


    public void setGlCode(int glCode)
    {
        _glCode = glCode;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public String getRewardPoints()
    {
        return _rewardPoints;
    }


    public void setRewardPoints(String rewardPoints)
    {
        _rewardPoints = rewardPoints;
    }

    private long _companyId;
    private long _airtimeReversalIndex;
    private long _salesOrderIndex;
    private long _dispatchOrderDetailIndex;
    private long _affiliateIndex;
    private long _systemUserIndex;
    private String _serialNumber;
    private Date _transactionDate;
    private String _comments;
    private long _debitedFrom;
    private long _creditedTo;
    private int _glCode;
    private String _remark;
    private String _rewardPoints;
}