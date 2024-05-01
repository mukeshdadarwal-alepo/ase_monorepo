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

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceOptionsFeesLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the service options fees local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFeesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptionsFees", service = AopService.class)
public class ServiceOptionsFeesLocalServiceImpl extends ServiceOptionsFeesLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    public List<Object> getReferenceColumns(String referenceTable) throws SystemException
    {
        List<Object> columnList_ = CustomQueryLocalServiceUtil.queryResultSet("Select * FROM " + referenceTable, 1000);
        if (columnList_ != null && !columnList_.isEmpty())
        {
            return columnList_;
        }
        return null;
    }


    /**
     * Finds ServiceOptionsFees by the service option index and fee category.
     * 
     * @param serviceOptionIndex The index of the service option
     * @param feeCategory The category of the fee
     * @return A list of ServiceOptionsFees found for the given service option index and
     *         fee category, or null if not found or an error occurs
     */
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(long serviceOptionIndex, int feeCategory)
    {
        try
        {
            logger.info("Searching for Service Option Fees with service option index " + serviceOptionIndex + " and fee category " + feeCategory);
            return serviceOptionsFeesPersistence.findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
        }
        catch (SystemException e)
        {
            logger.error("An error occurred while finding Service Options Fees: " + e.getMessage());
            return null;
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceOptionsFees> findByServiceOption(long serviceOptionIndex)
    {
        List<ServiceOptionsFees> optionFeesList = null;
        try
        {
            return (List) this.serviceOptionsFeesPersistence.findByServiceOption(serviceOptionIndex);
        }
        catch (SystemException e)
        {
            optionFeesList = null;
        }
        return optionFeesList;
    }


    public ServiceOptionsFees findByServiceOptionAndFeeType(long serviceOptionIndex, long feeTypeIndex) throws SystemException
    {
        try
        {
            logger.trace("Service Option Fee found for service option " + serviceOptionIndex + " and fee type index " + feeTypeIndex);
            return serviceOptionsFeesPersistence.findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public ServiceOptionsFees findByServiceOptionAndFeeTypeGLCode(long serviceOptionIndex, int glCode) throws SystemException
    {
        FeesType feesTypeObj = FeesTypeLocalServiceUtil.findByGLCode(glCode);
        return findByServiceOptionAndFeeType(serviceOptionIndex, feesTypeObj.getFeeTypeIndex());
    }


    public ServiceOptionsFees updateServiceOptionsFees(long serviceOptionIndex, long feeTypeIndex, double feeAmount, String optionFeePriceColumn,
            double feeMultiplier, boolean formulateFeeFlag, int feeCategory) throws SystemException
    {
        ServiceOptionsFees serviceOptionsFeesObj = findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
        boolean isNew = false;
        if (serviceOptionsFeesObj == null)
        {
            logger.trace("New Service option fee type found, So we will add this.");
            isNew = true;
            serviceOptionsFeesObj = createServiceOptionsFees(CounterLocalServiceUtil.increment(ServiceOptionsFees.class.getName()));
            serviceOptionsFeesObj.setServiceOptionIndex(serviceOptionIndex);
            serviceOptionsFeesObj.setFeeTypeIndex(feeTypeIndex);
            serviceOptionsFeesObj.setFeeAmount(feeAmount);
        }
        else
        {
            logger.trace("Update Service option fee type amount.");
            serviceOptionsFeesObj.setFeeAmount(feeAmount);
        }
        if (optionFeePriceColumn != null && serviceOptionsFeesObj != null)
        {
            logger.trace("Update Service option fee price identifier.");
            serviceOptionsFeesObj.setReferenceColumn(optionFeePriceColumn);
            serviceOptionsFeesObj.setFeeMultiplier(feeMultiplier);
        }
        serviceOptionsFeesObj.setFeeType(formulateFeeFlag);
        serviceOptionsFeesObj.setFeeCategory(feeCategory);
        if (isNew)
        {
            logger.debug("New Service option added for fee type index " + feeTypeIndex + " and amount will be " + feeAmount);
            return ServiceOptionsFeesLocalServiceUtil.addServiceOptionsFees(serviceOptionsFeesObj);
        }
        else
        {
            logger.debug("Update Service option fee type with amount. " + feeAmount);
            return ServiceOptionsFeesLocalServiceUtil.updateServiceOptionsFees(serviceOptionsFeesObj);
        }
    }


    /**
     * clone existing ServiceOptionFees from existing ServiceOption to new ServiceOption
     */
    public void cloneServiceOptionFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        List<ServiceOptionsFees> serviceOptionsFees = this.serviceOptionsFeesPersistence.findByServiceOption(Long.valueOf(oldServiceOptionIndex));
        for (ServiceOptionsFees serviceOptionsFee : serviceOptionsFees)
        {
            ServiceOptionsFees cloneServiceOptionsFees = (ServiceOptionsFees) serviceOptionsFee.clone();
            cloneServiceOptionsFees.setServiceOptionFeeIndex(Long.valueOf(CounterLocalServiceUtil.increment(ServiceOptionsFees.class.getName())));
            cloneServiceOptionsFees.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            ServiceOptionsFeesLocalServiceUtil.addServiceOptionsFees(cloneServiceOptionsFees);
        }
    }
}