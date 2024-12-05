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
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberRewardPointServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberRewardPointSoap implements Serializable
{

    public static SubscriberRewardPointSoap toSoapModel(SubscriberRewardPoint model)
    {
        SubscriberRewardPointSoap soapModel = new SubscriberRewardPointSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRewardPointIndex(model.getRewardPointIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setEarnedDate(model.getEarnedDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setRewardPoint(model.getRewardPoint());
        soapModel.setExpired(model.isExpired());
        return soapModel;
    }


    public static SubscriberRewardPointSoap[] toSoapModels(SubscriberRewardPoint[] models)
    {
        SubscriberRewardPointSoap[] soapModels = new SubscriberRewardPointSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberRewardPointSoap[][] toSoapModels(SubscriberRewardPoint[][] models)
    {
        SubscriberRewardPointSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberRewardPointSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberRewardPointSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberRewardPointSoap[] toSoapModels(List<SubscriberRewardPoint> models)
    {
        List<SubscriberRewardPointSoap> soapModels = new ArrayList<SubscriberRewardPointSoap>(models.size());
        for (SubscriberRewardPoint model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberRewardPointSoap[soapModels.size()]);
    }


    public SubscriberRewardPointSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _rewardPointIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRewardPointIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRewardPointIndex()
    {
        return _rewardPointIndex;
    }


    public void setRewardPointIndex(long rewardPointIndex)
    {
        _rewardPointIndex = rewardPointIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public Date getEarnedDate()
    {
        return _earnedDate;
    }


    public void setEarnedDate(Date earnedDate)
    {
        _earnedDate = earnedDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public long getRewardPoint()
    {
        return _rewardPoint;
    }


    public void setRewardPoint(long rewardPoint)
    {
        _rewardPoint = rewardPoint;
    }


    public boolean getExpired()
    {
        return _expired;
    }


    public boolean isExpired()
    {
        return _expired;
    }


    public void setExpired(boolean expired)
    {
        _expired = expired;
    }

    private long _companyId;
    private long _rewardPointIndex;
    private long _subscriberIndex;
    private Date _earnedDate;
    private Date _expiryDate;
    private long _rewardPoint;
    private boolean _expired;
}