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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TicketAttachmentsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TicketAttachmentsSoap implements Serializable
{

    public static TicketAttachmentsSoap toSoapModel(TicketAttachments model)
    {
        TicketAttachmentsSoap soapModel = new TicketAttachmentsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAttachmentIndex(model.getAttachmentIndex());
        soapModel.setDescription(model.getDescription());
        soapModel.setContents(model.getContents());
        soapModel.setContentType(model.getContentType());
        soapModel.setContentLength(model.getContentLength());
        soapModel.setFilename(model.getFilename());
        soapModel.setTicketIndex(model.getTicketIndex());
        soapModel.setCreatedDate(model.getCreatedDate());
        soapModel.setCreatedBy(model.getCreatedBy());
        return soapModel;
    }


    public static TicketAttachmentsSoap[] toSoapModels(TicketAttachments[] models)
    {
        TicketAttachmentsSoap[] soapModels = new TicketAttachmentsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TicketAttachmentsSoap[][] toSoapModels(TicketAttachments[][] models)
    {
        TicketAttachmentsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TicketAttachmentsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TicketAttachmentsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TicketAttachmentsSoap[] toSoapModels(List<TicketAttachments> models)
    {
        List<TicketAttachmentsSoap> soapModels = new ArrayList<TicketAttachmentsSoap>(models.size());
        for (TicketAttachments model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TicketAttachmentsSoap[soapModels.size()]);
    }


    public TicketAttachmentsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _attachmentIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAttachmentIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAttachmentIndex()
    {
        return _attachmentIndex;
    }


    public void setAttachmentIndex(long attachmentIndex)
    {
        _attachmentIndex = attachmentIndex;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getContents()
    {
        return _contents;
    }


    public void setContents(String contents)
    {
        _contents = contents;
    }


    public String getContentType()
    {
        return _contentType;
    }


    public void setContentType(String contentType)
    {
        _contentType = contentType;
    }


    public long getContentLength()
    {
        return _contentLength;
    }


    public void setContentLength(long contentLength)
    {
        _contentLength = contentLength;
    }


    public String getFilename()
    {
        return _filename;
    }


    public void setFilename(String filename)
    {
        _filename = filename;
    }


    public long getTicketIndex()
    {
        return _ticketIndex;
    }


    public void setTicketIndex(long ticketIndex)
    {
        _ticketIndex = ticketIndex;
    }


    public Date getCreatedDate()
    {
        return _createdDate;
    }


    public void setCreatedDate(Date createdDate)
    {
        _createdDate = createdDate;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }

    private long _companyId;
    private long _attachmentIndex;
    private String _description;
    private String _contents;
    private String _contentType;
    private long _contentLength;
    private String _filename;
    private long _ticketIndex;
    private Date _createdDate;
    private String _createdBy;
}