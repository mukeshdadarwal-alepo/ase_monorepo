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
package com.alepo.se.crm.inventory.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link InventoryRepositoryService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryService
 * @generated
 */
public class InventoryRepositoryServiceWrapper implements InventoryRepositoryService, ServiceWrapper<InventoryRepositoryService>
{

    public InventoryRepositoryServiceWrapper(InventoryRepositoryService inventoryRepositoryService)
    {
        _inventoryRepositoryService = inventoryRepositoryService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryRepositoryService.getOSGiServiceIdentifier();
    }


    @Override
    public InventoryRepositoryService getWrappedService()
    {
        return _inventoryRepositoryService;
    }


    @Override
    public void setWrappedService(InventoryRepositoryService inventoryRepositoryService)
    {
        _inventoryRepositoryService = inventoryRepositoryService;
    }

    private InventoryRepositoryService _inventoryRepositoryService;
}