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

import com.alepo.se.extension.model.UserGroupExtended;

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
 * The persistence utility for the user group extended service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.UserGroupExtendedPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupExtendedPersistence
 * @generated
 */
public class UserGroupExtendedUtil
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
    public static void clearCache(UserGroupExtended userGroupExtended)
    {
        getPersistence().clearCache(userGroupExtended);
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
    public static Map<Serializable, UserGroupExtended> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UserGroupExtended> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UserGroupExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UserGroupExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UserGroupExtended> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UserGroupExtended update(UserGroupExtended userGroupExtended)
    {
        return getPersistence().update(userGroupExtended);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UserGroupExtended update(UserGroupExtended userGroupExtended, ServiceContext serviceContext)
    {
        return getPersistence().update(userGroupExtended, serviceContext);
    }


    /**
     * Returns all the user group extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user group extendeds
     */
    public static List<UserGroupExtended> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the user group extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @return the range of matching user group extendeds
     */
    public static List<UserGroupExtended> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the user group extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user group extendeds
     */
    public static List<UserGroupExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserGroupExtended> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user group extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user group extendeds
     */
    public static List<UserGroupExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserGroupExtended> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group extended
     * @throws NoSuchUserGroupExtendedException if a matching user group extended could
     *             not be found
     */
    public static UserGroupExtended findByCompanyId_First(long companyId, OrderByComparator<UserGroupExtended> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchUserGroupExtendedException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group extended, or <code>null</code> if a matching
     *         user group extended could not be found
     */
    public static UserGroupExtended fetchByCompanyId_First(long companyId, OrderByComparator<UserGroupExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group extended
     * @throws NoSuchUserGroupExtendedException if a matching user group extended could
     *             not be found
     */
    public static UserGroupExtended findByCompanyId_Last(long companyId, OrderByComparator<UserGroupExtended> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchUserGroupExtendedException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group extended, or <code>null</code> if a matching
     *         user group extended could not be found
     */
    public static UserGroupExtended fetchByCompanyId_Last(long companyId, OrderByComparator<UserGroupExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the user group extendeds before and after the current user group extended
     * in the ordered set where companyId = &#63;.
     *
     * @param userGroupId the primary key of the current user group extended
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user group extended
     * @throws NoSuchUserGroupExtendedException if a user group extended with the primary
     *             key could not be found
     */
    public static UserGroupExtended[] findByCompanyId_PrevAndNext(long userGroupId, long companyId,
            OrderByComparator<UserGroupExtended> orderByComparator) throws com.alepo.se.extension.exception.NoSuchUserGroupExtendedException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userGroupId, companyId, orderByComparator);
    }


    /**
     * Removes all the user group extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of user group extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user group extendeds
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the user group extended in the entity cache if it is enabled.
     *
     * @param userGroupExtended the user group extended
     */
    public static void cacheResult(UserGroupExtended userGroupExtended)
    {
        getPersistence().cacheResult(userGroupExtended);
    }


    /**
     * Caches the user group extendeds in the entity cache if it is enabled.
     *
     * @param userGroupExtendeds the user group extendeds
     */
    public static void cacheResult(List<UserGroupExtended> userGroupExtendeds)
    {
        getPersistence().cacheResult(userGroupExtendeds);
    }


    /**
     * Creates a new user group extended with the primary key. Does not add the user group
     * extended to the database.
     *
     * @param userGroupId the primary key for the new user group extended
     * @return the new user group extended
     */
    public static UserGroupExtended create(long userGroupId)
    {
        return getPersistence().create(userGroupId);
    }


    /**
     * Removes the user group extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended that was removed
     * @throws NoSuchUserGroupExtendedException if a user group extended with the primary
     *             key could not be found
     */
    public static UserGroupExtended remove(long userGroupId) throws com.alepo.se.extension.exception.NoSuchUserGroupExtendedException
    {
        return getPersistence().remove(userGroupId);
    }


    public static UserGroupExtended updateImpl(UserGroupExtended userGroupExtended)
    {
        return getPersistence().updateImpl(userGroupExtended);
    }


    /**
     * Returns the user group extended with the primary key or throws a
     * <code>NoSuchUserGroupExtendedException</code> if it could not be found.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended
     * @throws NoSuchUserGroupExtendedException if a user group extended with the primary
     *             key could not be found
     */
    public static UserGroupExtended findByPrimaryKey(long userGroupId) throws com.alepo.se.extension.exception.NoSuchUserGroupExtendedException
    {
        return getPersistence().findByPrimaryKey(userGroupId);
    }


    /**
     * Returns the user group extended with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended, or <code>null</code> if a user group extended with
     *         the primary key could not be found
     */
    public static UserGroupExtended fetchByPrimaryKey(long userGroupId)
    {
        return getPersistence().fetchByPrimaryKey(userGroupId);
    }


    /**
     * Returns all the user group extendeds.
     *
     * @return the user group extendeds
     */
    public static List<UserGroupExtended> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the user group extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @return the range of user group extendeds
     */
    public static List<UserGroupExtended> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the user group extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user group extendeds
     */
    public static List<UserGroupExtended> findAll(int start, int end, OrderByComparator<UserGroupExtended> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user group extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user group extendeds
     */
    public static List<UserGroupExtended> findAll(int start, int end, OrderByComparator<UserGroupExtended> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the user group extendeds from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of user group extendeds.
     *
     * @return the number of user group extendeds
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UserGroupExtendedPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UserGroupExtendedPersistence, UserGroupExtendedPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UserGroupExtendedPersistence.class);
        ServiceTracker<UserGroupExtendedPersistence, UserGroupExtendedPersistence> serviceTracker = new ServiceTracker<UserGroupExtendedPersistence, UserGroupExtendedPersistence>(
                bundle.getBundleContext(), UserGroupExtendedPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}