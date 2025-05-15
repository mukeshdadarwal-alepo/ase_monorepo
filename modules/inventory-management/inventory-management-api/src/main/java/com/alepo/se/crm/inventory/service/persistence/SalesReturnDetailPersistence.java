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

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException;
import com.alepo.se.crm.inventory.model.SalesReturnDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sales return detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnDetailUtil
 * @generated
 */
@ProviderType
public interface SalesReturnDetailPersistence extends BasePersistence<SalesReturnDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SalesReturnDetailUtil} to access the sales return detail persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchSalesReturnDetailException</code> if it could not
     * be found.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public SalesReturnDetail findByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId) throws NoSuchSalesReturnDetailException;


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    public SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId);


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    public SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the sales return detail that was removed
     */
    public SalesReturnDetail removeByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId) throws NoSuchSalesReturnDetailException;


    /**
     * Returns the number of sales return details where dispatchOrderItemIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the number of matching sales return details
     */
    public int countByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId);


    /**
     * Returns all the sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales return details
     */
    public java.util.List<SalesReturnDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of matching sales return details
     */
    public java.util.List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales return details
     */
    public java.util.List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator);


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales return details
     */
    public java.util.List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public SalesReturnDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator) throws NoSuchSalesReturnDetailException;


    /**
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    public SalesReturnDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator);


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    public SalesReturnDetail findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator) throws NoSuchSalesReturnDetailException;


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    public SalesReturnDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator);


    /**
     * Returns the sales return details before and after the current sales return detail
     * in the ordered set where companyId = &#63;.
     *
     * @param returnDetailIndex the primary key of the current sales return detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public SalesReturnDetail[] findByCompanyId_PrevAndNext(long returnDetailIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator) throws NoSuchSalesReturnDetailException;


    /**
     * Removes all the sales return details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales return details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sales return detail in the entity cache if it is enabled.
     *
     * @param salesReturnDetail the sales return detail
     */
    public void cacheResult(SalesReturnDetail salesReturnDetail);


    /**
     * Caches the sales return details in the entity cache if it is enabled.
     *
     * @param salesReturnDetails the sales return details
     */
    public void cacheResult(java.util.List<SalesReturnDetail> salesReturnDetails);


    /**
     * Creates a new sales return detail with the primary key. Does not add the sales
     * return detail to the database.
     *
     * @param returnDetailIndex the primary key for the new sales return detail
     * @return the new sales return detail
     */
    public SalesReturnDetail create(long returnDetailIndex);


    /**
     * Removes the sales return detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail that was removed
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public SalesReturnDetail remove(long returnDetailIndex) throws NoSuchSalesReturnDetailException;


    public SalesReturnDetail updateImpl(SalesReturnDetail salesReturnDetail);


    /**
     * Returns the sales return detail with the primary key or throws a
     * <code>NoSuchSalesReturnDetailException</code> if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    public SalesReturnDetail findByPrimaryKey(long returnDetailIndex) throws NoSuchSalesReturnDetailException;


    /**
     * Returns the sales return detail with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail, or <code>null</code> if a sales return detail with
     *         the primary key could not be found
     */
    public SalesReturnDetail fetchByPrimaryKey(long returnDetailIndex);


    /**
     * Returns all the sales return details.
     *
     * @return the sales return details
     */
    public java.util.List<SalesReturnDetail> findAll();


    /**
     * Returns a range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of sales return details
     */
    public java.util.List<SalesReturnDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales return details
     */
    public java.util.List<SalesReturnDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator);


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales return details
     */
    public java.util.List<SalesReturnDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesReturnDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the sales return details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sales return details.
     *
     * @return the number of sales return details
     */
    public int countAll();
}