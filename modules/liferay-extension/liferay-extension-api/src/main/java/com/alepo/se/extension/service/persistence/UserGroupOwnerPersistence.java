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

import com.alepo.se.extension.exception.NoSuchUserGroupOwnerException;
import com.alepo.se.extension.model.UserGroupOwner;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user group owner service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupOwnerUtil
 * @generated
 */
@ProviderType
public interface UserGroupOwnerPersistence extends BasePersistence<UserGroupOwner>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserGroupOwnerUtil} to access the user group owner persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the user group owners where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user group owners
     */
    public java.util.List<UserGroupOwner> findByCompanyId(long companyId);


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
    public java.util.List<UserGroupOwner> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<UserGroupOwner> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator);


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
    public java.util.List<UserGroupOwner> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator, boolean useFinderCache);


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
    public UserGroupOwner findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator)
            throws NoSuchUserGroupOwnerException;


    /**
     * Returns the first user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user group owner, or <code>null</code> if a matching
     *         user group owner could not be found
     */
    public UserGroupOwner fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator);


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
    public UserGroupOwner findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator)
            throws NoSuchUserGroupOwnerException;


    /**
     * Returns the last user group owner in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user group owner, or <code>null</code> if a matching user
     *         group owner could not be found
     */
    public UserGroupOwner fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator);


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
    public UserGroupOwner[] findByCompanyId_PrevAndNext(long userGroupIdIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator) throws NoSuchUserGroupOwnerException;


    /**
     * Removes all the user group owners where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user group owners where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user group owners
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user group owner in the entity cache if it is enabled.
     *
     * @param userGroupOwner the user group owner
     */
    public void cacheResult(UserGroupOwner userGroupOwner);


    /**
     * Caches the user group owners in the entity cache if it is enabled.
     *
     * @param userGroupOwners the user group owners
     */
    public void cacheResult(java.util.List<UserGroupOwner> userGroupOwners);


    /**
     * Creates a new user group owner with the primary key. Does not add the user group
     * owner to the database.
     *
     * @param userGroupIdIndex the primary key for the new user group owner
     * @return the new user group owner
     */
    public UserGroupOwner create(long userGroupIdIndex);


    /**
     * Removes the user group owner with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner that was removed
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    public UserGroupOwner remove(long userGroupIdIndex) throws NoSuchUserGroupOwnerException;


    public UserGroupOwner updateImpl(UserGroupOwner userGroupOwner);


    /**
     * Returns the user group owner with the primary key or throws a
     * <code>NoSuchUserGroupOwnerException</code> if it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    public UserGroupOwner findByPrimaryKey(long userGroupIdIndex) throws NoSuchUserGroupOwnerException;


    /**
     * Returns the user group owner with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner, or <code>null</code> if a user group owner with the
     *         primary key could not be found
     */
    public UserGroupOwner fetchByPrimaryKey(long userGroupIdIndex);


    /**
     * Returns all the user group owners.
     *
     * @return the user group owners
     */
    public java.util.List<UserGroupOwner> findAll();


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
    public java.util.List<UserGroupOwner> findAll(int start, int end);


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
    public java.util.List<UserGroupOwner> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator);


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
    public java.util.List<UserGroupOwner> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserGroupOwner> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the user group owners from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user group owners.
     *
     * @return the number of user group owners
     */
    public int countAll();
}