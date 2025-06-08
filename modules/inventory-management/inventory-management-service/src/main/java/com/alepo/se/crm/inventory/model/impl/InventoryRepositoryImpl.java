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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.workflow.utils.AjaxHelper;

import java.util.Date;

/**
 * The extended model implementation for the InventoryRepository service. Represents a row
 * in the &quot;inventoryrepository&quot; database table, with each column mapped to a
 * property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.model.InventoryRepository</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class InventoryRepositoryImpl extends InventoryRepositoryBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a inventory repository
     * model instance should use the {@link
     * com.alepo.se.crm.inventory.model.InventoryRepository} interface instead.
     */
    public InventoryRepositoryImpl()
    {
    }
    
    @Override
    public Date getReleaseDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getReleaseDate());
    }
}