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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.StockTransferNotes;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing StockTransferNotes in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferNotesCacheModel implements CacheModel<StockTransferNotes>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferNotesCacheModel))
        {
            return false;
        }
        StockTransferNotesCacheModel stockTransferNotesCacheModel = (StockTransferNotesCacheModel) object;
        if (noteIndex == stockTransferNotesCacheModel.noteIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, noteIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", noteIndex=");
        sb.append(noteIndex);
        sb.append(", transferType=");
        sb.append(transferType);
        sb.append(", creationTime=");
        sb.append(creationTime);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", issuedWhen=");
        sb.append(issuedWhen);
        sb.append(", issuedBy=");
        sb.append(issuedBy);
        sb.append(", status=");
        sb.append(status);
        sb.append(", salesTerm=");
        sb.append(salesTerm);
        sb.append(", transferFrom=");
        sb.append(transferFrom);
        sb.append(", transferTo=");
        sb.append(transferTo);
        sb.append(", comment=");
        sb.append(comment);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferNotes toEntityModel()
    {
        StockTransferNotesImpl stockTransferNotesImpl = new StockTransferNotesImpl();
        stockTransferNotesImpl.setCompanyId(companyId);
        stockTransferNotesImpl.setNoteIndex(noteIndex);
        if (transferType == null)
        {
            stockTransferNotesImpl.setTransferType("");
        }
        else
        {
            stockTransferNotesImpl.setTransferType(transferType);
        }
        if (creationTime == Long.MIN_VALUE)
        {
            stockTransferNotesImpl.setCreationTime(null);
        }
        else
        {
            stockTransferNotesImpl.setCreationTime(new Date(creationTime));
        }
        if (createdBy == null)
        {
            stockTransferNotesImpl.setCreatedBy("");
        }
        else
        {
            stockTransferNotesImpl.setCreatedBy(createdBy);
        }
        if (issuedWhen == Long.MIN_VALUE)
        {
            stockTransferNotesImpl.setIssuedWhen(null);
        }
        else
        {
            stockTransferNotesImpl.setIssuedWhen(new Date(issuedWhen));
        }
        if (issuedBy == null)
        {
            stockTransferNotesImpl.setIssuedBy("");
        }
        else
        {
            stockTransferNotesImpl.setIssuedBy(issuedBy);
        }
        stockTransferNotesImpl.setStatus(status);
        stockTransferNotesImpl.setSalesTerm(salesTerm);
        if (transferFrom == null)
        {
            stockTransferNotesImpl.setTransferFrom("");
        }
        else
        {
            stockTransferNotesImpl.setTransferFrom(transferFrom);
        }
        if (transferTo == null)
        {
            stockTransferNotesImpl.setTransferTo("");
        }
        else
        {
            stockTransferNotesImpl.setTransferTo(transferTo);
        }
        if (comment == null)
        {
            stockTransferNotesImpl.setComment("");
        }
        else
        {
            stockTransferNotesImpl.setComment(comment);
        }
        stockTransferNotesImpl.resetOriginalValues();
        return stockTransferNotesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        noteIndex = objectInput.readLong();
        transferType = objectInput.readUTF();
        creationTime = objectInput.readLong();
        createdBy = objectInput.readUTF();
        issuedWhen = objectInput.readLong();
        issuedBy = objectInput.readUTF();
        status = objectInput.readInt();
        salesTerm = objectInput.readInt();
        transferFrom = objectInput.readUTF();
        transferTo = objectInput.readUTF();
        comment = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(noteIndex);
        if (transferType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferType);
        }
        objectOutput.writeLong(creationTime);
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
        objectOutput.writeLong(issuedWhen);
        if (issuedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(issuedBy);
        }
        objectOutput.writeInt(status);
        objectOutput.writeInt(salesTerm);
        if (transferFrom == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferFrom);
        }
        if (transferTo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferTo);
        }
        if (comment == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comment);
        }
    }

    public long companyId;
    public long noteIndex;
    public String transferType;
    public long creationTime;
    public String createdBy;
    public long issuedWhen;
    public String issuedBy;
    public int status;
    public int salesTerm;
    public String transferFrom;
    public String transferTo;
    public String comment;
}