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

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sales order detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetailUtil
 * @generated
 */
@ProviderType
public interface SalesOrderDetailPersistence extends BasePersistence<SalesOrderDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SalesOrderDetailUtil} to access the sales order detail persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the matching sales order details
     */
    public java.util.List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId);


    /**
     * Returns a range of all the sales order details where salesOrderIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public SalesOrderDetail findBySalesOrderIndex_First(long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException;


    /**
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public SalesOrderDetail fetchBySalesOrderIndex_First(long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public SalesOrderDetail findBySalesOrderIndex_Last(long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException;


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public SalesOrderDetail fetchBySalesOrderIndex_Last(long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where salesOrderIndex = &#63; and companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public SalesOrderDetail[] findBySalesOrderIndex_PrevAndNext(long salesOrderDetailIndex, long salesOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException;


    /**
     * Removes all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     */
    public void removeBySalesOrderIndex(long salesOrderIndex, long companyId);


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public int countBySalesOrderIndex(long salesOrderIndex, long companyId);


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public SalesOrderDetail findBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws NoSuchSalesOrderDetailException;


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    public SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId);


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    public SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId, boolean useFinderCache);


    /**
     * Removes the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the sales order detail that was removed
     */
    public SalesOrderDetail removeBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws NoSuchSalesOrderDetailException;


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * serialNumber = &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public int countBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId);


    /**
     * Returns all the sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales order details
     */
    public java.util.List<SalesOrderDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    public java.util.List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public SalesOrderDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException;


    /**
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public SalesOrderDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    public SalesOrderDetail findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator)
            throws NoSuchSalesOrderDetailException;


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    public SalesOrderDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public SalesOrderDetail[] findByCompanyId_PrevAndNext(long salesOrderDetailIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException;


    /**
     * Removes all the sales order details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sales order detail in the entity cache if it is enabled.
     *
     * @param salesOrderDetail the sales order detail
     */
    public void cacheResult(SalesOrderDetail salesOrderDetail);


    /**
     * Caches the sales order details in the entity cache if it is enabled.
     *
     * @param salesOrderDetails the sales order details
     */
    public void cacheResult(java.util.List<SalesOrderDetail> salesOrderDetails);


    /**
     * Creates a new sales order detail with the primary key. Does not add the sales order
     * detail to the database.
     *
     * @param salesOrderDetailIndex the primary key for the new sales order detail
     * @return the new sales order detail
     */
    public SalesOrderDetail create(long salesOrderDetailIndex);


    /**
     * Removes the sales order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail that was removed
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public SalesOrderDetail remove(long salesOrderDetailIndex) throws NoSuchSalesOrderDetailException;


    public SalesOrderDetail updateImpl(SalesOrderDetail salesOrderDetail);


    /**
     * Returns the sales order detail with the primary key or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    public SalesOrderDetail findByPrimaryKey(long salesOrderDetailIndex) throws NoSuchSalesOrderDetailException;


    /**
     * Returns the sales order detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail, or <code>null</code> if a sales order detail with
     *         the primary key could not be found
     */
    public SalesOrderDetail fetchByPrimaryKey(long salesOrderDetailIndex);


    /**
     * Returns all the sales order details.
     *
     * @return the sales order details
     */
    public java.util.List<SalesOrderDetail> findAll();


    /**
     * Returns a range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of sales order details
     */
    public java.util.List<SalesOrderDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales order details
     */
    public java.util.List<SalesOrderDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales order details
     */
    public java.util.List<SalesOrderDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the sales order details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sales order details.
     *
     * @return the number of sales order details
     */
    public int countAll();
}