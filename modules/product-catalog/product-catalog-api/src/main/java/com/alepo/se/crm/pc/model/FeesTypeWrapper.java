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
 * This class is a wrapper for {@link FeesType}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FeesType
 * @generated
 */
public class FeesTypeWrapper extends BaseModelWrapper<FeesType> implements FeesType, ModelWrapper<FeesType>
{

    public FeesTypeWrapper(FeesType feesType)
    {
        super(feesType);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("feeTypeIndex", getFeeTypeIndex());
        attributes.put("name", getName());
        attributes.put("description", getDescription());
        attributes.put("glCode", getGlCode());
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
        Long feeTypeIndex = (Long) attributes.get("feeTypeIndex");
        if (feeTypeIndex != null)
        {
            setFeeTypeIndex(feeTypeIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer glCode = (Integer) attributes.get("glCode");
        if (glCode != null)
        {
            setGlCode(glCode);
        }
        Integer feeCategory = (Integer) attributes.get("feeCategory");
        if (feeCategory != null)
        {
            setFeeCategory(feeCategory);
        }
    }


    /**
     * Returns the company ID of this fees type.
     *
     * @return the company ID of this fees type
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this fees type.
     *
     * @return the description of this fees type
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the fee category of this fees type.
     *
     * @return the fee category of this fees type
     */
    @Override
    public int getFeeCategory()
    {
        return model.getFeeCategory();
    }


    /**
     * Returns the fee type index of this fees type.
     *
     * @return the fee type index of this fees type
     */
    @Override
    public long getFeeTypeIndex()
    {
        return model.getFeeTypeIndex();
    }


    /**
     * Returns the gl code of this fees type.
     *
     * @return the gl code of this fees type
     */
    @Override
    public int getGlCode()
    {
        return model.getGlCode();
    }


    /**
     * Returns the name of this fees type.
     *
     * @return the name of this fees type
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this fees type.
     *
     * @return the primary key of this fees type
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this fees type.
     *
     * @param companyId the company ID of this fees type
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this fees type.
     *
     * @param description the description of this fees type
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the fee category of this fees type.
     *
     * @param feeCategory the fee category of this fees type
     */
    @Override
    public void setFeeCategory(int feeCategory)
    {
        model.setFeeCategory(feeCategory);
    }


    /**
     * Sets the fee type index of this fees type.
     *
     * @param feeTypeIndex the fee type index of this fees type
     */
    @Override
    public void setFeeTypeIndex(long feeTypeIndex)
    {
        model.setFeeTypeIndex(feeTypeIndex);
    }


    /**
     * Sets the gl code of this fees type.
     *
     * @param glCode the gl code of this fees type
     */
    @Override
    public void setGlCode(int glCode)
    {
        model.setGlCode(glCode);
    }


    /**
     * Sets the name of this fees type.
     *
     * @param name the name of this fees type
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this fees type.
     *
     * @param primaryKey the primary key of this fees type
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected FeesTypeWrapper wrap(FeesType feesType)
    {
        return new FeesTypeWrapper(feesType);
    }
}