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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException;
import com.alepo.se.crm.inventory.model.StockTransferHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the stock transfer history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferHistoryUtil
 * @generated
 */
@ProviderType
public interface StockTransferHistoryPersistence extends BasePersistence<StockTransferHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * StockTransferHistoryUtil} to access the stock transfer history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId);


    /**
     * Returns a range of all the stock transfer histories where stockTransferId = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public StockTransferHistory findByStockTransferHistory_First(long stockTransferId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public StockTransferHistory fetchByStockTransferHistory_First(long stockTransferId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public StockTransferHistory findByStockTransferHistory_Last(long stockTransferId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public StockTransferHistory fetchByStockTransferHistory_Last(long stockTransferId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where stockTransferId = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public StockTransferHistory[] findByStockTransferHistory_PrevAndNext(long id, long stockTransferId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Removes all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     */
    public void removeByStockTransferHistory(long stockTransferId, long companyId);


    /**
     * Returns the number of stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
     */
    public int countByStockTransferHistory(long stockTransferId, long companyId);


    /**
     * Returns all the stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the stock transfer histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    public java.util.List<StockTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public StockTransferHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public StockTransferHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    public StockTransferHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    public StockTransferHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public StockTransferHistory[] findByCompanyId_PrevAndNext(long id, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException;


    /**
     * Removes all the stock transfer histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the stock transfer history in the entity cache if it is enabled.
     *
     * @param stockTransferHistory the stock transfer history
     */
    public void cacheResult(StockTransferHistory stockTransferHistory);


    /**
     * Caches the stock transfer histories in the entity cache if it is enabled.
     *
     * @param stockTransferHistories the stock transfer histories
     */
    public void cacheResult(java.util.List<StockTransferHistory> stockTransferHistories);


    /**
     * Creates a new stock transfer history with the primary key. Does not add the stock
     * transfer history to the database.
     *
     * @param id the primary key for the new stock transfer history
     * @return the new stock transfer history
     */
    public StockTransferHistory create(long id);


    /**
     * Removes the stock transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history that was removed
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public StockTransferHistory remove(long id) throws NoSuchStockTransferHistoryException;


    public StockTransferHistory updateImpl(StockTransferHistory stockTransferHistory);


    /**
     * Returns the stock transfer history with the primary key or throws a
     * <code>NoSuchStockTransferHistoryException</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    public StockTransferHistory findByPrimaryKey(long id) throws NoSuchStockTransferHistoryException;


    /**
     * Returns the stock transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history, or <code>null</code> if a stock transfer
     *         history with the primary key could not be found
     */
    public StockTransferHistory fetchByPrimaryKey(long id);


    /**
     * Returns all the stock transfer histories.
     *
     * @return the stock transfer histories
     */
    public java.util.List<StockTransferHistory> findAll();


    /**
     * Returns a range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of stock transfer histories
     */
    public java.util.List<StockTransferHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer histories
     */
    public java.util.List<StockTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer histories
     */
    public java.util.List<StockTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the stock transfer histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of stock transfer histories.
     *
     * @return the number of stock transfer histories
     */
    public int countAll();
}