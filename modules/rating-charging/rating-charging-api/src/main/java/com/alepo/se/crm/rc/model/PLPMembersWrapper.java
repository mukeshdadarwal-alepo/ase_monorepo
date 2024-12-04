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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PLPMembers}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PLPMembers
 * @generated
 */
public class PLPMembersWrapper extends BaseModelWrapper<PLPMembers> implements ModelWrapper<PLPMembers>, PLPMembers
{

    public PLPMembersWrapper(PLPMembers plpMembers)
    {
        super(plpMembers);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("plpMember", getPlpMember());
        attributes.put("plpMemberExpiry", getPlpMemberExpiry());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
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
        Long subscriptionIndex = (Long) attributes.get("subscriptionIndex");
        if (subscriptionIndex != null)
        {
            setSubscriptionIndex(subscriptionIndex);
        }
        String plpMember = (String) attributes.get("plpMember");
        if (plpMember != null)
        {
            setPlpMember(plpMember);
        }
        Date plpMemberExpiry = (Date) attributes.get("plpMemberExpiry");
        if (plpMemberExpiry != null)
        {
            setPlpMemberExpiry(plpMemberExpiry);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
    }


    /**
     * Returns the company ID of this plp members.
     *
     * @return the company ID of this plp members
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the plp member of this plp members.
     *
     * @return the plp member of this plp members
     */
    @Override
    public String getPlpMember()
    {
        return model.getPlpMember();
    }


    /**
     * Returns the plp member expiry of this plp members.
     *
     * @return the plp member expiry of this plp members
     */
    @Override
    public Date getPlpMemberExpiry()
    {
        return model.getPlpMemberExpiry();
    }


    /**
     * Returns the primary key of this plp members.
     *
     * @return the primary key of this plp members
     */
    @Override
    public com.alepo.se.crm.rc.service.persistence.PLPMembersPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service transaction index of this plp members.
     *
     * @return the service transaction index of this plp members
     */
    @Override
    public long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the subscription index of this plp members.
     *
     * @return the subscription index of this plp members
     */
    @Override
    public long getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this plp members.
     *
     * @param companyId the company ID of this plp members
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the plp member of this plp members.
     *
     * @param plpMember the plp member of this plp members
     */
    @Override
    public void setPlpMember(String plpMember)
    {
        model.setPlpMember(plpMember);
    }


    /**
     * Sets the plp member expiry of this plp members.
     *
     * @param plpMemberExpiry the plp member expiry of this plp members
     */
    @Override
    public void setPlpMemberExpiry(Date plpMemberExpiry)
    {
        model.setPlpMemberExpiry(plpMemberExpiry);
    }


    /**
     * Sets the primary key of this plp members.
     *
     * @param primaryKey the primary key of this plp members
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.rc.service.persistence.PLPMembersPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service transaction index of this plp members.
     *
     * @param serviceTransactionIndex the service transaction index of this plp members
     */
    @Override
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the subscription index of this plp members.
     *
     * @param subscriptionIndex the subscription index of this plp members
     */
    @Override
    public void setSubscriptionIndex(long subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    @Override
    protected PLPMembersWrapper wrap(PLPMembers plpMembers)
    {
        return new PLPMembersWrapper(plpMembers);
    }
}