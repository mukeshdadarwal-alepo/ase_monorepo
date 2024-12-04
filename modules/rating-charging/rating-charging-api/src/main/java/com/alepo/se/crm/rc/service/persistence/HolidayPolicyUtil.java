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

import com.alepo.se.crm.rc.model.HolidayPolicy;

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
 * The persistence utility for the holiday policy service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.HolidayPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HolidayPolicyPersistence
 * @generated
 */
public class HolidayPolicyUtil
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
    public static void clearCache(HolidayPolicy holidayPolicy)
    {
        getPersistence().clearCache(holidayPolicy);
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
    public static Map<Serializable, HolidayPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<HolidayPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<HolidayPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<HolidayPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static HolidayPolicy update(HolidayPolicy holidayPolicy)
    {
        return getPersistence().update(holidayPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static HolidayPolicy update(HolidayPolicy holidayPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(holidayPolicy, serviceContext);
    }


    /**
     * Returns all the holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching holiday policies
     */
    public static List<HolidayPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of matching holiday policies
     */
    public static List<HolidayPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching holiday policies
     */
    public static List<HolidayPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching holiday policies
     */
    public static List<HolidayPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<HolidayPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    public static HolidayPolicy findByCompanyId_First(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    public static HolidayPolicy fetchByCompanyId_First(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    public static HolidayPolicy findByCompanyId_Last(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    public static HolidayPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the holiday policies before and after the current holiday policy in the
     * ordered set where companyId = &#63;.
     *
     * @param holidayPolicyIndex the primary key of the current holiday policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public static HolidayPolicy[] findByCompanyId_PrevAndNext(long holidayPolicyIndex, long companyId,
            OrderByComparator<HolidayPolicy> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(holidayPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the holiday policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching holiday policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the holiday policy in the entity cache if it is enabled.
     *
     * @param holidayPolicy the holiday policy
     */
    public static void cacheResult(HolidayPolicy holidayPolicy)
    {
        getPersistence().cacheResult(holidayPolicy);
    }


    /**
     * Caches the holiday policies in the entity cache if it is enabled.
     *
     * @param holidayPolicies the holiday policies
     */
    public static void cacheResult(List<HolidayPolicy> holidayPolicies)
    {
        getPersistence().cacheResult(holidayPolicies);
    }


    /**
     * Creates a new holiday policy with the primary key. Does not add the holiday policy
     * to the database.
     *
     * @param holidayPolicyIndex the primary key for the new holiday policy
     * @return the new holiday policy
     */
    public static HolidayPolicy create(long holidayPolicyIndex)
    {
        return getPersistence().create(holidayPolicyIndex);
    }


    /**
     * Removes the holiday policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy that was removed
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public static HolidayPolicy remove(long holidayPolicyIndex) throws com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException
    {
        return getPersistence().remove(holidayPolicyIndex);
    }


    public static HolidayPolicy updateImpl(HolidayPolicy holidayPolicy)
    {
        return getPersistence().updateImpl(holidayPolicy);
    }


    /**
     * Returns the holiday policy with the primary key or throws a
     * <code>NoSuchHolidayPolicyException</code> if it could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public static HolidayPolicy findByPrimaryKey(long holidayPolicyIndex) throws com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException
    {
        return getPersistence().findByPrimaryKey(holidayPolicyIndex);
    }


    /**
     * Returns the holiday policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy, or <code>null</code> if a holiday policy with the
     *         primary key could not be found
     */
    public static HolidayPolicy fetchByPrimaryKey(long holidayPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(holidayPolicyIndex);
    }


    /**
     * Returns all the holiday policies.
     *
     * @return the holiday policies
     */
    public static List<HolidayPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of holiday policies
     */
    public static List<HolidayPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of holiday policies
     */
    public static List<HolidayPolicy> findAll(int start, int end, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of holiday policies
     */
    public static List<HolidayPolicy> findAll(int start, int end, OrderByComparator<HolidayPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the holiday policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of holiday policies.
     *
     * @return the number of holiday policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static HolidayPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<HolidayPolicyPersistence, HolidayPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(HolidayPolicyPersistence.class);
        ServiceTracker<HolidayPolicyPersistence, HolidayPolicyPersistence> serviceTracker = new ServiceTracker<HolidayPolicyPersistence, HolidayPolicyPersistence>(
                bundle.getBundleContext(), HolidayPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}