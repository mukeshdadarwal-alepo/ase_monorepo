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
package com.alepo.report.birt.model.impl;

import com.alepo.report.birt.model.ReportRoleMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ReportRoleMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ReportRoleMappingCacheModel implements CacheModel<ReportRoleMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ReportRoleMappingCacheModel))
        {
            return false;
        }
        ReportRoleMappingCacheModel reportRoleMappingCacheModel = (ReportRoleMappingCacheModel) object;
        if (mappingIndex == reportRoleMappingCacheModel.mappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, mappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", mappingIndex=");
        sb.append(mappingIndex);
        sb.append(", reportIndex=");
        sb.append(reportIndex);
        sb.append(", roleId=");
        sb.append(roleId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ReportRoleMapping toEntityModel()
    {
        ReportRoleMappingImpl reportRoleMappingImpl = new ReportRoleMappingImpl();
        reportRoleMappingImpl.setCompanyId(companyId);
        reportRoleMappingImpl.setMappingIndex(mappingIndex);
        reportRoleMappingImpl.setReportIndex(reportIndex);
        reportRoleMappingImpl.setRoleId(roleId);
        reportRoleMappingImpl.resetOriginalValues();
        return reportRoleMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        mappingIndex = objectInput.readLong();
        reportIndex = objectInput.readLong();
        roleId = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(mappingIndex);
        objectOutput.writeLong(reportIndex);
        objectOutput.writeLong(roleId);
    }

    public long companyId;
    public long mappingIndex;
    public long reportIndex;
    public long roleId;
}