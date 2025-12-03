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
 * {@link com.alepo.se.crm.subscriber.service.http.BillingAllowancePromotionServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillingAllowancePromotionSoap implements Serializable
{

    public static BillingAllowancePromotionSoap toSoapModel(BillingAllowancePromotion model)
    {
        BillingAllowancePromotionSoap soapModel = new BillingAllowancePromotionSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPromotionIndex(model.getPromotionIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setOfferId(model.getOfferId());
        soapModel.setPromotionDate(model.getPromotionDate());
        soapModel.setPromotionApplied(model.isPromotionApplied());
        soapModel.setPromotionappliedDate(model.getPromotionappliedDate());
        soapModel.setRetryCount(model.getRetryCount());
        return soapModel;
    }


    public static BillingAllowancePromotionSoap[] toSoapModels(BillingAllowancePromotion[] models)
    {
        BillingAllowancePromotionSoap[] soapModels = new BillingAllowancePromotionSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillingAllowancePromotionSoap[][] toSoapModels(BillingAllowancePromotion[][] models)
    {
        BillingAllowancePromotionSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillingAllowancePromotionSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillingAllowancePromotionSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillingAllowancePromotionSoap[] toSoapModels(List<BillingAllowancePromotion> models)
    {
        List<BillingAllowancePromotionSoap> soapModels = new ArrayList<BillingAllowancePromotionSoap>(models.size());
        for (BillingAllowancePromotion model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillingAllowancePromotionSoap[soapModels.size()]);
    }


    public BillingAllowancePromotionSoap()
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


    public Long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getOfferId()
    {
        return _offerId;
    }


    public void setOfferId(String offerId)
    {
        _offerId = offerId;
    }


    public Date getPromotionDate()
    {
        return _promotionDate;
    }


    public void setPromotionDate(Date promotionDate)
    {
        _promotionDate = promotionDate;
    }


    public boolean getPromotionApplied()
    {
        return _promotionApplied;
    }


    public boolean isPromotionApplied()
    {
        return _promotionApplied;
    }


    public void setPromotionApplied(boolean promotionApplied)
    {
        _promotionApplied = promotionApplied;
    }


    public Date getPromotionappliedDate()
    {
        return _promotionappliedDate;
    }


    public void setPromotionappliedDate(Date promotionappliedDate)
    {
        _promotionappliedDate = promotionappliedDate;
    }


    public int getRetryCount()
    {
        return _retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        _retryCount = retryCount;
    }

    private long _companyId;
    private long _promotionIndex;
    private Long _subscriberIndex;
    private String _offerId;
    private Date _promotionDate;
    private boolean _promotionApplied;
    private Date _promotionappliedDate;
    private int _retryCount;
}