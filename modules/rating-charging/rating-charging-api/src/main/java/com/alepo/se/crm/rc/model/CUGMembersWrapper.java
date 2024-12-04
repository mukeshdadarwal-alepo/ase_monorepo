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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CUGMembers}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUGMembers
 * @generated
 */
public class CUGMembersWrapper extends BaseModelWrapper<CUGMembers> implements CUGMembers, ModelWrapper<CUGMembers>
{

    public CUGMembersWrapper(CUGMembers cugMembers)
    {
        super(cugMembers);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("cugId", getCugId());
        attributes.put("msisdnNumber", getMsisdnNumber());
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
        String cugId = (String) attributes.get("cugId");
        if (cugId != null)
        {
            setCugId(cugId);
        }
        String msisdnNumber = (String) attributes.get("msisdnNumber");
        if (msisdnNumber != null)
        {
            setMsisdnNumber(msisdnNumber);
        }
    }


    /**
     * Returns the company ID of this cug members.
     *
     * @return the company ID of this cug members
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cug ID of this cug members.
     *
     * @return the cug ID of this cug members
     */
    @Override
    public String getCugId()
    {
        return model.getCugId();
    }


    /**
     * Returns the msisdn number of this cug members.
     *
     * @return the msisdn number of this cug members
     */
    @Override
    public String getMsisdnNumber()
    {
        return model.getMsisdnNumber();
    }


    /**
     * Returns the primary key of this cug members.
     *
     * @return the primary key of this cug members
     */
    @Override
    public com.alepo.se.crm.rc.service.persistence.CUGMembersPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this cug members.
     *
     * @param companyId the company ID of this cug members
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cug ID of this cug members.
     *
     * @param cugId the cug ID of this cug members
     */
    @Override
    public void setCugId(String cugId)
    {
        model.setCugId(cugId);
    }


    /**
     * Sets the msisdn number of this cug members.
     *
     * @param msisdnNumber the msisdn number of this cug members
     */
    @Override
    public void setMsisdnNumber(String msisdnNumber)
    {
        model.setMsisdnNumber(msisdnNumber);
    }


    /**
     * Sets the primary key of this cug members.
     *
     * @param primaryKey the primary key of this cug members
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.rc.service.persistence.CUGMembersPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected CUGMembersWrapper wrap(CUGMembers cugMembers)
    {
        return new CUGMembersWrapper(cugMembers);
    }
}