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
package com.alepo.se.extension.model.impl;

import com.alepo.se.extension.model.Announcement;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Announcement in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AnnouncementCacheModel implements CacheModel<Announcement>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AnnouncementCacheModel))
        {
            return false;
        }
        AnnouncementCacheModel announcementCacheModel = (AnnouncementCacheModel) object;
        if (announcementId == announcementCacheModel.announcementId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, announcementId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", announcementId=");
        sb.append(announcementId);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifyDate=");
        sb.append(modifyDate);
        sb.append(", displayStartDate=");
        sb.append(displayStartDate);
        sb.append(", displayExpirationDate=");
        sb.append(displayExpirationDate);
        sb.append(", liferayRoleId=");
        sb.append(liferayRoleId);
        sb.append(", creatorId=");
        sb.append(creatorId);
        sb.append(", content=");
        sb.append(content);
        sb.append(", category=");
        sb.append(category);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", isDeleted=");
        sb.append(isDeleted);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Announcement toEntityModel()
    {
        AnnouncementImpl announcementImpl = new AnnouncementImpl();
        announcementImpl.setCompanyId(companyId);
        announcementImpl.setAnnouncementId(announcementId);
        if (createDate == Long.MIN_VALUE)
        {
            announcementImpl.setCreateDate(null);
        }
        else
        {
            announcementImpl.setCreateDate(new Date(createDate));
        }
        if (modifyDate == Long.MIN_VALUE)
        {
            announcementImpl.setModifyDate(null);
        }
        else
        {
            announcementImpl.setModifyDate(new Date(modifyDate));
        }
        if (displayStartDate == Long.MIN_VALUE)
        {
            announcementImpl.setDisplayStartDate(null);
        }
        else
        {
            announcementImpl.setDisplayStartDate(new Date(displayStartDate));
        }
        if (displayExpirationDate == Long.MIN_VALUE)
        {
            announcementImpl.setDisplayExpirationDate(null);
        }
        else
        {
            announcementImpl.setDisplayExpirationDate(new Date(displayExpirationDate));
        }
        if (liferayRoleId == null)
        {
            announcementImpl.setLiferayRoleId("");
        }
        else
        {
            announcementImpl.setLiferayRoleId(liferayRoleId);
        }
        if (creatorId == null)
        {
            announcementImpl.setCreatorId("");
        }
        else
        {
            announcementImpl.setCreatorId(creatorId);
        }
        if (content == null)
        {
            announcementImpl.setContent("");
        }
        else
        {
            announcementImpl.setContent(content);
        }
        if (category == null)
        {
            announcementImpl.setCategory("");
        }
        else
        {
            announcementImpl.setCategory(category);
        }
        if (priority == null)
        {
            announcementImpl.setPriority("");
        }
        else
        {
            announcementImpl.setPriority(priority);
        }
        announcementImpl.setIsDeleted(isDeleted);
        announcementImpl.resetOriginalValues();
        return announcementImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        announcementId = objectInput.readLong();
        createDate = objectInput.readLong();
        modifyDate = objectInput.readLong();
        displayStartDate = objectInput.readLong();
        displayExpirationDate = objectInput.readLong();
        liferayRoleId = objectInput.readUTF();
        creatorId = objectInput.readUTF();
        content = objectInput.readUTF();
        category = objectInput.readUTF();
        priority = objectInput.readUTF();
        isDeleted = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(announcementId);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifyDate);
        objectOutput.writeLong(displayStartDate);
        objectOutput.writeLong(displayExpirationDate);
        if (liferayRoleId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(liferayRoleId);
        }
        if (creatorId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creatorId);
        }
        if (content == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(content);
        }
        if (category == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(category);
        }
        if (priority == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(priority);
        }
        objectOutput.writeBoolean(isDeleted);
    }

    public long companyId;
    public long announcementId;
    public long createDate;
    public long modifyDate;
    public long displayStartDate;
    public long displayExpirationDate;
    public String liferayRoleId;
    public String creatorId;
    public String content;
    public String category;
    public String priority;
    public boolean isDeleted;
}