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
 * {@link com.alepo.se.notification.service.http.EventServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EventSoap implements Serializable
{

    public static EventSoap toSoapModel(Event model)
    {
        EventSoap soapModel = new EventSoap();
        soapModel.setEventIndex(model.getEventIndex());
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEventname(model.getEventname());
        soapModel.setEventtype(model.getEventtype());
        soapModel.setSubject(model.getSubject());
        soapModel.setContents(model.getContents());
        soapModel.setSentfrom(model.getSentfrom());
        soapModel.setBeforesc(model.getBeforesc());
        soapModel.setAftersc(model.getAftersc());
        soapModel.setCustom1(model.getCustom1());
        soapModel.setCustom2(model.getCustom2());
        soapModel.setCustom3(model.getCustom3());
        soapModel.setCustom4(model.getCustom4());
        soapModel.setIsUpdatableByCustomer(model.isIsUpdatableByCustomer());
        soapModel.setDisplayName(model.getDisplayName());
        soapModel.setEventCategory(model.getEventCategory());
        return soapModel;
    }


    public static EventSoap[] toSoapModels(Event[] models)
    {
        EventSoap[] soapModels = new EventSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EventSoap[][] toSoapModels(Event[][] models)
    {
        EventSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EventSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EventSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EventSoap[] toSoapModels(List<Event> models)
    {
        List<EventSoap> soapModels = new ArrayList<EventSoap>(models.size());
        for (Event model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EventSoap[soapModels.size()]);
    }


    public EventSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _eventIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setEventIndex(pk);
    }


    public long getEventIndex()
    {
        return _eventIndex;
    }


    public void setEventIndex(long eventIndex)
    {
        _eventIndex = eventIndex;
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getEventname()
    {
        return _eventname;
    }


    public void setEventname(String eventname)
    {
        _eventname = eventname;
    }


    public int getEventtype()
    {
        return _eventtype;
    }


    public void setEventtype(int eventtype)
    {
        _eventtype = eventtype;
    }


    public String getSubject()
    {
        return _subject;
    }


    public void setSubject(String subject)
    {
        _subject = subject;
    }


    public String getContents()
    {
        return _contents;
    }


    public void setContents(String contents)
    {
        _contents = contents;
    }


    public String getSentfrom()
    {
        return _sentfrom;
    }


    public void setSentfrom(String sentfrom)
    {
        _sentfrom = sentfrom;
    }


    public String getBeforesc()
    {
        return _beforesc;
    }


    public void setBeforesc(String beforesc)
    {
        _beforesc = beforesc;
    }


    public String getAftersc()
    {
        return _aftersc;
    }


    public void setAftersc(String aftersc)
    {
        _aftersc = aftersc;
    }


    public String getCustom1()
    {
        return _custom1;
    }


    public void setCustom1(String custom1)
    {
        _custom1 = custom1;
    }


    public String getCustom2()
    {
        return _custom2;
    }


    public void setCustom2(String custom2)
    {
        _custom2 = custom2;
    }


    public String getCustom3()
    {
        return _custom3;
    }


    public void setCustom3(String custom3)
    {
        _custom3 = custom3;
    }


    public String getCustom4()
    {
        return _custom4;
    }


    public void setCustom4(String custom4)
    {
        _custom4 = custom4;
    }


    public boolean getIsUpdatableByCustomer()
    {
        return _isUpdatableByCustomer;
    }


    public boolean isIsUpdatableByCustomer()
    {
        return _isUpdatableByCustomer;
    }


    public void setIsUpdatableByCustomer(boolean isUpdatableByCustomer)
    {
        _isUpdatableByCustomer = isUpdatableByCustomer;
    }


    public String getDisplayName()
    {
        return _displayName;
    }


    public void setDisplayName(String displayName)
    {
        _displayName = displayName;
    }


    public int getEventCategory()
    {
        return _eventCategory;
    }


    public void setEventCategory(int eventCategory)
    {
        _eventCategory = eventCategory;
    }

    private long _eventIndex;
    private long _companyId;
    private String _eventname;
    private int _eventtype;
    private String _subject;
    private String _contents;
    private String _sentfrom;
    private String _beforesc;
    private String _aftersc;
    private String _custom1;
    private String _custom2;
    private String _custom3;
    private String _custom4;
    private boolean _isUpdatableByCustomer;
    private String _displayName;
    private int _eventCategory;
}