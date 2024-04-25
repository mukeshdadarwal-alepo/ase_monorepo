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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.InventoryTypeLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.ListUtil;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the inventory type local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.InventoryTypeLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryType", service = AopService.class)
public class InventoryTypeLocalServiceImpl extends InventoryTypeLocalServiceBaseImpl
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.InventoryTypeLocalService#getInventoryType(java.lang.
     * String)
     */
    public InventoryType getInventoryType(String inventoryTypeName) throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            DynamicQuery query = InventoryTypeLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("inventoryTypeName").eq(inventoryTypeName));
            return (InventoryType) InventoryTypeLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.InventoryTypeLocalServiceBaseImpl#
     * addInventoryType(com.alepo.product.ase.model.InventoryType)
     */
    @Override
    public InventoryType addInventoryType(InventoryType inventoryType) throws SystemException
    {
        inventoryType.setSaleableTag(
                Optional.ofNullable(inventoryType.getSaleableTag()).filter(saleableTag -> !saleableTag.isBlank()).orElse(StringPool.SPACE));
        InventoryType addInventoryType = super.addInventoryType(inventoryType);
        try
        {
            return getInventoryType(addInventoryType.getInventoryTypeName());
        }
        catch (NoSuchInventoryTypeException nex)
        {
            throw new SystemException(nex);
        }
    }


    /**
     * Deletes the inventory type with specified inventory type object if there is no
     * inventory repository or service parameter associated with the inventory type.
     *
     * @param inventoryType the inventory type
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public InventoryType deleteInventoryType(InventoryType inventoryType) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("inventoryType", inventoryType.getInventoryTypeName(), inventoryType);
        return inventoryTypePersistence.remove(inventoryType);
    }


    public List<InventoryType> getSaleableDevices() throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(7, 3);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    public List<InventoryType> getSaleableVouchers() throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(7, 4);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    public List<InventoryType> getAllSaleableInventory() throws SystemException
    {
        try
        {
            List<InventoryType> saleableInventoryTypeList = inventoryTypePersistence.findByIsSaleable(true);
            List<InventoryType> sortedList = ListUtil.sort(saleableInventoryTypeList, new Comparator<InventoryType>()
            {

                public int compare(InventoryType inventoryType1, InventoryType inventoryType2)
                {
                    return inventoryType1.compareTo(inventoryType2);
                };
            });
            return sortedList;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * This method returns all the inventoryTypes having same salable tags.
     * 
     * @param tagName
     * @return
     * @throws SystemException
     */
    public List<InventoryType> getAllInventoryBySalableTag(String tagName) throws SystemException
    {
        try
        {
            return inventoryTypePersistence.findBySaleableTag(tagName, true);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * This method will return all the Salable Tags available in the Inventory Type.
     */
    public Set<String> getAllSaleableTags() throws SystemException
    {
        try
        {
            Set<String> tagList = new HashSet<String>();
            List<InventoryType> getAllSellableList = getAllSaleableInventory();
            for (Iterator<InventoryType> iterator = getAllSellableList.iterator(); iterator.hasNext();)
            {
                InventoryType inventoryType = (InventoryType) iterator.next();
                tagList.add(inventoryType.getSaleableTag().toUpperCase());
            }
            return tagList;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    public List<InventoryType> getByCategoryAndSubcategory(int category, int subCategory) throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(category, subCategory);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }
}