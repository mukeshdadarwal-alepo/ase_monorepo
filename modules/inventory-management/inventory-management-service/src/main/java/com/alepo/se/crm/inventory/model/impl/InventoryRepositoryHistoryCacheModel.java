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

import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing InventoryRepositoryHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InventoryRepositoryHistoryCacheModel implements CacheModel<InventoryRepositoryHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InventoryRepositoryHistoryCacheModel))
        {
            return false;
        }
        InventoryRepositoryHistoryCacheModel inventoryRepositoryHistoryCacheModel = (InventoryRepositoryHistoryCacheModel) object;
        if (inventoryRepositoryHistoryIndex == inventoryRepositoryHistoryCacheModel.inventoryRepositoryHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, inventoryRepositoryHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(65);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", inventoryRepositoryHistoryIndex=");
        sb.append(inventoryRepositoryHistoryIndex);
        sb.append(", inventoryRepositoryIndex=");
        sb.append(inventoryRepositoryIndex);
        sb.append(", quarantinePeriod=");
        sb.append(quarantinePeriod);
        sb.append(", releaseDate=");
        sb.append(releaseDate);
        sb.append(", operation=");
        sb.append(operation);
        sb.append(", performedOn=");
        sb.append(performedOn);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", performedByType=");
        sb.append(performedByType);
        sb.append(", toLocation=");
        sb.append(toLocation);
        sb.append(", toLocationType=");
        sb.append(toLocationType);
        sb.append(", fromLocation=");
        sb.append(fromLocation);
        sb.append(", fromLocationType=");
        sb.append(fromLocationType);
        sb.append(", oldStatus=");
        sb.append(oldStatus);
        sb.append(", newStatus=");
        sb.append(newStatus);
        sb.append(", oldEsimStatus=");
        sb.append(oldEsimStatus);
        sb.append(", newEsimStatus=");
        sb.append(newEsimStatus);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InventoryRepositoryHistory toEntityModel()
    {
        InventoryRepositoryHistoryImpl inventoryRepositoryHistoryImpl = new InventoryRepositoryHistoryImpl();
        inventoryRepositoryHistoryImpl.setCompanyId(companyId);
        inventoryRepositoryHistoryImpl.setInventoryRepositoryHistoryIndex(inventoryRepositoryHistoryIndex);
        inventoryRepositoryHistoryImpl.setInventoryRepositoryIndex(inventoryRepositoryIndex);
        inventoryRepositoryHistoryImpl.setQuarantinePeriod(quarantinePeriod);
        if (releaseDate == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setReleaseDate(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setReleaseDate(new Date(releaseDate));
        }
        if (operation == null)
        {
            inventoryRepositoryHistoryImpl.setOperation("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setOperation(operation);
        }
        if (performedOn == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setPerformedOn(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setPerformedOn(new Date(performedOn));
        }
        if (performedBy == null)
        {
            inventoryRepositoryHistoryImpl.setPerformedBy("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setPerformedBy(performedBy);
        }
        if (performedByType == null)
        {
            inventoryRepositoryHistoryImpl.setPerformedByType("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setPerformedByType(performedByType);
        }
        if (toLocation == null)
        {
            inventoryRepositoryHistoryImpl.setToLocation("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setToLocation(toLocation);
        }
        if (toLocationType == null)
        {
            inventoryRepositoryHistoryImpl.setToLocationType("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setToLocationType(toLocationType);
        }
        if (fromLocation == null)
        {
            inventoryRepositoryHistoryImpl.setFromLocation("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setFromLocation(fromLocation);
        }
        if (fromLocationType == null)
        {
            inventoryRepositoryHistoryImpl.setFromLocationType("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setFromLocationType(fromLocationType);
        }
        inventoryRepositoryHistoryImpl.setOldStatus(oldStatus);
        inventoryRepositoryHistoryImpl.setNewStatus(newStatus);
        inventoryRepositoryHistoryImpl.setOldEsimStatus(oldEsimStatus);
        inventoryRepositoryHistoryImpl.setNewEsimStatus(newEsimStatus);
        if (customField1 == null)
        {
            inventoryRepositoryHistoryImpl.setCustomField1("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            inventoryRepositoryHistoryImpl.setCustomField2("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            inventoryRepositoryHistoryImpl.setCustomField3("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            inventoryRepositoryHistoryImpl.setCustomField4("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            inventoryRepositoryHistoryImpl.setCustomField5("");
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomField5(customField5);
        }
        inventoryRepositoryHistoryImpl.setCustomNumField1(customNumField1);
        inventoryRepositoryHistoryImpl.setCustomNumField2(customNumField2);
        inventoryRepositoryHistoryImpl.setCustomNumField3(customNumField3);
        inventoryRepositoryHistoryImpl.setCustomNumField4(customNumField4);
        inventoryRepositoryHistoryImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setCustomDate1(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setCustomDate2(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setCustomDate3(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setCustomDate4(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            inventoryRepositoryHistoryImpl.setCustomDate5(null);
        }
        else
        {
            inventoryRepositoryHistoryImpl.setCustomDate5(new Date(customDate5));
        }
        inventoryRepositoryHistoryImpl.resetOriginalValues();
        return inventoryRepositoryHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        inventoryRepositoryHistoryIndex = objectInput.readLong();
        inventoryRepositoryIndex = objectInput.readLong();
        quarantinePeriod = objectInput.readInt();
        releaseDate = objectInput.readLong();
        operation = objectInput.readUTF();
        performedOn = objectInput.readLong();
        performedBy = objectInput.readUTF();
        performedByType = objectInput.readUTF();
        toLocation = objectInput.readUTF();
        toLocationType = objectInput.readUTF();
        fromLocation = objectInput.readUTF();
        fromLocationType = objectInput.readUTF();
        oldStatus = objectInput.readInt();
        newStatus = objectInput.readInt();
        oldEsimStatus = objectInput.readInt();
        newEsimStatus = objectInput.readInt();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(inventoryRepositoryHistoryIndex);
        objectOutput.writeLong(inventoryRepositoryIndex);
        objectOutput.writeInt(quarantinePeriod);
        objectOutput.writeLong(releaseDate);
        if (operation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operation);
        }
        objectOutput.writeLong(performedOn);
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
        if (performedByType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedByType);
        }
        if (toLocation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(toLocation);
        }
        if (toLocationType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(toLocationType);
        }
        if (fromLocation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fromLocation);
        }
        if (fromLocationType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fromLocationType);
        }
        objectOutput.writeInt(oldStatus);
        objectOutput.writeInt(newStatus);
        objectOutput.writeInt(oldEsimStatus);
        objectOutput.writeInt(newEsimStatus);
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
    }

    public long companyId;
    public long inventoryRepositoryHistoryIndex;
    public long inventoryRepositoryIndex;
    public int quarantinePeriod;
    public long releaseDate;
    public String operation;
    public long performedOn;
    public String performedBy;
    public String performedByType;
    public String toLocation;
    public String toLocationType;
    public String fromLocation;
    public String fromLocationType;
    public int oldStatus;
    public int newStatus;
    public int oldEsimStatus;
    public int newEsimStatus;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
}