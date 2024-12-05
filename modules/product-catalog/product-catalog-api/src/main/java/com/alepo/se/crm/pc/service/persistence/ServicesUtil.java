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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.Services;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the services service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServicesPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesPersistence
 * @generated
 */
public class ServicesUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(Services services)
    {
        getPersistence().clearCache(services);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, Services> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Services> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Services> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Services> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Services update(Services services)
    {
        return getPersistence().update(services);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Services update(Services services, ServiceContext serviceContext)
    {
        return getPersistence().update(services, serviceContext);
    }


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findByServiceName(String serviceName, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findByServiceName(serviceName, companyId);
    }


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public static Services fetchByServiceName(String serviceName, long companyId)
    {
        return getPersistence().fetchByServiceName(serviceName, companyId);
    }


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public static Services fetchByServiceName(String serviceName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByServiceName(serviceName, companyId, useFinderCache);
    }


    /**
     * Removes the services where serviceName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the services that was removed
     */
    public static Services removeByServiceName(String serviceName, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().removeByServiceName(serviceName, companyId);
    }


    /**
     * Returns the number of serviceses where serviceName = &#63; and companyId = &#63;.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public static int countByServiceName(String serviceName, long companyId)
    {
        return getPersistence().countByServiceName(serviceName, companyId);
    }


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or throws a <code>NoSuchServicesException</code> if it could not
     * be found.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
    }


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public static Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
    {
        return getPersistence().fetchBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
    }


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public static Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId, useFinderCache);
    }


    /**
     * Removes the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the services that was removed
     */
    public static Services removeBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().removeBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
    }


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public static int countBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
    {
        return getPersistence().countBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
    }


    /**
     * Returns all the serviceses where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching serviceses
     */
    public static List<Services> findBySubscriptionType(String subscriptionType, long companyId)
    {
        return getPersistence().findBySubscriptionType(subscriptionType, companyId);
    }


    /**
     * Returns a range of all the serviceses where subscriptionType = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    public static List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriptionType(subscriptionType, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    public static List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().findBySubscriptionType(subscriptionType, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    public static List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            OrderByComparator<Services> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionType(subscriptionType, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findBySubscriptionType_First(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findBySubscriptionType_First(subscriptionType, companyId, orderByComparator);
    }


    /**
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public static Services fetchBySubscriptionType_First(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionType_First(subscriptionType, companyId, orderByComparator);
    }


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findBySubscriptionType_Last(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findBySubscriptionType_Last(subscriptionType, companyId, orderByComparator);
    }


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public static Services fetchBySubscriptionType_Last(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionType_Last(subscriptionType, companyId, orderByComparator);
    }


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public static Services[] findBySubscriptionType_PrevAndNext(long serviceIndex, String subscriptionType, long companyId,
            OrderByComparator<Services> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findBySubscriptionType_PrevAndNext(serviceIndex, subscriptionType, companyId, orderByComparator);
    }


    /**
     * Removes all the serviceses where subscriptionType = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    public static void removeBySubscriptionType(String subscriptionType, long companyId)
    {
        getPersistence().removeBySubscriptionType(subscriptionType, companyId);
    }


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and companyId =
     * &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public static int countBySubscriptionType(String subscriptionType, long companyId)
    {
        return getPersistence().countBySubscriptionType(subscriptionType, companyId);
    }


    /**
     * Returns all the serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching serviceses
     */
    public static List<Services> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    public static List<Services> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    public static List<Services> findByCompanyId(long companyId, int start, int end, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    public static List<Services> findByCompanyId(long companyId, int start, int end, OrderByComparator<Services> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findByCompanyId_First(long companyId, OrderByComparator<Services> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public static Services fetchByCompanyId_First(long companyId, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public static Services findByCompanyId_Last(long companyId, OrderByComparator<Services> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public static Services fetchByCompanyId_Last(long companyId, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public static Services[] findByCompanyId_PrevAndNext(long serviceIndex, long companyId, OrderByComparator<Services> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the serviceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the services in the entity cache if it is enabled.
     *
     * @param services the services
     */
    public static void cacheResult(Services services)
    {
        getPersistence().cacheResult(services);
    }


    /**
     * Caches the serviceses in the entity cache if it is enabled.
     *
     * @param serviceses the serviceses
     */
    public static void cacheResult(List<Services> serviceses)
    {
        getPersistence().cacheResult(serviceses);
    }


    /**
     * Creates a new services with the primary key. Does not add the services to the
     * database.
     *
     * @param serviceIndex the primary key for the new services
     * @return the new services
     */
    public static Services create(long serviceIndex)
    {
        return getPersistence().create(serviceIndex);
    }


    /**
     * Removes the services with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param serviceIndex the primary key of the services
     * @return the services that was removed
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public static Services remove(long serviceIndex) throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().remove(serviceIndex);
    }


    public static Services updateImpl(Services services)
    {
        return getPersistence().updateImpl(services);
    }


    /**
     * Returns the services with the primary key or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public static Services findByPrimaryKey(long serviceIndex) throws com.alepo.se.crm.pc.exception.NoSuchServicesException
    {
        return getPersistence().findByPrimaryKey(serviceIndex);
    }


    /**
     * Returns the services with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services, or <code>null</code> if a services with the primary key could
     *         not be found
     */
    public static Services fetchByPrimaryKey(long serviceIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceIndex);
    }


    /**
     * Returns all the serviceses.
     *
     * @return the serviceses
     */
    public static List<Services> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of serviceses
     */
    public static List<Services> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of serviceses
     */
    public static List<Services> findAll(int start, int end, OrderByComparator<Services> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of serviceses
     */
    public static List<Services> findAll(int start, int end, OrderByComparator<Services> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the serviceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of serviceses.
     *
     * @return the number of serviceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServicesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServicesPersistence, ServicesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServicesPersistence.class);
        ServiceTracker<ServicesPersistence, ServicesPersistence> serviceTracker = new ServiceTracker<ServicesPersistence, ServicesPersistence>(
                bundle.getBundleContext(), ServicesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}