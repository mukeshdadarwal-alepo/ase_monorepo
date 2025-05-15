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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException;
import com.alepo.se.crm.inventory.model.StockTransferNotes;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer notes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotesUtil
 * @generated
 */
@ProviderType
public interface StockTransferNotesPersistence extends BasePersistence<StockTransferNotes>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferNotesUtil} to access the stock transfer notes persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId);


    /**
     * Returns a range of all the stock transfer noteses where transferTo = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public StockTransferNotes findByAffiliateStock_First(String transferTo, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public StockTransferNotes fetchByAffiliateStock_First(String transferTo, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public StockTransferNotes findByAffiliateStock_Last(String transferTo, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public StockTransferNotes fetchByAffiliateStock_Last(String transferTo, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where transferTo = &#63; and companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public StockTransferNotes[] findByAffiliateStock_PrevAndNext(long noteIndex, String transferTo, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Removes all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63; from the database.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     */
    public void removeByAffiliateStock(String transferTo, long companyId);


    /**
     * Returns the number of stock transfer noteses where transferTo = &#63; and companyId
     * = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
     */
    public int countByAffiliateStock(String transferTo, long companyId);


    /**
     * Returns all the stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByCompanyId(long companyId);


    /**
     * Returns a range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public StockTransferNotes findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public StockTransferNotes fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    public StockTransferNotes findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    public StockTransferNotes fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public StockTransferNotes[] findByCompanyId_PrevAndNext(long noteIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException;


    /**
     * Removes all the stock transfer noteses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer notes in the entity cache if it is enabled.
     *
     * @param stockTransferNotes the stock transfer notes
     */
    public void cacheResult(StockTransferNotes stockTransferNotes);


    /**
     * Caches the stock transfer noteses in the entity cache if it is enabled.
     *
     * @param stockTransferNoteses the stock transfer noteses
     */
    public void cacheResult(java.util.List<StockTransferNotes> stockTransferNoteses);


    /**
     * Creates a new stock transfer notes with the primary key. Does not add the stock
     * transfer notes to the database.
     *
     * @param noteIndex the primary key for the new stock transfer notes
     * @return the new stock transfer notes
     */
    public StockTransferNotes create(long noteIndex);


    /**
     * Removes the stock transfer notes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes that was removed
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public StockTransferNotes remove(long noteIndex) throws NoSuchStockTransferNotesException;


    public StockTransferNotes updateImpl(StockTransferNotes stockTransferNotes);


    /**
     * Returns the stock transfer notes with the primary key or throws a
     * <code>NoSuchStockTransferNotesException</code> if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    public StockTransferNotes findByPrimaryKey(long noteIndex) throws NoSuchStockTransferNotesException;


    /**
     * Returns the stock transfer notes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes, or <code>null</code> if a stock transfer notes
     *         with the primary key could not be found
     */
    public StockTransferNotes fetchByPrimaryKey(long noteIndex);


    /**
     * Returns all the stock transfer noteses.
     *
     * @return the stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findAll();


    /**
     * Returns a range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findAll(int start, int end);


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer noteses
     */
    public java.util.List<StockTransferNotes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer noteses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer noteses.
     *
     * @return the number of stock transfer noteses
     */
    public int countAll();
}