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
package com.alepo.report.birt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ReportRoleMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ReportRoleMapping
 * @generated
 */
public class ReportRoleMappingWrapper extends BaseModelWrapper<ReportRoleMapping> implements ModelWrapper<ReportRoleMapping>, ReportRoleMapping
{

    public ReportRoleMappingWrapper(ReportRoleMapping reportRoleMapping)
    {
        super(reportRoleMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("mappingIndex", getMappingIndex());
        attributes.put("reportIndex", getReportIndex());
        attributes.put("roleId", getRoleId());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long mappingIndex = (Long) attributes.get("mappingIndex");
        if (mappingIndex != null)
        {
            setMappingIndex(mappingIndex);
        }
        Long reportIndex = (Long) attributes.get("reportIndex");
        if (reportIndex != null)
        {
            setReportIndex(reportIndex);
        }
        Long roleId = (Long) attributes.get("roleId");
        if (roleId != null)
        {
            setRoleId(roleId);
        }
    }


    /**
     * Returns the company ID of this report role mapping.
     *
     * @return the company ID of this report role mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the mapping index of this report role mapping.
     *
     * @return the mapping index of this report role mapping
     */
    @Override
    public long getMappingIndex()
    {
        return model.getMappingIndex();
    }


    /**
     * Returns the primary key of this report role mapping.
     *
     * @return the primary key of this report role mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the report index of this report role mapping.
     *
     * @return the report index of this report role mapping
     */
    @Override
    public long getReportIndex()
    {
        return model.getReportIndex();
    }


    /**
     * Returns the role ID of this report role mapping.
     *
     * @return the role ID of this report role mapping
     */
    @Override
    public long getRoleId()
    {
        return model.getRoleId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this report role mapping.
     *
     * @param companyId the company ID of this report role mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the mapping index of this report role mapping.
     *
     * @param mappingIndex the mapping index of this report role mapping
     */
    @Override
    public void setMappingIndex(long mappingIndex)
    {
        model.setMappingIndex(mappingIndex);
    }


    /**
     * Sets the primary key of this report role mapping.
     *
     * @param primaryKey the primary key of this report role mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the report index of this report role mapping.
     *
     * @param reportIndex the report index of this report role mapping
     */
    @Override
    public void setReportIndex(long reportIndex)
    {
        model.setReportIndex(reportIndex);
    }


    /**
     * Sets the role ID of this report role mapping.
     *
     * @param roleId the role ID of this report role mapping
     */
    @Override
    public void setRoleId(long roleId)
    {
        model.setRoleId(roleId);
    }


    @Override
    protected ReportRoleMappingWrapper wrap(ReportRoleMapping reportRoleMapping)
    {
        return new ReportRoleMappingWrapper(reportRoleMapping);
    }
}