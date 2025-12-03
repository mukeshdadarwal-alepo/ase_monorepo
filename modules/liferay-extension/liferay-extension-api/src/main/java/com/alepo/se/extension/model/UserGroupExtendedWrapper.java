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
package com.alepo.se.extension.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link UserGroupExtended}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupExtended
 * @generated
 */
public class UserGroupExtendedWrapper extends BaseModelWrapper<UserGroupExtended> implements ModelWrapper<UserGroupExtended>, UserGroupExtended
{

    public UserGroupExtendedWrapper(UserGroupExtended userGroupExtended)
    {
        super(userGroupExtended);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("userGroupId", getUserGroupId());
        attributes.put("email", getEmail());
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
        Long userGroupId = (Long) attributes.get("userGroupId");
        if (userGroupId != null)
        {
            setUserGroupId(userGroupId);
        }
        String email = (String) attributes.get("email");
        if (email != null)
        {
            setEmail(email);
        }
    }


    /**
     * Returns the company ID of this user group extended.
     *
     * @return the company ID of this user group extended
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the email of this user group extended.
     *
     * @return the email of this user group extended
     */
    @Override
    public String getEmail()
    {
        return model.getEmail();
    }


    /**
     * Returns the primary key of this user group extended.
     *
     * @return the primary key of this user group extended
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user group ID of this user group extended.
     *
     * @return the user group ID of this user group extended
     */
    @Override
    public long getUserGroupId()
    {
        return model.getUserGroupId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this user group extended.
     *
     * @param companyId the company ID of this user group extended
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the email of this user group extended.
     *
     * @param email the email of this user group extended
     */
    @Override
    public void setEmail(String email)
    {
        model.setEmail(email);
    }


    /**
     * Sets the primary key of this user group extended.
     *
     * @param primaryKey the primary key of this user group extended
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user group ID of this user group extended.
     *
     * @param userGroupId the user group ID of this user group extended
     */
    @Override
    public void setUserGroupId(long userGroupId)
    {
        model.setUserGroupId(userGroupId);
    }


    @Override
    protected UserGroupExtendedWrapper wrap(UserGroupExtended userGroupExtended)
    {
        return new UserGroupExtendedWrapper(userGroupExtended);
    }
}