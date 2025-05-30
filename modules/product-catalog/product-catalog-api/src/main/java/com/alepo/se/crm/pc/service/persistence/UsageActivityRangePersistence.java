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

import com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException;
import com.alepo.se.crm.pc.model.UsageActivityRange;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the usage activity range service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UsageActivityRangeUtil
 * @generated
 */
@ProviderType
public interface UsageActivityRangePersistence extends BasePersistence<UsageActivityRange>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UsageActivityRangeUtil} to access the usage activity range persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching usage activity ranges
     */
    public java.util.List<UsageActivityRange> findByCompanyId(long companyId);


    /**
     * Returns a range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of matching usage activity ranges
     */
    public java.util.List<UsageActivityRange> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching usage activity ranges
     */
    public java.util.List<UsageActivityRange> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator);


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching usage activity ranges
     */
    public java.util.List<UsageActivityRange> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    public UsageActivityRange findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator) throws NoSuchUsageActivityRangeException;


    /**
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    public UsageActivityRange fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator);


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    public UsageActivityRange findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator) throws NoSuchUsageActivityRangeException;


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    public UsageActivityRange fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator);


    /**
     * Returns the usage activity ranges before and after the current usage activity range
     * in the ordered set where companyId = &#63;.
     *
     * @param activityRangeID the primary key of the current usage activity range
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public UsageActivityRange[] findByCompanyId_PrevAndNext(long activityRangeID, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator) throws NoSuchUsageActivityRangeException;


    /**
     * Removes all the usage activity ranges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching usage activity ranges
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the usage activity range in the entity cache if it is enabled.
     *
     * @param usageActivityRange the usage activity range
     */
    public void cacheResult(UsageActivityRange usageActivityRange);


    /**
     * Caches the usage activity ranges in the entity cache if it is enabled.
     *
     * @param usageActivityRanges the usage activity ranges
     */
    public void cacheResult(java.util.List<UsageActivityRange> usageActivityRanges);


    /**
     * Creates a new usage activity range with the primary key. Does not add the usage
     * activity range to the database.
     *
     * @param activityRangeID the primary key for the new usage activity range
     * @return the new usage activity range
     */
    public UsageActivityRange create(long activityRangeID);


    /**
     * Removes the usage activity range with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range that was removed
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public UsageActivityRange remove(long activityRangeID) throws NoSuchUsageActivityRangeException;


    public UsageActivityRange updateImpl(UsageActivityRange usageActivityRange);


    /**
     * Returns the usage activity range with the primary key or throws a
     * <code>NoSuchUsageActivityRangeException</code> if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    public UsageActivityRange findByPrimaryKey(long activityRangeID) throws NoSuchUsageActivityRangeException;


    /**
     * Returns the usage activity range with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range, or <code>null</code> if a usage activity range
     *         with the primary key could not be found
     */
    public UsageActivityRange fetchByPrimaryKey(long activityRangeID);


    /**
     * Returns all the usage activity ranges.
     *
     * @return the usage activity ranges
     */
    public java.util.List<UsageActivityRange> findAll();


    /**
     * Returns a range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of usage activity ranges
     */
    public java.util.List<UsageActivityRange> findAll(int start, int end);


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of usage activity ranges
     */
    public java.util.List<UsageActivityRange> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator);


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of usage activity ranges
     */
    public java.util.List<UsageActivityRange> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UsageActivityRange> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the usage activity ranges from the database.
     */
    public void removeAll();


    /**
     * Returns the number of usage activity ranges.
     *
     * @return the number of usage activity ranges
     */
    public int countAll();
}