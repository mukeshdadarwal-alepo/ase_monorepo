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
package com.alepo.se.crm.rc.model;

import com.alepo.se.crm.rc.service.persistence.PLPMembersPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.PLPMembersServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PLPMembersSoap implements Serializable
{

    public static PLPMembersSoap toSoapModel(PLPMembers model)
    {
        PLPMembersSoap soapModel = new PLPMembersSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
        soapModel.setPlpMember(model.getPlpMember());
        soapModel.setPlpMemberExpiry(model.getPlpMemberExpiry());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        return soapModel;
    }


    public static PLPMembersSoap[] toSoapModels(PLPMembers[] models)
    {
        PLPMembersSoap[] soapModels = new PLPMembersSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PLPMembersSoap[][] toSoapModels(PLPMembers[][] models)
    {
        PLPMembersSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PLPMembersSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PLPMembersSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PLPMembersSoap[] toSoapModels(List<PLPMembers> models)
    {
        List<PLPMembersSoap> soapModels = new ArrayList<PLPMembersSoap>(models.size());
        for (PLPMembers model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PLPMembersSoap[soapModels.size()]);
    }


    public PLPMembersSoap()
    {
    }


    public PLPMembersPK getPrimaryKey()
    {
        return new PLPMembersPK(_subscriptionIndex, _serviceTransactionIndex);
    }


    public void setPrimaryKey(PLPMembersPK pk)
    {
        setSubscriptionIndex(pk.subscriptionIndex);
        setServiceTransactionIndex(pk.serviceTransactionIndex);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public String getPlpMember()
    {
        return _plpMember;
    }


    public void setPlpMember(String plpMember)
    {
        _plpMember = plpMember;
    }


    public Date getPlpMemberExpiry()
    {
        return _plpMemberExpiry;
    }


    public void setPlpMemberExpiry(Date plpMemberExpiry)
    {
        _plpMemberExpiry = plpMemberExpiry;
    }


    public long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }

    private long _companyId;
    private long _subscriptionIndex;
    private String _plpMember;
    private Date _plpMemberExpiry;
    private long _serviceTransactionIndex;
}