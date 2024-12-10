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

import com.alepo.se.crm.inventory.model.InventoryType;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing InventoryType in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InventoryTypeCacheModel implements CacheModel<InventoryType>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InventoryTypeCacheModel))
        {
            return false;
        }
        InventoryTypeCacheModel inventoryTypeCacheModel = (InventoryTypeCacheModel) object;
        if (inventoryTypeIndex == inventoryTypeCacheModel.inventoryTypeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, inventoryTypeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(87);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", inventoryTypeName=");
        sb.append(inventoryTypeName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", category=");
        sb.append(category);
        sb.append(", subcategory=");
        sb.append(subcategory);
        sb.append(", quarantinePeriod=");
        sb.append(quarantinePeriod);
        sb.append(", threshold=");
        sb.append(threshold);
        sb.append(", inputDataLabel1=");
        sb.append(inputDataLabel1);
        sb.append(", inputDataLabel2=");
        sb.append(inputDataLabel2);
        sb.append(", inputDataLabel3=");
        sb.append(inputDataLabel3);
        sb.append(", inputDataLabel4=");
        sb.append(inputDataLabel4);
        sb.append(", inputDataLabel5=");
        sb.append(inputDataLabel5);
        sb.append(", inputDataLabel6=");
        sb.append(inputDataLabel6);
        sb.append(", inputDataLabel7=");
        sb.append(inputDataLabel7);
        sb.append(", inputDataLabel8=");
        sb.append(inputDataLabel8);
        sb.append(", inputDataLabel9=");
        sb.append(inputDataLabel9);
        sb.append(", inputDataLabel10=");
        sb.append(inputDataLabel10);
        sb.append(", inputDataLabel11=");
        sb.append(inputDataLabel11);
        sb.append(", inputDataLabel12=");
        sb.append(inputDataLabel12);
        sb.append(", inputDataLabel13=");
        sb.append(inputDataLabel13);
        sb.append(", inputDataLabel14=");
        sb.append(inputDataLabel14);
        sb.append(", inputDataLabel15=");
        sb.append(inputDataLabel15);
        sb.append(", inputDataLabel16=");
        sb.append(inputDataLabel16);
        sb.append(", inputDataLabel17=");
        sb.append(inputDataLabel17);
        sb.append(", inputDataLabel18=");
        sb.append(inputDataLabel18);
        sb.append(", inputDataLabel19=");
        sb.append(inputDataLabel19);
        sb.append(", inputDataLabel20=");
        sb.append(inputDataLabel20);
        sb.append(", inputDataLabel21=");
        sb.append(inputDataLabel21);
        sb.append(", inputDataLabel22=");
        sb.append(inputDataLabel22);
        sb.append(", inputDataLabel23=");
        sb.append(inputDataLabel23);
        sb.append(", inputDataLabel24=");
        sb.append(inputDataLabel24);
        sb.append(", inputDataLabel25=");
        sb.append(inputDataLabel25);
        sb.append(", inputDataLabel26=");
        sb.append(inputDataLabel26);
        sb.append(", inputDataLabel27=");
        sb.append(inputDataLabel27);
        sb.append(", inputDataLabel28=");
        sb.append(inputDataLabel28);
        sb.append(", inputDataLabel29=");
        sb.append(inputDataLabel29);
        sb.append(", inputDataLabel30=");
        sb.append(inputDataLabel30);
        sb.append(", cost=");
        sb.append(cost);
        sb.append(", isSaleable=");
        sb.append(isSaleable);
        sb.append(", saleableTag=");
        sb.append(saleableTag);
        sb.append(", totalCapacity=");
        sb.append(totalCapacity);
        sb.append(", isAutoAccept=");
        sb.append(isAutoAccept);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InventoryType toEntityModel()
    {
        InventoryTypeImpl inventoryTypeImpl = new InventoryTypeImpl();
        inventoryTypeImpl.setCompanyId(companyId);
        inventoryTypeImpl.setInventoryTypeIndex(inventoryTypeIndex);
        if (inventoryTypeName == null)
        {
            inventoryTypeImpl.setInventoryTypeName("");
        }
        else
        {
            inventoryTypeImpl.setInventoryTypeName(inventoryTypeName);
        }
        if (description == null)
        {
            inventoryTypeImpl.setDescription("");
        }
        else
        {
            inventoryTypeImpl.setDescription(description);
        }
        inventoryTypeImpl.setCategory(category);
        inventoryTypeImpl.setSubcategory(subcategory);
        inventoryTypeImpl.setQuarantinePeriod(quarantinePeriod);
        inventoryTypeImpl.setThreshold(threshold);
        if (inputDataLabel1 == null)
        {
            inventoryTypeImpl.setInputDataLabel1("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel1(inputDataLabel1);
        }
        if (inputDataLabel2 == null)
        {
            inventoryTypeImpl.setInputDataLabel2("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel2(inputDataLabel2);
        }
        if (inputDataLabel3 == null)
        {
            inventoryTypeImpl.setInputDataLabel3("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel3(inputDataLabel3);
        }
        if (inputDataLabel4 == null)
        {
            inventoryTypeImpl.setInputDataLabel4("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel4(inputDataLabel4);
        }
        if (inputDataLabel5 == null)
        {
            inventoryTypeImpl.setInputDataLabel5("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel5(inputDataLabel5);
        }
        if (inputDataLabel6 == null)
        {
            inventoryTypeImpl.setInputDataLabel6("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel6(inputDataLabel6);
        }
        if (inputDataLabel7 == null)
        {
            inventoryTypeImpl.setInputDataLabel7("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel7(inputDataLabel7);
        }
        if (inputDataLabel8 == null)
        {
            inventoryTypeImpl.setInputDataLabel8("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel8(inputDataLabel8);
        }
        if (inputDataLabel9 == null)
        {
            inventoryTypeImpl.setInputDataLabel9("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel9(inputDataLabel9);
        }
        if (inputDataLabel10 == null)
        {
            inventoryTypeImpl.setInputDataLabel10("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel10(inputDataLabel10);
        }
        if (inputDataLabel11 == null)
        {
            inventoryTypeImpl.setInputDataLabel11("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel11(inputDataLabel11);
        }
        if (inputDataLabel12 == null)
        {
            inventoryTypeImpl.setInputDataLabel12("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel12(inputDataLabel12);
        }
        if (inputDataLabel13 == null)
        {
            inventoryTypeImpl.setInputDataLabel13("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel13(inputDataLabel13);
        }
        if (inputDataLabel14 == null)
        {
            inventoryTypeImpl.setInputDataLabel14("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel14(inputDataLabel14);
        }
        if (inputDataLabel15 == null)
        {
            inventoryTypeImpl.setInputDataLabel15("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel15(inputDataLabel15);
        }
        if (inputDataLabel16 == null)
        {
            inventoryTypeImpl.setInputDataLabel16("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel16(inputDataLabel16);
        }
        if (inputDataLabel17 == null)
        {
            inventoryTypeImpl.setInputDataLabel17("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel17(inputDataLabel17);
        }
        if (inputDataLabel18 == null)
        {
            inventoryTypeImpl.setInputDataLabel18("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel18(inputDataLabel18);
        }
        if (inputDataLabel19 == null)
        {
            inventoryTypeImpl.setInputDataLabel19("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel19(inputDataLabel19);
        }
        if (inputDataLabel20 == null)
        {
            inventoryTypeImpl.setInputDataLabel20("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel20(inputDataLabel20);
        }
        if (inputDataLabel21 == null)
        {
            inventoryTypeImpl.setInputDataLabel21("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel21(inputDataLabel21);
        }
        if (inputDataLabel22 == null)
        {
            inventoryTypeImpl.setInputDataLabel22("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel22(inputDataLabel22);
        }
        if (inputDataLabel23 == null)
        {
            inventoryTypeImpl.setInputDataLabel23("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel23(inputDataLabel23);
        }
        if (inputDataLabel24 == null)
        {
            inventoryTypeImpl.setInputDataLabel24("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel24(inputDataLabel24);
        }
        if (inputDataLabel25 == null)
        {
            inventoryTypeImpl.setInputDataLabel25("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel25(inputDataLabel25);
        }
        if (inputDataLabel26 == null)
        {
            inventoryTypeImpl.setInputDataLabel26("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel26(inputDataLabel26);
        }
        if (inputDataLabel27 == null)
        {
            inventoryTypeImpl.setInputDataLabel27("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel27(inputDataLabel27);
        }
        if (inputDataLabel28 == null)
        {
            inventoryTypeImpl.setInputDataLabel28("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel28(inputDataLabel28);
        }
        if (inputDataLabel29 == null)
        {
            inventoryTypeImpl.setInputDataLabel29("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel29(inputDataLabel29);
        }
        if (inputDataLabel30 == null)
        {
            inventoryTypeImpl.setInputDataLabel30("");
        }
        else
        {
            inventoryTypeImpl.setInputDataLabel30(inputDataLabel30);
        }
        inventoryTypeImpl.setCost(cost);
        inventoryTypeImpl.setIsSaleable(isSaleable);
        if (saleableTag == null)
        {
            inventoryTypeImpl.setSaleableTag("");
        }
        else
        {
            inventoryTypeImpl.setSaleableTag(saleableTag);
        }
        inventoryTypeImpl.setTotalCapacity(totalCapacity);
        inventoryTypeImpl.setIsAutoAccept(isAutoAccept);
        inventoryTypeImpl.resetOriginalValues();
        return inventoryTypeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        inventoryTypeIndex = objectInput.readLong();
        inventoryTypeName = objectInput.readUTF();
        description = objectInput.readUTF();
        category = objectInput.readInt();
        subcategory = objectInput.readInt();
        quarantinePeriod = objectInput.readInt();
        threshold = objectInput.readInt();
        inputDataLabel1 = objectInput.readUTF();
        inputDataLabel2 = objectInput.readUTF();
        inputDataLabel3 = objectInput.readUTF();
        inputDataLabel4 = objectInput.readUTF();
        inputDataLabel5 = objectInput.readUTF();
        inputDataLabel6 = objectInput.readUTF();
        inputDataLabel7 = objectInput.readUTF();
        inputDataLabel8 = objectInput.readUTF();
        inputDataLabel9 = objectInput.readUTF();
        inputDataLabel10 = objectInput.readUTF();
        inputDataLabel11 = objectInput.readUTF();
        inputDataLabel12 = objectInput.readUTF();
        inputDataLabel13 = objectInput.readUTF();
        inputDataLabel14 = objectInput.readUTF();
        inputDataLabel15 = objectInput.readUTF();
        inputDataLabel16 = objectInput.readUTF();
        inputDataLabel17 = objectInput.readUTF();
        inputDataLabel18 = objectInput.readUTF();
        inputDataLabel19 = objectInput.readUTF();
        inputDataLabel20 = objectInput.readUTF();
        inputDataLabel21 = objectInput.readUTF();
        inputDataLabel22 = objectInput.readUTF();
        inputDataLabel23 = objectInput.readUTF();
        inputDataLabel24 = objectInput.readUTF();
        inputDataLabel25 = objectInput.readUTF();
        inputDataLabel26 = objectInput.readUTF();
        inputDataLabel27 = objectInput.readUTF();
        inputDataLabel28 = objectInput.readUTF();
        inputDataLabel29 = objectInput.readUTF();
        inputDataLabel30 = objectInput.readUTF();
        cost = objectInput.readDouble();
        isSaleable = objectInput.readBoolean();
        saleableTag = objectInput.readUTF();
        totalCapacity = objectInput.readInt();
        isAutoAccept = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(inventoryTypeIndex);
        if (inventoryTypeName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inventoryTypeName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(category);
        objectOutput.writeInt(subcategory);
        objectOutput.writeInt(quarantinePeriod);
        objectOutput.writeInt(threshold);
        if (inputDataLabel1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel1);
        }
        if (inputDataLabel2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel2);
        }
        if (inputDataLabel3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel3);
        }
        if (inputDataLabel4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel4);
        }
        if (inputDataLabel5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel5);
        }
        if (inputDataLabel6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel6);
        }
        if (inputDataLabel7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel7);
        }
        if (inputDataLabel8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel8);
        }
        if (inputDataLabel9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel9);
        }
        if (inputDataLabel10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel10);
        }
        if (inputDataLabel11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel11);
        }
        if (inputDataLabel12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel12);
        }
        if (inputDataLabel13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel13);
        }
        if (inputDataLabel14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel14);
        }
        if (inputDataLabel15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel15);
        }
        if (inputDataLabel16 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel16);
        }
        if (inputDataLabel17 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel17);
        }
        if (inputDataLabel18 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel18);
        }
        if (inputDataLabel19 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel19);
        }
        if (inputDataLabel20 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel20);
        }
        if (inputDataLabel21 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel21);
        }
        if (inputDataLabel22 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel22);
        }
        if (inputDataLabel23 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel23);
        }
        if (inputDataLabel24 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel24);
        }
        if (inputDataLabel25 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel25);
        }
        if (inputDataLabel26 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel26);
        }
        if (inputDataLabel27 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel27);
        }
        if (inputDataLabel28 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel28);
        }
        if (inputDataLabel29 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel29);
        }
        if (inputDataLabel30 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inputDataLabel30);
        }
        objectOutput.writeDouble(cost);
        objectOutput.writeBoolean(isSaleable);
        if (saleableTag == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(saleableTag);
        }
        objectOutput.writeInt(totalCapacity);
        objectOutput.writeBoolean(isAutoAccept);
    }

    public long companyId;
    public long inventoryTypeIndex;
    public String inventoryTypeName;
    public String description;
    public int category;
    public int subcategory;
    public int quarantinePeriod;
    public int threshold;
    public String inputDataLabel1;
    public String inputDataLabel2;
    public String inputDataLabel3;
    public String inputDataLabel4;
    public String inputDataLabel5;
    public String inputDataLabel6;
    public String inputDataLabel7;
    public String inputDataLabel8;
    public String inputDataLabel9;
    public String inputDataLabel10;
    public String inputDataLabel11;
    public String inputDataLabel12;
    public String inputDataLabel13;
    public String inputDataLabel14;
    public String inputDataLabel15;
    public String inputDataLabel16;
    public String inputDataLabel17;
    public String inputDataLabel18;
    public String inputDataLabel19;
    public String inputDataLabel20;
    public String inputDataLabel21;
    public String inputDataLabel22;
    public String inputDataLabel23;
    public String inputDataLabel24;
    public String inputDataLabel25;
    public String inputDataLabel26;
    public String inputDataLabel27;
    public String inputDataLabel28;
    public String inputDataLabel29;
    public String inputDataLabel30;
    public double cost;
    public boolean isSaleable;
    public String saleableTag;
    public int totalCapacity;
    public boolean isAutoAccept;
}