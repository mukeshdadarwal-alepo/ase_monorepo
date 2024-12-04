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

import com.alepo.se.crm.rc.model.CUGMembers;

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
 * The persistence utility for the cug members service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.CUGMembersPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUGMembersPersistence
 * @generated
 */
public class CUGMembersUtil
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
    public static void clearCache(CUGMembers cugMembers)
    {
        getPersistence().clearCache(cugMembers);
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
    public static Map<Serializable, CUGMembers> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CUGMembers> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CUGMembers> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CUGMembers> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CUGMembers> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CUGMembers update(CUGMembers cugMembers)
    {
        return getPersistence().update(cugMembers);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CUGMembers update(CUGMembers cugMembers, ServiceContext serviceContext)
    {
        return getPersistence().update(cugMembers, serviceContext);
    }


    /**
     * Returns all the cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cug memberses
     */
    public static List<CUGMembers> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of matching cug memberses
     */
    public static List<CUGMembers> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cug memberses
     */
    public static List<CUGMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<CUGMembers> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cug memberses
     */
    public static List<CUGMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<CUGMembers> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    public static CUGMembers findByCompanyId_First(long companyId, OrderByComparator<CUGMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchCUGMembersException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    public static CUGMembers fetchByCompanyId_First(long companyId, OrderByComparator<CUGMembers> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    public static CUGMembers findByCompanyId_Last(long companyId, OrderByComparator<CUGMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchCUGMembersException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    public static CUGMembers fetchByCompanyId_Last(long companyId, OrderByComparator<CUGMembers> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the cug memberses before and after the current cug members in the ordered
     * set where companyId = &#63;.
     *
     * @param cugMembersPK the primary key of the current cug members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public static CUGMembers[] findByCompanyId_PrevAndNext(CUGMembersPK cugMembersPK, long companyId, OrderByComparator<CUGMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchCUGMembersException
    {
        return getPersistence().findByCompanyId_PrevAndNext(cugMembersPK, companyId, orderByComparator);
    }


    /**
     * Removes all the cug memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cug memberses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the cug members in the entity cache if it is enabled.
     *
     * @param cugMembers the cug members
     */
    public static void cacheResult(CUGMembers cugMembers)
    {
        getPersistence().cacheResult(cugMembers);
    }


    /**
     * Caches the cug memberses in the entity cache if it is enabled.
     *
     * @param cugMemberses the cug memberses
     */
    public static void cacheResult(List<CUGMembers> cugMemberses)
    {
        getPersistence().cacheResult(cugMemberses);
    }


    /**
     * Creates a new cug members with the primary key. Does not add the cug members to the
     * database.
     *
     * @param cugMembersPK the primary key for the new cug members
     * @return the new cug members
     */
    public static CUGMembers create(CUGMembersPK cugMembersPK)
    {
        return getPersistence().create(cugMembersPK);
    }


    /**
     * Removes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members that was removed
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public static CUGMembers remove(CUGMembersPK cugMembersPK) throws com.alepo.se.crm.rc.exception.NoSuchCUGMembersException
    {
        return getPersistence().remove(cugMembersPK);
    }


    public static CUGMembers updateImpl(CUGMembers cugMembers)
    {
        return getPersistence().updateImpl(cugMembers);
    }


    /**
     * Returns the cug members with the primary key or throws a
     * <code>NoSuchCUGMembersException</code> if it could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public static CUGMembers findByPrimaryKey(CUGMembersPK cugMembersPK) throws com.alepo.se.crm.rc.exception.NoSuchCUGMembersException
    {
        return getPersistence().findByPrimaryKey(cugMembersPK);
    }


    /**
     * Returns the cug members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members, or <code>null</code> if a cug members with the primary key
     *         could not be found
     */
    public static CUGMembers fetchByPrimaryKey(CUGMembersPK cugMembersPK)
    {
        return getPersistence().fetchByPrimaryKey(cugMembersPK);
    }


    /**
     * Returns all the cug memberses.
     *
     * @return the cug memberses
     */
    public static List<CUGMembers> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of cug memberses
     */
    public static List<CUGMembers> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cug memberses
     */
    public static List<CUGMembers> findAll(int start, int end, OrderByComparator<CUGMembers> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cug memberses
     */
    public static List<CUGMembers> findAll(int start, int end, OrderByComparator<CUGMembers> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the cug memberses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of cug memberses.
     *
     * @return the number of cug memberses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static CUGMembersPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CUGMembersPersistence, CUGMembersPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CUGMembersPersistence.class);
        ServiceTracker<CUGMembersPersistence, CUGMembersPersistence> serviceTracker = new ServiceTracker<CUGMembersPersistence, CUGMembersPersistence>(
                bundle.getBundleContext(), CUGMembersPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}