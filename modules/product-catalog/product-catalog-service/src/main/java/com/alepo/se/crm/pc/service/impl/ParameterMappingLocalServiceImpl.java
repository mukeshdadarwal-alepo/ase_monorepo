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

import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.service.base.ParameterMappingLocalServiceBaseImpl;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the parameter mapping local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.service.ParameterMappingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.pc.model.ParameterMapping",
	service = AopService.class
)
public class ParameterMappingLocalServiceImpl
	extends ParameterMappingLocalServiceBaseImpl {

    private static final Log logger = LogFactoryUtil.getLog(ServiceParametersLocalServiceImpl.class);
    private static Map<String, ParameterMapping> allParameterMapping = new ConcurrentHashMap<String, ParameterMapping>();
    private static Map<String, List<ParameterMapping>> allParameterMappingList = new ConcurrentHashMap<String, List<ParameterMapping>>();
    private static Map<Long, List<ParameterMapping>> parameterMappingByTarget = new ConcurrentHashMap<Long, List<ParameterMapping>>();

    /*
     * Finds the parameter mapping based on provisioning target and service parameters.
     * 
     * @see com.alepo.product.ase.service.ParameterMappingLocalService#
     * findByProvisioningTargetAndServiceParameter(long, long)
     */
    public ParameterMapping findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = provisioningTargetIndex + "_" + serviceParameterIndex;
        if (allParameterMapping.isEmpty() || !allParameterMapping.containsKey(parameterKey))
        {
            synchronized (allParameterMapping)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil
                        .findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
                if (parameterMappingList.size() > 0)
                {
                    allParameterMapping.put(parameterKey, parameterMappingList.get(0));
                }
            }
        }
        if(allParameterMapping.get(parameterKey) == null)
        {
            throw new SystemException("ParameterMapping doesn't exist with this combination, provisioningTargetIndex:" + provisioningTargetIndex
                    + ",  serviceParameterIndex:" + serviceParameterIndex);
        }
            
        return allParameterMapping.get(parameterKey);
    }


    public List<ParameterMapping> getParameterMappingByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = provisioningTargetIndex + "_" + serviceParameterIndex;
        if (allParameterMappingList.isEmpty() || !allParameterMappingList.containsKey(parameterKey))
        {
            synchronized (allParameterMappingList)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil
                        .findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
                allParameterMappingList.put(parameterKey, parameterMappingList);
            }
        }
        return allParameterMappingList.get(parameterKey);
    }


    /*
     * Finds the parameter mapping based on service parameter.
     * 
     * @see
     * com.alepo.product.ase.service.ParameterMappingLocalService#findByServiceParameter(
     * long)
     */
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex) throws SystemException
    {
        return ParameterMappingUtil.findByServiceParameter(serviceParameterIndex);
    }


    public List<ParameterMapping> getParameterMappingByProvisioningTarget(long provisioningTargetIndex) throws SystemException
    {
        if (parameterMappingByTarget.isEmpty() || !parameterMappingByTarget.containsKey(provisioningTargetIndex))
        {
            synchronized (parameterMappingByTarget)
            {
                parameterMappingByTarget.put(Long.valueOf(provisioningTargetIndex),
                        ParameterMappingUtil.findByProvisioningTargetIndex(provisioningTargetIndex));
            }
        }
        return parameterMappingByTarget.get(provisioningTargetIndex);
    }


    public void clearCache()
    {
        logger.debug("Clearing ParameterMapping cache...");
        synchronized (allParameterMapping)
        {
            allParameterMapping.clear();
        }
        synchronized (allParameterMappingList)
        {
            allParameterMappingList.clear();
        }
        synchronized (parameterMappingByTarget)
        {
            parameterMappingByTarget.clear();
        }
    }
}