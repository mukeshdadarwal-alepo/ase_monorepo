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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.UserDocuments;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing UserDocuments in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserDocumentsCacheModel implements CacheModel<UserDocuments>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof UserDocumentsCacheModel))
        {
            return false;
        }
        UserDocumentsCacheModel userDocumentsCacheModel = (UserDocumentsCacheModel) object;
        if (documentIndex == userDocumentsCacheModel.documentIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, documentIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(35);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", documentIndex=");
        sb.append(documentIndex);
        sb.append(", document=");
        sb.append(document);
        sb.append(", documentType=");
        sb.append(documentType);
        sb.append(", description=");
        sb.append(description);
        sb.append(", verifiedBy=");
        sb.append(verifiedBy);
        sb.append(", filePath=");
        sb.append(filePath);
        sb.append(", contentType=");
        sb.append(contentType);
        sb.append(", contentLength=");
        sb.append(contentLength);
        sb.append(", verificationStatus=");
        sb.append(verificationStatus);
        sb.append(", filename=");
        sb.append(filename);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", createdDate=");
        sb.append(createdDate);
        sb.append(", lastModifiedDate=");
        sb.append(lastModifiedDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", lastUpdatedBy=");
        sb.append(lastUpdatedBy);
        sb.append(", isAffiliateDocument=");
        sb.append(isAffiliateDocument);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public UserDocuments toEntityModel()
    {
        UserDocumentsImpl userDocumentsImpl = new UserDocumentsImpl();
        userDocumentsImpl.setCompanyId(companyId);
        userDocumentsImpl.setDocumentIndex(documentIndex);
        if (document == null)
        {
            userDocumentsImpl.setDocument("");
        }
        else
        {
            userDocumentsImpl.setDocument(document);
        }
        if (documentType == null)
        {
            userDocumentsImpl.setDocumentType("");
        }
        else
        {
            userDocumentsImpl.setDocumentType(documentType);
        }
        if (description == null)
        {
            userDocumentsImpl.setDescription("");
        }
        else
        {
            userDocumentsImpl.setDescription(description);
        }
        if (verifiedBy == null)
        {
            userDocumentsImpl.setVerifiedBy("");
        }
        else
        {
            userDocumentsImpl.setVerifiedBy(verifiedBy);
        }
        if (filePath == null)
        {
            userDocumentsImpl.setFilePath("");
        }
        else
        {
            userDocumentsImpl.setFilePath(filePath);
        }
        if (contentType == null)
        {
            userDocumentsImpl.setContentType("");
        }
        else
        {
            userDocumentsImpl.setContentType(contentType);
        }
        userDocumentsImpl.setContentLength(contentLength);
        if (verificationStatus == null)
        {
            userDocumentsImpl.setVerificationStatus("");
        }
        else
        {
            userDocumentsImpl.setVerificationStatus(verificationStatus);
        }
        if (filename == null)
        {
            userDocumentsImpl.setFilename("");
        }
        else
        {
            userDocumentsImpl.setFilename(filename);
        }
        userDocumentsImpl.setSubscriberIndex(subscriberIndex);
        if (createdDate == Long.MIN_VALUE)
        {
            userDocumentsImpl.setCreatedDate(null);
        }
        else
        {
            userDocumentsImpl.setCreatedDate(new Date(createdDate));
        }
        if (lastModifiedDate == Long.MIN_VALUE)
        {
            userDocumentsImpl.setLastModifiedDate(null);
        }
        else
        {
            userDocumentsImpl.setLastModifiedDate(new Date(lastModifiedDate));
        }
        userDocumentsImpl.setCreatedBy(createdBy);
        userDocumentsImpl.setLastUpdatedBy(lastUpdatedBy);
        userDocumentsImpl.setIsAffiliateDocument(isAffiliateDocument);
        userDocumentsImpl.resetOriginalValues();
        return userDocumentsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        documentIndex = objectInput.readLong();
        document = objectInput.readUTF();
        documentType = objectInput.readUTF();
        description = objectInput.readUTF();
        verifiedBy = objectInput.readUTF();
        filePath = objectInput.readUTF();
        contentType = objectInput.readUTF();
        contentLength = objectInput.readLong();
        verificationStatus = objectInput.readUTF();
        filename = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        createdDate = objectInput.readLong();
        lastModifiedDate = objectInput.readLong();
        createdBy = objectInput.readLong();
        lastUpdatedBy = objectInput.readLong();
        isAffiliateDocument = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(documentIndex);
        if (document == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(document);
        }
        if (documentType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(documentType);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (verifiedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(verifiedBy);
        }
        if (filePath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(filePath);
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
        if (verificationStatus == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(verificationStatus);
        }
        if (filename == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(filename);
        }
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(createdDate);
        objectOutput.writeLong(lastModifiedDate);
        objectOutput.writeLong(createdBy);
        objectOutput.writeLong(lastUpdatedBy);
        objectOutput.writeBoolean(isAffiliateDocument);
    }

    public long companyId;
    public long documentIndex;
    public String document;
    public String documentType;
    public String description;
    public String verifiedBy;
    public String filePath;
    public String contentType;
    public long contentLength;
    public String verificationStatus;
    public String filename;
    public long subscriberIndex;
    public long createdDate;
    public long lastModifiedDate;
    public long createdBy;
    public long lastUpdatedBy;
    public boolean isAffiliateDocument;
}