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

import com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException;
import com.alepo.se.crm.rc.model.RatePlanPeriod;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the rate plan period service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriodUtil
 * @generated
 */
@ProviderType
public interface RatePlanPeriodPersistence extends BasePersistence<RatePlanPeriod>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RatePlanPeriodUtil} to access the rate plan period persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId);


    /**
     * Returns a range of all the rate plan periods where ratePlanIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException;


    /**
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    public RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException;


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    public RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where ratePlanIndex = &#63; and companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public RatePlanPeriod[] findByRatePlanPeriodByRatePlanIndex_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, int ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException;


    /**
     * Removes all the rate plan periods where ratePlanIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     */
    public void removeByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId);


    /**
     * Returns the number of rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the number of matching rate plan periods
     */
    public int countByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId);


    /**
     * Returns all the rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByCompanyId(long companyId);


    /**
     * Returns a range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    public java.util.List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public RatePlanPeriod findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator)
            throws NoSuchRatePlanPeriodException;


    /**
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    public RatePlanPeriod fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public RatePlanPeriod findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator)
            throws NoSuchRatePlanPeriodException;


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    public RatePlanPeriod fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public RatePlanPeriod[] findByCompanyId_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException;


    /**
     * Removes all the rate plan periods where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plan periods
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the rate plan period in the entity cache if it is enabled.
     *
     * @param ratePlanPeriod the rate plan period
     */
    public void cacheResult(RatePlanPeriod ratePlanPeriod);


    /**
     * Caches the rate plan periods in the entity cache if it is enabled.
     *
     * @param ratePlanPeriods the rate plan periods
     */
    public void cacheResult(java.util.List<RatePlanPeriod> ratePlanPeriods);


    /**
     * Creates a new rate plan period with the primary key. Does not add the rate plan
     * period to the database.
     *
     * @param ratePlanPeriodPK the primary key for the new rate plan period
     * @return the new rate plan period
     */
    public RatePlanPeriod create(RatePlanPeriodPK ratePlanPeriodPK);


    /**
     * Removes the rate plan period with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period that was removed
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public RatePlanPeriod remove(RatePlanPeriodPK ratePlanPeriodPK) throws NoSuchRatePlanPeriodException;


    public RatePlanPeriod updateImpl(RatePlanPeriod ratePlanPeriod);


    /**
     * Returns the rate plan period with the primary key or throws a
     * <code>NoSuchRatePlanPeriodException</code> if it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public RatePlanPeriod findByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK) throws NoSuchRatePlanPeriodException;


    /**
     * Returns the rate plan period with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period, or <code>null</code> if a rate plan period with the
     *         primary key could not be found
     */
    public RatePlanPeriod fetchByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK);


    /**
     * Returns all the rate plan periods.
     *
     * @return the rate plan periods
     */
    public java.util.List<RatePlanPeriod> findAll();


    /**
     * Returns a range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of rate plan periods
     */
    public java.util.List<RatePlanPeriod> findAll(int start, int end);


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plan periods
     */
    public java.util.List<RatePlanPeriod> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator);


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plan periods
     */
    public java.util.List<RatePlanPeriod> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the rate plan periods from the database.
     */
    public void removeAll();


    /**
     * Returns the number of rate plan periods.
     *
     * @return the number of rate plan periods
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}