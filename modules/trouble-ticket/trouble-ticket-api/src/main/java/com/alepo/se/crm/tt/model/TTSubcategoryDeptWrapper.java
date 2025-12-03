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
package com.alepo.se.crm.tt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TTSubcategoryDept}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDept
 * @generated
 */
public class TTSubcategoryDeptWrapper extends BaseModelWrapper<TTSubcategoryDept> implements ModelWrapper<TTSubcategoryDept>, TTSubcategoryDept
{

    public TTSubcategoryDeptWrapper(TTSubcategoryDept ttSubcategoryDept)
    {
        super(ttSubcategoryDept);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ttSubcategoryDeptIndex", getTtSubcategoryDeptIndex());
        attributes.put("ttCategoryIndex", getTtCategoryIndex());
        attributes.put("ttSubcategoryIndex", getTtSubcategoryIndex());
        attributes.put("ttUserGroupIndex", getTtUserGroupIndex());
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
        Long ttSubcategoryDeptIndex = (Long) attributes.get("ttSubcategoryDeptIndex");
        if (ttSubcategoryDeptIndex != null)
        {
            setTtSubcategoryDeptIndex(ttSubcategoryDeptIndex);
        }
        Long ttCategoryIndex = (Long) attributes.get("ttCategoryIndex");
        if (ttCategoryIndex != null)
        {
            setTtCategoryIndex(ttCategoryIndex);
        }
        Long ttSubcategoryIndex = (Long) attributes.get("ttSubcategoryIndex");
        if (ttSubcategoryIndex != null)
        {
            setTtSubcategoryIndex(ttSubcategoryIndex);
        }
        Long ttUserGroupIndex = (Long) attributes.get("ttUserGroupIndex");
        if (ttUserGroupIndex != null)
        {
            setTtUserGroupIndex(ttUserGroupIndex);
        }
    }


    /**
     * Returns the company ID of this tt subcategory dept.
     *
     * @return the company ID of this tt subcategory dept
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this tt subcategory dept.
     *
     * @return the primary key of this tt subcategory dept
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tt category index of this tt subcategory dept.
     *
     * @return the tt category index of this tt subcategory dept
     */
    @Override
    public long getTtCategoryIndex()
    {
        return model.getTtCategoryIndex();
    }


    /**
     * Returns the tt subcategory dept index of this tt subcategory dept.
     *
     * @return the tt subcategory dept index of this tt subcategory dept
     */
    @Override
    public long getTtSubcategoryDeptIndex()
    {
        return model.getTtSubcategoryDeptIndex();
    }


    /**
     * Returns the tt subcategory index of this tt subcategory dept.
     *
     * @return the tt subcategory index of this tt subcategory dept
     */
    @Override
    public long getTtSubcategoryIndex()
    {
        return model.getTtSubcategoryIndex();
    }


    /**
     * Returns the tt user group index of this tt subcategory dept.
     *
     * @return the tt user group index of this tt subcategory dept
     */
    @Override
    public long getTtUserGroupIndex()
    {
        return model.getTtUserGroupIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tt subcategory dept.
     *
     * @param companyId the company ID of this tt subcategory dept
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this tt subcategory dept.
     *
     * @param primaryKey the primary key of this tt subcategory dept
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tt category index of this tt subcategory dept.
     *
     * @param ttCategoryIndex the tt category index of this tt subcategory dept
     */
    @Override
    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        model.setTtCategoryIndex(ttCategoryIndex);
    }


    /**
     * Sets the tt subcategory dept index of this tt subcategory dept.
     *
     * @param ttSubcategoryDeptIndex the tt subcategory dept index of this tt subcategory
     *            dept
     */
    @Override
    public void setTtSubcategoryDeptIndex(long ttSubcategoryDeptIndex)
    {
        model.setTtSubcategoryDeptIndex(ttSubcategoryDeptIndex);
    }


    /**
     * Sets the tt subcategory index of this tt subcategory dept.
     *
     * @param ttSubcategoryIndex the tt subcategory index of this tt subcategory dept
     */
    @Override
    public void setTtSubcategoryIndex(long ttSubcategoryIndex)
    {
        model.setTtSubcategoryIndex(ttSubcategoryIndex);
    }


    /**
     * Sets the tt user group index of this tt subcategory dept.
     *
     * @param ttUserGroupIndex the tt user group index of this tt subcategory dept
     */
    @Override
    public void setTtUserGroupIndex(long ttUserGroupIndex)
    {
        model.setTtUserGroupIndex(ttUserGroupIndex);
    }


    @Override
    protected TTSubcategoryDeptWrapper wrap(TTSubcategoryDept ttSubcategoryDept)
    {
        return new TTSubcategoryDeptWrapper(ttSubcategoryDept);
    }
}