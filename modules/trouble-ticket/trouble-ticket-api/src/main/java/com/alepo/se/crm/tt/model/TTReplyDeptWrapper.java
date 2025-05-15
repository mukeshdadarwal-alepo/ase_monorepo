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
 * This class is a wrapper for {@link TTReplyDept}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDept
 * @generated
 */
public class TTReplyDeptWrapper extends BaseModelWrapper<TTReplyDept> implements ModelWrapper<TTReplyDept>, TTReplyDept
{

    public TTReplyDeptWrapper(TTReplyDept ttReplyDept)
    {
        super(ttReplyDept);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ttReplyDeptIndex", getTtReplyDeptIndex());
        attributes.put("ttStandardReplyIndex", getTtStandardReplyIndex());
        attributes.put("userGroupIndex", getUserGroupIndex());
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
        Long ttReplyDeptIndex = (Long) attributes.get("ttReplyDeptIndex");
        if (ttReplyDeptIndex != null)
        {
            setTtReplyDeptIndex(ttReplyDeptIndex);
        }
        Long ttStandardReplyIndex = (Long) attributes.get("ttStandardReplyIndex");
        if (ttStandardReplyIndex != null)
        {
            setTtStandardReplyIndex(ttStandardReplyIndex);
        }
        Long userGroupIndex = (Long) attributes.get("userGroupIndex");
        if (userGroupIndex != null)
        {
            setUserGroupIndex(userGroupIndex);
        }
    }


    /**
     * Returns the company ID of this tt reply dept.
     *
     * @return the company ID of this tt reply dept
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this tt reply dept.
     *
     * @return the primary key of this tt reply dept
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tt reply dept index of this tt reply dept.
     *
     * @return the tt reply dept index of this tt reply dept
     */
    @Override
    public long getTtReplyDeptIndex()
    {
        return model.getTtReplyDeptIndex();
    }


    /**
     * Returns the tt standard reply index of this tt reply dept.
     *
     * @return the tt standard reply index of this tt reply dept
     */
    @Override
    public long getTtStandardReplyIndex()
    {
        return model.getTtStandardReplyIndex();
    }


    /**
     * Returns the user group index of this tt reply dept.
     *
     * @return the user group index of this tt reply dept
     */
    @Override
    public long getUserGroupIndex()
    {
        return model.getUserGroupIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tt reply dept.
     *
     * @param companyId the company ID of this tt reply dept
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this tt reply dept.
     *
     * @param primaryKey the primary key of this tt reply dept
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tt reply dept index of this tt reply dept.
     *
     * @param ttReplyDeptIndex the tt reply dept index of this tt reply dept
     */
    @Override
    public void setTtReplyDeptIndex(long ttReplyDeptIndex)
    {
        model.setTtReplyDeptIndex(ttReplyDeptIndex);
    }


    /**
     * Sets the tt standard reply index of this tt reply dept.
     *
     * @param ttStandardReplyIndex the tt standard reply index of this tt reply dept
     */
    @Override
    public void setTtStandardReplyIndex(long ttStandardReplyIndex)
    {
        model.setTtStandardReplyIndex(ttStandardReplyIndex);
    }


    /**
     * Sets the user group index of this tt reply dept.
     *
     * @param userGroupIndex the user group index of this tt reply dept
     */
    @Override
    public void setUserGroupIndex(long userGroupIndex)
    {
        model.setUserGroupIndex(userGroupIndex);
    }


    @Override
    protected TTReplyDeptWrapper wrap(TTReplyDept ttReplyDept)
    {
        return new TTReplyDeptWrapper(ttReplyDept);
    }
}