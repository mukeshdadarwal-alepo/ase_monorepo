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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException;
import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer note detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNoteDetailUtil
 * @generated
 */
@ProviderType
public interface StockTransferNoteDetailPersistence extends BasePersistence<StockTransferNoteDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferNoteDetailUtil} to access the stock transfer note detail persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the stock transfer note details where companyId = &#63;.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of matching stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    public StockTransferNoteDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws NoSuchStockTransferNoteDetailException;


    /**
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    public StockTransferNoteDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator);


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    public StockTransferNoteDetail findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws NoSuchStockTransferNoteDetailException;


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    public StockTransferNoteDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator);


    /**
     * Returns the stock transfer note details before and after the current stock transfer
     * note detail in the ordered set where companyId = &#63;.
     *
     * @param stockTransferNoteDetailIndex the primary key of the current stock transfer
     *            note detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public StockTransferNoteDetail[] findByCompanyId_PrevAndNext(long stockTransferNoteDetailIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws NoSuchStockTransferNoteDetailException;


    /**
     * Removes all the stock transfer note details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer note details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer note detail in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     */
    public void cacheResult(StockTransferNoteDetail stockTransferNoteDetail);


    /**
     * Caches the stock transfer note details in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetails the stock transfer note details
     */
    public void cacheResult(java.util.List<StockTransferNoteDetail> stockTransferNoteDetails);


    /**
     * Creates a new stock transfer note detail with the primary key. Does not add the
     * stock transfer note detail to the database.
     *
     * @param stockTransferNoteDetailIndex the primary key for the new stock transfer note
     *            detail
     * @return the new stock transfer note detail
     */
    public StockTransferNoteDetail create(long stockTransferNoteDetailIndex);


    /**
     * Removes the stock transfer note detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail that was removed
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public StockTransferNoteDetail remove(long stockTransferNoteDetailIndex) throws NoSuchStockTransferNoteDetailException;


    public StockTransferNoteDetail updateImpl(StockTransferNoteDetail stockTransferNoteDetail);


    /**
     * Returns the stock transfer note detail with the primary key or throws a
     * <code>NoSuchStockTransferNoteDetailException</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    public StockTransferNoteDetail findByPrimaryKey(long stockTransferNoteDetailIndex) throws NoSuchStockTransferNoteDetailException;


    /**
     * Returns the stock transfer note detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail, or <code>null</code> if a stock transfer
     *         note detail with the primary key could not be found
     */
    public StockTransferNoteDetail fetchByPrimaryKey(long stockTransferNoteDetailIndex);


    /**
     * Returns all the stock transfer note details.
     *
     * @return the stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findAll();


    /**
     * Returns a range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer note details
     */
    public java.util.List<StockTransferNoteDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNoteDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer note details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer note details.
     *
     * @return the number of stock transfer note details
     */
    public int countAll();
}