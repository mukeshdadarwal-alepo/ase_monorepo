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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CorrelationIds}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CorrelationIds
 * @generated
 */
public class CorrelationIdsWrapper extends BaseModelWrapper<CorrelationIds> implements CorrelationIds, ModelWrapper<CorrelationIds>
{

    public CorrelationIdsWrapper(CorrelationIds correlationIds)
    {
        super(correlationIds);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("externalSystemName", getExternalSystemName());
        attributes.put("externalSystemId", getExternalSystemId());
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
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        String externalSystemName = (String) attributes.get("externalSystemName");
        if (externalSystemName != null)
        {
            setExternalSystemName(externalSystemName);
        }
        String externalSystemId = (String) attributes.get("externalSystemId");
        if (externalSystemId != null)
        {
            setExternalSystemId(externalSystemId);
        }
    }


    /**
     * Returns the company ID of this correlation IDs.
     *
     * @return the company ID of this correlation IDs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the external system ID of this correlation IDs.
     *
     * @return the external system ID of this correlation IDs
     */
    @Override
    public String getExternalSystemId()
    {
        return model.getExternalSystemId();
    }


    /**
     * Returns the external system name of this correlation IDs.
     *
     * @return the external system name of this correlation IDs
     */
    @Override
    public String getExternalSystemName()
    {
        return model.getExternalSystemName();
    }


    /**
     * Returns the primary key of this correlation IDs.
     *
     * @return the primary key of this correlation IDs
     */
    @Override
    public com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service transaction index of this correlation IDs.
     *
     * @return the service transaction index of this correlation IDs
     */
    @Override
    public long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this correlation IDs.
     *
     * @param companyId the company ID of this correlation IDs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the external system ID of this correlation IDs.
     *
     * @param externalSystemId the external system ID of this correlation IDs
     */
    @Override
    public void setExternalSystemId(String externalSystemId)
    {
        model.setExternalSystemId(externalSystemId);
    }


    /**
     * Sets the external system name of this correlation IDs.
     *
     * @param externalSystemName the external system name of this correlation IDs
     */
    @Override
    public void setExternalSystemName(String externalSystemName)
    {
        model.setExternalSystemName(externalSystemName);
    }


    /**
     * Sets the primary key of this correlation IDs.
     *
     * @param primaryKey the primary key of this correlation IDs
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service transaction index of this correlation IDs.
     *
     * @param serviceTransactionIndex the service transaction index of this correlation
     *            IDs
     */
    @Override
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    @Override
    protected CorrelationIdsWrapper wrap(CorrelationIds correlationIds)
    {
        return new CorrelationIdsWrapper(correlationIds);
    }
}