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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link UserDocuments}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserDocuments
 * @generated
 */
public class UserDocumentsWrapper extends BaseModelWrapper<UserDocuments> implements ModelWrapper<UserDocuments>, UserDocuments
{

    public UserDocumentsWrapper(UserDocuments userDocuments)
    {
        super(userDocuments);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("documentIndex", getDocumentIndex());
        attributes.put("document", getDocument());
        attributes.put("documentType", getDocumentType());
        attributes.put("description", getDescription());
        attributes.put("verifiedBy", getVerifiedBy());
        attributes.put("filePath", getFilePath());
        attributes.put("contentType", getContentType());
        attributes.put("contentLength", getContentLength());
        attributes.put("verificationStatus", getVerificationStatus());
        attributes.put("filename", getFilename());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("createdDate", getCreatedDate());
        attributes.put("lastModifiedDate", getLastModifiedDate());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("lastUpdatedBy", getLastUpdatedBy());
        attributes.put("isAffiliateDocument", isIsAffiliateDocument());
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
        Long documentIndex = (Long) attributes.get("documentIndex");
        if (documentIndex != null)
        {
            setDocumentIndex(documentIndex);
        }
        String document = (String) attributes.get("document");
        if (document != null)
        {
            setDocument(document);
        }
        String documentType = (String) attributes.get("documentType");
        if (documentType != null)
        {
            setDocumentType(documentType);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String verifiedBy = (String) attributes.get("verifiedBy");
        if (verifiedBy != null)
        {
            setVerifiedBy(verifiedBy);
        }
        String filePath = (String) attributes.get("filePath");
        if (filePath != null)
        {
            setFilePath(filePath);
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
        String verificationStatus = (String) attributes.get("verificationStatus");
        if (verificationStatus != null)
        {
            setVerificationStatus(verificationStatus);
        }
        String filename = (String) attributes.get("filename");
        if (filename != null)
        {
            setFilename(filename);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Date createdDate = (Date) attributes.get("createdDate");
        if (createdDate != null)
        {
            setCreatedDate(createdDate);
        }
        Date lastModifiedDate = (Date) attributes.get("lastModifiedDate");
        if (lastModifiedDate != null)
        {
            setLastModifiedDate(lastModifiedDate);
        }
        Long createdBy = (Long) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        Long lastUpdatedBy = (Long) attributes.get("lastUpdatedBy");
        if (lastUpdatedBy != null)
        {
            setLastUpdatedBy(lastUpdatedBy);
        }
        Boolean isAffiliateDocument = (Boolean) attributes.get("isAffiliateDocument");
        if (isAffiliateDocument != null)
        {
            setIsAffiliateDocument(isAffiliateDocument);
        }
    }


    /**
     * Returns the company ID of this user documents.
     *
     * @return the company ID of this user documents
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the content length of this user documents.
     *
     * @return the content length of this user documents
     */
    @Override
    public long getContentLength()
    {
        return model.getContentLength();
    }


    /**
     * Returns the content type of this user documents.
     *
     * @return the content type of this user documents
     */
    @Override
    public String getContentType()
    {
        return model.getContentType();
    }


    /**
     * Returns the created by of this user documents.
     *
     * @return the created by of this user documents
     */
    @Override
    public long getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the created date of this user documents.
     *
     * @return the created date of this user documents
     */
    @Override
    public Date getCreatedDate()
    {
        return model.getCreatedDate();
    }


    /**
     * Returns the description of this user documents.
     *
     * @return the description of this user documents
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the document of this user documents.
     *
     * @return the document of this user documents
     */
    @Override
    public String getDocument()
    {
        return model.getDocument();
    }


    /**
     * Returns the document index of this user documents.
     *
     * @return the document index of this user documents
     */
    @Override
    public long getDocumentIndex()
    {
        return model.getDocumentIndex();
    }


    /**
     * Returns the document type of this user documents.
     *
     * @return the document type of this user documents
     */
    @Override
    public String getDocumentType()
    {
        return model.getDocumentType();
    }


    /**
     * Returns the filename of this user documents.
     *
     * @return the filename of this user documents
     */
    @Override
    public String getFilename()
    {
        return model.getFilename();
    }


    /**
     * Returns the file path of this user documents.
     *
     * @return the file path of this user documents
     */
    @Override
    public String getFilePath()
    {
        return model.getFilePath();
    }


    /**
     * Retrieves the file path formatted for display in a web browser. This method ensures
     * that the file path is safe and correctly encoded for inclusion in a URL.
     *
     * @return A string representing the encoded file path suitable for browser
     *         display. @AIGeneratedComment.
     */
    @Override
    public String getFilePathForBrowserDisplay()
    {
        return model.getFilePathForBrowserDisplay();
    }


    /**
     * Returns the is affiliate document of this user documents.
     *
     * @return the is affiliate document of this user documents
     */
    @Override
    public boolean getIsAffiliateDocument()
    {
        return model.getIsAffiliateDocument();
    }


    /**
     * Returns the last modified date of this user documents.
     *
     * @return the last modified date of this user documents
     */
    @Override
    public Date getLastModifiedDate()
    {
        return model.getLastModifiedDate();
    }


    /**
     * Returns the last updated by of this user documents.
     *
     * @return the last updated by of this user documents
     */
    @Override
    public long getLastUpdatedBy()
    {
        return model.getLastUpdatedBy();
    }


    /**
     * Returns the primary key of this user documents.
     *
     * @return the primary key of this user documents
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this user documents.
     *
     * @return the subscriber index of this user documents
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the verification status of this user documents.
     *
     * @return the verification status of this user documents
     */
    @Override
    public String getVerificationStatus()
    {
        return model.getVerificationStatus();
    }


    /**
     * Returns the verified by of this user documents.
     *
     * @return the verified by of this user documents
     */
    @Override
    public String getVerifiedBy()
    {
        return model.getVerifiedBy();
    }


    /**
     * Returns <code>true</code> if this user documents is is affiliate document.
     *
     * @return <code>true</code> if this user documents is is affiliate document;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsAffiliateDocument()
    {
        return model.isIsAffiliateDocument();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this user documents.
     *
     * @param companyId the company ID of this user documents
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the content length of this user documents.
     *
     * @param contentLength the content length of this user documents
     */
    @Override
    public void setContentLength(long contentLength)
    {
        model.setContentLength(contentLength);
    }


    /**
     * Sets the content type of this user documents.
     *
     * @param contentType the content type of this user documents
     */
    @Override
    public void setContentType(String contentType)
    {
        model.setContentType(contentType);
    }


    /**
     * Sets the created by of this user documents.
     *
     * @param createdBy the created by of this user documents
     */
    @Override
    public void setCreatedBy(long createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the created date of this user documents.
     *
     * @param createdDate the created date of this user documents
     */
    @Override
    public void setCreatedDate(Date createdDate)
    {
        model.setCreatedDate(createdDate);
    }


    /**
     * Sets the description of this user documents.
     *
     * @param description the description of this user documents
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the document of this user documents.
     *
     * @param document the document of this user documents
     */
    @Override
    public void setDocument(String document)
    {
        model.setDocument(document);
    }


    /**
     * Sets the document index of this user documents.
     *
     * @param documentIndex the document index of this user documents
     */
    @Override
    public void setDocumentIndex(long documentIndex)
    {
        model.setDocumentIndex(documentIndex);
    }


    /**
     * Sets the document type of this user documents.
     *
     * @param documentType the document type of this user documents
     */
    @Override
    public void setDocumentType(String documentType)
    {
        model.setDocumentType(documentType);
    }


    /**
     * Sets the filename of this user documents.
     *
     * @param filename the filename of this user documents
     */
    @Override
    public void setFilename(String filename)
    {
        model.setFilename(filename);
    }


    /**
     * Sets the file path of this user documents.
     *
     * @param filePath the file path of this user documents
     */
    @Override
    public void setFilePath(String filePath)
    {
        model.setFilePath(filePath);
    }


    /**
     * Sets whether this user documents is is affiliate document.
     *
     * @param isAffiliateDocument the is affiliate document of this user documents
     */
    @Override
    public void setIsAffiliateDocument(boolean isAffiliateDocument)
    {
        model.setIsAffiliateDocument(isAffiliateDocument);
    }


    /**
     * Sets the last modified date of this user documents.
     *
     * @param lastModifiedDate the last modified date of this user documents
     */
    @Override
    public void setLastModifiedDate(Date lastModifiedDate)
    {
        model.setLastModifiedDate(lastModifiedDate);
    }


    /**
     * Sets the last updated by of this user documents.
     *
     * @param lastUpdatedBy the last updated by of this user documents
     */
    @Override
    public void setLastUpdatedBy(long lastUpdatedBy)
    {
        model.setLastUpdatedBy(lastUpdatedBy);
    }


    /**
     * Sets the primary key of this user documents.
     *
     * @param primaryKey the primary key of this user documents
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this user documents.
     *
     * @param subscriberIndex the subscriber index of this user documents
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the verification status of this user documents.
     *
     * @param verificationStatus the verification status of this user documents
     */
    @Override
    public void setVerificationStatus(String verificationStatus)
    {
        model.setVerificationStatus(verificationStatus);
    }


    /**
     * Sets the verified by of this user documents.
     *
     * @param verifiedBy the verified by of this user documents
     */
    @Override
    public void setVerifiedBy(String verifiedBy)
    {
        model.setVerifiedBy(verifiedBy);
    }


    @Override
    protected UserDocumentsWrapper wrap(UserDocuments userDocuments)
    {
        return new UserDocumentsWrapper(userDocuments);
    }
}