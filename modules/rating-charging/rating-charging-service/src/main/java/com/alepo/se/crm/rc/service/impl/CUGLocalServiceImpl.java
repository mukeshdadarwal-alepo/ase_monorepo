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
import com.alepo.se.crm.rc.model.CUG;
import com.alepo.se.crm.rc.service.base.CUGLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the cug local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.rc.service.CUGLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUGLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.rc.model.CUG",
	service = AopService.class
)
public class CUGLocalServiceImpl extends CUGLocalServiceBaseImpl {

    /**
     * Returns the rate plan name based on cug Id or cug name.
     *
     * @param cugId the cug id
     * @return the token
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String getToken(String cugId) throws PortalException, SystemException
    {
        return getCUG(cugId).getRatingIdentifier();
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.base.CUGLocalServiceBaseImpl#deleteCUG(com.alepo.product.ase.model.CUG)
     */
    public CUG deleteCUG(CUG cug) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("cug", cug.getCugId(), cug);
        return super.deleteCUG(cug);
    }
}