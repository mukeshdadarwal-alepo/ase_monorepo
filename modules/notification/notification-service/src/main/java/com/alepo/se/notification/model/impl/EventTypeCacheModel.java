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
package com.alepo.se.notification.model.impl;

import com.alepo.se.notification.model.EventType;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing EventType in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EventTypeCacheModel implements CacheModel<EventType>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EventTypeCacheModel))
        {
            return false;
        }
        EventTypeCacheModel eventTypeCacheModel = (EventTypeCacheModel) object;
        if (eventtypeid == eventTypeCacheModel.eventtypeid)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, eventtypeid);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", eventtypeid=");
        sb.append(eventtypeid);
        sb.append(", classname=");
        sb.append(classname);
        sb.append(", typename=");
        sb.append(typename);
        sb.append(", htmlcontents=");
        sb.append(htmlcontents);
        sb.append(", fieldconfig=");
        sb.append(fieldconfig);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EventType toEntityModel()
    {
        EventTypeImpl eventTypeImpl = new EventTypeImpl();
        eventTypeImpl.setCompanyId(companyId);
        eventTypeImpl.setEventtypeid(eventtypeid);
        if (classname == null)
        {
            eventTypeImpl.setClassname("");
        }
        else
        {
            eventTypeImpl.setClassname(classname);
        }
        if (typename == null)
        {
            eventTypeImpl.setTypename("");
        }
        else
        {
            eventTypeImpl.setTypename(typename);
        }
        if (htmlcontents == null)
        {
            eventTypeImpl.setHtmlcontents("");
        }
        else
        {
            eventTypeImpl.setHtmlcontents(htmlcontents);
        }
        if (fieldconfig == null)
        {
            eventTypeImpl.setFieldconfig("");
        }
        else
        {
            eventTypeImpl.setFieldconfig(fieldconfig);
        }
        eventTypeImpl.resetOriginalValues();
        return eventTypeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        eventtypeid = objectInput.readInt();
        classname = objectInput.readUTF();
        typename = objectInput.readUTF();
        htmlcontents = objectInput.readUTF();
        fieldconfig = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeInt(eventtypeid);
        if (classname == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(classname);
        }
        if (typename == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(typename);
        }
        if (htmlcontents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(htmlcontents);
        }
        if (fieldconfig == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldconfig);
        }
    }

    public long companyId;
    public int eventtypeid;
    public String classname;
    public String typename;
    public String htmlcontents;
    public String fieldconfig;
}