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

import com.alepo.se.crm.pc.model.PlanContractMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PlanContractMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PlanContractMappingCacheModel implements CacheModel<PlanContractMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PlanContractMappingCacheModel))
        {
            return false;
        }
        PlanContractMappingCacheModel planContractMappingCacheModel = (PlanContractMappingCacheModel) object;
        if (planContractMappingIndex == planContractMappingCacheModel.planContractMappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, planContractMappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", planContractMappingIndex=");
        sb.append(planContractMappingIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PlanContractMapping toEntityModel()
    {
        PlanContractMappingImpl planContractMappingImpl = new PlanContractMappingImpl();
        planContractMappingImpl.setCompanyId(companyId);
        planContractMappingImpl.setPlanContractMappingIndex(planContractMappingIndex);
        planContractMappingImpl.setPlanIndex(planIndex);
        planContractMappingImpl.setContractIndex(contractIndex);
        planContractMappingImpl.resetOriginalValues();
        return planContractMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        planContractMappingIndex = objectInput.readLong();
        planIndex = objectInput.readLong();
        contractIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(planContractMappingIndex);
        objectOutput.writeLong(planIndex);
        objectOutput.writeLong(contractIndex);
    }

    public long companyId;
    public long planContractMappingIndex;
    public long planIndex;
    public long contractIndex;
}