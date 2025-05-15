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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.AffiliateHierarchy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing AffiliateHierarchy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AffiliateHierarchyCacheModel implements CacheModel<AffiliateHierarchy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AffiliateHierarchyCacheModel))
        {
            return false;
        }
        AffiliateHierarchyCacheModel affiliateHierarchyCacheModel = (AffiliateHierarchyCacheModel) object;
        if (affiliateIndex == affiliateHierarchyCacheModel.affiliateIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, affiliateIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", affiliateName=");
        sb.append(affiliateName);
        sb.append(", parentAffiliateIndex=");
        sb.append(parentAffiliateIndex);
        sb.append(", rootParent=");
        sb.append(rootParent);
        sb.append(", isRoot=");
        sb.append(isRoot);
        sb.append(", noOfChildAllowed=");
        sb.append(noOfChildAllowed);
        sb.append(", level=");
        sb.append(level);
        sb.append(", childHierarchyData=");
        sb.append(childHierarchyData);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AffiliateHierarchy toEntityModel()
    {
        AffiliateHierarchyImpl affiliateHierarchyImpl = new AffiliateHierarchyImpl();
        affiliateHierarchyImpl.setCompanyId(companyId);
        affiliateHierarchyImpl.setAffiliateIndex(affiliateIndex);
        if (affiliateName == null)
        {
            affiliateHierarchyImpl.setAffiliateName("");
        }
        else
        {
            affiliateHierarchyImpl.setAffiliateName(affiliateName);
        }
        affiliateHierarchyImpl.setParentAffiliateIndex(parentAffiliateIndex);
        affiliateHierarchyImpl.setRootParent(rootParent);
        affiliateHierarchyImpl.setIsRoot(isRoot);
        affiliateHierarchyImpl.setNoOfChildAllowed(noOfChildAllowed);
        affiliateHierarchyImpl.setLevel(level);
        if (childHierarchyData == null)
        {
            affiliateHierarchyImpl.setChildHierarchyData("");
        }
        else
        {
            affiliateHierarchyImpl.setChildHierarchyData(childHierarchyData);
        }
        affiliateHierarchyImpl.resetOriginalValues();
        return affiliateHierarchyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        affiliateName = objectInput.readUTF();
        parentAffiliateIndex = objectInput.readLong();
        rootParent = objectInput.readLong();
        isRoot = objectInput.readBoolean();
        noOfChildAllowed = objectInput.readInt();
        level = objectInput.readInt();
        childHierarchyData = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(affiliateIndex);
        if (affiliateName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(affiliateName);
        }
        objectOutput.writeLong(parentAffiliateIndex);
        objectOutput.writeLong(rootParent);
        objectOutput.writeBoolean(isRoot);
        objectOutput.writeInt(noOfChildAllowed);
        objectOutput.writeInt(level);
        if (childHierarchyData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(childHierarchyData);
        }
    }

    public long companyId;
    public long affiliateIndex;
    public String affiliateName;
    public long parentAffiliateIndex;
    public long rootParent;
    public boolean isRoot;
    public int noOfChildAllowed;
    public int level;
    public String childHierarchyData;
}