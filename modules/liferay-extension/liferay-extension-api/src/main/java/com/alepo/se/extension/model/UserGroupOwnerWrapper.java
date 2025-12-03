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
 * This class is a wrapper for {@link UserGroupOwner}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupOwner
 * @generated
 */
public class UserGroupOwnerWrapper extends BaseModelWrapper<UserGroupOwner> implements ModelWrapper<UserGroupOwner>, UserGroupOwner
{

    public UserGroupOwnerWrapper(UserGroupOwner userGroupOwner)
    {
        super(userGroupOwner);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("userGroupIdIndex", getUserGroupIdIndex());
        attributes.put("userGroupId", getUserGroupId());
        attributes.put("userId", getUserId());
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
        Long userGroupIdIndex = (Long) attributes.get("userGroupIdIndex");
        if (userGroupIdIndex != null)
        {
            setUserGroupIdIndex(userGroupIdIndex);
        }
        Long userGroupId = (Long) attributes.get("userGroupId");
        if (userGroupId != null)
        {
            setUserGroupId(userGroupId);
        }
        Long userId = (Long) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
    }


    /**
     * Returns the company ID of this user group owner.
     *
     * @return the company ID of this user group owner
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this user group owner.
     *
     * @return the primary key of this user group owner
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user group ID of this user group owner.
     *
     * @return the user group ID of this user group owner
     */
    @Override
    public long getUserGroupId()
    {
        return model.getUserGroupId();
    }


    /**
     * Returns the user group ID index of this user group owner.
     *
     * @return the user group ID index of this user group owner
     */
    @Override
    public long getUserGroupIdIndex()
    {
        return model.getUserGroupIdIndex();
    }


    /**
     * Returns the user ID of this user group owner.
     *
     * @return the user ID of this user group owner
     */
    @Override
    public long getUserId()
    {
        return model.getUserId();
    }


    /**
     * Returns the user uuid of this user group owner.
     *
     * @return the user uuid of this user group owner
     */
    @Override
    public String getUserUuid()
    {
        return model.getUserUuid();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this user group owner.
     *
     * @param companyId the company ID of this user group owner
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this user group owner.
     *
     * @param primaryKey the primary key of this user group owner
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user group ID of this user group owner.
     *
     * @param userGroupId the user group ID of this user group owner
     */
    @Override
    public void setUserGroupId(long userGroupId)
    {
        model.setUserGroupId(userGroupId);
    }


    /**
     * Sets the user group ID index of this user group owner.
     *
     * @param userGroupIdIndex the user group ID index of this user group owner
     */
    @Override
    public void setUserGroupIdIndex(long userGroupIdIndex)
    {
        model.setUserGroupIdIndex(userGroupIdIndex);
    }


    /**
     * Sets the user ID of this user group owner.
     *
     * @param userId the user ID of this user group owner
     */
    @Override
    public void setUserId(long userId)
    {
        model.setUserId(userId);
    }


    /**
     * Sets the user uuid of this user group owner.
     *
     * @param userUuid the user uuid of this user group owner
     */
    @Override
    public void setUserUuid(String userUuid)
    {
        model.setUserUuid(userUuid);
    }


    @Override
    protected UserGroupOwnerWrapper wrap(UserGroupOwner userGroupOwner)
    {
        return new UserGroupOwnerWrapper(userGroupOwner);
    }
}