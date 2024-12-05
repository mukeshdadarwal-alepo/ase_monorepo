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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.model.SystemUserExtended;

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
 * The persistence utility for the system user extended service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.SystemUserExtendedPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedPersistence
 * @generated
 */
public class SystemUserExtendedUtil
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
    public static void clearCache(SystemUserExtended systemUserExtended)
    {
        getPersistence().clearCache(systemUserExtended);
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
    public static Map<Serializable, SystemUserExtended> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SystemUserExtended> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SystemUserExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SystemUserExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SystemUserExtended update(SystemUserExtended systemUserExtended)
    {
        return getPersistence().update(systemUserExtended);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SystemUserExtended update(SystemUserExtended systemUserExtended, ServiceContext serviceContext)
    {
        return getPersistence().update(systemUserExtended, serviceContext);
    }


    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public static SystemUserExtended findByDeviceToken(String deviceToken, long companyId)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByDeviceToken(deviceToken, companyId);
    }


    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByDeviceToken(String deviceToken, long companyId)
    {
        return getPersistence().fetchByDeviceToken(deviceToken, companyId);
    }


    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByDeviceToken(String deviceToken, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByDeviceToken(deviceToken, companyId, useFinderCache);
    }


    /**
     * Removes the system user extended where deviceToken = &#63; and companyId = &#63;
     * from the database.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the system user extended that was removed
     */
    public static SystemUserExtended removeByDeviceToken(String deviceToken, long companyId)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().removeByDeviceToken(deviceToken, companyId);
    }


    /**
     * Returns the number of system user extendeds where deviceToken = &#63; and companyId
     * = &#63;.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public static int countByDeviceToken(String deviceToken, long companyId)
    {
        return getPersistence().countByDeviceToken(deviceToken, companyId);
    }


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public static SystemUserExtended findByMobileNumber(Long mobile, long companyId)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByMobileNumber(mobile, companyId);
    }


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByMobileNumber(Long mobile, long companyId)
    {
        return getPersistence().fetchByMobileNumber(mobile, companyId);
    }


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByMobileNumber(Long mobile, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByMobileNumber(mobile, companyId, useFinderCache);
    }


    /**
     * Removes the system user extended where mobile = &#63; and companyId = &#63; from
     * the database.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the system user extended that was removed
     */
    public static SystemUserExtended removeByMobileNumber(Long mobile, long companyId)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().removeByMobileNumber(mobile, companyId);
    }


    /**
     * Returns the number of system user extendeds where mobile = &#63; and companyId =
     * &#63;.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public static int countByMobileNumber(Long mobile, long companyId)
    {
        return getPersistence().countByMobileNumber(mobile, companyId);
    }


    /**
     * Returns all the system user extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system user extendeds
     */
    public static List<SystemUserExtended> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of matching system user extendeds
     */
    public static List<SystemUserExtended> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system user extendeds
     */
    public static List<SystemUserExtended> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system user extendeds
     */
    public static List<SystemUserExtended> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SystemUserExtended> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public static SystemUserExtended findByCompanyId_First(long companyId, OrderByComparator<SystemUserExtended> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByCompanyId_First(long companyId, OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public static SystemUserExtended findByCompanyId_Last(long companyId, OrderByComparator<SystemUserExtended> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public static SystemUserExtended fetchByCompanyId_Last(long companyId, OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the system user extendeds before and after the current system user extended
     * in the ordered set where companyId = &#63;.
     *
     * @param userId the primary key of the current system user extended
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public static SystemUserExtended[] findByCompanyId_PrevAndNext(long userId, long companyId,
            OrderByComparator<SystemUserExtended> orderByComparator) throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userId, companyId, orderByComparator);
    }


    /**
     * Removes all the system user extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of system user extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the system user extended in the entity cache if it is enabled.
     *
     * @param systemUserExtended the system user extended
     */
    public static void cacheResult(SystemUserExtended systemUserExtended)
    {
        getPersistence().cacheResult(systemUserExtended);
    }


    /**
     * Caches the system user extendeds in the entity cache if it is enabled.
     *
     * @param systemUserExtendeds the system user extendeds
     */
    public static void cacheResult(List<SystemUserExtended> systemUserExtendeds)
    {
        getPersistence().cacheResult(systemUserExtendeds);
    }


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    public static SystemUserExtended create(long userId)
    {
        return getPersistence().create(userId);
    }


    /**
     * Removes the system user extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended that was removed
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public static SystemUserExtended remove(long userId) throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().remove(userId);
    }


    public static SystemUserExtended updateImpl(SystemUserExtended systemUserExtended)
    {
        return getPersistence().updateImpl(systemUserExtended);
    }


    /**
     * Returns the system user extended with the primary key or throws a
     * <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public static SystemUserExtended findByPrimaryKey(long userId) throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException
    {
        return getPersistence().findByPrimaryKey(userId);
    }


    /**
     * Returns the system user extended with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended, or <code>null</code> if a system user extended
     *         with the primary key could not be found
     */
    public static SystemUserExtended fetchByPrimaryKey(long userId)
    {
        return getPersistence().fetchByPrimaryKey(userId);
    }


    /**
     * Returns all the system user extendeds.
     *
     * @return the system user extendeds
     */
    public static List<SystemUserExtended> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of system user extendeds
     */
    public static List<SystemUserExtended> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system user extendeds
     */
    public static List<SystemUserExtended> findAll(int start, int end, OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system user extendeds
     */
    public static List<SystemUserExtended> findAll(int start, int end, OrderByComparator<SystemUserExtended> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the system user extendeds from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SystemUserExtendedPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SystemUserExtendedPersistence, SystemUserExtendedPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SystemUserExtendedPersistence.class);
        ServiceTracker<SystemUserExtendedPersistence, SystemUserExtendedPersistence> serviceTracker = new ServiceTracker<SystemUserExtendedPersistence, SystemUserExtendedPersistence>(
                bundle.getBundleContext(), SystemUserExtendedPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}