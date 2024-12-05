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

import com.alepo.se.extension.exception.NoSuchUserGroupExtendedException;
import com.alepo.se.extension.model.UserGroupExtended;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user group extended service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupExtendedUtil
 * @generated
 */
@ProviderType
public interface UserGroupExtendedPersistence extends BasePersistence<UserGroupExtended>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserGroupExtendedUtil} to access the user group extended persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the user group extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user group extendeds
     */
    public java.util.List<UserGroupExtended> findByCompanyId(long companyId);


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
    public java.util.List<UserGroupExtended> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<UserGroupExtended> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator);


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
    public java.util.List<UserGroupExtended> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator, boolean useFinderCache);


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
    public UserGroupExtended findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator) throws NoSuchUserGroupExtendedException;


    /**
     * Returns the first user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group extended, or <code>null</code> if a matching
     *         user group extended could not be found
     */
    public UserGroupExtended fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator);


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
    public UserGroupExtended findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator) throws NoSuchUserGroupExtendedException;


    /**
     * Returns the last user group extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group extended, or <code>null</code> if a matching
     *         user group extended could not be found
     */
    public UserGroupExtended fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator);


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
    public UserGroupExtended[] findByCompanyId_PrevAndNext(long userGroupId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator) throws NoSuchUserGroupExtendedException;


    /**
     * Removes all the user group extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user group extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user group extendeds
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user group extended in the entity cache if it is enabled.
     *
     * @param userGroupExtended the user group extended
     */
    public void cacheResult(UserGroupExtended userGroupExtended);


    /**
     * Caches the user group extendeds in the entity cache if it is enabled.
     *
     * @param userGroupExtendeds the user group extendeds
     */
    public void cacheResult(java.util.List<UserGroupExtended> userGroupExtendeds);


    /**
     * Creates a new user group extended with the primary key. Does not add the user group
     * extended to the database.
     *
     * @param userGroupId the primary key for the new user group extended
     * @return the new user group extended
     */
    public UserGroupExtended create(long userGroupId);


    /**
     * Removes the user group extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended that was removed
     * @throws NoSuchUserGroupExtendedException if a user group extended with the primary
     *             key could not be found
     */
    public UserGroupExtended remove(long userGroupId) throws NoSuchUserGroupExtendedException;


    public UserGroupExtended updateImpl(UserGroupExtended userGroupExtended);


    /**
     * Returns the user group extended with the primary key or throws a
     * <code>NoSuchUserGroupExtendedException</code> if it could not be found.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended
     * @throws NoSuchUserGroupExtendedException if a user group extended with the primary
     *             key could not be found
     */
    public UserGroupExtended findByPrimaryKey(long userGroupId) throws NoSuchUserGroupExtendedException;


    /**
     * Returns the user group extended with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended, or <code>null</code> if a user group extended with
     *         the primary key could not be found
     */
    public UserGroupExtended fetchByPrimaryKey(long userGroupId);


    /**
     * Returns all the user group extendeds.
     *
     * @return the user group extendeds
     */
    public java.util.List<UserGroupExtended> findAll();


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
    public java.util.List<UserGroupExtended> findAll(int start, int end);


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
    public java.util.List<UserGroupExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator);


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
    public java.util.List<UserGroupExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupExtended> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the user group extendeds from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user group extendeds.
     *
     * @return the number of user group extendeds
     */
    public int countAll();
}