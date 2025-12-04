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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.ProductLocation;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ProductLocation in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProductLocationCacheModel implements CacheModel<ProductLocation>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProductLocationCacheModel))
        {
            return false;
        }
        ProductLocationCacheModel productLocationCacheModel = (ProductLocationCacheModel) object;
        if (productlocationindex == productLocationCacheModel.productlocationindex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, productlocationindex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", productlocationindex=");
        sb.append(productlocationindex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", locationIndex=");
        sb.append(locationIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", ppCardTemplateIndex=");
        sb.append(ppCardTemplateIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProductLocation toEntityModel()
    {
        ProductLocationImpl productLocationImpl = new ProductLocationImpl();
        productLocationImpl.setCompanyId(companyId);
        productLocationImpl.setProductlocationindex(productlocationindex);
        productLocationImpl.setPlanIndex(planIndex);
        productLocationImpl.setLocationIndex(locationIndex);
        productLocationImpl.setAffiliateIndex(affiliateIndex);
        productLocationImpl.setPpCardTemplateIndex(ppCardTemplateIndex);
        productLocationImpl.resetOriginalValues();
        return productLocationImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        productlocationindex = objectInput.readLong();
        planIndex = objectInput.readLong();
        locationIndex = objectInput.readInt();
        affiliateIndex = objectInput.readInt();
        ppCardTemplateIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(productlocationindex);
        objectOutput.writeLong(planIndex);
        objectOutput.writeInt(locationIndex);
        objectOutput.writeInt(affiliateIndex);
        objectOutput.writeLong(ppCardTemplateIndex);
    }

    public long companyId;
    public long productlocationindex;
    public long planIndex;
    public int locationIndex;
    public int affiliateIndex;
    public long ppCardTemplateIndex;
}