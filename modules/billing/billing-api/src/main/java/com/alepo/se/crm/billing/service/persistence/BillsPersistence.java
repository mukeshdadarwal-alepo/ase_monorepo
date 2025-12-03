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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchBillsException;
import com.alepo.se.crm.billing.model.Bills;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bills service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsUtil
 * @generated
 */
@ProviderType
public interface BillsPersistence extends BasePersistence<Bills>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link BillsUtil} to
     * access the bills persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByBills(long billIndex, long userIndex, long companyId) throws NoSuchBillsException;


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    public Bills fetchByBills(long billIndex, long userIndex, long companyId);


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    public Bills fetchByBills(long billIndex, long userIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the bills that was removed
     */
    public Bills removeByBills(long billIndex, long userIndex, long companyId) throws NoSuchBillsException;


    /**
     * Returns the number of billses where billIndex = &#63; and userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching billses
     */
    public int countByBills(long billIndex, long userIndex, long companyId);


    /**
     * Returns all the billses where userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching billses
     */
    public java.util.List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns a range of all the billses where userIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    public java.util.List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByBillsBySubscriberIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    public Bills fetchByBillsBySubscriberIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByBillsBySubscriberIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    public Bills fetchByBillsBySubscriberIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public Bills[] findByBillsBySubscriberIndex_PrevAndNext(long billIndex, long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Removes all the billses where userIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public void removeByBillsBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns the number of billses where userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching billses
     */
    public int countByBillsBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @return the matching billses
     */
    public java.util.List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId);


    /**
     * Returns a range of all the billses where userIndex = &#63; and unpaidAmount &gt;
     * &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    public java.util.List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByUnPaidAmount_First(long userIndex, double unpaidAmount, int status, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    public Bills fetchByUnPaidAmount_First(long userIndex, double unpaidAmount, int status, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByUnPaidAmount_Last(long userIndex, double unpaidAmount, int status, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    public Bills fetchByUnPaidAmount_Last(long userIndex, double unpaidAmount, int status, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63; and unpaidAmount &gt; &#63; and status = &#63; and companyId =
     * &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public Bills[] findByUnPaidAmount_PrevAndNext(long billIndex, long userIndex, double unpaidAmount, int status, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Removes all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * status = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     */
    public void removeByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId);


    /**
     * Returns the number of billses where userIndex = &#63; and unpaidAmount &gt; &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching billses
     */
    public int countByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId);


    /**
     * Returns all the billses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billses
     */
    public java.util.List<Bills> findByCompanyId(long companyId);


    /**
     * Returns a range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    public java.util.List<Bills> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns an ordered range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    public java.util.List<Bills> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException;


    /**
     * Returns the first bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    public Bills fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the last bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public Bills findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException;


    /**
     * Returns the last bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    public Bills fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * companyId = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public Bills[] findByCompanyId_PrevAndNext(long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException;


    /**
     * Removes all the billses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of billses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bills in the entity cache if it is enabled.
     *
     * @param bills the bills
     */
    public void cacheResult(Bills bills);


    /**
     * Caches the billses in the entity cache if it is enabled.
     *
     * @param billses the billses
     */
    public void cacheResult(java.util.List<Bills> billses);


    /**
     * Creates a new bills with the primary key. Does not add the bills to the database.
     *
     * @param billIndex the primary key for the new bills
     * @return the new bills
     */
    public Bills create(long billIndex);


    /**
     * Removes the bills with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param billIndex the primary key of the bills
     * @return the bills that was removed
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public Bills remove(long billIndex) throws NoSuchBillsException;


    public Bills updateImpl(Bills bills);


    /**
     * Returns the bills with the primary key or throws a
     * <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public Bills findByPrimaryKey(long billIndex) throws NoSuchBillsException;


    /**
     * Returns the bills with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills, or <code>null</code> if a bills with the primary key could not
     *         be found
     */
    public Bills fetchByPrimaryKey(long billIndex);


    /**
     * Returns all the billses.
     *
     * @return the billses
     */
    public java.util.List<Bills> findAll();


    /**
     * Returns a range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of billses
     */
    public java.util.List<Bills> findAll(int start, int end);


    /**
     * Returns an ordered range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billses
     */
    public java.util.List<Bills> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator);


    /**
     * Returns an ordered range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billses
     */
    public java.util.List<Bills> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Bills> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the billses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of billses.
     *
     * @return the number of billses
     */
    public int countAll();
}