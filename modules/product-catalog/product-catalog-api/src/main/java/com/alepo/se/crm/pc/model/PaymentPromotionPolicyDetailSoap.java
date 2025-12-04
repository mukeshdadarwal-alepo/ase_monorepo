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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.PaymentPromotionPolicyDetailServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentPromotionPolicyDetailSoap implements Serializable
{

    public static PaymentPromotionPolicyDetailSoap toSoapModel(PaymentPromotionPolicyDetail model)
    {
        PaymentPromotionPolicyDetailSoap soapModel = new PaymentPromotionPolicyDetailSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPromotionDetailIndex(model.getPromotionDetailIndex());
        soapModel.setPromotionIndex(model.getPromotionIndex());
        soapModel.setMinAmount(model.getMinAmount());
        soapModel.setMaxAmount(model.getMaxAmount());
        soapModel.setCashback(model.getCashback());
        soapModel.setCashbackType(model.getCashbackType());
        soapModel.setRewardPoints(model.getRewardPoints());
        return soapModel;
    }


    public static PaymentPromotionPolicyDetailSoap[] toSoapModels(PaymentPromotionPolicyDetail[] models)
    {
        PaymentPromotionPolicyDetailSoap[] soapModels = new PaymentPromotionPolicyDetailSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentPromotionPolicyDetailSoap[][] toSoapModels(PaymentPromotionPolicyDetail[][] models)
    {
        PaymentPromotionPolicyDetailSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentPromotionPolicyDetailSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentPromotionPolicyDetailSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentPromotionPolicyDetailSoap[] toSoapModels(List<PaymentPromotionPolicyDetail> models)
    {
        List<PaymentPromotionPolicyDetailSoap> soapModels = new ArrayList<PaymentPromotionPolicyDetailSoap>(models.size());
        for (PaymentPromotionPolicyDetail model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentPromotionPolicyDetailSoap[soapModels.size()]);
    }


    public PaymentPromotionPolicyDetailSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _promotionDetailIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPromotionDetailIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPromotionDetailIndex()
    {
        return _promotionDetailIndex;
    }


    public void setPromotionDetailIndex(long promotionDetailIndex)
    {
        _promotionDetailIndex = promotionDetailIndex;
    }


    public long getPromotionIndex()
    {
        return _promotionIndex;
    }


    public void setPromotionIndex(long promotionIndex)
    {
        _promotionIndex = promotionIndex;
    }


    public Double getMinAmount()
    {
        return _minAmount;
    }


    public void setMinAmount(Double minAmount)
    {
        _minAmount = minAmount;
    }


    public Double getMaxAmount()
    {
        return _maxAmount;
    }


    public void setMaxAmount(Double maxAmount)
    {
        _maxAmount = maxAmount;
    }


    public Double getCashback()
    {
        return _cashback;
    }


    public void setCashback(Double cashback)
    {
        _cashback = cashback;
    }


    public int getCashbackType()
    {
        return _cashbackType;
    }


    public void setCashbackType(int cashbackType)
    {
        _cashbackType = cashbackType;
    }


    public int getRewardPoints()
    {
        return _rewardPoints;
    }


    public void setRewardPoints(int rewardPoints)
    {
        _rewardPoints = rewardPoints;
    }

    private long _companyId;
    private long _promotionDetailIndex;
    private long _promotionIndex;
    private Double _minAmount;
    private Double _maxAmount;
    private Double _cashback;
    private int _cashbackType;
    private int _rewardPoints;
}