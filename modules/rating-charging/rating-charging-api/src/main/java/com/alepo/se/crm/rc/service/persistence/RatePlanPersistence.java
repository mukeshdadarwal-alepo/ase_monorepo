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

import com.alepo.se.crm.rc.exception.NoSuchRatePlanException;
import com.alepo.se.crm.rc.model.RatePlan;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the rate plan service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanUtil
 * @generated
 */
@ProviderType
public interface RatePlanPersistence extends BasePersistence<RatePlan>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link RatePlanUtil}
     * to access the rate plan persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or throws a <code>NoSuchRatePlanException</code> if it
     * could not be found.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public RatePlan findByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws NoSuchRatePlanException;


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    public RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId);


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    public RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId,
            boolean useFinderCache);


    /**
     * Removes the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; from the database.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the rate plan that was removed
     */
    public RatePlan removeByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws NoSuchRatePlanException;


    /**
     * Returns the number of rate plans where ratingGroupIdentifier = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching rate plans
     */
    public int countByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId);


    /**
     * Returns all the rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plans
     */
    public java.util.List<RatePlan> findByCompanyId(long companyId);


    /**
     * Returns a range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of matching rate plans
     */
    public java.util.List<RatePlan> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plans
     */
    public java.util.List<RatePlan> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator);


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plans
     */
    public java.util.List<RatePlan> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public RatePlan findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator)
            throws NoSuchRatePlanException;


    /**
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    public RatePlan fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator);


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public RatePlan findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator)
            throws NoSuchRatePlanException;


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    public RatePlan fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator);


    /**
     * Returns the rate plans before and after the current rate plan in the ordered set
     * where companyId = &#63;.
     *
     * @param ratePlanIndex the primary key of the current rate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public RatePlan[] findByCompanyId_PrevAndNext(long ratePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator) throws NoSuchRatePlanException;


    /**
     * Removes all the rate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plans
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the rate plan in the entity cache if it is enabled.
     *
     * @param ratePlan the rate plan
     */
    public void cacheResult(RatePlan ratePlan);


    /**
     * Caches the rate plans in the entity cache if it is enabled.
     *
     * @param ratePlans the rate plans
     */
    public void cacheResult(java.util.List<RatePlan> ratePlans);


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    public RatePlan create(long ratePlanIndex);


    /**
     * Removes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public RatePlan remove(long ratePlanIndex) throws NoSuchRatePlanException;


    public RatePlan updateImpl(RatePlan ratePlan);


    /**
     * Returns the rate plan with the primary key or throws a
     * <code>NoSuchRatePlanException</code> if it could not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public RatePlan findByPrimaryKey(long ratePlanIndex) throws NoSuchRatePlanException;


    /**
     * Returns the rate plan with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan, or <code>null</code> if a rate plan with the primary key
     *         could not be found
     */
    public RatePlan fetchByPrimaryKey(long ratePlanIndex);


    /**
     * Returns all the rate plans.
     *
     * @return the rate plans
     */
    public java.util.List<RatePlan> findAll();


    /**
     * Returns a range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    public java.util.List<RatePlan> findAll(int start, int end);


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plans
     */
    public java.util.List<RatePlan> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator);


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plans
     */
    public java.util.List<RatePlan> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RatePlan> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the rate plans from the database.
     */
    public void removeAll();


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
     */
    public int countAll();
}