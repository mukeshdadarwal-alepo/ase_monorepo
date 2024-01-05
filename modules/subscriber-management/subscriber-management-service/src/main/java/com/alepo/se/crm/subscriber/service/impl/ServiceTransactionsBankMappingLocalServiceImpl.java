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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.ServiceTransactionsBankMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the service transactions bank mapping local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping", service = AopService.class)
public class ServiceTransactionsBankMappingLocalServiceImpl extends ServiceTransactionsBankMappingLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(ServiceTransactionsBankMappingLocalServiceImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalService#
     * createServiceBankMapping(long, long, long)
     */
    public ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = createServiceTransactionsBankMapping(
                CounterLocalServiceUtil.increment(ServiceTransactionsBankMapping.class.getName()));
        serviceTransactionsBankMapping.setBankInstanceIndex(bankInstancesIndex);
        serviceTransactionsBankMapping.setServiceTransactionIndex(serviceTransactionIndex);
        try
        {
            return refresh(serviceTransactionsBankMapping);
        }
        catch (Exception ex)
        {
            super.addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
            return refresh(serviceTransactionsBankMapping);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalService#
     * createServiceBankMapping(long, long, long)
     */
    public ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex) throws SystemException, PortalException
    {
        return serviceTransactionsBankMappingPersistence.findByBankInstanceIndex(bankInstancesIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalService#
     * getBankInstanceIndices(long)
     */
    public List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws SystemException
    {
        List<Long> bankInstanceIndices = new ArrayList<Long>();
        List<ServiceTransactionsBankMapping> serviceBankMappingList = this.serviceTransactionsBankMappingPersistence
                .findByServiceTransactionIndex(serviceTransactionIndex);
        for (ServiceTransactionsBankMapping serviceBankMapping : serviceBankMappingList)
        {
            bankInstanceIndices.add(serviceBankMapping.getBankInstanceIndex());
        }
        return bankInstanceIndices;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalService#refresh
     * (com.alepo.product.ase.model.ServiceTransactionsBankMapping)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public ServiceTransactionsBankMapping refresh(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
            throws SystemException, AlepoRollBackException
    {
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = (List) dynamicQuery(
                DynamicQueryFactoryUtil.forClass(ServiceTransactionsBankMapping.class)
                        .add(PropertyFactoryUtil.forName("serviceTransactionIndex").eq(serviceTransactionsBankMapping.getServiceTransactionIndex()))
                        .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(serviceTransactionsBankMapping.getBankInstanceIndex())));
        if (listOfServiceTransactionsBankMapping.size() == 1)
        {
            return listOfServiceTransactionsBankMapping.get(0);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ERROR_IN_REFRESHING_SERVICETRANSACTION_BANKINSTANCE_MAPPING);
        }
    }


    public List<ServiceTransactionsBankMapping> getAssoiceteServiceTransactions(long bankInstanceIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = getAssociatedServiceTransactions(bankInstanceIndex);
        if (listOfServiceTransactionsBankMapping.size() > 0)
        {
            return listOfServiceTransactionsBankMapping;
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_BANK_DOSE_NOT_BELONG_TO_ANY_SERVICE,
                    String.valueOf(bankInstanceIndex));
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex) throws SystemException
    {
        return (List) dynamicQuery(ServiceTransactionsBankMappingLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(bankInstanceIndex)));
    }


    public boolean isBankAssociateWithOneService(long bankInstanceIndex) throws SystemException, PortalException
    {
        List<Long> activeServiceIndex = new ArrayList<Long>();
        List<ServiceTransactionsBankMapping> listOfServiceTransactionsBankMapping = getAssociatedServiceTransactions(bankInstanceIndex);
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : listOfServiceTransactionsBankMapping)
        {
            ServicesTransactions serviceTransctions = ServicesTransactionsLocalServiceUtil
                    .getServicesTransactions(serviceTransactionsBankMapping.getServiceTransactionIndex());
            logger.trace("serviceTransctions :" + serviceTransctions);
            if (serviceTransctions.isActive())
            {
                activeServiceIndex.add(serviceTransactionsBankMapping.getServiceTransactionIndex());
            }
        }
        logger.debug("Active Services size : " + activeServiceIndex.size());
        if (activeServiceIndex.size() == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(long serviceTransactionIndex) throws SystemException, PortalException
    {
        return serviceTransactionsBankMappingPersistence.findByServiceTransactionIndex(serviceTransactionIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalService#
     * createServiceBankMapping(long, long, long)
     */
    public void createServiceBankMappingForMigration(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = createServiceTransactionsBankMapping(
                CounterLocalServiceUtil.increment(ServiceTransactionsBankMapping.class.getName()));
        serviceTransactionsBankMapping.setBankInstanceIndex(bankInstancesIndex);
        serviceTransactionsBankMapping.setServiceTransactionIndex(serviceTransactionIndex);
        super.addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }
}