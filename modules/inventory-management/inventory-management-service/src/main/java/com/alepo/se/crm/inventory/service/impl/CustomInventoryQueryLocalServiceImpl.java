/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.service.base.CustomInventoryQueryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;

import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the custom inventory query local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.inventory.service.CustomInventoryQueryLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomInventoryQueryLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.inventory.model.CustomInventoryQuery",
	service = AopService.class
)
public class CustomInventoryQueryLocalServiceImpl
	extends CustomInventoryQueryLocalServiceBaseImpl {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>com.alepo.se.crm.inventory.service.CustomInventoryQueryLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>com.alepo.se.crm.inventory.service.CustomInventoryQueryLocalServiceUtil</code>.
	 */
    public List<Object>  queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount)
    {
        return customInventoryQueryFinder.queryResultSet(customQuery, filters, entityMap, filterClause, startCount, maxCount);
    }

}