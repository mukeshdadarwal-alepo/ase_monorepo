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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.TicketAttachments;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing TicketAttachments in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TicketAttachmentsCacheModel implements CacheModel<TicketAttachments>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TicketAttachmentsCacheModel))
        {
            return false;
        }
        TicketAttachmentsCacheModel ticketAttachmentsCacheModel = (TicketAttachmentsCacheModel) object;
        if (attachmentIndex == ticketAttachmentsCacheModel.attachmentIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, attachmentIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(21);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", attachmentIndex=");
        sb.append(attachmentIndex);
        sb.append(", description=");
        sb.append(description);
        sb.append(", contents=");
        sb.append(contents);
        sb.append(", contentType=");
        sb.append(contentType);
        sb.append(", contentLength=");
        sb.append(contentLength);
        sb.append(", filename=");
        sb.append(filename);
        sb.append(", ticketIndex=");
        sb.append(ticketIndex);
        sb.append(", createdDate=");
        sb.append(createdDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TicketAttachments toEntityModel()
    {
        TicketAttachmentsImpl ticketAttachmentsImpl = new TicketAttachmentsImpl();
        ticketAttachmentsImpl.setCompanyId(companyId);
        ticketAttachmentsImpl.setAttachmentIndex(attachmentIndex);
        if (description == null)
        {
            ticketAttachmentsImpl.setDescription("");
        }
        else
        {
            ticketAttachmentsImpl.setDescription(description);
        }
        if (contents == null)
        {
            ticketAttachmentsImpl.setContents("");
        }
        else
        {
            ticketAttachmentsImpl.setContents(contents);
        }
        if (contentType == null)
        {
            ticketAttachmentsImpl.setContentType("");
        }
        else
        {
            ticketAttachmentsImpl.setContentType(contentType);
        }
        ticketAttachmentsImpl.setContentLength(contentLength);
        if (filename == null)
        {
            ticketAttachmentsImpl.setFilename("");
        }
        else
        {
            ticketAttachmentsImpl.setFilename(filename);
        }
        ticketAttachmentsImpl.setTicketIndex(ticketIndex);
        if (createdDate == Long.MIN_VALUE)
        {
            ticketAttachmentsImpl.setCreatedDate(null);
        }
        else
        {
            ticketAttachmentsImpl.setCreatedDate(new Date(createdDate));
        }
        if (createdBy == null)
        {
            ticketAttachmentsImpl.setCreatedBy("");
        }
        else
        {
            ticketAttachmentsImpl.setCreatedBy(createdBy);
        }
        ticketAttachmentsImpl.resetOriginalValues();
        return ticketAttachmentsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        attachmentIndex = objectInput.readLong();
        description = objectInput.readUTF();
        contents = objectInput.readUTF();
        contentType = objectInput.readUTF();
        contentLength = objectInput.readLong();
        filename = objectInput.readUTF();
        ticketIndex = objectInput.readLong();
        createdDate = objectInput.readLong();
        createdBy = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(attachmentIndex);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (contents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contents);
        }
        if (contentType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contentType);
        }
        objectOutput.writeLong(contentLength);
        if (filename == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(filename);
        }
        objectOutput.writeLong(ticketIndex);
        objectOutput.writeLong(createdDate);
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
    }

    public long companyId;
    public long attachmentIndex;
    public String description;
    public String contents;
    public String contentType;
    public long contentLength;
    public String filename;
    public long ticketIndex;
    public long createdDate;
    public String createdBy;
}