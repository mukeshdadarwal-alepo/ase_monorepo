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
package com.alepo.se.crm.reseller.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.reseller.service.http.AffiliateCommissionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AffiliateCommissionSoap implements Serializable
{

    public static AffiliateCommissionSoap toSoapModel(AffiliateCommission model)
    {
        AffiliateCommissionSoap soapModel = new AffiliateCommissionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAffiliateCommissionIndex(model.getAffiliateCommissionIndex());
        soapModel.setAffiliateUserIndex(model.getAffiliateUserIndex());
        soapModel.setBillIndex(model.getBillIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setCommissionAmount(model.getCommissionAmount());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setCommissionPer(model.getCommissionPer());
        soapModel.setLocationId(model.getLocationId());
        return soapModel;
    }


    public static AffiliateCommissionSoap[] toSoapModels(AffiliateCommission[] models)
    {
        AffiliateCommissionSoap[] soapModels = new AffiliateCommissionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AffiliateCommissionSoap[][] toSoapModels(AffiliateCommission[][] models)
    {
        AffiliateCommissionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AffiliateCommissionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AffiliateCommissionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AffiliateCommissionSoap[] toSoapModels(List<AffiliateCommission> models)
    {
        List<AffiliateCommissionSoap> soapModels = new ArrayList<AffiliateCommissionSoap>(models.size());
        for (AffiliateCommission model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AffiliateCommissionSoap[soapModels.size()]);
    }


    public AffiliateCommissionSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _affiliateCommissionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAffiliateCommissionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAffiliateCommissionIndex()
    {
        return _affiliateCommissionIndex;
    }


    public void setAffiliateCommissionIndex(long affiliateCommissionIndex)
    {
        _affiliateCommissionIndex = affiliateCommissionIndex;
    }


    public int getAffiliateUserIndex()
    {
        return _affiliateUserIndex;
    }


    public void setAffiliateUserIndex(int affiliateUserIndex)
    {
        _affiliateUserIndex = affiliateUserIndex;
    }


    public int getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(int billIndex)
    {
        _billIndex = billIndex;
    }


    public int getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(int userIndex)
    {
        _userIndex = userIndex;
    }


    public float getCommissionAmount()
    {
        return _commissionAmount;
    }


    public void setCommissionAmount(float commissionAmount)
    {
        _commissionAmount = commissionAmount;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public int getCommissionPer()
    {
        return _commissionPer;
    }


    public void setCommissionPer(int commissionPer)
    {
        _commissionPer = commissionPer;
    }


    public int getLocationId()
    {
        return _locationId;
    }


    public void setLocationId(int locationId)
    {
        _locationId = locationId;
    }

    private long _companyId;
    private long _affiliateCommissionIndex;
    private int _affiliateUserIndex;
    private int _billIndex;
    private int _userIndex;
    private float _commissionAmount;
    private Date _createDate;
    private int _commissionPer;
    private int _locationId;
}