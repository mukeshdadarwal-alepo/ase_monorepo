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
 * This class is a wrapper for {@link RateReferenceTables}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RateReferenceTables
 * @generated
 */
public class RateReferenceTablesWrapper extends BaseModelWrapper<RateReferenceTables>
        implements
            ModelWrapper<RateReferenceTables>,
            RateReferenceTables
{

    public RateReferenceTablesWrapper(RateReferenceTables rateReferenceTables)
    {
        super(rateReferenceTables);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("rateReferenceTableIndex", getRateReferenceTableIndex());
        attributes.put("referenceTableName", getReferenceTableName());
        attributes.put("description", getDescription());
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
        Long rateReferenceTableIndex = (Long) attributes.get("rateReferenceTableIndex");
        if (rateReferenceTableIndex != null)
        {
            setRateReferenceTableIndex(rateReferenceTableIndex);
        }
        String referenceTableName = (String) attributes.get("referenceTableName");
        if (referenceTableName != null)
        {
            setReferenceTableName(referenceTableName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
    }


    /**
     * Returns the company ID of this rate reference tables.
     *
     * @return the company ID of this rate reference tables
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this rate reference tables.
     *
     * @return the description of this rate reference tables
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the primary key of this rate reference tables.
     *
     * @return the primary key of this rate reference tables
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rate reference table index of this rate reference tables.
     *
     * @return the rate reference table index of this rate reference tables
     */
    @Override
    public long getRateReferenceTableIndex()
    {
        return model.getRateReferenceTableIndex();
    }


    /**
     * Returns the reference table name of this rate reference tables.
     *
     * @return the reference table name of this rate reference tables
     */
    @Override
    public String getReferenceTableName()
    {
        return model.getReferenceTableName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this rate reference tables.
     *
     * @param companyId the company ID of this rate reference tables
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this rate reference tables.
     *
     * @param description the description of this rate reference tables
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the primary key of this rate reference tables.
     *
     * @param primaryKey the primary key of this rate reference tables
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rate reference table index of this rate reference tables.
     *
     * @param rateReferenceTableIndex the rate reference table index of this rate
     *            reference tables
     */
    @Override
    public void setRateReferenceTableIndex(long rateReferenceTableIndex)
    {
        model.setRateReferenceTableIndex(rateReferenceTableIndex);
    }


    /**
     * Sets the reference table name of this rate reference tables.
     *
     * @param referenceTableName the reference table name of this rate reference tables
     */
    @Override
    public void setReferenceTableName(String referenceTableName)
    {
        model.setReferenceTableName(referenceTableName);
    }


    @Override
    protected RateReferenceTablesWrapper wrap(RateReferenceTables rateReferenceTables)
    {
        return new RateReferenceTablesWrapper(rateReferenceTables);
    }
}