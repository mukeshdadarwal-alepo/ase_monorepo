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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Announcement}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Announcement
 * @generated
 */
public class AnnouncementWrapper extends BaseModelWrapper<Announcement> implements Announcement, ModelWrapper<Announcement>
{

    public AnnouncementWrapper(Announcement announcement)
    {
        super(announcement);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("announcementId", getAnnouncementId());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifyDate", getModifyDate());
        attributes.put("displayStartDate", getDisplayStartDate());
        attributes.put("displayExpirationDate", getDisplayExpirationDate());
        attributes.put("liferayRoleId", getLiferayRoleId());
        attributes.put("creatorId", getCreatorId());
        attributes.put("content", getContent());
        attributes.put("category", getCategory());
        attributes.put("priority", getPriority());
        attributes.put("isDeleted", isIsDeleted());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long announcementId = (Long) attributes.get("announcementId");
        if (announcementId != null)
        {
            setAnnouncementId(announcementId);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date modifyDate = (Date) attributes.get("modifyDate");
        if (modifyDate != null)
        {
            setModifyDate(modifyDate);
        }
        Date displayStartDate = (Date) attributes.get("displayStartDate");
        if (displayStartDate != null)
        {
            setDisplayStartDate(displayStartDate);
        }
        Date displayExpirationDate = (Date) attributes.get("displayExpirationDate");
        if (displayExpirationDate != null)
        {
            setDisplayExpirationDate(displayExpirationDate);
        }
        String liferayRoleId = (String) attributes.get("liferayRoleId");
        if (liferayRoleId != null)
        {
            setLiferayRoleId(liferayRoleId);
        }
        String creatorId = (String) attributes.get("creatorId");
        if (creatorId != null)
        {
            setCreatorId(creatorId);
        }
        String content = (String) attributes.get("content");
        if (content != null)
        {
            setContent(content);
        }
        String category = (String) attributes.get("category");
        if (category != null)
        {
            setCategory(category);
        }
        String priority = (String) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        Boolean isDeleted = (Boolean) attributes.get("isDeleted");
        if (isDeleted != null)
        {
            setIsDeleted(isDeleted);
        }
    }


    /**
     * Returns the announcement ID of this announcement.
     *
     * @return the announcement ID of this announcement
     */
    @Override
    public long getAnnouncementId()
    {
        return model.getAnnouncementId();
    }


    /**
     * Returns the category of this announcement.
     *
     * @return the category of this announcement
     */
    @Override
    public String getCategory()
    {
        return model.getCategory();
    }


    /**
     * Returns the company ID of this announcement.
     *
     * @return the company ID of this announcement
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the content of this announcement.
     *
     * @return the content of this announcement
     */
    @Override
    public String getContent()
    {
        return model.getContent();
    }


    /**
     * Returns the create date of this announcement.
     *
     * @return the create date of this announcement
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the creator ID of this announcement.
     *
     * @return the creator ID of this announcement
     */
    @Override
    public String getCreatorId()
    {
        return model.getCreatorId();
    }


    /**
     * Returns the display expiration date of this announcement.
     *
     * @return the display expiration date of this announcement
     */
    @Override
    public Date getDisplayExpirationDate()
    {
        return model.getDisplayExpirationDate();
    }


    /**
     * Returns the display start date of this announcement.
     *
     * @return the display start date of this announcement
     */
    @Override
    public Date getDisplayStartDate()
    {
        return model.getDisplayStartDate();
    }


    /**
     * Returns the is deleted of this announcement.
     *
     * @return the is deleted of this announcement
     */
    @Override
    public boolean getIsDeleted()
    {
        return model.getIsDeleted();
    }


    /**
     * Returns the liferay role ID of this announcement.
     *
     * @return the liferay role ID of this announcement
     */
    @Override
    public String getLiferayRoleId()
    {
        return model.getLiferayRoleId();
    }


    /**
     * Returns the modify date of this announcement.
     *
     * @return the modify date of this announcement
     */
    @Override
    public Date getModifyDate()
    {
        return model.getModifyDate();
    }


    /**
     * Returns the primary key of this announcement.
     *
     * @return the primary key of this announcement
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this announcement.
     *
     * @return the priority of this announcement
     */
    @Override
    public String getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns <code>true</code> if this announcement is is deleted.
     *
     * @return <code>true</code> if this announcement is is deleted; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsDeleted()
    {
        return model.isIsDeleted();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the announcement ID of this announcement.
     *
     * @param announcementId the announcement ID of this announcement
     */
    @Override
    public void setAnnouncementId(long announcementId)
    {
        model.setAnnouncementId(announcementId);
    }


    /**
     * Sets the category of this announcement.
     *
     * @param category the category of this announcement
     */
    @Override
    public void setCategory(String category)
    {
        model.setCategory(category);
    }


    /**
     * Sets the company ID of this announcement.
     *
     * @param companyId the company ID of this announcement
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the content of this announcement.
     *
     * @param content the content of this announcement
     */
    @Override
    public void setContent(String content)
    {
        model.setContent(content);
    }


    /**
     * Sets the create date of this announcement.
     *
     * @param createDate the create date of this announcement
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the creator ID of this announcement.
     *
     * @param creatorId the creator ID of this announcement
     */
    @Override
    public void setCreatorId(String creatorId)
    {
        model.setCreatorId(creatorId);
    }


    /**
     * Sets the display expiration date of this announcement.
     *
     * @param displayExpirationDate the display expiration date of this announcement
     */
    @Override
    public void setDisplayExpirationDate(Date displayExpirationDate)
    {
        model.setDisplayExpirationDate(displayExpirationDate);
    }


    /**
     * Sets the display start date of this announcement.
     *
     * @param displayStartDate the display start date of this announcement
     */
    @Override
    public void setDisplayStartDate(Date displayStartDate)
    {
        model.setDisplayStartDate(displayStartDate);
    }


    /**
     * Sets whether this announcement is is deleted.
     *
     * @param isDeleted the is deleted of this announcement
     */
    @Override
    public void setIsDeleted(boolean isDeleted)
    {
        model.setIsDeleted(isDeleted);
    }


    /**
     * Sets the liferay role ID of this announcement.
     *
     * @param liferayRoleId the liferay role ID of this announcement
     */
    @Override
    public void setLiferayRoleId(String liferayRoleId)
    {
        model.setLiferayRoleId(liferayRoleId);
    }


    /**
     * Sets the modify date of this announcement.
     *
     * @param modifyDate the modify date of this announcement
     */
    @Override
    public void setModifyDate(Date modifyDate)
    {
        model.setModifyDate(modifyDate);
    }


    /**
     * Sets the primary key of this announcement.
     *
     * @param primaryKey the primary key of this announcement
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this announcement.
     *
     * @param priority the priority of this announcement
     */
    @Override
    public void setPriority(String priority)
    {
        model.setPriority(priority);
    }


    @Override
    protected AnnouncementWrapper wrap(Announcement announcement)
    {
        return new AnnouncementWrapper(announcement);
    }
}