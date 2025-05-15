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
 * This class is a wrapper for {@link ServiceOptionsFees}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFees
 * @generated
 */
public class ServiceOptionsFeesWrapper extends BaseModelWrapper<ServiceOptionsFees> implements ModelWrapper<ServiceOptionsFees>, ServiceOptionsFees
{

    public ServiceOptionsFeesWrapper(ServiceOptionsFees serviceOptionsFees)
    {
        super(serviceOptionsFees);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceOptionFeeIndex", getServiceOptionFeeIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("feeTypeIndex", getFeeTypeIndex());
        attributes.put("feeType", isFeeType());
        attributes.put("feeAmount", getFeeAmount());
        attributes.put("referenceColumn", getReferenceColumn());
        attributes.put("feeMultiplier", getFeeMultiplier());
        attributes.put("feeCategory", getFeeCategory());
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
        Long serviceOptionFeeIndex = (Long) attributes.get("serviceOptionFeeIndex");
        if (serviceOptionFeeIndex != null)
        {
            setServiceOptionFeeIndex(serviceOptionFeeIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Long feeTypeIndex = (Long) attributes.get("feeTypeIndex");
        if (feeTypeIndex != null)
        {
            setFeeTypeIndex(feeTypeIndex);
        }
        Boolean feeType = (Boolean) attributes.get("feeType");
        if (feeType != null)
        {
            setFeeType(feeType);
        }
        Double feeAmount = (Double) attributes.get("feeAmount");
        if (feeAmount != null)
        {
            setFeeAmount(feeAmount);
        }
        String referenceColumn = (String) attributes.get("referenceColumn");
        if (referenceColumn != null)
        {
            setReferenceColumn(referenceColumn);
        }
        Double feeMultiplier = (Double) attributes.get("feeMultiplier");
        if (feeMultiplier != null)
        {
            setFeeMultiplier(feeMultiplier);
        }
        Integer feeCategory = (Integer) attributes.get("feeCategory");
        if (feeCategory != null)
        {
            setFeeCategory(feeCategory);
        }
    }


    /**
     * Returns the company ID of this service options fees.
     *
     * @return the company ID of this service options fees
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the fee amount of this service options fees.
     *
     * @return the fee amount of this service options fees
     */
    @Override
    public double getFeeAmount()
    {
        return model.getFeeAmount();
    }


    /**
     * Returns the fee category of this service options fees.
     *
     * @return the fee category of this service options fees
     */
    @Override
    public int getFeeCategory()
    {
        return model.getFeeCategory();
    }


    /**
     * Returns the fee multiplier of this service options fees.
     *
     * @return the fee multiplier of this service options fees
     */
    @Override
    public double getFeeMultiplier()
    {
        return model.getFeeMultiplier();
    }


    /**
     * Returns the fee type of this service options fees.
     *
     * @return the fee type of this service options fees
     */
    @Override
    public boolean getFeeType()
    {
        return model.getFeeType();
    }


    /**
     * Returns the fee type index of this service options fees.
     *
     * @return the fee type index of this service options fees
     */
    @Override
    public long getFeeTypeIndex()
    {
        return model.getFeeTypeIndex();
    }


    /**
     * Returns the primary key of this service options fees.
     *
     * @return the primary key of this service options fees
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reference column of this service options fees.
     *
     * @return the reference column of this service options fees
     */
    @Override
    public String getReferenceColumn()
    {
        return model.getReferenceColumn();
    }


    /**
     * Returns the service option fee index of this service options fees.
     *
     * @return the service option fee index of this service options fees
     */
    @Override
    public long getServiceOptionFeeIndex()
    {
        return model.getServiceOptionFeeIndex();
    }


    /**
     * Returns the service option index of this service options fees.
     *
     * @return the service option index of this service options fees
     */
    @Override
    public Long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns <code>true</code> if this service options fees is fee type.
     *
     * @return <code>true</code> if this service options fees is fee type;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isFeeType()
    {
        return model.isFeeType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this service options fees.
     *
     * @param companyId the company ID of this service options fees
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the fee amount of this service options fees.
     *
     * @param feeAmount the fee amount of this service options fees
     */
    @Override
    public void setFeeAmount(double feeAmount)
    {
        model.setFeeAmount(feeAmount);
    }


    /**
     * Sets the fee category of this service options fees.
     *
     * @param feeCategory the fee category of this service options fees
     */
    @Override
    public void setFeeCategory(int feeCategory)
    {
        model.setFeeCategory(feeCategory);
    }


    /**
     * Sets the fee multiplier of this service options fees.
     *
     * @param feeMultiplier the fee multiplier of this service options fees
     */
    @Override
    public void setFeeMultiplier(double feeMultiplier)
    {
        model.setFeeMultiplier(feeMultiplier);
    }


    /**
     * Sets whether this service options fees is fee type.
     *
     * @param feeType the fee type of this service options fees
     */
    @Override
    public void setFeeType(boolean feeType)
    {
        model.setFeeType(feeType);
    }


    /**
     * Sets the fee type index of this service options fees.
     *
     * @param feeTypeIndex the fee type index of this service options fees
     */
    @Override
    public void setFeeTypeIndex(long feeTypeIndex)
    {
        model.setFeeTypeIndex(feeTypeIndex);
    }


    /**
     * Sets the primary key of this service options fees.
     *
     * @param primaryKey the primary key of this service options fees
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reference column of this service options fees.
     *
     * @param referenceColumn the reference column of this service options fees
     */
    @Override
    public void setReferenceColumn(String referenceColumn)
    {
        model.setReferenceColumn(referenceColumn);
    }


    /**
     * Sets the service option fee index of this service options fees.
     *
     * @param serviceOptionFeeIndex the service option fee index of this service options
     *            fees
     */
    @Override
    public void setServiceOptionFeeIndex(long serviceOptionFeeIndex)
    {
        model.setServiceOptionFeeIndex(serviceOptionFeeIndex);
    }


    /**
     * Sets the service option index of this service options fees.
     *
     * @param serviceOptionIndex the service option index of this service options fees
     */
    @Override
    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    @Override
    protected ServiceOptionsFeesWrapper wrap(ServiceOptionsFees serviceOptionsFees)
    {
        return new ServiceOptionsFeesWrapper(serviceOptionsFees);
    }
}