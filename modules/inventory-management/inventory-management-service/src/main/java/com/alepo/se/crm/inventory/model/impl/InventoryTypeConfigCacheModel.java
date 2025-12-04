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

import com.alepo.se.crm.inventory.model.InventoryTypeConfig;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing InventoryTypeConfig in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InventoryTypeConfigCacheModel implements CacheModel<InventoryTypeConfig>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InventoryTypeConfigCacheModel))
        {
            return false;
        }
        InventoryTypeConfigCacheModel inventoryTypeConfigCacheModel = (InventoryTypeConfigCacheModel) object;
        if (configIndex == inventoryTypeConfigCacheModel.configIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, configIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", configIndex=");
        sb.append(configIndex);
        sb.append(", inventorySalesConfigName=");
        sb.append(inventorySalesConfigName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", discountPolicyIndex=");
        sb.append(discountPolicyIndex);
        sb.append(", globalTaxPolicyIndex=");
        sb.append(globalTaxPolicyIndex);
        sb.append(", stateTaxPolicyIndex=");
        sb.append(stateTaxPolicyIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InventoryTypeConfig toEntityModel()
    {
        InventoryTypeConfigImpl inventoryTypeConfigImpl = new InventoryTypeConfigImpl();
        inventoryTypeConfigImpl.setCompanyId(companyId);
        inventoryTypeConfigImpl.setConfigIndex(configIndex);
        if (inventorySalesConfigName == null)
        {
            inventoryTypeConfigImpl.setInventorySalesConfigName("");
        }
        else
        {
            inventoryTypeConfigImpl.setInventorySalesConfigName(inventorySalesConfigName);
        }
        if (description == null)
        {
            inventoryTypeConfigImpl.setDescription("");
        }
        else
        {
            inventoryTypeConfigImpl.setDescription(description);
        }
        inventoryTypeConfigImpl.setInventoryTypeIndex(inventoryTypeIndex);
        inventoryTypeConfigImpl.setDiscountPolicyIndex(discountPolicyIndex);
        inventoryTypeConfigImpl.setGlobalTaxPolicyIndex(globalTaxPolicyIndex);
        if (stateTaxPolicyIndex == null)
        {
            inventoryTypeConfigImpl.setStateTaxPolicyIndex("");
        }
        else
        {
            inventoryTypeConfigImpl.setStateTaxPolicyIndex(stateTaxPolicyIndex);
        }
        inventoryTypeConfigImpl.resetOriginalValues();
        return inventoryTypeConfigImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        configIndex = objectInput.readLong();
        inventorySalesConfigName = objectInput.readUTF();
        description = objectInput.readUTF();
        inventoryTypeIndex = objectInput.readLong();
        discountPolicyIndex = objectInput.readLong();
        globalTaxPolicyIndex = objectInput.readLong();
        stateTaxPolicyIndex = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(configIndex);
        if (inventorySalesConfigName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(inventorySalesConfigName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeLong(inventoryTypeIndex);
        objectOutput.writeLong(discountPolicyIndex);
        objectOutput.writeLong(globalTaxPolicyIndex);
        if (stateTaxPolicyIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(stateTaxPolicyIndex);
        }
    }

    public long companyId;
    public long configIndex;
    public String inventorySalesConfigName;
    public String description;
    public long inventoryTypeIndex;
    public long discountPolicyIndex;
    public long globalTaxPolicyIndex;
    public String stateTaxPolicyIndex;
}