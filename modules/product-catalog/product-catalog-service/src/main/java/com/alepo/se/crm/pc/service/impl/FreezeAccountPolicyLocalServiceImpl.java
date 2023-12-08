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

package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.FreezeAccountPolicyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the freeze account policy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicyLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.pc.model.FreezeAccountPolicy",
	service = AopService.class
)
public class FreezeAccountPolicyLocalServiceImpl
	extends FreezeAccountPolicyLocalServiceBaseImpl {
    protected static final Log logger = LogFactoryUtil.getLog(FreezeAccountPolicyLocalServiceImpl.class);

    /**
     * This method is used to fetch Freeze Account policy.
     * 
     * @param active
     * @return
     * @throws SystemException
     */
    public FreezeAccountPolicy getFreezeAccountPolicy()
    {
        FreezeAccountPolicy freezeAccountPolicy = null;
        List<FreezeAccountPolicy> freezeAccountPolicyList;
        try
        {
            freezeAccountPolicyList = (List) FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPolicies(0,
                    FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPoliciesCount());
            if (freezeAccountPolicyList != null)
            {
                freezeAccountPolicy = freezeAccountPolicyList.get(0);
            }
        }
        catch (SystemException e)
        {
            freezeAccountPolicy = null;
        }
        return freezeAccountPolicy;
    }
    
    /**
     * This method is used to fetch all Active Freeze Policies.
     * 
     * @param active
     * @return
     * @throws SystemException
     */
    
    public List<FreezeAccountPolicy> getActiveFreezePolicies()
    {
        List<FreezeAccountPolicy> activeFreezePolicies = null;
        try
        {
            logger.debug("fetch all Active Freeze Policies");
            activeFreezePolicies = freezeAccountPolicyPersistence.findByActiveFreezePolicies(true);
        }
        catch (SystemException e)
        {
            logger.debug(e.getMessage());
            logger.error(e);
        }
        return activeFreezePolicies;
    }
}