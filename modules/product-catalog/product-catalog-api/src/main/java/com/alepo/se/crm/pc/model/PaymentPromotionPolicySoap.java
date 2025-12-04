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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.PaymentPromotionPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PaymentPromotionPolicySoap implements Serializable
{

    public static PaymentPromotionPolicySoap toSoapModel(PaymentPromotionPolicy model)
    {
        PaymentPromotionPolicySoap soapModel = new PaymentPromotionPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPromotionIndex(model.getPromotionIndex());
        soapModel.setPaymentMethod(model.getPaymentMethod());
        soapModel.setDescription(model.getDescription());
        soapModel.setAvailableFrom(model.getAvailableFrom());
        soapModel.setAvailableUpto(model.getAvailableUpto());
        soapModel.setPromotionType(model.getPromotionType());
        soapModel.setCreateDate(model.getCreateDate());
        return soapModel;
    }


    public static PaymentPromotionPolicySoap[] toSoapModels(PaymentPromotionPolicy[] models)
    {
        PaymentPromotionPolicySoap[] soapModels = new PaymentPromotionPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PaymentPromotionPolicySoap[][] toSoapModels(PaymentPromotionPolicy[][] models)
    {
        PaymentPromotionPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PaymentPromotionPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PaymentPromotionPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PaymentPromotionPolicySoap[] toSoapModels(List<PaymentPromotionPolicy> models)
    {
        List<PaymentPromotionPolicySoap> soapModels = new ArrayList<PaymentPromotionPolicySoap>(models.size());
        for (PaymentPromotionPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PaymentPromotionPolicySoap[soapModels.size()]);
    }


    public PaymentPromotionPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _promotionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPromotionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPromotionIndex()
    {
        return _promotionIndex;
    }


    public void setPromotionIndex(long promotionIndex)
    {
        _promotionIndex = promotionIndex;
    }


    public long getPaymentMethod()
    {
        return _paymentMethod;
    }


    public void setPaymentMethod(long paymentMethod)
    {
        _paymentMethod = paymentMethod;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public Date getAvailableFrom()
    {
        return _availableFrom;
    }


    public void setAvailableFrom(Date availableFrom)
    {
        _availableFrom = availableFrom;
    }


    public Date getAvailableUpto()
    {
        return _availableUpto;
    }


    public void setAvailableUpto(Date availableUpto)
    {
        _availableUpto = availableUpto;
    }


    public int getPromotionType()
    {
        return _promotionType;
    }


    public void setPromotionType(int promotionType)
    {
        _promotionType = promotionType;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }

    private long _companyId;
    private long _promotionIndex;
    private long _paymentMethod;
    private String _description;
    private Date _availableFrom;
    private Date _availableUpto;
    private int _promotionType;
    private Date _createDate;
}