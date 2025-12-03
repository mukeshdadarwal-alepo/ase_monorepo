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

import com.alepo.se.crm.billing.model.Payments;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the payments service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.PaymentsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsPersistence
 * @generated
 */
public class PaymentsUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(Payments payments)
    {
        getPersistence().clearCache(payments);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, Payments> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Payments> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Payments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Payments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Payments update(Payments payments)
    {
        return getPersistence().update(payments);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Payments update(Payments payments, ServiceContext serviceContext)
    {
        return getPersistence().update(payments, serviceContext);
    }


    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public static List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        return getPersistence().findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId);
    }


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
    public static List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end)
    {
        return getPersistence().findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, start, end);
    }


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
    public static List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator);
    }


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
    public static List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static Payments findByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByUnAllocatedAmount_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments fetchByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByUnAllocatedAmount_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments findByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByUnAllocatedAmount_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments fetchByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByUnAllocatedAmount_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments[] findByUnAllocatedAmount_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByUnAllocatedAmount_PrevAndNext(paymentNumber, userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


    /**
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    public static void removeByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        getPersistence().removeByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId);
    }


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &gt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public static int countByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        return getPersistence().countByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId);
    }


    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public static List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        return getPersistence().findBydebitedPayment(userIndex, unAllocatedAmount, companyId);
    }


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
    public static List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end)
    {
        return getPersistence().findBydebitedPayment(userIndex, unAllocatedAmount, companyId, start, end);
    }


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
    public static List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findBydebitedPayment(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator);
    }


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
    public static List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBydebitedPayment(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static Payments findBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findBydebitedPayment_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments fetchBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchBydebitedPayment_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments findBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findBydebitedPayment_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments fetchBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchBydebitedPayment_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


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
    public static Payments[] findBydebitedPayment_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findBydebitedPayment_PrevAndNext(paymentNumber, userIndex, unAllocatedAmount, companyId, orderByComparator);
    }


    /**
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    public static void removeBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        getPersistence().removeBydebitedPayment(userIndex, unAllocatedAmount, companyId);
    }


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &lt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public static int countBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        return getPersistence().countBydebitedPayment(userIndex, unAllocatedAmount, companyId);
    }


    /**
     * Returns all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public static List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        return getPersistence().findByReversalPaymentsList(reversalPaymentNumber, companyId);
    }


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
    public static List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end)
    {
        return getPersistence().findByReversalPaymentsList(reversalPaymentNumber, companyId, start, end);
    }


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
    public static List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findByReversalPaymentsList(reversalPaymentNumber, companyId, start, end, orderByComparator);
    }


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
    public static List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByReversalPaymentsList(reversalPaymentNumber, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static Payments findByReversalPaymentsList_First(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByReversalPaymentsList_First(reversalPaymentNumber, companyId, orderByComparator);
    }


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
    public static Payments fetchByReversalPaymentsList_First(long reversalPaymentNumber, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByReversalPaymentsList_First(reversalPaymentNumber, companyId, orderByComparator);
    }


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
    public static Payments findByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByReversalPaymentsList_Last(reversalPaymentNumber, companyId, orderByComparator);
    }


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
    public static Payments fetchByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByReversalPaymentsList_Last(reversalPaymentNumber, companyId, orderByComparator);
    }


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
    public static Payments[] findByReversalPaymentsList_PrevAndNext(long paymentNumber, long reversalPaymentNumber, long companyId,
            OrderByComparator<Payments> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByReversalPaymentsList_PrevAndNext(paymentNumber, reversalPaymentNumber, companyId, orderByComparator);
    }


    /**
     * Removes all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63; from the database.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     */
    public static void removeByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        getPersistence().removeByReversalPaymentsList(reversalPaymentNumber, companyId);
    }


    /**
     * Returns the number of paymentses where reversalPaymentNumber = &#63; and companyId
     * = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public static int countByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        return getPersistence().countByReversalPaymentsList(reversalPaymentNumber, companyId);
    }


    /**
     * Returns all the paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching paymentses
     */
    public static List<Payments> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<Payments> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<Payments> findByCompanyId(long companyId, int start, int end, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<Payments> findByCompanyId(long companyId, int start, int end, OrderByComparator<Payments> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public static Payments findByCompanyId_First(long companyId, OrderByComparator<Payments> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public static Payments fetchByCompanyId_First(long companyId, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    public static Payments findByCompanyId_Last(long companyId, OrderByComparator<Payments> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    public static Payments fetchByCompanyId_Last(long companyId, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static Payments[] findByCompanyId_PrevAndNext(long paymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(paymentNumber, companyId, orderByComparator);
    }


    /**
     * Removes all the paymentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the payments in the entity cache if it is enabled.
     *
     * @param payments the payments
     */
    public static void cacheResult(Payments payments)
    {
        getPersistence().cacheResult(payments);
    }


    /**
     * Caches the paymentses in the entity cache if it is enabled.
     *
     * @param paymentses the paymentses
     */
    public static void cacheResult(List<Payments> paymentses)
    {
        getPersistence().cacheResult(paymentses);
    }


    /**
     * Creates a new payments with the primary key. Does not add the payments to the
     * database.
     *
     * @param paymentNumber the primary key for the new payments
     * @return the new payments
     */
    public static Payments create(long paymentNumber)
    {
        return getPersistence().create(paymentNumber);
    }


    /**
     * Removes the payments with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments that was removed
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public static Payments remove(long paymentNumber) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().remove(paymentNumber);
    }


    public static Payments updateImpl(Payments payments)
    {
        return getPersistence().updateImpl(payments);
    }


    /**
     * Returns the payments with the primary key or throws a
     * <code>NoSuchPaymentsException</code> if it could not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    public static Payments findByPrimaryKey(long paymentNumber) throws com.alepo.se.crm.billing.exception.NoSuchPaymentsException
    {
        return getPersistence().findByPrimaryKey(paymentNumber);
    }


    /**
     * Returns the payments with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments, or <code>null</code> if a payments with the primary key could
     *         not be found
     */
    public static Payments fetchByPrimaryKey(long paymentNumber)
    {
        return getPersistence().fetchByPrimaryKey(paymentNumber);
    }


    /**
     * Returns all the paymentses.
     *
     * @return the paymentses
     */
    public static List<Payments> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<Payments> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<Payments> findAll(int start, int end, OrderByComparator<Payments> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<Payments> findAll(int start, int end, OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the paymentses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of paymentses.
     *
     * @return the number of paymentses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PaymentsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PaymentsPersistence, PaymentsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PaymentsPersistence.class);
        ServiceTracker<PaymentsPersistence, PaymentsPersistence> serviceTracker = new ServiceTracker<PaymentsPersistence, PaymentsPersistence>(
                bundle.getBundleContext(), PaymentsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}