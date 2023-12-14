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
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServicesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the services local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServicesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Services", service = AopService.class)
public class ServicesLocalServiceImpl extends ServicesLocalServiceBaseImpl
{

    private static Map<String, Services> allServiceMap = new ConcurrentHashMap<String, Services>();
    private static final Log logger = LogFactoryUtil.getLog(ServicesLocalServiceImpl.class);


    /**
     * Returns the service object.
     * 
     * @param serviceName the service name
     * @return services Object
     * @throws SystemException the system exception
     */
    public Services getServices(String serviceName) throws SystemException, NoSuchServicesException
    {
        if (allServiceMap.isEmpty() || !allServiceMap.containsKey(serviceName))
        {
            synchronized (allServiceMap)
            {
                allServiceMap.put(serviceName, servicesPersistence.findByServiceName(serviceName));
            }
        }
        return allServiceMap.get(serviceName);
    }


    /**
     * Returns the true when subscription type found.
     * 
     * @param serviceName the service name
     * @return services Object
     * @throws SystemException the system exception
     */
    public boolean isSubscriptionTypePresent(long serviceIndex, String subscriptionType) throws SystemException, NoSuchServicesException
    {
        try
        {
            if (servicesPersistence.findBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex) == null)
            {
                return false;
            }
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    /**
     * Returns the true when subscription type found.
     * 
     * @param serviceName the service name
     * @return services Object
     * @throws SystemException the system exception
     */
    public List<Services> getServicesBySubscriptionType(String subscriptionType) throws SystemException, NoSuchServicesException
    {
        List<Services> servicesList = Collections.emptyList();
        try
        {
            servicesList = servicesPersistence.findBySubscriptionType(subscriptionType);
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found for service!");
        }
        return servicesList;
    }


    /*
     * Deletes the services.
     * 
     * @see com.alepo.product.ase.service.base.ServicesLocalServiceBaseImpl#
     * deleteServices( com.alepo.product.ase.model.Services)
     */
    public Services deleteServices(Services service) throws PortalException, SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("services", service.getServiceName(), service);
        Services deleteServices = super.deleteServices(service);
        TagsAndTokensLocalServiceUtil.deleteTags(Services.class, service.getServiceIndex());
        clearCache();
        return deleteServices;
    }


    @Override
    public Services addServices(Services services) throws SystemException
    {
        clearCache();
        return super.addServices(services);
    }


    @Override
    public Services updateServices(Services services) throws SystemException
    {
        clearCache();
        return super.updateServices(services);
    }


    public void clearCache()
    {
        logger.debug("Clearing Service cache...");
        synchronized (allServiceMap)
        {
            allServiceMap.clear();
        }
    }
}