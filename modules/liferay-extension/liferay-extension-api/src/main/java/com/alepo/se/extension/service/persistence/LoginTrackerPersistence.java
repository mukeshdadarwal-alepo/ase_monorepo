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

import com.alepo.se.extension.exception.NoSuchLoginTrackerException;
import com.alepo.se.extension.model.LoginTracker;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the login tracker service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LoginTrackerUtil
 * @generated
 */
@ProviderType
public interface LoginTrackerPersistence extends BasePersistence<LoginTracker>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * LoginTrackerUtil} to access the login tracker persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching login trackers
     */
    public java.util.List<LoginTracker> findByCompanyId(long companyId);


    /**
     * Returns a range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of matching login trackers
     */
    public java.util.List<LoginTracker> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching login trackers
     */
    public java.util.List<LoginTracker> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator);


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching login trackers
     */
    public java.util.List<LoginTracker> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    public LoginTracker findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator)
            throws NoSuchLoginTrackerException;


    /**
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    public LoginTracker fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator);


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    public LoginTracker findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator)
            throws NoSuchLoginTrackerException;


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    public LoginTracker fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator);


    /**
     * Returns the login trackers before and after the current login tracker in the
     * ordered set where companyId = &#63;.
     *
     * @param loginTrackerIndex the primary key of the current login tracker
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public LoginTracker[] findByCompanyId_PrevAndNext(long loginTrackerIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator) throws NoSuchLoginTrackerException;


    /**
     * Removes all the login trackers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching login trackers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the login tracker in the entity cache if it is enabled.
     *
     * @param loginTracker the login tracker
     */
    public void cacheResult(LoginTracker loginTracker);


    /**
     * Caches the login trackers in the entity cache if it is enabled.
     *
     * @param loginTrackers the login trackers
     */
    public void cacheResult(java.util.List<LoginTracker> loginTrackers);


    /**
     * Creates a new login tracker with the primary key. Does not add the login tracker to
     * the database.
     *
     * @param loginTrackerIndex the primary key for the new login tracker
     * @return the new login tracker
     */
    public LoginTracker create(long loginTrackerIndex);


    /**
     * Removes the login tracker with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker that was removed
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public LoginTracker remove(long loginTrackerIndex) throws NoSuchLoginTrackerException;


    public LoginTracker updateImpl(LoginTracker loginTracker);


    /**
     * Returns the login tracker with the primary key or throws a
     * <code>NoSuchLoginTrackerException</code> if it could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    public LoginTracker findByPrimaryKey(long loginTrackerIndex) throws NoSuchLoginTrackerException;


    /**
     * Returns the login tracker with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker, or <code>null</code> if a login tracker with the primary
     *         key could not be found
     */
    public LoginTracker fetchByPrimaryKey(long loginTrackerIndex);


    /**
     * Returns all the login trackers.
     *
     * @return the login trackers
     */
    public java.util.List<LoginTracker> findAll();


    /**
     * Returns a range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of login trackers
     */
    public java.util.List<LoginTracker> findAll(int start, int end);


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of login trackers
     */
    public java.util.List<LoginTracker> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator);


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of login trackers
     */
    public java.util.List<LoginTracker> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<LoginTracker> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the login trackers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of login trackers.
     *
     * @return the number of login trackers
     */
    public int countAll();
}