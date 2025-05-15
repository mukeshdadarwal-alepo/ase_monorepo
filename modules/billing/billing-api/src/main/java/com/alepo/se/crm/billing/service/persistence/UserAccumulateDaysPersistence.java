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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.model.UserAccumulateDays;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user accumulate days service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDaysUtil
 * @generated
 */
@ProviderType
public interface UserAccumulateDaysPersistence extends BasePersistence<UserAccumulateDays>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserAccumulateDaysUtil} to access the user accumulate days persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or throws a <code>NoSuchUserAccumulateDaysException</code> if
     * it could not be found.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public UserAccumulateDays findByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId) throws NoSuchUserAccumulateDaysException;


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    public UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId);


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    public UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId, boolean useFinderCache);


    /**
     * Removes the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the user accumulate days that was removed
     */
    public UserAccumulateDays removeByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
            throws NoSuchUserAccumulateDaysException;


    /**
     * Returns the number of user accumulate dayses where userIndex = &#63; and
     * adjustedOnDate = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
     */
    public int countByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId);


    /**
     * Returns all the user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findByCompanyId(long companyId);


    /**
     * Returns a range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of matching user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator);


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public UserAccumulateDays findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator) throws NoSuchUserAccumulateDaysException;


    /**
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    public UserAccumulateDays fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator);


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    public UserAccumulateDays findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator) throws NoSuchUserAccumulateDaysException;


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    public UserAccumulateDays fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator);


    /**
     * Returns the user accumulate dayses before and after the current user accumulate
     * days in the ordered set where companyId = &#63;.
     *
     * @param accumulateDaysIndex the primary key of the current user accumulate days
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public UserAccumulateDays[] findByCompanyId_PrevAndNext(long accumulateDaysIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator) throws NoSuchUserAccumulateDaysException;


    /**
     * Removes all the user accumulate dayses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user accumulate days in the entity cache if it is enabled.
     *
     * @param userAccumulateDays the user accumulate days
     */
    public void cacheResult(UserAccumulateDays userAccumulateDays);


    /**
     * Caches the user accumulate dayses in the entity cache if it is enabled.
     *
     * @param userAccumulateDayses the user accumulate dayses
     */
    public void cacheResult(java.util.List<UserAccumulateDays> userAccumulateDayses);


    /**
     * Creates a new user accumulate days with the primary key. Does not add the user
     * accumulate days to the database.
     *
     * @param accumulateDaysIndex the primary key for the new user accumulate days
     * @return the new user accumulate days
     */
    public UserAccumulateDays create(long accumulateDaysIndex);


    /**
     * Removes the user accumulate days with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days that was removed
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public UserAccumulateDays remove(long accumulateDaysIndex) throws NoSuchUserAccumulateDaysException;


    public UserAccumulateDays updateImpl(UserAccumulateDays userAccumulateDays);


    /**
     * Returns the user accumulate days with the primary key or throws a
     * <code>NoSuchUserAccumulateDaysException</code> if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    public UserAccumulateDays findByPrimaryKey(long accumulateDaysIndex) throws NoSuchUserAccumulateDaysException;


    /**
     * Returns the user accumulate days with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days, or <code>null</code> if a user accumulate days
     *         with the primary key could not be found
     */
    public UserAccumulateDays fetchByPrimaryKey(long accumulateDaysIndex);


    /**
     * Returns all the user accumulate dayses.
     *
     * @return the user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findAll();


    /**
     * Returns a range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findAll(int start, int end);


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator);


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user accumulate dayses
     */
    public java.util.List<UserAccumulateDays> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserAccumulateDays> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the user accumulate dayses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user accumulate dayses.
     *
     * @return the number of user accumulate dayses
     */
    public int countAll();
}