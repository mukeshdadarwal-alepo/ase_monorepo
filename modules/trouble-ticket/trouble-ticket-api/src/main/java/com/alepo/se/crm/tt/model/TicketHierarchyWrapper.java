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
 * This class is a wrapper for {@link TicketHierarchy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketHierarchy
 * @generated
 */
public class TicketHierarchyWrapper extends BaseModelWrapper<TicketHierarchy> implements ModelWrapper<TicketHierarchy>, TicketHierarchy
{

    public TicketHierarchyWrapper(TicketHierarchy ticketHierarchy)
    {
        super(ticketHierarchy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ticketIndex", getTicketIndex());
        attributes.put("parentTicketIndex", getParentTicketIndex());
        attributes.put("rootTicketIndex", getRootTicketIndex());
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
        Long ticketIndex = (Long) attributes.get("ticketIndex");
        if (ticketIndex != null)
        {
            setTicketIndex(ticketIndex);
        }
        Long parentTicketIndex = (Long) attributes.get("parentTicketIndex");
        if (parentTicketIndex != null)
        {
            setParentTicketIndex(parentTicketIndex);
        }
        Long rootTicketIndex = (Long) attributes.get("rootTicketIndex");
        if (rootTicketIndex != null)
        {
            setRootTicketIndex(rootTicketIndex);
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
     * Returns the company ID of this ticket hierarchy.
     *
     * @return the company ID of this ticket hierarchy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is parent of this ticket hierarchy.
     *
     * @return the is parent of this ticket hierarchy
     */
    @Override
    public int getIsParent()
    {
        return model.getIsParent();
    }


    /**
     * Returns the is root of this ticket hierarchy.
     *
     * @return the is root of this ticket hierarchy
     */
    @Override
    public int getIsRoot()
    {
        return model.getIsRoot();
    }


    /**
     * Returns the level of this ticket hierarchy.
     *
     * @return the level of this ticket hierarchy
     */
    @Override
    public int getLevel()
    {
        return model.getLevel();
    }


    /**
     * Returns the parent ticket index of this ticket hierarchy.
     *
     * @return the parent ticket index of this ticket hierarchy
     */
    @Override
    public long getParentTicketIndex()
    {
        return model.getParentTicketIndex();
    }


    /**
     * Returns the primary key of this ticket hierarchy.
     *
     * @return the primary key of this ticket hierarchy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the root ticket index of this ticket hierarchy.
     *
     * @return the root ticket index of this ticket hierarchy
     */
    @Override
    public long getRootTicketIndex()
    {
        return model.getRootTicketIndex();
    }


    /**
     * Returns the ticket index of this ticket hierarchy.
     *
     * @return the ticket index of this ticket hierarchy
     */
    @Override
    public long getTicketIndex()
    {
        return model.getTicketIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this ticket hierarchy.
     *
     * @param companyId the company ID of this ticket hierarchy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the is parent of this ticket hierarchy.
     *
     * @param isParent the is parent of this ticket hierarchy
     */
    @Override
    public void setIsParent(int isParent)
    {
        model.setIsParent(isParent);
    }


    /**
     * Sets the is root of this ticket hierarchy.
     *
     * @param isRoot the is root of this ticket hierarchy
     */
    @Override
    public void setIsRoot(int isRoot)
    {
        model.setIsRoot(isRoot);
    }


    /**
     * Sets the level of this ticket hierarchy.
     *
     * @param level the level of this ticket hierarchy
     */
    @Override
    public void setLevel(int level)
    {
        model.setLevel(level);
    }


    /**
     * Sets the parent ticket index of this ticket hierarchy.
     *
     * @param parentTicketIndex the parent ticket index of this ticket hierarchy
     */
    @Override
    public void setParentTicketIndex(long parentTicketIndex)
    {
        model.setParentTicketIndex(parentTicketIndex);
    }


    /**
     * Sets the primary key of this ticket hierarchy.
     *
     * @param primaryKey the primary key of this ticket hierarchy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the root ticket index of this ticket hierarchy.
     *
     * @param rootTicketIndex the root ticket index of this ticket hierarchy
     */
    @Override
    public void setRootTicketIndex(long rootTicketIndex)
    {
        model.setRootTicketIndex(rootTicketIndex);
    }


    /**
     * Sets the ticket index of this ticket hierarchy.
     *
     * @param ticketIndex the ticket index of this ticket hierarchy
     */
    @Override
    public void setTicketIndex(long ticketIndex)
    {
        model.setTicketIndex(ticketIndex);
    }


    @Override
    protected TicketHierarchyWrapper wrap(TicketHierarchy ticketHierarchy)
    {
        return new TicketHierarchyWrapper(ticketHierarchy);
    }
}