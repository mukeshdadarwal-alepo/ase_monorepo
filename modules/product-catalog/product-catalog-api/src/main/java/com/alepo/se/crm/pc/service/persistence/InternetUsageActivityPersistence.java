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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException;
import com.alepo.se.crm.pc.model.InternetUsageActivity;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the internet usage activity service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InternetUsageActivityUtil
 * @generated
 */
@ProviderType
public interface InternetUsageActivityPersistence extends BasePersistence<InternetUsageActivity>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InternetUsageActivityUtil} to access the internet usage activity persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching internet usage activities
     */
    public java.util.List<InternetUsageActivity> findByCompanyId(long companyId);


    /**
     * Returns a range of all the internet usage activities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of matching internet usage activities
     */
    public java.util.List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching internet usage activities
     */
    public java.util.List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator);


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching internet usage activities
     */
    public java.util.List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    public InternetUsageActivity findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator) throws NoSuchInternetUsageActivityException;


    /**
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    public InternetUsageActivity fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator);


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    public InternetUsageActivity findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator) throws NoSuchInternetUsageActivityException;


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    public InternetUsageActivity fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator);


    /**
     * Returns the internet usage activities before and after the current internet usage
     * activity in the ordered set where companyId = &#63;.
     *
     * @param activityID the primary key of the current internet usage activity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public InternetUsageActivity[] findByCompanyId_PrevAndNext(long activityID, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator) throws NoSuchInternetUsageActivityException;


    /**
     * Removes all the internet usage activities where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching internet usage activities
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the internet usage activity in the entity cache if it is enabled.
     *
     * @param internetUsageActivity the internet usage activity
     */
    public void cacheResult(InternetUsageActivity internetUsageActivity);


    /**
     * Caches the internet usage activities in the entity cache if it is enabled.
     *
     * @param internetUsageActivities the internet usage activities
     */
    public void cacheResult(java.util.List<InternetUsageActivity> internetUsageActivities);


    /**
     * Creates a new internet usage activity with the primary key. Does not add the
     * internet usage activity to the database.
     *
     * @param activityID the primary key for the new internet usage activity
     * @return the new internet usage activity
     */
    public InternetUsageActivity create(long activityID);


    /**
     * Removes the internet usage activity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity that was removed
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public InternetUsageActivity remove(long activityID) throws NoSuchInternetUsageActivityException;


    public InternetUsageActivity updateImpl(InternetUsageActivity internetUsageActivity);


    /**
     * Returns the internet usage activity with the primary key or throws a
     * <code>NoSuchInternetUsageActivityException</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    public InternetUsageActivity findByPrimaryKey(long activityID) throws NoSuchInternetUsageActivityException;


    /**
     * Returns the internet usage activity with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity, or <code>null</code> if a internet usage
     *         activity with the primary key could not be found
     */
    public InternetUsageActivity fetchByPrimaryKey(long activityID);


    /**
     * Returns all the internet usage activities.
     *
     * @return the internet usage activities
     */
    public java.util.List<InternetUsageActivity> findAll();


    /**
     * Returns a range of all the internet usage activities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of internet usage activities
     */
    public java.util.List<InternetUsageActivity> findAll(int start, int end);


    /**
     * Returns an ordered range of all the internet usage activities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of internet usage activities
     */
    public java.util.List<InternetUsageActivity> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator);


    /**
     * Returns an ordered range of all the internet usage activities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of internet usage activities
     */
    public java.util.List<InternetUsageActivity> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InternetUsageActivity> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the internet usage activities from the database.
     */
    public void removeAll();


    /**
     * Returns the number of internet usage activities.
     *
     * @return the number of internet usage activities
     */
    public int countAll();
}