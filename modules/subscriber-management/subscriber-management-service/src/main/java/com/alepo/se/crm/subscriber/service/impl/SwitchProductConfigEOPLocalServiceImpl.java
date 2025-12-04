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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.service.base.SwitchProductConfigEOPLocalServiceBaseImpl;

import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;

import java.util.Date;
import java.util.List;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;


/**
 * The implementation of the switch product config eop local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP", service = AopService.class)
public class SwitchProductConfigEOPLocalServiceImpl extends SwitchProductConfigEOPLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil</
     * code>.
     */

    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndex(long userIndex) throws SystemException
    {
        return switchProductConfigEOPPersistence.findByUserIndex(userIndex, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByEffectiveDate(Date effectiveDate) throws SystemException
    {
        return switchProductConfigEOPPersistence.findByEffectiveDate(effectiveDate, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByPlanIndex(long planIndex) throws SystemException
    {
        return switchProductConfigEOPPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndexAndOperationType(long userIndex, String operationType)
            throws SystemException
    {
        return switchProductConfigEOPPersistence.findByUserIndexAndOperationType(userIndex, operationType, CompanyThreadLocal.getCompanyId());
    }
}