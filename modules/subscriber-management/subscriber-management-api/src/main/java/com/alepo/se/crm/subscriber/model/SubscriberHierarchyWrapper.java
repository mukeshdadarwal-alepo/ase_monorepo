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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberHierarchy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchy
 * @generated
 */
public class SubscriberHierarchyWrapper extends BaseModelWrapper<SubscriberHierarchy>
        implements
            ModelWrapper<SubscriberHierarchy>,
            SubscriberHierarchy
{

    public SubscriberHierarchyWrapper(SubscriberHierarchy subscriberHierarchy)
    {
        super(subscriberHierarchy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("subscriberName", getSubscriberName());
        attributes.put("parentSubscriberIndex", getParentSubscriberIndex());
        attributes.put("rootUserIndex", getRootUserIndex());
        attributes.put("isRoot", getIsRoot());
        attributes.put("isParent", getIsParent());
        attributes.put("level", getLevel());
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
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        String subscriberName = (String) attributes.get("subscriberName");
        if (subscriberName != null)
        {
            setSubscriberName(subscriberName);
        }
        Long parentSubscriberIndex = (Long) attributes.get("parentSubscriberIndex");
        if (parentSubscriberIndex != null)
        {
            setParentSubscriberIndex(parentSubscriberIndex);
        }
        Long rootUserIndex = (Long) attributes.get("rootUserIndex");
        if (rootUserIndex != null)
        {
            setRootUserIndex(rootUserIndex);
        }
        Integer isRoot = (Integer) attributes.get("isRoot");
        if (isRoot != null)
        {
            setIsRoot(isRoot);
        }
        Integer isParent = (Integer) attributes.get("isParent");
        if (isParent != null)
        {
            setIsParent(isParent);
        }
        Integer level = (Integer) attributes.get("level");
        if (level != null)
        {
            setLevel(level);
        }
    }


    /**
     * Returns the company ID of this subscriber hierarchy.
     *
     * @return the company ID of this subscriber hierarchy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is parent of this subscriber hierarchy.
     *
     * @return the is parent of this subscriber hierarchy
     */
    @Override
    public int getIsParent()
    {
        return model.getIsParent();
    }


    /**
     * Returns the is root of this subscriber hierarchy.
     *
     * @return the is root of this subscriber hierarchy
     */
    @Override
    public int getIsRoot()
    {
        return model.getIsRoot();
    }


    /**
     * Returns the level of this subscriber hierarchy.
     *
     * @return the level of this subscriber hierarchy
     */
    @Override
    public int getLevel()
    {
        return model.getLevel();
    }


    /**
     * Returns the parent subscriber index of this subscriber hierarchy.
     *
     * @return the parent subscriber index of this subscriber hierarchy
     */
    @Override
    public long getParentSubscriberIndex()
    {
        return model.getParentSubscriberIndex();
    }


    /**
     * Returns the primary key of this subscriber hierarchy.
     *
     * @return the primary key of this subscriber hierarchy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the root user index of this subscriber hierarchy.
     *
     * @return the root user index of this subscriber hierarchy
     */
    @Override
    public long getRootUserIndex()
    {
        return model.getRootUserIndex();
    }


    /**
     * Returns the subscriber ID of this subscriber hierarchy.
     *
     * @return the subscriber ID of this subscriber hierarchy
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the subscriber index of this subscriber hierarchy.
     *
     * @return the subscriber index of this subscriber hierarchy
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the subscriber name of this subscriber hierarchy.
     *
     * @return the subscriber name of this subscriber hierarchy
     */
    @Override
    public String getSubscriberName()
    {
        return model.getSubscriberName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscriber hierarchy.
     *
     * @param companyId the company ID of this subscriber hierarchy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the is parent of this subscriber hierarchy.
     *
     * @param isParent the is parent of this subscriber hierarchy
     */
    @Override
    public void setIsParent(int isParent)
    {
        model.setIsParent(isParent);
    }


    /**
     * Sets the is root of this subscriber hierarchy.
     *
     * @param isRoot the is root of this subscriber hierarchy
     */
    @Override
    public void setIsRoot(int isRoot)
    {
        model.setIsRoot(isRoot);
    }


    /**
     * Sets the level of this subscriber hierarchy.
     *
     * @param level the level of this subscriber hierarchy
     */
    @Override
    public void setLevel(int level)
    {
        model.setLevel(level);
    }


    /**
     * Sets the parent subscriber index of this subscriber hierarchy.
     *
     * @param parentSubscriberIndex the parent subscriber index of this subscriber
     *            hierarchy
     */
    @Override
    public void setParentSubscriberIndex(long parentSubscriberIndex)
    {
        model.setParentSubscriberIndex(parentSubscriberIndex);
    }


    /**
     * Sets the primary key of this subscriber hierarchy.
     *
     * @param primaryKey the primary key of this subscriber hierarchy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the root user index of this subscriber hierarchy.
     *
     * @param rootUserIndex the root user index of this subscriber hierarchy
     */
    @Override
    public void setRootUserIndex(long rootUserIndex)
    {
        model.setRootUserIndex(rootUserIndex);
    }


    /**
     * Sets the subscriber ID of this subscriber hierarchy.
     *
     * @param subscriberId the subscriber ID of this subscriber hierarchy
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the subscriber index of this subscriber hierarchy.
     *
     * @param subscriberIndex the subscriber index of this subscriber hierarchy
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the subscriber name of this subscriber hierarchy.
     *
     * @param subscriberName the subscriber name of this subscriber hierarchy
     */
    @Override
    public void setSubscriberName(String subscriberName)
    {
        model.setSubscriberName(subscriberName);
    }


    @Override
    protected SubscriberHierarchyWrapper wrap(SubscriberHierarchy subscriberHierarchy)
    {
        return new SubscriberHierarchyWrapper(subscriberHierarchy);
    }
}