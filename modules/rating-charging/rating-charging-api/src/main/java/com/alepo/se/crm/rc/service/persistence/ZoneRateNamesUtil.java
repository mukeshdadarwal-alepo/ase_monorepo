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

import com.alepo.se.crm.rc.model.ZoneRateNames;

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
 * The persistence utility for the zone rate names service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.ZoneRateNamesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNamesPersistence
 * @generated
 */
public class ZoneRateNamesUtil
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
    public static void clearCache(ZoneRateNames zoneRateNames)
    {
        getPersistence().clearCache(zoneRateNames);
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
    public static Map<Serializable, ZoneRateNames> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ZoneRateNames> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ZoneRateNames> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ZoneRateNames> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ZoneRateNames update(ZoneRateNames zoneRateNames)
    {
        return getPersistence().update(zoneRateNames);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ZoneRateNames update(ZoneRateNames zoneRateNames, ServiceContext serviceContext)
    {
        return getPersistence().update(zoneRateNames, serviceContext);
    }


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public static ZoneRateNames findByZoneRateName(String zoneRateName, long companyId)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().findByZoneRateName(zoneRateName, companyId);
    }


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    public static ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId)
    {
        return getPersistence().fetchByZoneRateName(zoneRateName, companyId);
    }


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    public static ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByZoneRateName(zoneRateName, companyId, useFinderCache);
    }


    /**
     * Removes the zone rate names where zoneRateName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the zone rate names that was removed
     */
    public static ZoneRateNames removeByZoneRateName(String zoneRateName, long companyId)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().removeByZoneRateName(zoneRateName, companyId);
    }


    /**
     * Returns the number of zone rate nameses where zoneRateName = &#63; and companyId =
     * &#63;.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
     */
    public static int countByZoneRateName(String zoneRateName, long companyId)
    {
        return getPersistence().countByZoneRateName(zoneRateName, companyId);
    }


    /**
     * Returns all the zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rate nameses
     */
    public static List<ZoneRateNames> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of matching zone rate nameses
     */
    public static List<ZoneRateNames> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rate nameses
     */
    public static List<ZoneRateNames> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rate nameses
     */
    public static List<ZoneRateNames> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRateNames> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public static ZoneRateNames findByCompanyId_First(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    public static ZoneRateNames fetchByCompanyId_First(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public static ZoneRateNames findByCompanyId_Last(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    public static ZoneRateNames fetchByCompanyId_Last(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the zone rate nameses before and after the current zone rate names in the
     * ordered set where companyId = &#63;.
     *
     * @param zoneRateID the primary key of the current zone rate names
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public static ZoneRateNames[] findByCompanyId_PrevAndNext(long zoneRateID, long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(zoneRateID, companyId, orderByComparator);
    }


    /**
     * Removes all the zone rate nameses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the zone rate names in the entity cache if it is enabled.
     *
     * @param zoneRateNames the zone rate names
     */
    public static void cacheResult(ZoneRateNames zoneRateNames)
    {
        getPersistence().cacheResult(zoneRateNames);
    }


    /**
     * Caches the zone rate nameses in the entity cache if it is enabled.
     *
     * @param zoneRateNameses the zone rate nameses
     */
    public static void cacheResult(List<ZoneRateNames> zoneRateNameses)
    {
        getPersistence().cacheResult(zoneRateNameses);
    }


    /**
     * Creates a new zone rate names with the primary key. Does not add the zone rate
     * names to the database.
     *
     * @param zoneRateID the primary key for the new zone rate names
     * @return the new zone rate names
     */
    public static ZoneRateNames create(long zoneRateID)
    {
        return getPersistence().create(zoneRateID);
    }


    /**
     * Removes the zone rate names with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names that was removed
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public static ZoneRateNames remove(long zoneRateID) throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().remove(zoneRateID);
    }


    public static ZoneRateNames updateImpl(ZoneRateNames zoneRateNames)
    {
        return getPersistence().updateImpl(zoneRateNames);
    }


    /**
     * Returns the zone rate names with the primary key or throws a
     * <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public static ZoneRateNames findByPrimaryKey(long zoneRateID) throws com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException
    {
        return getPersistence().findByPrimaryKey(zoneRateID);
    }


    /**
     * Returns the zone rate names with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names, or <code>null</code> if a zone rate names with the
     *         primary key could not be found
     */
    public static ZoneRateNames fetchByPrimaryKey(long zoneRateID)
    {
        return getPersistence().fetchByPrimaryKey(zoneRateID);
    }


    /**
     * Returns all the zone rate nameses.
     *
     * @return the zone rate nameses
     */
    public static List<ZoneRateNames> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of zone rate nameses
     */
    public static List<ZoneRateNames> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rate nameses
     */
    public static List<ZoneRateNames> findAll(int start, int end, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rate nameses
     */
    public static List<ZoneRateNames> findAll(int start, int end, OrderByComparator<ZoneRateNames> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the zone rate nameses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of zone rate nameses.
     *
     * @return the number of zone rate nameses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ZoneRateNamesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ZoneRateNamesPersistence, ZoneRateNamesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ZoneRateNamesPersistence.class);
        ServiceTracker<ZoneRateNamesPersistence, ZoneRateNamesPersistence> serviceTracker = new ServiceTracker<ZoneRateNamesPersistence, ZoneRateNamesPersistence>(
                bundle.getBundleContext(), ZoneRateNamesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}