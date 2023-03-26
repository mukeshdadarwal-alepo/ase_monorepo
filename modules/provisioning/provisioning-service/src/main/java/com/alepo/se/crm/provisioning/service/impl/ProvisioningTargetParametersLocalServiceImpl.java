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
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.ProvisioningTargetParametersLocalServiceBaseImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningTargetParametersUtil;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters", service = AopService.class)
public class ProvisioningTargetParametersLocalServiceImpl extends ProvisioningTargetParametersLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetParametersLocalService#
     * findByProvisioningTargetIndex(long)
     */
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex) throws SystemException
    {
        return ProvisioningTargetParametersUtil.findByProvisioningTargetIndex(provisioningTargetIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetParametersLocalService#
     * findByProvisioningTargetAndServiceParameter(long, long)
     */
    public ProvisioningTargetParameters findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException, PortalException
    {
        ProvisioningTargetParameters targetParameters = null;
        try
        {
            ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                    serviceParameterIndex);
            if (parameterMapping == null)
            {
                throw new SystemException("ParameterMapping doesn't exist with this combination, provisioningTargetIndex:" + provisioningTargetIndex
                        + ",  serviceParameterIndex:" + serviceParameterIndex);
            }
            targetParameters = ProvisioningTargetParametersLocalServiceUtil
                    .getProvisioningTargetParameters(parameterMapping.getTargetParameterIndex());
        }
        catch (SystemException e)
        {
            throw e;
        }
        catch (PortalException e)
        {
            throw e;
        }
        return targetParameters;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.ProvisioningTargetParametersLocalServiceBaseImpl
     * #deleteProvisioningTargetParameters(com.alepo.product.ase.model.
     * ProvisioningTargetParameters)
     */
    @Override
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters)
            throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("provisioningTargetParameters", provisioningTargetParameters.getTargetParameterName(),
                provisioningTargetParameters);
        return super.deleteProvisioningTargetParameters(provisioningTargetParameters);
    }


    /**
     * Returns the target parameters based on the provisioning target index.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @return the all parameters by provisioning target
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public List<ProvisioningTargetParameters> getAllParametersByProvisioningTarget(Long provisioningTargetIndex)
            throws SystemException, AlepoRollBackException
    {
        return provisioningTargetParametersPersistence.findByProvisioningTargetIndex(provisioningTargetIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ProvisioningTargetParametersLocalService#
     * getMaxTargetParameterIndex()
     */
    public Long getMaxTargetParameterIndex()
    {
        Long tempParameterIndex = 0L;
        try
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(ProvisioningTargetParameters.class)
                    .setProjection(ProjectionFactoryUtil.max("targetParameterIndex"));
            List<Object> targetParameterList = provisioningTargetParametersPersistence.findWithDynamicQuery(query);
            if (targetParameterList.size() > 0 && targetParameterList.get(0) != null)
            {
                tempParameterIndex = (Long) targetParameterList.get(0);
            }
        }
        catch (SystemException e)
        {
        }
        return tempParameterIndex;
    }


    public JSONObject getParameterMappingByProvisioningTargetAndServiceParameter(String provisioningTargetName, long serviceOptionIndex)
    {
        JSONObject mappingObject = JSONFactoryUtil.createJSONObject();
        try
        {
            ProvisioningTargets provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(provisioningTargetName);
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
            List<ServiceParameters> allParameters = ServiceParametersLocalServiceUtil.getAllParameters((int) serviceOption.getServiceIndex(),
                    (int) serviceOptionIndex);
            for (ServiceParameters serviceParameters : allParameters)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil.findByProvisioningTargetAndServiceParameter(
                        provisioningTarget.getProvisioningTargetIndex(), serviceParameters.getServiceParameterIndex());
                if (parameterMappingList.size() > 0)
                {
                    ParameterMapping parameterMapping = parameterMappingList.get(0);
                    ProvisioningTargetParameters provisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                            .getProvisioningTargetParameters(parameterMapping.getTargetParameterIndex());
                    mappingObject.put(serviceParameters.getParameterName(), provisioningTargetParameters.getTargetParameterName());
                }
            }
            logger.debug("mappingObject:" + mappingObject);
        }
        catch (SystemException | PortalException e)
        {
            logger.debug("Exception : " + e.getMessage());
        }
        return mappingObject;
    }
}