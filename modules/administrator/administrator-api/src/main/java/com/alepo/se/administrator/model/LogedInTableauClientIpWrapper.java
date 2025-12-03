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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link LogedInTableauClientIp}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogedInTableauClientIp
 * @generated
 */
public class LogedInTableauClientIpWrapper extends BaseModelWrapper<LogedInTableauClientIp>
        implements
            LogedInTableauClientIp,
            ModelWrapper<LogedInTableauClientIp>
{

    public LogedInTableauClientIpWrapper(LogedInTableauClientIp logedInTableauClientIp)
    {
        super(logedInTableauClientIp);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("clientIp", getClientIp());
        attributes.put("tableauTicket", getTableauTicket());
        attributes.put("accessCount", getAccessCount());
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
        String clientIp = (String) attributes.get("clientIp");
        if (clientIp != null)
        {
            setClientIp(clientIp);
        }
        String tableauTicket = (String) attributes.get("tableauTicket");
        if (tableauTicket != null)
        {
            setTableauTicket(tableauTicket);
        }
        Integer accessCount = (Integer) attributes.get("accessCount");
        if (accessCount != null)
        {
            setAccessCount(accessCount);
        }
    }


    /**
     * Returns the access count of this loged in tableau client ip.
     *
     * @return the access count of this loged in tableau client ip
     */
    @Override
    public int getAccessCount()
    {
        return model.getAccessCount();
    }


    /**
     * Returns the client ip of this loged in tableau client ip.
     *
     * @return the client ip of this loged in tableau client ip
     */
    @Override
    public String getClientIp()
    {
        return model.getClientIp();
    }


    /**
     * Returns the company ID of this loged in tableau client ip.
     *
     * @return the company ID of this loged in tableau client ip
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this loged in tableau client ip.
     *
     * @return the primary key of this loged in tableau client ip
     */
    @Override
    public String getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tableau ticket of this loged in tableau client ip.
     *
     * @return the tableau ticket of this loged in tableau client ip
     */
    @Override
    public String getTableauTicket()
    {
        return model.getTableauTicket();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the access count of this loged in tableau client ip.
     *
     * @param accessCount the access count of this loged in tableau client ip
     */
    @Override
    public void setAccessCount(int accessCount)
    {
        model.setAccessCount(accessCount);
    }


    /**
     * Sets the client ip of this loged in tableau client ip.
     *
     * @param clientIp the client ip of this loged in tableau client ip
     */
    @Override
    public void setClientIp(String clientIp)
    {
        model.setClientIp(clientIp);
    }


    /**
     * Sets the company ID of this loged in tableau client ip.
     *
     * @param companyId the company ID of this loged in tableau client ip
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this loged in tableau client ip.
     *
     * @param primaryKey the primary key of this loged in tableau client ip
     */
    @Override
    public void setPrimaryKey(String primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tableau ticket of this loged in tableau client ip.
     *
     * @param tableauTicket the tableau ticket of this loged in tableau client ip
     */
    @Override
    public void setTableauTicket(String tableauTicket)
    {
        model.setTableauTicket(tableauTicket);
    }


    @Override
    protected LogedInTableauClientIpWrapper wrap(LogedInTableauClientIp logedInTableauClientIp)
    {
        return new LogedInTableauClientIpWrapper(logedInTableauClientIp);
    }
}