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
 * This class is a wrapper for {@link TransactionHandler}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandler
 * @generated
 */
public class TransactionHandlerWrapper extends BaseModelWrapper<TransactionHandler> implements ModelWrapper<TransactionHandler>, TransactionHandler
{

    public TransactionHandlerWrapper(TransactionHandler transactionHandler)
    {
        super(transactionHandler);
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
     * Returns the company ID of this transaction handler.
     *
     * @return the company ID of this transaction handler
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this transaction handler.
     *
     * @return the primary key of this transaction handler
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the query ID of this transaction handler.
     *
     * @return the query ID of this transaction handler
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
     * Sets the company ID of this transaction handler.
     *
     * @param companyId the company ID of this transaction handler
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this transaction handler.
     *
     * @param primaryKey the primary key of this transaction handler
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the query ID of this transaction handler.
     *
     * @param queryId the query ID of this transaction handler
     */
    @Override
    public void setQueryId(long queryId)
    {
        model.setQueryId(queryId);
    }


    @Override
    protected TransactionHandlerWrapper wrap(TransactionHandler transactionHandler)
    {
        return new TransactionHandlerWrapper(transactionHandler);
    }
}