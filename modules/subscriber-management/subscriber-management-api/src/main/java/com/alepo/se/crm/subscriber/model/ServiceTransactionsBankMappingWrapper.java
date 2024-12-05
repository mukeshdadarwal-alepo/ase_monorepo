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
 * This class is a wrapper for {@link ServiceTransactionsBankMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMapping
 * @generated
 */
public class ServiceTransactionsBankMappingWrapper extends BaseModelWrapper<ServiceTransactionsBankMapping>
        implements
            ModelWrapper<ServiceTransactionsBankMapping>,
            ServiceTransactionsBankMapping
{

    public ServiceTransactionsBankMappingWrapper(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        super(serviceTransactionsBankMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceTransactionBankIndex", getServiceTransactionBankIndex());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("bankInstanceIndex", getBankInstanceIndex());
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
        Long serviceTransactionBankIndex = (Long) attributes.get("serviceTransactionBankIndex");
        if (serviceTransactionBankIndex != null)
        {
            setServiceTransactionBankIndex(serviceTransactionBankIndex);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Long bankInstanceIndex = (Long) attributes.get("bankInstanceIndex");
        if (bankInstanceIndex != null)
        {
            setBankInstanceIndex(bankInstanceIndex);
        }
    }


    /**
     * Returns the bank instance index of this service transactions bank mapping.
     *
     * @return the bank instance index of this service transactions bank mapping
     */
    @Override
    public Long getBankInstanceIndex()
    {
        return model.getBankInstanceIndex();
    }


    /**
     * Returns the company ID of this service transactions bank mapping.
     *
     * @return the company ID of this service transactions bank mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this service transactions bank mapping.
     *
     * @return the primary key of this service transactions bank mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service transaction bank index of this service transactions bank
     * mapping.
     *
     * @return the service transaction bank index of this service transactions bank
     *         mapping
     */
    @Override
    public long getServiceTransactionBankIndex()
    {
        return model.getServiceTransactionBankIndex();
    }


    /**
     * Returns the service transaction index of this service transactions bank mapping.
     *
     * @return the service transaction index of this service transactions bank mapping
     */
    @Override
    public Long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank instance index of this service transactions bank mapping.
     *
     * @param bankInstanceIndex the bank instance index of this service transactions bank
     *            mapping
     */
    @Override
    public void setBankInstanceIndex(Long bankInstanceIndex)
    {
        model.setBankInstanceIndex(bankInstanceIndex);
    }


    /**
     * Sets the company ID of this service transactions bank mapping.
     *
     * @param companyId the company ID of this service transactions bank mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this service transactions bank mapping.
     *
     * @param primaryKey the primary key of this service transactions bank mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service transaction bank index of this service transactions bank mapping.
     *
     * @param serviceTransactionBankIndex the service transaction bank index of this
     *            service transactions bank mapping
     */
    @Override
    public void setServiceTransactionBankIndex(long serviceTransactionBankIndex)
    {
        model.setServiceTransactionBankIndex(serviceTransactionBankIndex);
    }


    /**
     * Sets the service transaction index of this service transactions bank mapping.
     *
     * @param serviceTransactionIndex the service transaction index of this service
     *            transactions bank mapping
     */
    @Override
    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    @Override
    protected ServiceTransactionsBankMappingWrapper wrap(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return new ServiceTransactionsBankMappingWrapper(serviceTransactionsBankMapping);
    }
}