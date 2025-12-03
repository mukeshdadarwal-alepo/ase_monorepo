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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link InventoryTypeConfig}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfig
 * @generated
 */
public class InventoryTypeConfigWrapper extends BaseModelWrapper<InventoryTypeConfig>
        implements
            InventoryTypeConfig,
            ModelWrapper<InventoryTypeConfig>
{

    public InventoryTypeConfigWrapper(InventoryTypeConfig inventoryTypeConfig)
    {
        super(inventoryTypeConfig);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("configIndex", getConfigIndex());
        attributes.put("inventorySalesConfigName", getInventorySalesConfigName());
        attributes.put("description", getDescription());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("discountPolicyIndex", getDiscountPolicyIndex());
        attributes.put("globalTaxPolicyIndex", getGlobalTaxPolicyIndex());
        attributes.put("stateTaxPolicyIndex", getStateTaxPolicyIndex());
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
        Long configIndex = (Long) attributes.get("configIndex");
        if (configIndex != null)
        {
            setConfigIndex(configIndex);
        }
        String inventorySalesConfigName = (String) attributes.get("inventorySalesConfigName");
        if (inventorySalesConfigName != null)
        {
            setInventorySalesConfigName(inventorySalesConfigName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        Long discountPolicyIndex = (Long) attributes.get("discountPolicyIndex");
        if (discountPolicyIndex != null)
        {
            setDiscountPolicyIndex(discountPolicyIndex);
        }
        Long globalTaxPolicyIndex = (Long) attributes.get("globalTaxPolicyIndex");
        if (globalTaxPolicyIndex != null)
        {
            setGlobalTaxPolicyIndex(globalTaxPolicyIndex);
        }
        String stateTaxPolicyIndex = (String) attributes.get("stateTaxPolicyIndex");
        if (stateTaxPolicyIndex != null)
        {
            setStateTaxPolicyIndex(stateTaxPolicyIndex);
        }
    }


    /**
     * Returns the company ID of this inventory type config.
     *
     * @return the company ID of this inventory type config
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the config index of this inventory type config.
     *
     * @return the config index of this inventory type config
     */
    @Override
    public long getConfigIndex()
    {
        return model.getConfigIndex();
    }


    /**
     * Returns the description of this inventory type config.
     *
     * @return the description of this inventory type config
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the discount policy index of this inventory type config.
     *
     * @return the discount policy index of this inventory type config
     */
    @Override
    public long getDiscountPolicyIndex()
    {
        return model.getDiscountPolicyIndex();
    }


    /**
     * Returns the global tax policy index of this inventory type config.
     *
     * @return the global tax policy index of this inventory type config
     */
    @Override
    public long getGlobalTaxPolicyIndex()
    {
        return model.getGlobalTaxPolicyIndex();
    }


    /**
     * Returns the inventory sales config name of this inventory type config.
     *
     * @return the inventory sales config name of this inventory type config
     */
    @Override
    public String getInventorySalesConfigName()
    {
        return model.getInventorySalesConfigName();
    }


    /**
     * Returns the inventory type index of this inventory type config.
     *
     * @return the inventory type index of this inventory type config
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the primary key of this inventory type config.
     *
     * @return the primary key of this inventory type config
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the state tax policy index of this inventory type config.
     *
     * @return the state tax policy index of this inventory type config
     */
    @Override
    public String getStateTaxPolicyIndex()
    {
        return model.getStateTaxPolicyIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this inventory type config.
     *
     * @param companyId the company ID of this inventory type config
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the config index of this inventory type config.
     *
     * @param configIndex the config index of this inventory type config
     */
    @Override
    public void setConfigIndex(long configIndex)
    {
        model.setConfigIndex(configIndex);
    }


    /**
     * Sets the description of this inventory type config.
     *
     * @param description the description of this inventory type config
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the discount policy index of this inventory type config.
     *
     * @param discountPolicyIndex the discount policy index of this inventory type config
     */
    @Override
    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        model.setDiscountPolicyIndex(discountPolicyIndex);
    }


    /**
     * Sets the global tax policy index of this inventory type config.
     *
     * @param globalTaxPolicyIndex the global tax policy index of this inventory type
     *            config
     */
    @Override
    public void setGlobalTaxPolicyIndex(long globalTaxPolicyIndex)
    {
        model.setGlobalTaxPolicyIndex(globalTaxPolicyIndex);
    }


    /**
     * Sets the inventory sales config name of this inventory type config.
     *
     * @param inventorySalesConfigName the inventory sales config name of this inventory
     *            type config
     */
    @Override
    public void setInventorySalesConfigName(String inventorySalesConfigName)
    {
        model.setInventorySalesConfigName(inventorySalesConfigName);
    }


    /**
     * Sets the inventory type index of this inventory type config.
     *
     * @param inventoryTypeIndex the inventory type index of this inventory type config
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the primary key of this inventory type config.
     *
     * @param primaryKey the primary key of this inventory type config
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the state tax policy index of this inventory type config.
     *
     * @param stateTaxPolicyIndex the state tax policy index of this inventory type config
     */
    @Override
    public void setStateTaxPolicyIndex(String stateTaxPolicyIndex)
    {
        model.setStateTaxPolicyIndex(stateTaxPolicyIndex);
    }


    @Override
    protected InventoryTypeConfigWrapper wrap(InventoryTypeConfig inventoryTypeConfig)
    {
        return new InventoryTypeConfigWrapper(inventoryTypeConfig);
    }
}