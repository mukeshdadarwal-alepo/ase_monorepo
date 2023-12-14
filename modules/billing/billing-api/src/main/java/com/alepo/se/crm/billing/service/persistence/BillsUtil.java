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
 * The persistence utility for the bills service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.BillsPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsPersistence
 * @generated
 */
public class BillsUtil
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
    public static void clearCache(Bills bills)
    {
        getPersistence().clearCache(bills);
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
    public static Map<Serializable, Bills> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Bills> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Bills> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Bills> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Bills update(Bills bills)
    {
        return getPersistence().update(bills);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Bills update(Bills bills, ServiceContext serviceContext)
    {
        return getPersistence().update(bills, serviceContext);
    }


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; or throws a
     * <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public static Bills findByBills(long billIndex, long userIndex) throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByBills(billIndex, userIndex);
    }


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    public static Bills fetchByBills(long billIndex, long userIndex)
    {
        return getPersistence().fetchByBills(billIndex, userIndex);
    }


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param useFinderCache whether to use the finder cache
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    public static Bills fetchByBills(long billIndex, long userIndex, boolean useFinderCache)
    {
        return getPersistence().fetchByBills(billIndex, userIndex, useFinderCache);
    }


    /**
     * Removes the bills where billIndex = &#63; and userIndex = &#63; from the database.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the bills that was removed
     */
    public static Bills removeByBills(long billIndex, long userIndex) throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().removeByBills(billIndex, userIndex);
    }


    /**
     * Returns the number of billses where billIndex = &#63; and userIndex = &#63;.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the number of matching billses
     */
    public static int countByBills(long billIndex, long userIndex)
    {
        return getPersistence().countByBills(billIndex, userIndex);
    }


    /**
     * Returns all the billses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the matching billses
     */
    public static List<Bills> findByBillsBySubscriberIndex(long userIndex)
    {
        return getPersistence().findByBillsBySubscriberIndex(userIndex);
    }


    /**
     * Returns a range of all the billses where userIndex = &#63;.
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
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    public static List<Bills> findByBillsBySubscriberIndex(long userIndex, int start, int end)
    {
        return getPersistence().findByBillsBySubscriberIndex(userIndex, start, end);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63;.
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
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    public static List<Bills> findByBillsBySubscriberIndex(long userIndex, int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().findByBillsBySubscriberIndex(userIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63;.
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
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    public static List<Bills> findByBillsBySubscriberIndex(long userIndex, int start, int end, OrderByComparator<Bills> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByBillsBySubscriberIndex(userIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public static Bills findByBillsBySubscriberIndex_First(long userIndex, OrderByComparator<Bills> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByBillsBySubscriberIndex_First(userIndex, orderByComparator);
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    public static Bills fetchByBillsBySubscriberIndex_First(long userIndex, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().fetchByBillsBySubscriberIndex_First(userIndex, orderByComparator);
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public static Bills findByBillsBySubscriberIndex_Last(long userIndex, OrderByComparator<Bills> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByBillsBySubscriberIndex_Last(userIndex, orderByComparator);
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    public static Bills fetchByBillsBySubscriberIndex_Last(long userIndex, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().fetchByBillsBySubscriberIndex_Last(userIndex, orderByComparator);
    }


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public static Bills[] findByBillsBySubscriberIndex_PrevAndNext(long billIndex, long userIndex, OrderByComparator<Bills> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByBillsBySubscriberIndex_PrevAndNext(billIndex, userIndex, orderByComparator);
    }


    /**
     * Removes all the billses where userIndex = &#63; from the database.
     *
     * @param userIndex the user index
     */
    public static void removeByBillsBySubscriberIndex(long userIndex)
    {
        getPersistence().removeByBillsBySubscriberIndex(userIndex);
    }


    /**
     * Returns the number of billses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the number of matching billses
     */
    public static int countByBillsBySubscriberIndex(long userIndex)
    {
        return getPersistence().countByBillsBySubscriberIndex(userIndex);
    }


    /**
     * Returns all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @return the matching billses
     */
    public static List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive)
    {
        return getPersistence().findByUnPaidAmount(userIndex, unpaidAmount, isActive);
    }


    /**
     * Returns a range of all the billses where userIndex = &#63; and unpaidAmount &gt;
     * &#63; and isActive = &#63;.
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
     * @param isActive the is active
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    public static List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive, int start, int end)
    {
        return getPersistence().findByUnPaidAmount(userIndex, unpaidAmount, isActive, start, end);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and isActive = &#63;.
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
     * @param isActive the is active
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    public static List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive, int start, int end,
            OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().findByUnPaidAmount(userIndex, unpaidAmount, isActive, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and isActive = &#63;.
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
     * @param isActive the is active
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    public static List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive, int start, int end,
            OrderByComparator<Bills> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUnPaidAmount(userIndex, unpaidAmount, isActive, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public static Bills findByUnPaidAmount_First(long userIndex, double unpaidAmount, boolean isActive, OrderByComparator<Bills> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByUnPaidAmount_First(userIndex, unpaidAmount, isActive, orderByComparator);
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    public static Bills fetchByUnPaidAmount_First(long userIndex, double unpaidAmount, boolean isActive, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().fetchByUnPaidAmount_First(userIndex, unpaidAmount, isActive, orderByComparator);
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    public static Bills findByUnPaidAmount_Last(long userIndex, double unpaidAmount, boolean isActive, OrderByComparator<Bills> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByUnPaidAmount_Last(userIndex, unpaidAmount, isActive, orderByComparator);
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    public static Bills fetchByUnPaidAmount_Last(long userIndex, double unpaidAmount, boolean isActive, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().fetchByUnPaidAmount_Last(userIndex, unpaidAmount, isActive, orderByComparator);
    }


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63; and unpaidAmount &gt; &#63; and isActive = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public static Bills[] findByUnPaidAmount_PrevAndNext(long billIndex, long userIndex, double unpaidAmount, boolean isActive,
            OrderByComparator<Bills> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByUnPaidAmount_PrevAndNext(billIndex, userIndex, unpaidAmount, isActive, orderByComparator);
    }


    /**
     * Removes all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * isActive = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     */
    public static void removeByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive)
    {
        getPersistence().removeByUnPaidAmount(userIndex, unpaidAmount, isActive);
    }


    /**
     * Returns the number of billses where userIndex = &#63; and unpaidAmount &gt; &#63;
     * and isActive = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param isActive the is active
     * @return the number of matching billses
     */
    public static int countByUnPaidAmount(long userIndex, double unpaidAmount, boolean isActive)
    {
        return getPersistence().countByUnPaidAmount(userIndex, unpaidAmount, isActive);
    }


    /**
     * Caches the bills in the entity cache if it is enabled.
     *
     * @param bills the bills
     */
    public static void cacheResult(Bills bills)
    {
        getPersistence().cacheResult(bills);
    }


    /**
     * Caches the billses in the entity cache if it is enabled.
     *
     * @param billses the billses
     */
    public static void cacheResult(List<Bills> billses)
    {
        getPersistence().cacheResult(billses);
    }


    /**
     * Creates a new bills with the primary key. Does not add the bills to the database.
     *
     * @param billIndex the primary key for the new bills
     * @return the new bills
     */
    public static Bills create(long billIndex)
    {
        return getPersistence().create(billIndex);
    }


    /**
     * Removes the bills with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param billIndex the primary key of the bills
     * @return the bills that was removed
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public static Bills remove(long billIndex) throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().remove(billIndex);
    }


    public static Bills updateImpl(Bills bills)
    {
        return getPersistence().updateImpl(bills);
    }


    /**
     * Returns the bills with the primary key or throws a
     * <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    public static Bills findByPrimaryKey(long billIndex) throws com.alepo.se.crm.billing.exception.NoSuchBillsException
    {
        return getPersistence().findByPrimaryKey(billIndex);
    }


    /**
     * Returns the bills with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills, or <code>null</code> if a bills with the primary key could not
     *         be found
     */
    public static Bills fetchByPrimaryKey(long billIndex)
    {
        return getPersistence().fetchByPrimaryKey(billIndex);
    }


    /**
     * Returns all the billses.
     *
     * @return the billses
     */
    public static List<Bills> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<Bills> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<Bills> findAll(int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<Bills> findAll(int start, int end, OrderByComparator<Bills> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the billses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of billses.
     *
     * @return the number of billses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BillsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillsPersistence, BillsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillsPersistence.class);
        ServiceTracker<BillsPersistence, BillsPersistence> serviceTracker = new ServiceTracker<BillsPersistence, BillsPersistence>(
                bundle.getBundleContext(), BillsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}