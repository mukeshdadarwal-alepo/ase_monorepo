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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.UserDocumentsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UserDocumentsSoap implements Serializable
{

    public static UserDocumentsSoap toSoapModel(UserDocuments model)
    {
        UserDocumentsSoap soapModel = new UserDocumentsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setDocumentIndex(model.getDocumentIndex());
        soapModel.setDocument(model.getDocument());
        soapModel.setDocumentType(model.getDocumentType());
        soapModel.setDescription(model.getDescription());
        soapModel.setVerifiedBy(model.getVerifiedBy());
        soapModel.setFilePath(model.getFilePath());
        soapModel.setContentType(model.getContentType());
        soapModel.setContentLength(model.getContentLength());
        soapModel.setVerificationStatus(model.getVerificationStatus());
        soapModel.setFilename(model.getFilename());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setCreatedDate(model.getCreatedDate());
        soapModel.setLastModifiedDate(model.getLastModifiedDate());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setLastUpdatedBy(model.getLastUpdatedBy());
        soapModel.setIsAffiliateDocument(model.isIsAffiliateDocument());
        return soapModel;
    }


    public static UserDocumentsSoap[] toSoapModels(UserDocuments[] models)
    {
        UserDocumentsSoap[] soapModels = new UserDocumentsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserDocumentsSoap[][] toSoapModels(UserDocuments[][] models)
    {
        UserDocumentsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserDocumentsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserDocumentsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserDocumentsSoap[] toSoapModels(List<UserDocuments> models)
    {
        List<UserDocumentsSoap> soapModels = new ArrayList<UserDocumentsSoap>(models.size());
        for (UserDocuments model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserDocumentsSoap[soapModels.size()]);
    }


    public UserDocumentsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _documentIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setDocumentIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getDocumentIndex()
    {
        return _documentIndex;
    }


    public void setDocumentIndex(long documentIndex)
    {
        _documentIndex = documentIndex;
    }


    public String getDocument()
    {
        return _document;
    }


    public void setDocument(String document)
    {
        _document = document;
    }


    public String getDocumentType()
    {
        return _documentType;
    }


    public void setDocumentType(String documentType)
    {
        _documentType = documentType;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getVerifiedBy()
    {
        return _verifiedBy;
    }


    public void setVerifiedBy(String verifiedBy)
    {
        _verifiedBy = verifiedBy;
    }


    public String getFilePath()
    {
        return _filePath;
    }


    public void setFilePath(String filePath)
    {
        _filePath = filePath;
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


    public String getVerificationStatus()
    {
        return _verificationStatus;
    }


    public void setVerificationStatus(String verificationStatus)
    {
        _verificationStatus = verificationStatus;
    }


    public String getFilename()
    {
        return _filename;
    }


    public void setFilename(String filename)
    {
        _filename = filename;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public Date getCreatedDate()
    {
        return _createdDate;
    }


    public void setCreatedDate(Date createdDate)
    {
        _createdDate = createdDate;
    }


    public Date getLastModifiedDate()
    {
        return _lastModifiedDate;
    }


    public void setLastModifiedDate(Date lastModifiedDate)
    {
        _lastModifiedDate = lastModifiedDate;
    }


    public long getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(long createdBy)
    {
        _createdBy = createdBy;
    }


    public long getLastUpdatedBy()
    {
        return _lastUpdatedBy;
    }


    public void setLastUpdatedBy(long lastUpdatedBy)
    {
        _lastUpdatedBy = lastUpdatedBy;
    }


    public boolean getIsAffiliateDocument()
    {
        return _isAffiliateDocument;
    }


    public boolean isIsAffiliateDocument()
    {
        return _isAffiliateDocument;
    }


    public void setIsAffiliateDocument(boolean isAffiliateDocument)
    {
        _isAffiliateDocument = isAffiliateDocument;
    }

    private long _companyId;
    private long _documentIndex;
    private String _document;
    private String _documentType;
    private String _description;
    private String _verifiedBy;
    private String _filePath;
    private String _contentType;
    private long _contentLength;
    private String _verificationStatus;
    private String _filename;
    private long _subscriberIndex;
    private Date _createdDate;
    private Date _lastModifiedDate;
    private long _createdBy;
    private long _lastUpdatedBy;
    private boolean _isAffiliateDocument;
}