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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceOptionContractFeesLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the service option contract fees local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptionContractFees", service = AopService.class)
public class ServiceOptionContractFeesLocalServiceImpl extends ServiceOptionContractFeesLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(ServiceOptionContractFeesLocalServiceImpl.class);


    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex)
    {
        List<ServiceOptionContractFees> optionFeesList = null;
        try
        {
            return (List) this.serviceOptionContractFeesPersistence.findByServiceOption(serviceOptionIndex);
        }
        catch (SystemException e)
        {
            optionFeesList = null;
        }
        return optionFeesList;
    }


    /**
     * This method return contract specific charge for the given service option and GL
     * code.
     * 
     * @param serviceOptionIndex
     * @param glCode
     * @param contractIndex
     * @return
     * @throws SystemException
     */
    public ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex) throws SystemException
    {
        FeesType feesTypeObj = FeesTypeLocalServiceUtil.findByGLCode((int) glCode);
        List<ServiceOptionContractFees> findByContractAndFeeType = this.serviceOptionContractFeesPersistence
                .findByContractSpecificFee(serviceOptionIndex, feesTypeObj.getFeeTypeIndex(), contractIndex);
        if (findByContractAndFeeType != null && !findByContractAndFeeType.isEmpty())
        {
            logger.debug(
                    "Service contract Fee found for service option " + serviceOptionIndex + " and fee type index " + feesTypeObj.getFeeTypeIndex());
            return findByContractAndFeeType.get(0);
        }
        else
        {
            return null;
        }
    }


    public void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex) throws SystemException, PortalException
    {
        List<ServiceOptionContractFees> optionFeesList = ServiceOptionContractFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex);
        if (optionFeesList != null && !optionFeesList.isEmpty())
        {
            for (ServiceOptionContractFees obj : optionFeesList)
            {
                ServiceOptionContractFeesLocalServiceUtil.deleteServiceOptionContractFees(obj.getServiceOptionContractFeeIndex());
            }
        }
    }


    /**
     * clone existing ServiceOptionContractFees from existing ServiceOption to new
     * ServiceOption
     */
    public void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, PortalException
    {
        List<ServiceOptionContractFees> optionFeesList = ServiceOptionContractFeesLocalServiceUtil.findByServiceOption(oldServiceOptionIndex);
        for (ServiceOptionContractFees obj : optionFeesList)
        {
            ServiceOptionContractFees cloneServiceOptionsFees = (ServiceOptionContractFees) obj.clone();
            cloneServiceOptionsFees
                    .setServiceOptionContractFeeIndex(Long.valueOf(CounterLocalServiceUtil.increment(ServiceOptionContractFees.class.getName())));
            cloneServiceOptionsFees.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            ServiceOptionContractFeesLocalServiceUtil.addServiceOptionContractFees(cloneServiceOptionsFees);
        }
    }
}