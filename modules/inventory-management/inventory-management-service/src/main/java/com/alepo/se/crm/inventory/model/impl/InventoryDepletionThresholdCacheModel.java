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

import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing InventoryDepletionThreshold in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class InventoryDepletionThresholdCacheModel implements CacheModel<InventoryDepletionThreshold>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof InventoryDepletionThresholdCacheModel))
        {
            return false;
        }
        InventoryDepletionThresholdCacheModel inventoryDepletionThresholdCacheModel = (InventoryDepletionThresholdCacheModel) object;
        if (thresholdIndex == inventoryDepletionThresholdCacheModel.thresholdIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, thresholdIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", thresholdIndex=");
        sb.append(thresholdIndex);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", depletionAlertThreshold=");
        sb.append(depletionAlertThreshold);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public InventoryDepletionThreshold toEntityModel()
    {
        InventoryDepletionThresholdImpl inventoryDepletionThresholdImpl = new InventoryDepletionThresholdImpl();
        inventoryDepletionThresholdImpl.setCompanyId(companyId);
        inventoryDepletionThresholdImpl.setThresholdIndex(thresholdIndex);
        inventoryDepletionThresholdImpl.setInventoryTypeIndex(inventoryTypeIndex);
        inventoryDepletionThresholdImpl.setAffiliateIndex(affiliateIndex);
        inventoryDepletionThresholdImpl.setDepletionAlertThreshold(depletionAlertThreshold);
        inventoryDepletionThresholdImpl.resetOriginalValues();
        return inventoryDepletionThresholdImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        thresholdIndex = objectInput.readLong();
        inventoryTypeIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        depletionAlertThreshold = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(thresholdIndex);
        objectOutput.writeLong(inventoryTypeIndex);
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(depletionAlertThreshold);
    }

    public long companyId;
    public long thresholdIndex;
    public long inventoryTypeIndex;
    public long affiliateIndex;
    public long depletionAlertThreshold;
}