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

package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketCategoryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the trouble ticket category local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategoryLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTicketCategory",
	service = AopService.class
)
public class TroubleTicketCategoryLocalServiceImpl
	extends TroubleTicketCategoryLocalServiceBaseImpl {
    
    
    /**
     * Returns the TroubleTicketCategory .
     *
     * @param ttCategoryName the TroubleTicketCategory name
     * @return TroubleTicketCategory Object
     * @throws SystemException the system exception
     */
    public TroubleTicketCategory getTroubleTicketCategory(String ttCategoryName) throws SystemException
    {
        try
        {
            DynamicQuery query = TroubleTicketCategoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttCategoryName").eq(ttCategoryName));
            return (TroubleTicketCategory) TroubleTicketCategoryLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }
}