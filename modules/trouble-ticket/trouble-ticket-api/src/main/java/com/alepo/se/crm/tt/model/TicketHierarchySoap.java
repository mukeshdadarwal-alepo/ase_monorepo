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
package com.alepo.se.crm.tt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TicketHierarchyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TicketHierarchySoap implements Serializable
{

    public static TicketHierarchySoap toSoapModel(TicketHierarchy model)
    {
        TicketHierarchySoap soapModel = new TicketHierarchySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTicketIndex(model.getTicketIndex());
        soapModel.setParentTicketIndex(model.getParentTicketIndex());
        soapModel.setRootTicketIndex(model.getRootTicketIndex());
        soapModel.setIsRoot(model.getIsRoot());
        soapModel.setIsParent(model.getIsParent());
        soapModel.setLevel(model.getLevel());
        return soapModel;
    }


    public static TicketHierarchySoap[] toSoapModels(TicketHierarchy[] models)
    {
        TicketHierarchySoap[] soapModels = new TicketHierarchySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TicketHierarchySoap[][] toSoapModels(TicketHierarchy[][] models)
    {
        TicketHierarchySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TicketHierarchySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TicketHierarchySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TicketHierarchySoap[] toSoapModels(List<TicketHierarchy> models)
    {
        List<TicketHierarchySoap> soapModels = new ArrayList<TicketHierarchySoap>(models.size());
        for (TicketHierarchy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TicketHierarchySoap[soapModels.size()]);
    }


    public TicketHierarchySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ticketIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTicketIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTicketIndex()
    {
        return _ticketIndex;
    }


    public void setTicketIndex(long ticketIndex)
    {
        _ticketIndex = ticketIndex;
    }


    public long getParentTicketIndex()
    {
        return _parentTicketIndex;
    }


    public void setParentTicketIndex(long parentTicketIndex)
    {
        _parentTicketIndex = parentTicketIndex;
    }


    public long getRootTicketIndex()
    {
        return _rootTicketIndex;
    }


    public void setRootTicketIndex(long rootTicketIndex)
    {
        _rootTicketIndex = rootTicketIndex;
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
    private long _ticketIndex;
    private long _parentTicketIndex;
    private long _rootTicketIndex;
    private int _isRoot;
    private int _isParent;
    private int _level;
}