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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException;
import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the refill history allowance service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryAllowanceUtil
 * @generated
 */
@ProviderType
public interface RefillHistoryAllowancePersistence extends BasePersistence<RefillHistoryAllowance>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RefillHistoryAllowanceUtil} to access the refill history allowance persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findByCompanyId(long companyId);


    /**
     * Returns a range of all the refill history allowances where companyId = &#63;.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of matching refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    public RefillHistoryAllowance findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator) throws NoSuchRefillHistoryAllowanceException;


    /**
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    public RefillHistoryAllowance fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator);


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    public RefillHistoryAllowance findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator) throws NoSuchRefillHistoryAllowanceException;


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    public RefillHistoryAllowance fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator);


    /**
     * Returns the refill history allowances before and after the current refill history
     * allowance in the ordered set where companyId = &#63;.
     *
     * @param refillhistoryallowanceindex the primary key of the current refill history
     *            allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public RefillHistoryAllowance[] findByCompanyId_PrevAndNext(long refillhistoryallowanceindex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator) throws NoSuchRefillHistoryAllowanceException;


    /**
     * Removes all the refill history allowances where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history allowances
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the refill history allowance in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowance the refill history allowance
     */
    public void cacheResult(RefillHistoryAllowance refillHistoryAllowance);


    /**
     * Caches the refill history allowances in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowances the refill history allowances
     */
    public void cacheResult(java.util.List<RefillHistoryAllowance> refillHistoryAllowances);


    /**
     * Creates a new refill history allowance with the primary key. Does not add the
     * refill history allowance to the database.
     *
     * @param refillhistoryallowanceindex the primary key for the new refill history
     *            allowance
     * @return the new refill history allowance
     */
    public RefillHistoryAllowance create(long refillhistoryallowanceindex);


    /**
     * Removes the refill history allowance with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance that was removed
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public RefillHistoryAllowance remove(long refillhistoryallowanceindex) throws NoSuchRefillHistoryAllowanceException;


    public RefillHistoryAllowance updateImpl(RefillHistoryAllowance refillHistoryAllowance);


    /**
     * Returns the refill history allowance with the primary key or throws a
     * <code>NoSuchRefillHistoryAllowanceException</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public RefillHistoryAllowance findByPrimaryKey(long refillhistoryallowanceindex) throws NoSuchRefillHistoryAllowanceException;


    /**
     * Returns the refill history allowance with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance, or <code>null</code> if a refill history
     *         allowance with the primary key could not be found
     */
    public RefillHistoryAllowance fetchByPrimaryKey(long refillhistoryallowanceindex);


    /**
     * Returns all the refill history allowances.
     *
     * @return the refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findAll();


    /**
     * Returns a range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findAll(int start, int end);


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history allowances
     */
    public java.util.List<RefillHistoryAllowance> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RefillHistoryAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the refill history allowances from the database.
     */
    public void removeAll();


    /**
     * Returns the number of refill history allowances.
     *
     * @return the number of refill history allowances
     */
    public int countAll();
}