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
 * This class is a wrapper for {@link ProductLocation}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProductLocation
 * @generated
 */
public class ProductLocationWrapper extends BaseModelWrapper<ProductLocation> implements ModelWrapper<ProductLocation>, ProductLocation
{

    public ProductLocationWrapper(ProductLocation productLocation)
    {
        super(productLocation);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("productlocationindex", getProductlocationindex());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("locationIndex", getLocationIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("ppCardTemplateIndex", getPpCardTemplateIndex());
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
        Long productlocationindex = (Long) attributes.get("productlocationindex");
        if (productlocationindex != null)
        {
            setProductlocationindex(productlocationindex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Integer locationIndex = (Integer) attributes.get("locationIndex");
        if (locationIndex != null)
        {
            setLocationIndex(locationIndex);
        }
        Integer affiliateIndex = (Integer) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long ppCardTemplateIndex = (Long) attributes.get("ppCardTemplateIndex");
        if (ppCardTemplateIndex != null)
        {
            setPpCardTemplateIndex(ppCardTemplateIndex);
        }
    }


    /**
     * Returns the affiliate index of this product location.
     *
     * @return the affiliate index of this product location
     */
    @Override
    public int getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this product location.
     *
     * @return the company ID of this product location
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the location index of this product location.
     *
     * @return the location index of this product location
     */
    @Override
    public int getLocationIndex()
    {
        return model.getLocationIndex();
    }


    /**
     * Returns the plan index of this product location.
     *
     * @return the plan index of this product location
     */
    @Override
    public Long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the pp card template index of this product location.
     *
     * @return the pp card template index of this product location
     */
    @Override
    public long getPpCardTemplateIndex()
    {
        return model.getPpCardTemplateIndex();
    }


    /**
     * Returns the primary key of this product location.
     *
     * @return the primary key of this product location
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the productlocationindex of this product location.
     *
     * @return the productlocationindex of this product location
     */
    @Override
    public long getProductlocationindex()
    {
        return model.getProductlocationindex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this product location.
     *
     * @param affiliateIndex the affiliate index of this product location
     */
    @Override
    public void setAffiliateIndex(int affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this product location.
     *
     * @param companyId the company ID of this product location
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the location index of this product location.
     *
     * @param locationIndex the location index of this product location
     */
    @Override
    public void setLocationIndex(int locationIndex)
    {
        model.setLocationIndex(locationIndex);
    }


    /**
     * Sets the plan index of this product location.
     *
     * @param planIndex the plan index of this product location
     */
    @Override
    public void setPlanIndex(Long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the pp card template index of this product location.
     *
     * @param ppCardTemplateIndex the pp card template index of this product location
     */
    @Override
    public void setPpCardTemplateIndex(long ppCardTemplateIndex)
    {
        model.setPpCardTemplateIndex(ppCardTemplateIndex);
    }


    /**
     * Sets the primary key of this product location.
     *
     * @param primaryKey the primary key of this product location
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the productlocationindex of this product location.
     *
     * @param productlocationindex the productlocationindex of this product location
     */
    @Override
    public void setProductlocationindex(long productlocationindex)
    {
        model.setProductlocationindex(productlocationindex);
    }


    @Override
    protected ProductLocationWrapper wrap(ProductLocation productLocation)
    {
        return new ProductLocationWrapper(productLocation);
    }
}