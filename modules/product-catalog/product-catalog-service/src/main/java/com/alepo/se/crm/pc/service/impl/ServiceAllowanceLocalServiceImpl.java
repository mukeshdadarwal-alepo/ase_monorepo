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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceAllowanceLocalServiceBaseImpl;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the service allowance local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServiceAllowanceLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowanceLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceAllowance", service = AopService.class)
public class ServiceAllowanceLocalServiceImpl extends ServiceAllowanceLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(ServiceAllowanceLocalServiceImpl.class);
    private static Map<Long, List<ServiceAllowance>> allServiceAllowanceListMap = new ConcurrentHashMap<Long, List<ServiceAllowance>>();


    /**
     * Returns the list of banks associated with service options.
     * 
     * @param serviceOptionIndex the service option index
     * @return the service option banks
     * @throws SystemException the system exception
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceAllowance> getServiceOptionBanks(long serviceOptionIndex) throws SystemException
    {
        if (allServiceAllowanceListMap.isEmpty() || !allServiceAllowanceListMap.containsKey(serviceOptionIndex))
        {
            synchronized (allServiceAllowanceListMap)
            {
                allServiceAllowanceListMap.put(serviceOptionIndex, serviceAllowancePersistence.findByServiceOptionIndex(serviceOptionIndex));
            }
        }
        return allServiceAllowanceListMap.get(serviceOptionIndex);
    }


    /**
     * Returns the banks associated with service options based on bank type index. Only
     * one bank type can be associated with one service option.
     * 
     * @param bankTyeIndex the bank tye index
     * @param serviceOptionIndex the service option index
     * @return the service bank
     * @throws SystemException the system exception
     */
    public ServiceAllowance getServiceBank(Long bankTyeIndex, Long serviceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> serviceAllowanceList = this.serviceAllowancePersistence.findByServiceOptionAndBankType(serviceOptionIndex,
                bankTyeIndex);
        if (serviceAllowanceList.size() > 0)
        {
            return serviceAllowanceList.get(0);
        }
        else
        {
            return null;
        }
    }


    /**
     * Deletes all the banks associated with service option.
     * 
     * @param serviceOptionIndex the service option index
     * @throws SystemException the system exception
     */
    public void serviceBanksDelete(Long serviceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> ServiceAllowances = getServiceOptionBanks(serviceOptionIndex);
        if (ServiceAllowances.size() > 0)
        {
            for (ServiceAllowance serviceAllowance : ServiceAllowances)
            {
                ServiceAllowanceLocalServiceUtil.deleteServiceAllowance(serviceAllowance);
            }
        }
    }


    /**
     * Adds the service allowance for service option bank value accepted as
     * "bankTypeIndex:isUnlimited:bankCreditValue:bankCreditLimitValue:bankValidityValue:carryForwordBank"
     * .
     * 
     * 
     * @param bankValue the bank value
     * @param serviceOptionIndex the service option index
     * @return the service allowance
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException the portal exception
     */
    public ServiceAllowance serviceBankAdd(String bankValue, Long serviceOptionIndex) throws SystemException, AlepoRollBackException, PortalException
    {
        String bankValues[] = bankValue.split(":");
        if (bankValues.length == 7)
        {
            // code to check if record already exist with banktype index and serviec
            // option index.
            boolean isNew = false;
            ServiceAllowance serviceAllowance = ServiceAllowanceLocalServiceUtil.getServiceBank(Long.parseLong(bankValues[0]), serviceOptionIndex);
            if (serviceAllowance == null)
            {
                isNew = true;
                serviceAllowance = createServiceAllowance(CounterLocalServiceUtil.increment(ServiceAllowance.class.getName()));
                serviceAllowance.setServiceOptionIndex(serviceOptionIndex);
                serviceAllowance.setBankTypeIndex(Long.parseLong(bankValues[0]));
            }
            String unlimited = bankValues[1];
            if (StringUtils.equalsIgnoreCase(unlimited, "1"))
            {
                serviceAllowance.setIsUnlimited(true);
                serviceAllowance.setCreditValue(0);
                Map<String, String> creditLimit1 = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "CreditLimit");
                String serviceUnitType = BankTypesLocalServiceUtil.getBankTypes(Long.parseLong(bankValues[0])).getServiceUnitType();
                if (serviceUnitType.contains("Volume"))
                {
                    serviceAllowance.setCreditLimit(Long.parseLong(creditLimit1.get("DataCreditLimit")));
                }
                else
                {
                    serviceAllowance.setCreditLimit(Long.parseLong(creditLimit1.get("NonDataCreditLimit")));
                }
            }
            else
            {
                serviceAllowance.setIsUnlimited(false);
                serviceAllowance.setCreditValue(Long.parseLong(bankValues[2]));
                serviceAllowance.setCreditLimit(Long.parseLong(bankValues[3]));
            }
            serviceAllowance.setValidity((Long.parseLong(bankValues[4])));
            serviceAllowance.setRollOverRule(bankValues[5]);
            serviceAllowance.setRolloverpoliciesindex((Long.parseLong(bankValues[6])));
            if (isNew)
            {
                return ServiceAllowanceLocalServiceUtil.addServiceAllowance(serviceAllowance);
            }
            else
            {
                return ServiceAllowanceLocalServiceUtil.updateServiceAllowance(serviceAllowance);
            }
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INCORRECT_BANK_VALUES);
        }
    }


    /**
     * clone existing serviceOption bank with update service Options
     */
    public void cloneServiceAllowance(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> serviceAllowances = getServiceOptionBanks(oldServiceOptionIndex);
        for (ServiceAllowance serviceAllowance : serviceAllowances)
        {
            ServiceAllowance cloneServiceAllowance = (ServiceAllowance) serviceAllowance.clone();
            cloneServiceAllowance.setServiceOptionIndex(newServiceOptionIndex);
            cloneServiceAllowance.setServiceAllowanceIndex(CounterLocalServiceUtil.increment(ServiceAllowance.class.getName()));
            ServiceAllowanceLocalServiceUtil.addServiceAllowance(cloneServiceAllowance);
        }
    }


    @Override
    public ServiceAllowance addServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.addServiceAllowance(serviceAllowance);
    }


    @Override
    public ServiceAllowance updateServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.updateServiceAllowance(serviceAllowance);
    }


    @Override
    public ServiceAllowance deleteServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.deleteServiceAllowance(serviceAllowance);
    }


    public void clearCache()
    {
        synchronized (allServiceAllowanceListMap)
        {
            logger.debug("Clear ServiceAllowance cache...");
            allServiceAllowanceListMap.clear();
        }
    }
}