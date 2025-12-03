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
package com.alepo.se.extension.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.extension.service.http.AnnouncementServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AnnouncementSoap implements Serializable
{

    public static AnnouncementSoap toSoapModel(Announcement model)
    {
        AnnouncementSoap soapModel = new AnnouncementSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAnnouncementId(model.getAnnouncementId());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifyDate(model.getModifyDate());
        soapModel.setDisplayStartDate(model.getDisplayStartDate());
        soapModel.setDisplayExpirationDate(model.getDisplayExpirationDate());
        soapModel.setLiferayRoleId(model.getLiferayRoleId());
        soapModel.setCreatorId(model.getCreatorId());
        soapModel.setContent(model.getContent());
        soapModel.setCategory(model.getCategory());
        soapModel.setPriority(model.getPriority());
        soapModel.setIsDeleted(model.isIsDeleted());
        return soapModel;
    }


    public static AnnouncementSoap[] toSoapModels(Announcement[] models)
    {
        AnnouncementSoap[] soapModels = new AnnouncementSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AnnouncementSoap[][] toSoapModels(Announcement[][] models)
    {
        AnnouncementSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AnnouncementSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AnnouncementSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AnnouncementSoap[] toSoapModels(List<Announcement> models)
    {
        List<AnnouncementSoap> soapModels = new ArrayList<AnnouncementSoap>(models.size());
        for (Announcement model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AnnouncementSoap[soapModels.size()]);
    }


    public AnnouncementSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _announcementId;
    }


    public void setPrimaryKey(long pk)
    {
        setAnnouncementId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAnnouncementId()
    {
        return _announcementId;
    }


    public void setAnnouncementId(long announcementId)
    {
        _announcementId = announcementId;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getModifyDate()
    {
        return _modifyDate;
    }


    public void setModifyDate(Date modifyDate)
    {
        _modifyDate = modifyDate;
    }


    public Date getDisplayStartDate()
    {
        return _displayStartDate;
    }


    public void setDisplayStartDate(Date displayStartDate)
    {
        _displayStartDate = displayStartDate;
    }


    public Date getDisplayExpirationDate()
    {
        return _displayExpirationDate;
    }


    public void setDisplayExpirationDate(Date displayExpirationDate)
    {
        _displayExpirationDate = displayExpirationDate;
    }


    public String getLiferayRoleId()
    {
        return _liferayRoleId;
    }


    public void setLiferayRoleId(String liferayRoleId)
    {
        _liferayRoleId = liferayRoleId;
    }


    public String getCreatorId()
    {
        return _creatorId;
    }


    public void setCreatorId(String creatorId)
    {
        _creatorId = creatorId;
    }


    public String getContent()
    {
        return _content;
    }


    public void setContent(String content)
    {
        _content = content;
    }


    public String getCategory()
    {
        return _category;
    }


    public void setCategory(String category)
    {
        _category = category;
    }


    public String getPriority()
    {
        return _priority;
    }


    public void setPriority(String priority)
    {
        _priority = priority;
    }


    public boolean getIsDeleted()
    {
        return _isDeleted;
    }


    public boolean isIsDeleted()
    {
        return _isDeleted;
    }


    public void setIsDeleted(boolean isDeleted)
    {
        _isDeleted = isDeleted;
    }

    private long _companyId;
    private long _announcementId;
    private Date _createDate;
    private Date _modifyDate;
    private Date _displayStartDate;
    private Date _displayExpirationDate;
    private String _liferayRoleId;
    private String _creatorId;
    private String _content;
    private String _category;
    private String _priority;
    private boolean _isDeleted;
}