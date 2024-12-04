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

import com.alepo.se.crm.rc.model.PLPMembers;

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
 * The persistence utility for the plp members service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.PLPMembersPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PLPMembersPersistence
 * @generated
 */
public class PLPMembersUtil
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
    public static void clearCache(PLPMembers plpMembers)
    {
        getPersistence().clearCache(plpMembers);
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
    public static Map<Serializable, PLPMembers> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PLPMembers> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PLPMembers> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PLPMembers> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PLPMembers> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PLPMembers update(PLPMembers plpMembers)
    {
        return getPersistence().update(plpMembers);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PLPMembers update(PLPMembers plpMembers, ServiceContext serviceContext)
    {
        return getPersistence().update(plpMembers, serviceContext);
    }


    /**
     * Returns all the plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plp memberses
     */
    public static List<PLPMembers> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of matching plp memberses
     */
    public static List<PLPMembers> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plp memberses
     */
    public static List<PLPMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<PLPMembers> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plp memberses
     */
    public static List<PLPMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<PLPMembers> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    public static PLPMembers findByCompanyId_First(long companyId, OrderByComparator<PLPMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchPLPMembersException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    public static PLPMembers fetchByCompanyId_First(long companyId, OrderByComparator<PLPMembers> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    public static PLPMembers findByCompanyId_Last(long companyId, OrderByComparator<PLPMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchPLPMembersException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    public static PLPMembers fetchByCompanyId_Last(long companyId, OrderByComparator<PLPMembers> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the plp memberses before and after the current plp members in the ordered
     * set where companyId = &#63;.
     *
     * @param plpMembersPK the primary key of the current plp members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public static PLPMembers[] findByCompanyId_PrevAndNext(PLPMembersPK plpMembersPK, long companyId, OrderByComparator<PLPMembers> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchPLPMembersException
    {
        return getPersistence().findByCompanyId_PrevAndNext(plpMembersPK, companyId, orderByComparator);
    }


    /**
     * Removes all the plp memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plp memberses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the plp members in the entity cache if it is enabled.
     *
     * @param plpMembers the plp members
     */
    public static void cacheResult(PLPMembers plpMembers)
    {
        getPersistence().cacheResult(plpMembers);
    }


    /**
     * Caches the plp memberses in the entity cache if it is enabled.
     *
     * @param plpMemberses the plp memberses
     */
    public static void cacheResult(List<PLPMembers> plpMemberses)
    {
        getPersistence().cacheResult(plpMemberses);
    }


    /**
     * Creates a new plp members with the primary key. Does not add the plp members to the
     * database.
     *
     * @param plpMembersPK the primary key for the new plp members
     * @return the new plp members
     */
    public static PLPMembers create(PLPMembersPK plpMembersPK)
    {
        return getPersistence().create(plpMembersPK);
    }


    /**
     * Removes the plp members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members that was removed
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public static PLPMembers remove(PLPMembersPK plpMembersPK) throws com.alepo.se.crm.rc.exception.NoSuchPLPMembersException
    {
        return getPersistence().remove(plpMembersPK);
    }


    public static PLPMembers updateImpl(PLPMembers plpMembers)
    {
        return getPersistence().updateImpl(plpMembers);
    }


    /**
     * Returns the plp members with the primary key or throws a
     * <code>NoSuchPLPMembersException</code> if it could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public static PLPMembers findByPrimaryKey(PLPMembersPK plpMembersPK) throws com.alepo.se.crm.rc.exception.NoSuchPLPMembersException
    {
        return getPersistence().findByPrimaryKey(plpMembersPK);
    }


    /**
     * Returns the plp members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members, or <code>null</code> if a plp members with the primary key
     *         could not be found
     */
    public static PLPMembers fetchByPrimaryKey(PLPMembersPK plpMembersPK)
    {
        return getPersistence().fetchByPrimaryKey(plpMembersPK);
    }


    /**
     * Returns all the plp memberses.
     *
     * @return the plp memberses
     */
    public static List<PLPMembers> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of plp memberses
     */
    public static List<PLPMembers> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plp memberses
     */
    public static List<PLPMembers> findAll(int start, int end, OrderByComparator<PLPMembers> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plp memberses
     */
    public static List<PLPMembers> findAll(int start, int end, OrderByComparator<PLPMembers> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the plp memberses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of plp memberses.
     *
     * @return the number of plp memberses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static PLPMembersPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PLPMembersPersistence, PLPMembersPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PLPMembersPersistence.class);
        ServiceTracker<PLPMembersPersistence, PLPMembersPersistence> serviceTracker = new ServiceTracker<PLPMembersPersistence, PLPMembersPersistence>(
                bundle.getBundleContext(), PLPMembersPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}