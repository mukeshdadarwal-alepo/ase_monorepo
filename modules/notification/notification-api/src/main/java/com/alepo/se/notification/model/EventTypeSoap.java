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
package com.alepo.se.notification.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.EventTypeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EventTypeSoap implements Serializable
{

    public static EventTypeSoap toSoapModel(EventType model)
    {
        EventTypeSoap soapModel = new EventTypeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEventtypeid(model.getEventtypeid());
        soapModel.setClassname(model.getClassname());
        soapModel.setTypename(model.getTypename());
        soapModel.setHtmlcontents(model.getHtmlcontents());
        soapModel.setFieldconfig(model.getFieldconfig());
        return soapModel;
    }


    public static EventTypeSoap[] toSoapModels(EventType[] models)
    {
        EventTypeSoap[] soapModels = new EventTypeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EventTypeSoap[][] toSoapModels(EventType[][] models)
    {
        EventTypeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EventTypeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EventTypeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EventTypeSoap[] toSoapModels(List<EventType> models)
    {
        List<EventTypeSoap> soapModels = new ArrayList<EventTypeSoap>(models.size());
        for (EventType model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EventTypeSoap[soapModels.size()]);
    }


    public EventTypeSoap()
    {
    }


    public int getPrimaryKey()
    {
        return _eventtypeid;
    }


    public void setPrimaryKey(int pk)
    {
        setEventtypeid(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public int getEventtypeid()
    {
        return _eventtypeid;
    }


    public void setEventtypeid(int eventtypeid)
    {
        _eventtypeid = eventtypeid;
    }


    public String getClassname()
    {
        return _classname;
    }


    public void setClassname(String classname)
    {
        _classname = classname;
    }


    public String getTypename()
    {
        return _typename;
    }


    public void setTypename(String typename)
    {
        _typename = typename;
    }


    public String getHtmlcontents()
    {
        return _htmlcontents;
    }


    public void setHtmlcontents(String htmlcontents)
    {
        _htmlcontents = htmlcontents;
    }


    public String getFieldconfig()
    {
        return _fieldconfig;
    }


    public void setFieldconfig(String fieldconfig)
    {
        _fieldconfig = fieldconfig;
    }

    private long _companyId;
    private int _eventtypeid;
    private String _classname;
    private String _typename;
    private String _htmlcontents;
    private String _fieldconfig;
}