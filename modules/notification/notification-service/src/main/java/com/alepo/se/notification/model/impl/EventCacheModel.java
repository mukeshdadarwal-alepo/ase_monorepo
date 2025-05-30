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

import com.alepo.se.notification.model.Event;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing Event in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EventCacheModel implements CacheModel<Event>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EventCacheModel))
        {
            return false;
        }
        EventCacheModel eventCacheModel = (EventCacheModel) object;
        if (eventIndex == eventCacheModel.eventIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, eventIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(33);
        sb.append("{eventIndex=");
        sb.append(eventIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append(", eventname=");
        sb.append(eventname);
        sb.append(", eventtype=");
        sb.append(eventtype);
        sb.append(", subject=");
        sb.append(subject);
        sb.append(", contents=");
        sb.append(contents);
        sb.append(", sentfrom=");
        sb.append(sentfrom);
        sb.append(", beforesc=");
        sb.append(beforesc);
        sb.append(", aftersc=");
        sb.append(aftersc);
        sb.append(", custom1=");
        sb.append(custom1);
        sb.append(", custom2=");
        sb.append(custom2);
        sb.append(", custom3=");
        sb.append(custom3);
        sb.append(", custom4=");
        sb.append(custom4);
        sb.append(", isUpdatableByCustomer=");
        sb.append(isUpdatableByCustomer);
        sb.append(", displayName=");
        sb.append(displayName);
        sb.append(", eventCategory=");
        sb.append(eventCategory);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Event toEntityModel()
    {
        EventImpl eventImpl = new EventImpl();
        eventImpl.setEventIndex(eventIndex);
        eventImpl.setCompanyId(companyId);
        if (eventname == null)
        {
            eventImpl.setEventname("");
        }
        else
        {
            eventImpl.setEventname(eventname);
        }
        eventImpl.setEventtype(eventtype);
        if (subject == null)
        {
            eventImpl.setSubject("");
        }
        else
        {
            eventImpl.setSubject(subject);
        }
        if (contents == null)
        {
            eventImpl.setContents("");
        }
        else
        {
            eventImpl.setContents(contents);
        }
        if (sentfrom == null)
        {
            eventImpl.setSentfrom("");
        }
        else
        {
            eventImpl.setSentfrom(sentfrom);
        }
        if (beforesc == null)
        {
            eventImpl.setBeforesc("");
        }
        else
        {
            eventImpl.setBeforesc(beforesc);
        }
        if (aftersc == null)
        {
            eventImpl.setAftersc("");
        }
        else
        {
            eventImpl.setAftersc(aftersc);
        }
        if (custom1 == null)
        {
            eventImpl.setCustom1("");
        }
        else
        {
            eventImpl.setCustom1(custom1);
        }
        if (custom2 == null)
        {
            eventImpl.setCustom2("");
        }
        else
        {
            eventImpl.setCustom2(custom2);
        }
        if (custom3 == null)
        {
            eventImpl.setCustom3("");
        }
        else
        {
            eventImpl.setCustom3(custom3);
        }
        if (custom4 == null)
        {
            eventImpl.setCustom4("");
        }
        else
        {
            eventImpl.setCustom4(custom4);
        }
        eventImpl.setIsUpdatableByCustomer(isUpdatableByCustomer);
        if (displayName == null)
        {
            eventImpl.setDisplayName("");
        }
        else
        {
            eventImpl.setDisplayName(displayName);
        }
        eventImpl.setEventCategory(eventCategory);
        eventImpl.resetOriginalValues();
        return eventImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        eventIndex = objectInput.readLong();
        companyId = objectInput.readLong();
        eventname = objectInput.readUTF();
        eventtype = objectInput.readInt();
        subject = objectInput.readUTF();
        contents = objectInput.readUTF();
        sentfrom = objectInput.readUTF();
        beforesc = objectInput.readUTF();
        aftersc = objectInput.readUTF();
        custom1 = objectInput.readUTF();
        custom2 = objectInput.readUTF();
        custom3 = objectInput.readUTF();
        custom4 = objectInput.readUTF();
        isUpdatableByCustomer = objectInput.readBoolean();
        displayName = objectInput.readUTF();
        eventCategory = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(eventIndex);
        objectOutput.writeLong(companyId);
        if (eventname == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventname);
        }
        objectOutput.writeInt(eventtype);
        if (subject == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subject);
        }
        if (contents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contents);
        }
        if (sentfrom == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sentfrom);
        }
        if (beforesc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(beforesc);
        }
        if (aftersc == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(aftersc);
        }
        if (custom1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(custom1);
        }
        if (custom2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(custom2);
        }
        if (custom3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(custom3);
        }
        if (custom4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(custom4);
        }
        objectOutput.writeBoolean(isUpdatableByCustomer);
        if (displayName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(displayName);
        }
        objectOutput.writeInt(eventCategory);
    }

    public long eventIndex;
    public long companyId;
    public String eventname;
    public int eventtype;
    public String subject;
    public String contents;
    public String sentfrom;
    public String beforesc;
    public String aftersc;
    public String custom1;
    public String custom2;
    public String custom3;
    public String custom4;
    public boolean isUpdatableByCustomer;
    public String displayName;
    public int eventCategory;
}