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

import com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderDetailException;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the dispatch order detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderDetailUtil
 * @generated
 */
@ProviderType
public interface DispatchOrderDetailPersistence extends BasePersistence<DispatchOrderDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * DispatchOrderDetailUtil} to access the dispatch order detail persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @return the matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId);


    /**
     * Returns a range of all the dispatch order details where dispatchOrderIndex = &#63;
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the dispatch order details where dispatchOrderIndex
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the dispatch order details where dispatchOrderIndex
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
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByDispatchOrderIndex(long dispatchOrderIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public DispatchOrderDetail findByDispatchOrderIndex_First(long dispatchOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Returns the first dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail, or <code>null</code> if a
     *         matching dispatch order detail could not be found
     */
    public DispatchOrderDetail fetchByDispatchOrderIndex_First(long dispatchOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns the last dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public DispatchOrderDetail findByDispatchOrderIndex_Last(long dispatchOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Returns the last dispatch order detail in the ordered set where dispatchOrderIndex
     * = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail, or <code>null</code> if a matching
     *         dispatch order detail could not be found
     */
    public DispatchOrderDetail fetchByDispatchOrderIndex_Last(long dispatchOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns the dispatch order details before and after the current dispatch order
     * detail in the ordered set where dispatchOrderIndex = &#63; and companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the primary key of the current dispatch order
     *            detail
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public DispatchOrderDetail[] findByDispatchOrderIndex_PrevAndNext(long dispatchOrderDetailIndex, long dispatchOrderIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Removes all the dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     */
    public void removeByDispatchOrderIndex(long dispatchOrderIndex, long companyId);


    /**
     * Returns the number of dispatch order details where dispatchOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderIndex the dispatch order index
     * @param companyId the company ID
     * @return the number of matching dispatch order details
     */
    public int countByDispatchOrderIndex(long dispatchOrderIndex, long companyId);


    /**
     * Returns all the dispatch order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the dispatch order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public DispatchOrderDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Returns the first dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order detail, or <code>null</code> if a
     *         matching dispatch order detail could not be found
     */
    public DispatchOrderDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns the last dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a matching dispatch order detail
     *             could not be found
     */
    public DispatchOrderDetail findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Returns the last dispatch order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order detail, or <code>null</code> if a matching
     *         dispatch order detail could not be found
     */
    public DispatchOrderDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns the dispatch order details before and after the current dispatch order
     * detail in the ordered set where companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the primary key of the current dispatch order
     *            detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public DispatchOrderDetail[] findByCompanyId_PrevAndNext(long dispatchOrderDetailIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator) throws NoSuchDispatchOrderDetailException;


    /**
     * Removes all the dispatch order details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of dispatch order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dispatch order details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the dispatch order detail in the entity cache if it is enabled.
     *
     * @param dispatchOrderDetail the dispatch order detail
     */
    public void cacheResult(DispatchOrderDetail dispatchOrderDetail);


    /**
     * Caches the dispatch order details in the entity cache if it is enabled.
     *
     * @param dispatchOrderDetails the dispatch order details
     */
    public void cacheResult(java.util.List<DispatchOrderDetail> dispatchOrderDetails);


    /**
     * Creates a new dispatch order detail with the primary key. Does not add the dispatch
     * order detail to the database.
     *
     * @param dispatchOrderDetailIndex the primary key for the new dispatch order detail
     * @return the new dispatch order detail
     */
    public DispatchOrderDetail create(long dispatchOrderDetailIndex);


    /**
     * Removes the dispatch order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail that was removed
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public DispatchOrderDetail remove(long dispatchOrderDetailIndex) throws NoSuchDispatchOrderDetailException;


    public DispatchOrderDetail updateImpl(DispatchOrderDetail dispatchOrderDetail);


    /**
     * Returns the dispatch order detail with the primary key or throws a
     * <code>NoSuchDispatchOrderDetailException</code> if it could not be found.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail
     * @throws NoSuchDispatchOrderDetailException if a dispatch order detail with the
     *             primary key could not be found
     */
    public DispatchOrderDetail findByPrimaryKey(long dispatchOrderDetailIndex) throws NoSuchDispatchOrderDetailException;


    /**
     * Returns the dispatch order detail with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail, or <code>null</code> if a dispatch order detail
     *         with the primary key could not be found
     */
    public DispatchOrderDetail fetchByPrimaryKey(long dispatchOrderDetailIndex);


    /**
     * Returns all the dispatch order details.
     *
     * @return the dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findAll();


    /**
     * Returns a range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator);


    /**
     * Returns an ordered range of all the dispatch order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dispatch order details
     */
    public java.util.List<DispatchOrderDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DispatchOrderDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the dispatch order details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of dispatch order details.
     *
     * @return the number of dispatch order details
     */
    public int countAll();
}