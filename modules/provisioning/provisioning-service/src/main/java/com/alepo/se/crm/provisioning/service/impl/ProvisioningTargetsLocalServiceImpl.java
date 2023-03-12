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

package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.ProvisioningTargetsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the provisioning targets local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are
 * added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security
 * checks based on the propagated JAAS credentials because this service can only
 * be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargets", service = AopService.class)
public class ProvisioningTargetsLocalServiceImpl extends ProvisioningTargetsLocalServiceBaseImpl {

    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#getActiveProvisioningTargets()
     */
    public List<ProvisioningTargets> getActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(true);
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#getInActiveProvisioningTargets()
     */
    public List<ProvisioningTargets> getInActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(false);
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#getAsyncProvisioningTargets()
     */
    public List<ProvisioningTargets> getAsyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(true);
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#getSyncProvisioningTargets()
     */
    public List<ProvisioningTargets> getSyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(false);
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.base.ProvisioningTargetsLocalServiceBaseImpl#addProvisioningTargets(com.alepo.product.ase.model.ProvisioningTargets)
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


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.ProvisioningTargetsLocalService#getProvisioningTargets(java.lang.String)
     */
    public ProvisioningTargets getProvisioningTargets(String provisioningTargetsName) throws SystemException, NoSuchProvisioningTargetsException
    {
        return provisioningTargetsPersistence.findByprovisioningTargetName(provisioningTargetsName);
    }


    /* (non-Javadoc)
     * @see com.alepo.product.ase.service.base.ProvisioningTargetsLocalServiceBaseImpl#deleteProvisioningTargets(com.alepo.product.ase.model.ProvisioningTargets)
     */
    @Override
    public ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException, AlepoRollBackException
    {
        return super.deleteProvisioningTargets(provisioningTargets);
        List<ProvisioningTargetParameters> listProvisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                .getAllParametersByProvisioningTarget(provisioningTargets.getProvisioningTargetIndex());
        if (listProvisioningTargetParameters.size() > 0)
        {
            for (ProvisioningTargetParameters provisioningTargetParameters : listProvisioningTargetParameters)
            {
                ProvisioningTargetParametersLocalServiceUtil.deleteProvisioningTargetParameters(provisioningTargetParameters);
            }
        }
    }
}