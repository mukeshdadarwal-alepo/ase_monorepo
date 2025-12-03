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
 * This class is a wrapper for {@link CustomQuery}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomQuery
 * @generated
 */
public class CustomQueryWrapper extends BaseModelWrapper<CustomQuery> implements CustomQuery, ModelWrapper<CustomQuery>
{

    public CustomQueryWrapper(CustomQuery customQuery)
    {
        super(customQuery);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("queryId", getQueryId());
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
        Long queryId = (Long) attributes.get("queryId");
        if (queryId != null)
        {
            setQueryId(queryId);
        }
    }


    /**
     * Returns the company ID of this custom query.
     *
     * @return the company ID of this custom query
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this custom query.
     *
     * @return the primary key of this custom query
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the query ID of this custom query.
     *
     * @return the query ID of this custom query
     */
    @Override
    public long getQueryId()
    {
        return model.getQueryId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this custom query.
     *
     * @param companyId the company ID of this custom query
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this custom query.
     *
     * @param primaryKey the primary key of this custom query
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the query ID of this custom query.
     *
     * @param queryId the query ID of this custom query
     */
    @Override
    public void setQueryId(long queryId)
    {
        model.setQueryId(queryId);
    }


    @Override
    protected CustomQueryWrapper wrap(CustomQuery customQuery)
    {
        return new CustomQueryWrapper(customQuery);
    }
}