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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ServiceOptionContractFees}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFees
 * @generated
 */
public class ServiceOptionContractFeesWrapper extends BaseModelWrapper<ServiceOptionContractFees>
        implements
            ModelWrapper<ServiceOptionContractFees>,
            ServiceOptionContractFees
{

    public ServiceOptionContractFeesWrapper(ServiceOptionContractFees serviceOptionContractFees)
    {
        super(serviceOptionContractFees);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceOptionContractFeeIndex", getServiceOptionContractFeeIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("contractIndex", getContractIndex());
        attributes.put("feeTypeIndex", getFeeTypeIndex());
        attributes.put("feeAmount", getFeeAmount());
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
        Long serviceOptionContractFeeIndex = (Long) attributes.get("serviceOptionContractFeeIndex");
        if (serviceOptionContractFeeIndex != null)
        {
            setServiceOptionContractFeeIndex(serviceOptionContractFeeIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Long contractIndex = (Long) attributes.get("contractIndex");
        if (contractIndex != null)
        {
            setContractIndex(contractIndex);
        }
        Long feeTypeIndex = (Long) attributes.get("feeTypeIndex");
        if (feeTypeIndex != null)
        {
            setFeeTypeIndex(feeTypeIndex);
        }
        Double feeAmount = (Double) attributes.get("feeAmount");
        if (feeAmount != null)
        {
            setFeeAmount(feeAmount);
        }
    }


    /**
     * Returns the company ID of this service option contract fees.
     *
     * @return the company ID of this service option contract fees
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contract index of this service option contract fees.
     *
     * @return the contract index of this service option contract fees
     */
    @Override
    public long getContractIndex()
    {
        return model.getContractIndex();
    }


    /**
     * Returns the fee amount of this service option contract fees.
     *
     * @return the fee amount of this service option contract fees
     */
    @Override
    public double getFeeAmount()
    {
        return model.getFeeAmount();
    }


    /**
     * Returns the fee type index of this service option contract fees.
     *
     * @return the fee type index of this service option contract fees
     */
    @Override
    public long getFeeTypeIndex()
    {
        return model.getFeeTypeIndex();
    }


    /**
     * Returns the primary key of this service option contract fees.
     *
     * @return the primary key of this service option contract fees
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service option contract fee index of this service option contract fees.
     *
     * @return the service option contract fee index of this service option contract fees
     */
    @Override
    public long getServiceOptionContractFeeIndex()
    {
        return model.getServiceOptionContractFeeIndex();
    }


    /**
     * Returns the service option index of this service option contract fees.
     *
     * @return the service option index of this service option contract fees
     */
    @Override
    public long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this service option contract fees.
     *
     * @param companyId the company ID of this service option contract fees
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contract index of this service option contract fees.
     *
     * @param contractIndex the contract index of this service option contract fees
     */
    @Override
    public void setContractIndex(long contractIndex)
    {
        model.setContractIndex(contractIndex);
    }


    /**
     * Sets the fee amount of this service option contract fees.
     *
     * @param feeAmount the fee amount of this service option contract fees
     */
    @Override
    public void setFeeAmount(double feeAmount)
    {
        model.setFeeAmount(feeAmount);
    }


    /**
     * Sets the fee type index of this service option contract fees.
     *
     * @param feeTypeIndex the fee type index of this service option contract fees
     */
    @Override
    public void setFeeTypeIndex(long feeTypeIndex)
    {
        model.setFeeTypeIndex(feeTypeIndex);
    }


    /**
     * Sets the primary key of this service option contract fees.
     *
     * @param primaryKey the primary key of this service option contract fees
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service option contract fee index of this service option contract fees.
     *
     * @param serviceOptionContractFeeIndex the service option contract fee index of this
     *            service option contract fees
     */
    @Override
    public void setServiceOptionContractFeeIndex(long serviceOptionContractFeeIndex)
    {
        model.setServiceOptionContractFeeIndex(serviceOptionContractFeeIndex);
    }


    /**
     * Sets the service option index of this service option contract fees.
     *
     * @param serviceOptionIndex the service option index of this service option contract
     *            fees
     */
    @Override
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    @Override
    protected ServiceOptionContractFeesWrapper wrap(ServiceOptionContractFees serviceOptionContractFees)
    {
        return new ServiceOptionContractFeesWrapper(serviceOptionContractFees);
    }
}