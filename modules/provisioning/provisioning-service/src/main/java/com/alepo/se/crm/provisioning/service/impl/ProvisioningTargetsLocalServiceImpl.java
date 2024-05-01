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
package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.ProvisioningTargetsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargets", service = AopService.class)
public class ProvisioningTargetsLocalServiceImpl extends ProvisioningTargetsLocalServiceBaseImpl
{

    private static Map<String, ProvisioningTargets> PROVISIONING_TARGETS_CACHE = new ConcurrentHashMap<String, ProvisioningTargets>();
    private static final Log logger = LogFactoryUtil.getLog(ProvisioningTargetsLocalServiceImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#
     * getActiveProvisioningTargets()
     */
    public List<ProvisioningTargets> getActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(true);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#
     * getInActiveProvisioningTargets()
     */
    public List<ProvisioningTargets> getInActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#
     * getAsyncProvisioningTargets()
     */
    public List<ProvisioningTargets> getAsyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(true);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#
     * getSyncProvisioningTargets()
     */
    public List<ProvisioningTargets> getSyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.ProvisioningTargetsLocalServiceBaseImpl#
     * addProvisioningTargets(com.alepo.product.ase.model.ProvisioningTargets)
     */
    @Override
    public ProvisioningTargets addProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        ProvisioningTargets addProvisioningTargets = super.addProvisioningTargets(provisioningTargets);
        try
        {
            return getProvisioningTargets(addProvisioningTargets.getProvisioningTargetName());
        }
        catch (NoSuchProvisioningTargetsException nex)
        {
            throw new SystemException(nex);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.ProvisioningTargetsLocalServiceBaseImpl#
     * deleteProvisioningTargets(com.alepo.product.ase.model.ProvisioningTargets)
     */
    @Override
    public ProvisioningTargets updateProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException, AlepoRollBackException
    {
        clearCache();
        return super.updateProvisioningTargets(provisioningTargets);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#
     * getProvisioningTargets(java.lang.String)
     */
    public ProvisioningTargets getProvisioningTargets(String provisioningTargetsName) throws SystemException, NoSuchProvisioningTargetsException
    {
        if (PROVISIONING_TARGETS_CACHE.isEmpty() || !PROVISIONING_TARGETS_CACHE.containsKey(provisioningTargetsName))
        {
            synchronized (PROVISIONING_TARGETS_CACHE)
            {
                PROVISIONING_TARGETS_CACHE.put(provisioningTargetsName,
                        provisioningTargetsPersistence.findByprovisioningTargetName(provisioningTargetsName));
            }
        }
        return PROVISIONING_TARGETS_CACHE.get(provisioningTargetsName);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.ProvisioningTargetsLocalServiceBaseImpl#
     * deleteProvisioningTargets(com.alepo.product.ase.model.ProvisioningTargets)
     */
    @Override
    public ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        clearCache();
        ProvisioningTargets deleteProvisioningTargets = super.deleteProvisioningTargets(provisioningTargets);
        List<ProvisioningTargetParameters> listProvisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                .getAllParametersByProvisioningTarget(provisioningTargets.getProvisioningTargetIndex());
        if (listProvisioningTargetParameters.size() > 0)
        {
            for (ProvisioningTargetParameters provisioningTargetParameters : listProvisioningTargetParameters)
            {
                ProvisioningTargetParametersLocalServiceUtil.deleteProvisioningTargetParameters(provisioningTargetParameters);
            }
        }
        return deleteProvisioningTargets;
    }


    public void clearCache()
    {
        logger.debug("Clearing PROVISIONING_TARGETS_CACHE cache...");
        synchronized (PROVISIONING_TARGETS_CACHE)
        {
            PROVISIONING_TARGETS_CACHE.clear();
        }
        logger.info("Provisioning Targets Cache Map " + PROVISIONING_TARGETS_CACHE);
    }
}