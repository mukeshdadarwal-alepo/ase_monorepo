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

package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException;
import com.alepo.se.crm.rc.model.ZoneRateNames;
import com.alepo.se.crm.rc.service.base.ZoneRateNamesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the zone rate names local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.rc.service.ZoneRateNamesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNamesLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.rc.model.ZoneRateNames",
	service = AopService.class
)
public class ZoneRateNamesLocalServiceImpl
	extends ZoneRateNamesLocalServiceBaseImpl {

    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.base.ZoneRateNamesLocalServiceBaseImpl#deleteZoneRateNames(com.alepo.product.ase.model.ZoneRateNames)
     */
    @Override
    public ZoneRateNames deleteZoneRateNames(ZoneRateNames zoneRateNames) throws PortalException, SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("zoneRateNames", String.valueOf(zoneRateNames.getZoneRateID()), zoneRateNames);
        return super.deleteZoneRateNames(zoneRateNames);
    }


    /**
     * Returns the zone rate name based on its name.
     *
     * @param zoneRateName the zone rate name
     * @return object Of ZonerateNames
     * @throws NoSuchZoneRateNamesException the no such zone rate names exception
     * @throws SystemException the system exception
     */
    public ZoneRateNames getByZoneRateName(String zoneRateName) throws NoSuchZoneRateNamesException, SystemException
    {
        return zoneRateNamesPersistence.findByZoneRateName(zoneRateName);
    }
}