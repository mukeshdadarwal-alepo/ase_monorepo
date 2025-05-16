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
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberHierarchyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberHierarchySoap implements Serializable
{

    public static SubscriberHierarchySoap toSoapModel(SubscriberHierarchy model)
    {
        SubscriberHierarchySoap soapModel = new SubscriberHierarchySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setSubscriberName(model.getSubscriberName());
        soapModel.setParentSubscriberIndex(model.getParentSubscriberIndex());
        soapModel.setRootUserIndex(model.getRootUserIndex());
        soapModel.setIsRoot(model.getIsRoot());
        soapModel.setIsParent(model.getIsParent());
        soapModel.setLevel(model.getLevel());
        return soapModel;
    }


    public static SubscriberHierarchySoap[] toSoapModels(SubscriberHierarchy[] models)
    {
        SubscriberHierarchySoap[] soapModels = new SubscriberHierarchySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberHierarchySoap[][] toSoapModels(SubscriberHierarchy[][] models)
    {
        SubscriberHierarchySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberHierarchySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberHierarchySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberHierarchySoap[] toSoapModels(List<SubscriberHierarchy> models)
    {
        List<SubscriberHierarchySoap> soapModels = new ArrayList<SubscriberHierarchySoap>(models.size());
        for (SubscriberHierarchy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberHierarchySoap[soapModels.size()]);
    }


    public SubscriberHierarchySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _subscriberIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSubscriberIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getSubscriberId()
    {
        return _subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        _subscriberId = subscriberId;
    }


    public String getSubscriberName()
    {
        return _subscriberName;
    }


    public void setSubscriberName(String subscriberName)
    {
        _subscriberName = subscriberName;
    }


    public long getParentSubscriberIndex()
    {
        return _parentSubscriberIndex;
    }


    public void setParentSubscriberIndex(long parentSubscriberIndex)
    {
        _parentSubscriberIndex = parentSubscriberIndex;
    }


    public long getRootUserIndex()
    {
        return _rootUserIndex;
    }


    public void setRootUserIndex(long rootUserIndex)
    {
        _rootUserIndex = rootUserIndex;
    }


    public int getIsRoot()
    {
        return _isRoot;
    }


    public void setIsRoot(int isRoot)
    {
        _isRoot = isRoot;
    }


    public int getIsParent()
    {
        return _isParent;
    }


    public void setIsParent(int isParent)
    {
        _isParent = isParent;
    }


    public int getLevel()
    {
        return _level;
    }


    public void setLevel(int level)
    {
        _level = level;
    }

    private long _companyId;
    private long _subscriberIndex;
    private String _subscriberId;
    private String _subscriberName;
    private long _parentSubscriberIndex;
    private long _rootUserIndex;
    private int _isRoot;
    private int _isParent;
    private int _level;
}