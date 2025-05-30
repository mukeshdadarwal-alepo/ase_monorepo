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

import com.alepo.se.extension.model.UserGroupOwner;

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
 * The persistence utility for the user group owner service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.UserGroupOwnerPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupOwnerPersistence
 * @generated
 */
public class UserGroupOwnerUtil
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
    public static void clearCache(UserGroupOwner userGroupOwner)
    {
        getPersistence().clearCache(userGroupOwner);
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
    public static Map<Serializable, UserGroupOwner> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UserGroupOwner> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UserGroupOwner> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UserGroupOwner> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UserGroupOwner update(UserGroupOwner userGroupOwner)
    {
        return getPersistence().update(userGroupOwner);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UserGroupOwner update(UserGroupOwner userGroupOwner, ServiceContext serviceContext)
    {
        return getPersistence().update(userGroupOwner, serviceContext);
    }


    /**
     * Returns all the user group owners where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user group owners
     */
    public static List<UserGroupOwner> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the user group owners where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @return the range of matching user group owners
     */
    public static List<UserGroupOwner> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the user group owners where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user group owners
     */
    public static List<UserGroupOwner> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user group owners where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user group owners
     */
    public static List<UserGroupOwner> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserGroupOwner> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group owner
     * @throws NoSuchUserGroupOwnerException if a matching user group owner could not be
     *             found
     */
    public static UserGroupOwner findByCompanyId_First(long companyId, OrderByComparator<UserGroupOwner> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchUserGroupOwnerException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group owner, or <code>null</code> if a matching
     *         user group owner could not be found
     */
    public static UserGroupOwner fetchByCompanyId_First(long companyId, OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group owner
     * @throws NoSuchUserGroupOwnerException if a matching user group owner could not be
     *             found
     */
    public static UserGroupOwner findByCompanyId_Last(long companyId, OrderByComparator<UserGroupOwner> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchUserGroupOwnerException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group owner, or <code>null</code> if a matching user
     *         group owner could not be found
     */
    public static UserGroupOwner fetchByCompanyId_Last(long companyId, OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the user group owners before and after the current user group owner in the
     * ordered set where companyId = &#63;.
     *
     * @param userGroupIdIndex the primary key of the current user group owner
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user group owner
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    public static UserGroupOwner[] findByCompanyId_PrevAndNext(long userGroupIdIndex, long companyId,
            OrderByComparator<UserGroupOwner> orderByComparator) throws com.alepo.se.extension.exception.NoSuchUserGroupOwnerException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userGroupIdIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the user group owners where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of user group owners where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user group owners
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the user group owner in the entity cache if it is enabled.
     *
     * @param userGroupOwner the user group owner
     */
    public static void cacheResult(UserGroupOwner userGroupOwner)
    {
        getPersistence().cacheResult(userGroupOwner);
    }


    /**
     * Caches the user group owners in the entity cache if it is enabled.
     *
     * @param userGroupOwners the user group owners
     */
    public static void cacheResult(List<UserGroupOwner> userGroupOwners)
    {
        getPersistence().cacheResult(userGroupOwners);
    }


    /**
     * Creates a new user group owner with the primary key. Does not add the user group
     * owner to the database.
     *
     * @param userGroupIdIndex the primary key for the new user group owner
     * @return the new user group owner
     */
    public static UserGroupOwner create(long userGroupIdIndex)
    {
        return getPersistence().create(userGroupIdIndex);
    }


    /**
     * Removes the user group owner with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner that was removed
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    public static UserGroupOwner remove(long userGroupIdIndex) throws com.alepo.se.extension.exception.NoSuchUserGroupOwnerException
    {
        return getPersistence().remove(userGroupIdIndex);
    }


    public static UserGroupOwner updateImpl(UserGroupOwner userGroupOwner)
    {
        return getPersistence().updateImpl(userGroupOwner);
    }


    /**
     * Returns the user group owner with the primary key or throws a
     * <code>NoSuchUserGroupOwnerException</code> if it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    public static UserGroupOwner findByPrimaryKey(long userGroupIdIndex) throws com.alepo.se.extension.exception.NoSuchUserGroupOwnerException
    {
        return getPersistence().findByPrimaryKey(userGroupIdIndex);
    }


    /**
     * Returns the user group owner with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner, or <code>null</code> if a user group owner with the
     *         primary key could not be found
     */
    public static UserGroupOwner fetchByPrimaryKey(long userGroupIdIndex)
    {
        return getPersistence().fetchByPrimaryKey(userGroupIdIndex);
    }


    /**
     * Returns all the user group owners.
     *
     * @return the user group owners
     */
    public static List<UserGroupOwner> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @return the range of user group owners
     */
    public static List<UserGroupOwner> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user group owners
     */
    public static List<UserGroupOwner> findAll(int start, int end, OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user group owners
     */
    public static List<UserGroupOwner> findAll(int start, int end, OrderByComparator<UserGroupOwner> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the user group owners from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of user group owners.
     *
     * @return the number of user group owners
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UserGroupOwnerPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UserGroupOwnerPersistence, UserGroupOwnerPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UserGroupOwnerPersistence.class);
        ServiceTracker<UserGroupOwnerPersistence, UserGroupOwnerPersistence> serviceTracker = new ServiceTracker<UserGroupOwnerPersistence, UserGroupOwnerPersistence>(
                bundle.getBundleContext(), UserGroupOwnerPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}