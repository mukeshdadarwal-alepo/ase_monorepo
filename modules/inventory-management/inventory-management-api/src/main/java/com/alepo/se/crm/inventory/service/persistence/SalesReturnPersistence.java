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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnException;
import com.alepo.se.crm.inventory.model.SalesReturn;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sales return service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnUtil
 * @generated
 */
@ProviderType
public interface SalesReturnPersistence extends BasePersistence<SalesReturn>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SalesReturnUtil} to access the sales return persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the sales returns where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales returns
     */
    public java.util.List<SalesReturn> findByCompanyId(long companyId);


    /**
     * Returns a range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of matching sales returns
     */
    public java.util.List<SalesReturn> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales returns
     */
    public java.util.List<SalesReturn> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator);


    /**
     * Returns an ordered range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales returns
     */
    public java.util.List<SalesReturn> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return
     * @throws NoSuchSalesReturnException if a matching sales return could not be found
     */
    public SalesReturn findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator)
            throws NoSuchSalesReturnException;


    /**
     * Returns the first sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return, or <code>null</code> if a matching sales
     *         return could not be found
     */
    public SalesReturn fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator);


    /**
     * Returns the last sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return
     * @throws NoSuchSalesReturnException if a matching sales return could not be found
     */
    public SalesReturn findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator)
            throws NoSuchSalesReturnException;


    /**
     * Returns the last sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return, or <code>null</code> if a matching sales
     *         return could not be found
     */
    public SalesReturn fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator);


    /**
     * Returns the sales returns before and after the current sales return in the ordered
     * set where companyId = &#63;.
     *
     * @param returnIndex the primary key of the current sales return
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    public SalesReturn[] findByCompanyId_PrevAndNext(long returnIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator) throws NoSuchSalesReturnException;


    /**
     * Removes all the sales returns where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sales returns where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales returns
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sales return in the entity cache if it is enabled.
     *
     * @param salesReturn the sales return
     */
    public void cacheResult(SalesReturn salesReturn);


    /**
     * Caches the sales returns in the entity cache if it is enabled.
     *
     * @param salesReturns the sales returns
     */
    public void cacheResult(java.util.List<SalesReturn> salesReturns);


    /**
     * Creates a new sales return with the primary key. Does not add the sales return to
     * the database.
     *
     * @param returnIndex the primary key for the new sales return
     * @return the new sales return
     */
    public SalesReturn create(long returnIndex);


    /**
     * Removes the sales return with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return that was removed
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    public SalesReturn remove(long returnIndex) throws NoSuchSalesReturnException;


    public SalesReturn updateImpl(SalesReturn salesReturn);


    /**
     * Returns the sales return with the primary key or throws a
     * <code>NoSuchSalesReturnException</code> if it could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    public SalesReturn findByPrimaryKey(long returnIndex) throws NoSuchSalesReturnException;


    /**
     * Returns the sales return with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return, or <code>null</code> if a sales return with the primary
     *         key could not be found
     */
    public SalesReturn fetchByPrimaryKey(long returnIndex);


    /**
     * Returns all the sales returns.
     *
     * @return the sales returns
     */
    public java.util.List<SalesReturn> findAll();


    /**
     * Returns a range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of sales returns
     */
    public java.util.List<SalesReturn> findAll(int start, int end);


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales returns
     */
    public java.util.List<SalesReturn> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator);


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales returns
     */
    public java.util.List<SalesReturn> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SalesReturn> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the sales returns from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sales returns.
     *
     * @return the number of sales returns
     */
    public int countAll();
}