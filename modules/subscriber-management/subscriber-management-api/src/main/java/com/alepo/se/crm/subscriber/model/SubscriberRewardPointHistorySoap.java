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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberRewardPointHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberRewardPointHistorySoap implements Serializable
{

    public static SubscriberRewardPointHistorySoap toSoapModel(SubscriberRewardPointHistory model)
    {
        SubscriberRewardPointHistorySoap soapModel = new SubscriberRewardPointHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRewardPointHistoryIndex(model.getRewardPointHistoryIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setPcOfferName(model.getPcOfferName());
        soapModel.setOperationCode(model.getOperationCode());
        soapModel.setRewardPoints(model.getRewardPoints());
        return soapModel;
    }


    public static SubscriberRewardPointHistorySoap[] toSoapModels(SubscriberRewardPointHistory[] models)
    {
        SubscriberRewardPointHistorySoap[] soapModels = new SubscriberRewardPointHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberRewardPointHistorySoap[][] toSoapModels(SubscriberRewardPointHistory[][] models)
    {
        SubscriberRewardPointHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberRewardPointHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberRewardPointHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberRewardPointHistorySoap[] toSoapModels(List<SubscriberRewardPointHistory> models)
    {
        List<SubscriberRewardPointHistorySoap> soapModels = new ArrayList<SubscriberRewardPointHistorySoap>(models.size());
        for (SubscriberRewardPointHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberRewardPointHistorySoap[soapModels.size()]);
    }


    public SubscriberRewardPointHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _rewardPointHistoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRewardPointHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRewardPointHistoryIndex()
    {
        return _rewardPointHistoryIndex;
    }


    public void setRewardPointHistoryIndex(long rewardPointHistoryIndex)
    {
        _rewardPointHistoryIndex = rewardPointHistoryIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public String getPcOfferName()
    {
        return _pcOfferName;
    }


    public void setPcOfferName(String pcOfferName)
    {
        _pcOfferName = pcOfferName;
    }


    public String getOperationCode()
    {
        return _operationCode;
    }


    public void setOperationCode(String operationCode)
    {
        _operationCode = operationCode;
    }


    public Long getRewardPoints()
    {
        return _rewardPoints;
    }


    public void setRewardPoints(Long rewardPoints)
    {
        _rewardPoints = rewardPoints;
    }

    private long _companyId;
    private long _rewardPointHistoryIndex;
    private long _userIndex;
    private long _serviceOptionIndex;
    private String _pcOfferName;
    private String _operationCode;
    private Long _rewardPoints;
}