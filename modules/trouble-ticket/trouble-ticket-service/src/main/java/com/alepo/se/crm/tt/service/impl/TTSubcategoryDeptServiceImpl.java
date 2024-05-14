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
package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.service.base.TTSubcategoryDeptServiceBaseImpl;
import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the tt subcategory dept remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.tt.service.TTSubcategoryDeptService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptServiceBaseImpl
 */
@Component(property = {"json.web.service.context.name=troubletickets", "json.web.service.context.path=TTSubcategoryDept"}, service = AopService.class)
public class TTSubcategoryDeptServiceImpl extends TTSubcategoryDeptServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Always use
     * <code>com.alepo.se.crm.tt.service.TTSubcategoryDeptServiceUtil</code> to access the
     * tt subcategory dept remote service.
     */
}