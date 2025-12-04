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

import com.alepo.se.crm.billing.exception.NoSuchPaymentsException;
import com.alepo.se.crm.billing.model.Payments;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payments service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsUtil
 * @generated
 */
@ProviderType
public interface PaymentsPersistence extends BasePersistence<Payments>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link PaymentsUtil}
     * to access the payments persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public java.util.List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns a range of all the paymentses where userIndex = &#63; and unAllocatedAmount
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    public java.util.List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where userIndex = &#63; and unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments[] findByUnAllocatedAmount_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    public void removeByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &gt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public int countByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public java.util.List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns a range of all the paymentses where userIndex = &#63; and unAllocatedAmount
     * &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    public java.util.List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where userIndex = &#63; and unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments[] findBydebitedPayment_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    public void removeBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &lt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public int countBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId);


    /**
     * Returns all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public java.util.List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId);


    /**
     * Returns a range of all the paymentses where reversalPaymentNumber = &#63; and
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    public java.util.List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the paymentses where reversalPaymentNumber = &#63;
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns an ordered range of all the paymentses where reversalPaymentNumber = &#63;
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByReversalPaymentsList_First(long reversalPaymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the first payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByReversalPaymentsList_First(long reversalPaymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the last payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Returns the last payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where reversalPaymentNumber = &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments[] findByReversalPaymentsList_PrevAndNext(long paymentNumber, long reversalPaymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Removes all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63; from the database.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     */
    public void removeByReversalPaymentsList(long reversalPaymentNumber, long companyId);


    /**
     * Returns the number of paymentses where reversalPaymentNumber = &#63; and companyId
     * = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public int countByReversalPaymentsList(long reversalPaymentNumber, long companyId);


    /**
     * Returns all the paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public java.util.List<Payments> findByCompanyId(long companyId);


    /**
     * Returns a range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    public java.util.List<Payments> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns an ordered range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    public java.util.List<Payments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException;


    /**
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public Payments findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException;


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public Payments fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments[] findByCompanyId_PrevAndNext(long paymentNumber, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException;


    /**
     * Removes all the paymentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payments in the entity cache if it is enabled.
     *
     * @param payments the payments
     */
    public void cacheResult(Payments payments);


    /**
     * Caches the paymentses in the entity cache if it is enabled.
     *
     * @param paymentses the paymentses
     */
    public void cacheResult(java.util.List<Payments> paymentses);


    /**
     * Creates a new payments with the primary key. Does not add the payments to the
     * database.
     *
     * @param paymentNumber the primary key for the new payments
     * @return the new payments
     */
    public Payments create(long paymentNumber);


    /**
     * Removes the payments with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments that was removed
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments remove(long paymentNumber) throws NoSuchPaymentsException;


    public Payments updateImpl(Payments payments);


    /**
     * Returns the payments with the primary key or throws a
     * <code>NoSuchPaymentsException</code> if it could not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public Payments findByPrimaryKey(long paymentNumber) throws NoSuchPaymentsException;


    /**
     * Returns the payments with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments, or <code>null</code> if a payments with the primary key could
     *         not be found
     */
    public Payments fetchByPrimaryKey(long paymentNumber);


    /**
     * Returns all the paymentses.
     *
     * @return the paymentses
     */
    public java.util.List<Payments> findAll();


    /**
     * Returns a range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of paymentses
     */
    public java.util.List<Payments> findAll(int start, int end);


    /**
     * Returns an ordered range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of paymentses
     */
    public java.util.List<Payments> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator);


    /**
     * Returns an ordered range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of paymentses
     */
    public java.util.List<Payments> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Payments> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the paymentses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of paymentses.
     *
     * @return the number of paymentses
     */
    public int countAll();
}