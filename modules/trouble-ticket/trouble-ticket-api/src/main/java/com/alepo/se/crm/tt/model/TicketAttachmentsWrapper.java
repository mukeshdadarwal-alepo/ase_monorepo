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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TicketAttachments}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachments
 * @generated
 */
public class TicketAttachmentsWrapper extends BaseModelWrapper<TicketAttachments> implements ModelWrapper<TicketAttachments>, TicketAttachments
{

    public TicketAttachmentsWrapper(TicketAttachments ticketAttachments)
    {
        super(ticketAttachments);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("attachmentIndex", getAttachmentIndex());
        attributes.put("description", getDescription());
        attributes.put("contents", getContents());
        attributes.put("contentType", getContentType());
        attributes.put("contentLength", getContentLength());
        attributes.put("filename", getFilename());
        attributes.put("ticketIndex", getTicketIndex());
        attributes.put("createdDate", getCreatedDate());
        attributes.put("createdBy", getCreatedBy());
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
        Long attachmentIndex = (Long) attributes.get("attachmentIndex");
        if (attachmentIndex != null)
        {
            setAttachmentIndex(attachmentIndex);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String contents = (String) attributes.get("contents");
        if (contents != null)
        {
            setContents(contents);
        }
        String contentType = (String) attributes.get("contentType");
        if (contentType != null)
        {
            setContentType(contentType);
        }
        Long contentLength = (Long) attributes.get("contentLength");
        if (contentLength != null)
        {
            setContentLength(contentLength);
        }
        String filename = (String) attributes.get("filename");
        if (filename != null)
        {
            setFilename(filename);
        }
        Long ticketIndex = (Long) attributes.get("ticketIndex");
        if (ticketIndex != null)
        {
            setTicketIndex(ticketIndex);
        }
        Date createdDate = (Date) attributes.get("createdDate");
        if (createdDate != null)
        {
            setCreatedDate(createdDate);
        }
        String createdBy = (String) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
    }


    /**
     * Returns the attachment index of this ticket attachments.
     *
     * @return the attachment index of this ticket attachments
     */
    @Override
    public long getAttachmentIndex()
    {
        return model.getAttachmentIndex();
    }


    /**
     * Returns the company ID of this ticket attachments.
     *
     * @return the company ID of this ticket attachments
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the content length of this ticket attachments.
     *
     * @return the content length of this ticket attachments
     */
    @Override
    public long getContentLength()
    {
        return model.getContentLength();
    }


    /**
     * Returns the contents of this ticket attachments.
     *
     * @return the contents of this ticket attachments
     */
    @Override
    public String getContents()
    {
        return model.getContents();
    }


    /**
     * Returns the content type of this ticket attachments.
     *
     * @return the content type of this ticket attachments
     */
    @Override
    public String getContentType()
    {
        return model.getContentType();
    }


    /**
     * Returns the created by of this ticket attachments.
     *
     * @return the created by of this ticket attachments
     */
    @Override
    public String getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the created date of this ticket attachments.
     *
     * @return the created date of this ticket attachments
     */
    @Override
    public Date getCreatedDate()
    {
        return model.getCreatedDate();
    }


    /**
     * Returns the description of this ticket attachments.
     *
     * @return the description of this ticket attachments
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the filename of this ticket attachments.
     *
     * @return the filename of this ticket attachments
     */
    @Override
    public String getFilename()
    {
        return model.getFilename();
    }


    /**
     * Returns the primary key of this ticket attachments.
     *
     * @return the primary key of this ticket attachments
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the ticket index of this ticket attachments.
     *
     * @return the ticket index of this ticket attachments
     */
    @Override
    public long getTicketIndex()
    {
        return model.getTicketIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the attachment index of this ticket attachments.
     *
     * @param attachmentIndex the attachment index of this ticket attachments
     */
    @Override
    public void setAttachmentIndex(long attachmentIndex)
    {
        model.setAttachmentIndex(attachmentIndex);
    }


    /**
     * Sets the company ID of this ticket attachments.
     *
     * @param companyId the company ID of this ticket attachments
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the content length of this ticket attachments.
     *
     * @param contentLength the content length of this ticket attachments
     */
    @Override
    public void setContentLength(long contentLength)
    {
        model.setContentLength(contentLength);
    }


    /**
     * Sets the contents of this ticket attachments.
     *
     * @param contents the contents of this ticket attachments
     */
    @Override
    public void setContents(String contents)
    {
        model.setContents(contents);
    }


    /**
     * Sets the content type of this ticket attachments.
     *
     * @param contentType the content type of this ticket attachments
     */
    @Override
    public void setContentType(String contentType)
    {
        model.setContentType(contentType);
    }


    /**
     * Sets the created by of this ticket attachments.
     *
     * @param createdBy the created by of this ticket attachments
     */
    @Override
    public void setCreatedBy(String createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the created date of this ticket attachments.
     *
     * @param createdDate the created date of this ticket attachments
     */
    @Override
    public void setCreatedDate(Date createdDate)
    {
        model.setCreatedDate(createdDate);
    }


    /**
     * Sets the description of this ticket attachments.
     *
     * @param description the description of this ticket attachments
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the filename of this ticket attachments.
     *
     * @param filename the filename of this ticket attachments
     */
    @Override
    public void setFilename(String filename)
    {
        model.setFilename(filename);
    }


    /**
     * Sets the primary key of this ticket attachments.
     *
     * @param primaryKey the primary key of this ticket attachments
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the ticket index of this ticket attachments.
     *
     * @param ticketIndex the ticket index of this ticket attachments
     */
    @Override
    public void setTicketIndex(long ticketIndex)
    {
        model.setTicketIndex(ticketIndex);
    }


    @Override
    protected TicketAttachmentsWrapper wrap(TicketAttachments ticketAttachments)
    {
        return new TicketAttachmentsWrapper(ticketAttachments);
    }
}