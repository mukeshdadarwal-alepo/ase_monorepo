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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.ZoneRates;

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
 * The persistence utility for the zone rates service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.ZoneRatesPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRatesPersistence
 * @generated
 */
public class ZoneRatesUtil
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
    public static void clearCache(ZoneRates zoneRates)
    {
        getPersistence().clearCache(zoneRates);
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
    public static Map<Serializable, ZoneRates> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ZoneRates> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ZoneRates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ZoneRates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<ZoneRates> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ZoneRates update(ZoneRates zoneRates)
    {
        return getPersistence().update(zoneRates);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ZoneRates update(ZoneRates zoneRates, ServiceContext serviceContext)
    {
        return getPersistence().update(zoneRates, serviceContext);
    }


    /**
     * Returns all the zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rateses
     */
    public static List<ZoneRates> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of matching zone rateses
     */
    public static List<ZoneRates> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rateses
     */
    public static List<ZoneRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRates> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rateses
     */
    public static List<ZoneRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRates> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    public static ZoneRates findByCompanyId_First(long companyId, OrderByComparator<ZoneRates> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRatesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates, or <code>null</code> if a matching zone
     *         rates could not be found
     */
    public static ZoneRates fetchByCompanyId_First(long companyId, OrderByComparator<ZoneRates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    public static ZoneRates findByCompanyId_Last(long companyId, OrderByComparator<ZoneRates> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRatesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates, or <code>null</code> if a matching zone rates
     *         could not be found
     */
    public static ZoneRates fetchByCompanyId_Last(long companyId, OrderByComparator<ZoneRates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the zone rateses before and after the current zone rates in the ordered set
     * where companyId = &#63;.
     *
     * @param zoneRatesPK the primary key of the current zone rates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public static ZoneRates[] findByCompanyId_PrevAndNext(ZoneRatesPK zoneRatesPK, long companyId, OrderByComparator<ZoneRates> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRatesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(zoneRatesPK, companyId, orderByComparator);
    }


    /**
     * Removes all the zone rateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rateses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the zone rates in the entity cache if it is enabled.
     *
     * @param zoneRates the zone rates
     */
    public static void cacheResult(ZoneRates zoneRates)
    {
        getPersistence().cacheResult(zoneRates);
    }


    /**
     * Caches the zone rateses in the entity cache if it is enabled.
     *
     * @param zoneRateses the zone rateses
     */
    public static void cacheResult(List<ZoneRates> zoneRateses)
    {
        getPersistence().cacheResult(zoneRateses);
    }


    /**
     * Creates a new zone rates with the primary key. Does not add the zone rates to the
     * database.
     *
     * @param zoneRatesPK the primary key for the new zone rates
     * @return the new zone rates
     */
    public static ZoneRates create(ZoneRatesPK zoneRatesPK)
    {
        return getPersistence().create(zoneRatesPK);
    }


    /**
     * Removes the zone rates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates that was removed
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public static ZoneRates remove(ZoneRatesPK zoneRatesPK) throws com.alepo.se.crm.rc.exception.NoSuchZoneRatesException
    {
        return getPersistence().remove(zoneRatesPK);
    }


    public static ZoneRates updateImpl(ZoneRates zoneRates)
    {
        return getPersistence().updateImpl(zoneRates);
    }


    /**
     * Returns the zone rates with the primary key or throws a
     * <code>NoSuchZoneRatesException</code> if it could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public static ZoneRates findByPrimaryKey(ZoneRatesPK zoneRatesPK) throws com.alepo.se.crm.rc.exception.NoSuchZoneRatesException
    {
        return getPersistence().findByPrimaryKey(zoneRatesPK);
    }


    /**
     * Returns the zone rates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates, or <code>null</code> if a zone rates with the primary key
     *         could not be found
     */
    public static ZoneRates fetchByPrimaryKey(ZoneRatesPK zoneRatesPK)
    {
        return getPersistence().fetchByPrimaryKey(zoneRatesPK);
    }


    /**
     * Returns all the zone rateses.
     *
     * @return the zone rateses
     */
    public static List<ZoneRates> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of zone rateses
     */
    public static List<ZoneRates> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rateses
     */
    public static List<ZoneRates> findAll(int start, int end, OrderByComparator<ZoneRates> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rateses
     */
    public static List<ZoneRates> findAll(int start, int end, OrderByComparator<ZoneRates> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the zone rateses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of zone rateses.
     *
     * @return the number of zone rateses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static ZoneRatesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ZoneRatesPersistence, ZoneRatesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ZoneRatesPersistence.class);
        ServiceTracker<ZoneRatesPersistence, ZoneRatesPersistence> serviceTracker = new ServiceTracker<ZoneRatesPersistence, ZoneRatesPersistence>(
                bundle.getBundleContext(), ZoneRatesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}