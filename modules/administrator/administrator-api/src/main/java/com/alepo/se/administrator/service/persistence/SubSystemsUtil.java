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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.SubSystems;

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
 * The persistence utility for the sub systems service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.SubSystemsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubSystemsPersistence
 * @generated
 */
public class SubSystemsUtil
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
    public static void clearCache(SubSystems subSystems)
    {
        getPersistence().clearCache(subSystems);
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
    public static Map<Serializable, SubSystems> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubSystems> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubSystems> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubSystems> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubSystems> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubSystems update(SubSystems subSystems)
    {
        return getPersistence().update(subSystems);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubSystems update(SubSystems subSystems, ServiceContext serviceContext)
    {
        return getPersistence().update(subSystems, serviceContext);
    }


    /**
     * Returns the sub systems where subSystemId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubSystemsException</code> if it could not be found.
     *
     * @param subSystemId the sub system ID
     * @param companyId the company ID
     * @return the matching sub systems
     * @throws NoSuchSubSystemsException if a matching sub systems could not be found
     */
    public static SubSystems findBySubSystemId(String subSystemId, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().findBySubSystemId(subSystemId, companyId);
    }


    /**
     * Returns the sub systems where subSystemId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subSystemId the sub system ID
     * @param companyId the company ID
     * @return the matching sub systems, or <code>null</code> if a matching sub systems
     *         could not be found
     */
    public static SubSystems fetchBySubSystemId(String subSystemId, long companyId)
    {
        return getPersistence().fetchBySubSystemId(subSystemId, companyId);
    }


    /**
     * Returns the sub systems where subSystemId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subSystemId the sub system ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sub systems, or <code>null</code> if a matching sub systems
     *         could not be found
     */
    public static SubSystems fetchBySubSystemId(String subSystemId, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubSystemId(subSystemId, companyId, useFinderCache);
    }


    /**
     * Removes the sub systems where subSystemId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subSystemId the sub system ID
     * @param companyId the company ID
     * @return the sub systems that was removed
     */
    public static SubSystems removeBySubSystemId(String subSystemId, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().removeBySubSystemId(subSystemId, companyId);
    }


    /**
     * Returns the number of sub systemses where subSystemId = &#63; and companyId =
     * &#63;.
     *
     * @param subSystemId the sub system ID
     * @param companyId the company ID
     * @return the number of matching sub systemses
     */
    public static int countBySubSystemId(String subSystemId, long companyId)
    {
        return getPersistence().countBySubSystemId(subSystemId, companyId);
    }


    /**
     * Returns all the sub systemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sub systemses
     */
    public static List<SubSystems> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the sub systemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @return the range of matching sub systemses
     */
    public static List<SubSystems> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the sub systemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sub systemses
     */
    public static List<SubSystems> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubSystems> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sub systemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sub systemses
     */
    public static List<SubSystems> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubSystems> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first sub systems in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sub systems
     * @throws NoSuchSubSystemsException if a matching sub systems could not be found
     */
    public static SubSystems findByCompanyId_First(long companyId, OrderByComparator<SubSystems> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first sub systems in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sub systems, or <code>null</code> if a matching sub
     *         systems could not be found
     */
    public static SubSystems fetchByCompanyId_First(long companyId, OrderByComparator<SubSystems> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last sub systems in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sub systems
     * @throws NoSuchSubSystemsException if a matching sub systems could not be found
     */
    public static SubSystems findByCompanyId_Last(long companyId, OrderByComparator<SubSystems> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last sub systems in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sub systems, or <code>null</code> if a matching sub
     *         systems could not be found
     */
    public static SubSystems fetchByCompanyId_Last(long companyId, OrderByComparator<SubSystems> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the sub systemses before and after the current sub systems in the ordered
     * set where companyId = &#63;.
     *
     * @param subSystemIndex the primary key of the current sub systems
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sub systems
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    public static SubSystems[] findByCompanyId_PrevAndNext(long subSystemIndex, long companyId, OrderByComparator<SubSystems> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(subSystemIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the sub systemses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of sub systemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sub systemses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the sub systems in the entity cache if it is enabled.
     *
     * @param subSystems the sub systems
     */
    public static void cacheResult(SubSystems subSystems)
    {
        getPersistence().cacheResult(subSystems);
    }


    /**
     * Caches the sub systemses in the entity cache if it is enabled.
     *
     * @param subSystemses the sub systemses
     */
    public static void cacheResult(List<SubSystems> subSystemses)
    {
        getPersistence().cacheResult(subSystemses);
    }


    /**
     * Creates a new sub systems with the primary key. Does not add the sub systems to the
     * database.
     *
     * @param subSystemIndex the primary key for the new sub systems
     * @return the new sub systems
     */
    public static SubSystems create(long subSystemIndex)
    {
        return getPersistence().create(subSystemIndex);
    }


    /**
     * Removes the sub systems with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems that was removed
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    public static SubSystems remove(long subSystemIndex) throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().remove(subSystemIndex);
    }


    public static SubSystems updateImpl(SubSystems subSystems)
    {
        return getPersistence().updateImpl(subSystems);
    }


    /**
     * Returns the sub systems with the primary key or throws a
     * <code>NoSuchSubSystemsException</code> if it could not be found.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    public static SubSystems findByPrimaryKey(long subSystemIndex) throws com.alepo.se.administrator.exception.NoSuchSubSystemsException
    {
        return getPersistence().findByPrimaryKey(subSystemIndex);
    }


    /**
     * Returns the sub systems with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems, or <code>null</code> if a sub systems with the primary key
     *         could not be found
     */
    public static SubSystems fetchByPrimaryKey(long subSystemIndex)
    {
        return getPersistence().fetchByPrimaryKey(subSystemIndex);
    }


    /**
     * Returns all the sub systemses.
     *
     * @return the sub systemses
     */
    public static List<SubSystems> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @return the range of sub systemses
     */
    public static List<SubSystems> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sub systemses
     */
    public static List<SubSystems> findAll(int start, int end, OrderByComparator<SubSystems> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sub systemses
     */
    public static List<SubSystems> findAll(int start, int end, OrderByComparator<SubSystems> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the sub systemses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of sub systemses.
     *
     * @return the number of sub systemses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubSystemsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubSystemsPersistence, SubSystemsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubSystemsPersistence.class);
        ServiceTracker<SubSystemsPersistence, SubSystemsPersistence> serviceTracker = new ServiceTracker<SubSystemsPersistence, SubSystemsPersistence>(
                bundle.getBundleContext(), SubSystemsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}