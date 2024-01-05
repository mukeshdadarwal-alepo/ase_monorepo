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
package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.InventoryTypeConfig;
import com.alepo.se.crm.inventory.service.base.InventoryTypeConfigLocalServiceBaseImpl;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the inventory type config local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.InventoryTypeConfigLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfigLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryTypeConfig", service = AopService.class)
public class InventoryTypeConfigLocalServiceImpl extends InventoryTypeConfigLocalServiceBaseImpl
{

    public InventoryTypeConfig getConfigByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            return inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex);
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    public DiscountPolicies getDiscountPolicyByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex);
            if (inventoryConfig == null)
            {
                return null;
            }
            DiscountPolicies discountPolicy = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(inventoryConfig.getDiscountPolicyIndex());
            if (discountPolicy.getType() == 0)
            {
                return discountPolicy;
            }
            return null;
        }
        catch (SystemException | PortalException e)
        {
            return null;
        }
    }


    public TaxTypes getTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex);
            if (inventoryConfig == null)
            {
                return null;
            }
            TaxTypes taxTypes = TaxTypesLocalServiceUtil.getTaxTypes(inventoryConfig.getGlobalTaxPolicyIndex());
            return taxTypes;
        }
        catch (SystemException | PortalException e)
        {
            return null;
        }
    }


    /*
     * It returns the list of the state taxes on the Inventory Type
     */
    public List<TaxTypes> getStateTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        List<TaxTypes> taxTypesList = new ArrayList<TaxTypes>();
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex);
            if (inventoryConfig == null)
            {
                return taxTypesList;
            }
            String[] stateTaxes = inventoryConfig.getStateTaxPolicyIndex().split(",");
            for (String stateTaxIndex : stateTaxes)
            {
                if (!StringPool.BLANK.equals(stateTaxIndex))
                {
                    taxTypesList.add(TaxTypesLocalServiceUtil.getTaxTypes(Long.valueOf(stateTaxIndex)));
                }
            }
        }
        catch (SystemException | PortalException e)
        {
        }
        return taxTypesList;
    }
}