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

import com.alepo.se.crm.inventory.model.InventoryRepository;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing InventoryRepository in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InventoryRepositoryCacheModel implements CacheModel<InventoryRepository>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InventoryRepositoryCacheModel))
        {
            return false;
        }
        InventoryRepositoryCacheModel inventoryRepositoryCacheModel = (InventoryRepositoryCacheModel) object;
        if (inventoryRepositoryIndex == inventoryRepositoryCacheModel.inventoryRepositoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, inventoryRepositoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(99);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", inventoryRepositoryIndex=");
        sb.append(inventoryRepositoryIndex);
        sb.append(", inventoryItem=");
        sb.append(inventoryItem);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", dateOfUse=");
        sb.append(dateOfUse);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", status=");
        sb.append(status);
        sb.append(", inputData1=");
        sb.append(inputData1);
        sb.append(", inputData2=");
        sb.append(inputData2);
        sb.append(", inputData3=");
        sb.append(inputData3);
        sb.append(", inputData4=");
        sb.append(inputData4);
        sb.append(", inputData5=");
        sb.append(inputData5);
        sb.append(", inputData6=");
        sb.append(inputData6);
        sb.append(", inputData7=");
        sb.append(inputData7);
        sb.append(", inputData8=");
        sb.append(inputData8);
        sb.append(", inputData9=");
        sb.append(inputData9);
        sb.append(", inputData10=");
        sb.append(inputData10);
        sb.append(", inputData11=");
        sb.append(inputData11);
        sb.append(", inputData12=");
        sb.append(inputData12);
        sb.append(", inputData13=");
        sb.append(inputData13);
        sb.append(", inputData14=");
        sb.append(inputData14);
        sb.append(", inputData15=");
        sb.append(inputData15);
        sb.append(", inputData16=");
        sb.append(inputData16);
        sb.append(", inputData17=");
        sb.append(inputData17);
        sb.append(", inputData18=");
        sb.append(inputData18);
        sb.append(", inputData19=");
        sb.append(inputData19);
        sb.append(", inputData20=");
        sb.append(inputData20);
        sb.append(", inputData21=");
        sb.append(inputData21);
        sb.append(", inputData22=");
        sb.append(inputData22);
        sb.append(", inputData23=");
        sb.append(inputData23);
        sb.append(", inputData24=");
        sb.append(inputData24);
        sb.append(", inputData25=");
        sb.append(inputData25);
        sb.append(", inputData26=");
        sb.append(inputData26);
        sb.append(", inputData27=");
        sb.append(inputData27);
        sb.append(", inputData28=");
        sb.append(inputData28);
        sb.append(", inputData29=");
        sb.append(inputData29);
        sb.append(", inputData30=");
        sb.append(inputData30);
        sb.append(", releaseDate=");
        sb.append(releaseDate);
        sb.append(", inventoryType=");
        sb.append(inventoryType);
        sb.append(", quarantinePeriod=");
        sb.append(quarantinePeriod);
        sb.append(", batchNumber=");
        sb.append(batchNumber);
        sb.append(", location=");
        sb.append(location);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", serialNumber=");
        sb.append(serialNumber);
        sb.append(", totalCapacity=");
        sb.append(totalCapacity);
        sb.append(", availableCapacity=");
        sb.append(availableCapacity);
        sb.append(", reservedCapacity=");
        sb.append(reservedCapacity);
        sb.append(", esimStatus=");
        sb.append(esimStatus);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InventoryRepository toEntityModel()
    {
        InventoryRepositoryImpl inventoryRepositoryImpl = new InventoryRepositoryImpl();
        inventoryRepositoryImpl.setCompanyId(companyId);
        inventoryRepositoryImpl.setInventoryRepositoryIndex(inventoryRepositoryIndex);
        if (inventoryItem == null)
        {
            inventoryRepositoryImpl.setInventoryItem("");
        }
        else
        {
            inventoryRepositoryImpl.setInventoryItem(inventoryItem);
        }
        inventoryRepositoryImpl.setUserIndex(userIndex);
        if (dateOfUse == Long.MIN_VALUE)
        {
            inventoryRepositoryImpl.setDateOfUse(null);
        }
        else
        {
            inventoryRepositoryImpl.setDateOfUse(new Date(dateOfUse));
        }
        if (createDate == Long.MIN_VALUE)
        {
            inventoryRepositoryImpl.setCreateDate(null);
        }
        else
        {
            inventoryRepositoryImpl.setCreateDate(new Date(createDate));
        }
        inventoryRepositoryImpl.setInventoryTypeIndex(inventoryTypeIndex);
        inventoryRepositoryImpl.setStatus(status);
        if (inputData1 == null)
        {
            inventoryRepositoryImpl.setInputData1("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData1(inputData1);
        }
        if (inputData2 == null)
        {
            inventoryRepositoryImpl.setInputData2("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData2(inputData2);
        }
        if (inputData3 == null)
        {
            inventoryRepositoryImpl.setInputData3("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData3(inputData3);
        }
        if (inputData4 == null)
        {
            inventoryRepositoryImpl.setInputData4("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData4(inputData4);
        }
        if (inputData5 == null)
        {
            inventoryRepositoryImpl.setInputData5("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData5(inputData5);
        }
        if (inputData6 == null)
        {
            inventoryRepositoryImpl.setInputData6("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData6(inputData6);
        }
        if (inputData7 == null)
        {
            inventoryRepositoryImpl.setInputData7("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData7(inputData7);
        }
        if (inputData8 == null)
        {
            inventoryRepositoryImpl.setInputData8("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData8(inputData8);
        }
        if (inputData9 == null)
        {
            inventoryRepositoryImpl.setInputData9("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData9(inputData9);
        }
        if (inputData10 == null)
        {
            inventoryRepositoryImpl.setInputData10("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData10(inputData10);
        }
        if (inputData11 == null)
        {
            inventoryRepositoryImpl.setInputData11("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData11(inputData11);
        }
        if (inputData12 == null)
        {
            inventoryRepositoryImpl.setInputData12("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData12(inputData12);
        }
        if (inputData13 == null)
        {
            inventoryRepositoryImpl.setInputData13("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData13(inputData13);
        }
        if (inputData14 == null)
        {
            inventoryRepositoryImpl.setInputData14("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData14(inputData14);
        }
        if (inputData15 == null)
        {
            inventoryRepositoryImpl.setInputData15("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData15(inputData15);
        }
        if (inputData16 == null)
        {
            inventoryRepositoryImpl.setInputData16("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData16(inputData16);
        }
        if (inputData17 == null)
        {
            inventoryRepositoryImpl.setInputData17("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData17(inputData17);
        }
        if (inputData18 == null)
        {
            inventoryRepositoryImpl.setInputData18("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData18(inputData18);
        }
        if (inputData19 == null)
        {
            inventoryRepositoryImpl.setInputData19("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData19(inputData19);
        }
        if (inputData20 == null)
        {
            inventoryRepositoryImpl.setInputData20("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData20(inputData20);
        }
        if (inputData21 == null)
        {
            inventoryRepositoryImpl.setInputData21("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData21(inputData21);
        }
        if (inputData22 == null)
        {
            inventoryRepositoryImpl.setInputData22("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData22(inputData22);
        }
        if (inputData23 == null)
        {
            inventoryRepositoryImpl.setInputData23("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData23(inputData23);
        }
        if (inputData24 == null)
        {
            inventoryRepositoryImpl.setInputData24("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData24(inputData24);
        }
        if (inputData25 == null)
        {
            inventoryRepositoryImpl.setInputData25("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData25(inputData25);
        }
        if (inputData26 == null)
        {
            inventoryRepositoryImpl.setInputData26("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData26(inputData26);
        }
        if (inputData27 == null)
        {
            inventoryRepositoryImpl.setInputData27("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData27(inputData27);
        }
        if (inputData28 == null)
        {
            inventoryRepositoryImpl.setInputData28("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData28(inputData28);
        }
        if (inputData29 == null)
        {
            inventoryRepositoryImpl.setInputData29("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData29(inputData29);
        }
        if (inputData30 == null)
        {
            inventoryRepositoryImpl.setInputData30("");
        }
        else
        {
            inventoryRepositoryImpl.setInputData30(inputData30);
        }
        if (releaseDate == Long.MIN_VALUE)
        {
            inventoryRepositoryImpl.setReleaseDate(null);
        }
        else
        {
            inventoryRepositoryImpl.setReleaseDate(new Date(releaseDate));
        }
        inventoryRepositoryImpl.setInventoryType(inventoryType);
        inventoryRepositoryImpl.setQuarantinePeriod(quarantinePeriod);
        if (batchNumber == null)
        {
            inventoryRepositoryImpl.setBatchNumber("");
        }
        else
        {
            inventoryRepositoryImpl.setBatchNumber(batchNumber);
        }
        if (location == null)
        {
            inventoryRepositoryImpl.setLocation("");
        }
        else
        {
            inventoryRepositoryImpl.setLocation(location);
        }
        inventoryRepositoryImpl.setCost(cost);
        if (serialNumber == null)
        {
            inventoryRepositoryImpl.setSerialNumber("");
        }
        else
        {
            inventoryRepositoryImpl.setSerialNumber(serialNumber);
        }
        inventoryRepositoryImpl.setTotalCapacity(totalCapacity);
        inventoryRepositoryImpl.setAvailableCapacity(availableCapacity);
        inventoryRepositoryImpl.setReservedCapacity(reservedCapacity);
        inventoryRepositoryImpl.setEsimStatus(esimStatus);
        inventoryRepositoryImpl.resetOriginalValues();
        return inventoryRepositoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        inventoryRepositoryIndex = objectInput.readLong();
        inventoryItem = objectInput.readUTF();
        userIndex = objectInput.readLong();
        dateOfUse = objectInput.readLong();
        createDate = objectInput.readLong();
        inventoryTypeIndex = objectInput.readInt();
        status = objectInput.readInt();
        inputData1 = objectInput.readUTF();
        inputData2 = objectInput.readUTF();
        inputData3 = objectInput.readUTF();
        inputData4 = objectInput.readUTF();
        inputData5 = objectInput.readUTF();
        inputData6 = objectInput.readUTF();
        inputData7 = objectInput.readUTF();
        inputData8 = objectInput.readUTF();
        inputData9 = objectInput.readUTF();
        inputData10 = objectInput.readUTF();
        inputData11 = objectInput.readUTF();
        inputData12 = objectInput.readUTF();
        inputData13 = objectInput.readUTF();
        inputData14 = objectInput.readUTF();
        inputData15 = objectInput.readUTF();
        inputData16 = objectInput.readUTF();
        inputData17 = objectInput.readUTF();
        inputData18 = objectInput.readUTF();
        inputData19 = objectInput.readUTF();
        inputData20 = objectInput.readUTF();
        inputData21 = objectInput.readUTF();
        inputData22 = objectInput.readUTF();
        inputData23 = objectInput.readUTF();
        inputData24 = objectInput.readUTF();
        inputData25 = objectInput.readUTF();
        inputData26 = objectInput.readUTF();
        inputData27 = objectInput.readUTF();
        inputData28 = objectInput.readUTF();
        inputData29 = objectInput.readUTF();
        inputData30 = objectInput.readUTF();
        releaseDate = objectInput.readLong();
        inventoryType = objectInput.readInt();
        quarantinePeriod = objectInput.readInt();
        batchNumber = objectInput.readUTF();
        location = objectInput.readUTF();
        cost = objectInput.readDouble();
        serialNumber = objectInput.readUTF();
        totalCapacity = objectInput.readInt();
        availableCapacity = objectInput.readInt();
        reservedCapacity = objectInput.readInt();
        esimStatus = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(inventoryRepositoryIndex);
        if (inventoryItem == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inventoryItem);
        }
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(dateOfUse);
        objectOutput.writeLong(createDate);
        objectOutput.writeInt(inventoryTypeIndex);
        objectOutput.writeInt(status);
        if (inputData1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData1);
        }
        if (inputData2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData2);
        }
        if (inputData3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData3);
        }
        if (inputData4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData4);
        }
        if (inputData5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData5);
        }
        if (inputData6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData6);
        }
        if (inputData7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData7);
        }
        if (inputData8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData8);
        }
        if (inputData9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData9);
        }
        if (inputData10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData10);
        }
        if (inputData11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData11);
        }
        if (inputData12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData12);
        }
        if (inputData13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData13);
        }
        if (inputData14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData14);
        }
        if (inputData15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData15);
        }
        if (inputData16 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData16);
        }
        if (inputData17 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData17);
        }
        if (inputData18 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData18);
        }
        if (inputData19 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData19);
        }
        if (inputData20 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData20);
        }
        if (inputData21 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData21);
        }
        if (inputData22 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData22);
        }
        if (inputData23 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData23);
        }
        if (inputData24 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData24);
        }
        if (inputData25 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData25);
        }
        if (inputData26 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData26);
        }
        if (inputData27 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData27);
        }
        if (inputData28 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData28);
        }
        if (inputData29 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData29);
        }
        if (inputData30 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputData30);
        }
        objectOutput.writeLong(releaseDate);
        objectOutput.writeInt(inventoryType);
        objectOutput.writeInt(quarantinePeriod);
        if (batchNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(batchNumber);
        }
        if (location == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(location);
        }
        objectOutput.writeDouble(cost);
        if (serialNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serialNumber);
        }
        objectOutput.writeInt(totalCapacity);
        objectOutput.writeInt(availableCapacity);
        objectOutput.writeInt(reservedCapacity);
        objectOutput.writeInt(esimStatus);
    }

    public long companyId;
    public long inventoryRepositoryIndex;
    public String inventoryItem;
    public long userIndex;
    public long dateOfUse;
    public long createDate;
    public int inventoryTypeIndex;
    public int status;
    public String inputData1;
    public String inputData2;
    public String inputData3;
    public String inputData4;
    public String inputData5;
    public String inputData6;
    public String inputData7;
    public String inputData8;
    public String inputData9;
    public String inputData10;
    public String inputData11;
    public String inputData12;
    public String inputData13;
    public String inputData14;
    public String inputData15;
    public String inputData16;
    public String inputData17;
    public String inputData18;
    public String inputData19;
    public String inputData20;
    public String inputData21;
    public String inputData22;
    public String inputData23;
    public String inputData24;
    public String inputData25;
    public String inputData26;
    public String inputData27;
    public String inputData28;
    public String inputData29;
    public String inputData30;
    public long releaseDate;
    public int inventoryType;
    public int quarantinePeriod;
    public String batchNumber;
    public String location;
    public double cost;
    public String serialNumber;
    public int totalCapacity;
    public int availableCapacity;
    public int reservedCapacity;
    public int esimStatus;
}