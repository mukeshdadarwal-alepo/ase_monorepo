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
 * {@link com.alepo.se.crm.pc.service.http.RewardPointPoliciesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RewardPointPoliciesSoap implements Serializable
{

    public static RewardPointPoliciesSoap toSoapModel(RewardPointPolicies model)
    {
        RewardPointPoliciesSoap soapModel = new RewardPointPoliciesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRewardPointPolicyIndex(model.getRewardPointPolicyIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setRewardPoints(model.getRewardPoints());
        soapModel.setAmount(model.getAmount());
        return soapModel;
    }


    public static RewardPointPoliciesSoap[] toSoapModels(RewardPointPolicies[] models)
    {
        RewardPointPoliciesSoap[] soapModels = new RewardPointPoliciesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RewardPointPoliciesSoap[][] toSoapModels(RewardPointPolicies[][] models)
    {
        RewardPointPoliciesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RewardPointPoliciesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RewardPointPoliciesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RewardPointPoliciesSoap[] toSoapModels(List<RewardPointPolicies> models)
    {
        List<RewardPointPoliciesSoap> soapModels = new ArrayList<RewardPointPoliciesSoap>(models.size());
        for (RewardPointPolicies model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RewardPointPoliciesSoap[soapModels.size()]);
    }


    public RewardPointPoliciesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _rewardPointPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRewardPointPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRewardPointPolicyIndex()
    {
        return _rewardPointPolicyIndex;
    }


    public void setRewardPointPolicyIndex(long rewardPointPolicyIndex)
    {
        _rewardPointPolicyIndex = rewardPointPolicyIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public int getRewardPoints()
    {
        return _rewardPoints;
    }


    public void setRewardPoints(int rewardPoints)
    {
        _rewardPoints = rewardPoints;
    }


    public float getAmount()
    {
        return _amount;
    }


    public void setAmount(float amount)
    {
        _amount = amount;
    }

    private long _companyId;
    private long _rewardPointPolicyIndex;
    private long _planIndex;
    private int _rewardPoints;
    private float _amount;
}