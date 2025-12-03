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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.CustomerViewTab;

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
 * The persistence utility for the customer view tab service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.CustomerViewTabPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTabPersistence
 * @generated
 */
public class CustomerViewTabUtil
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
    public static void clearCache(CustomerViewTab customerViewTab)
    {
        getPersistence().clearCache(customerViewTab);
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
    public static Map<Serializable, CustomerViewTab> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CustomerViewTab> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CustomerViewTab> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CustomerViewTab> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CustomerViewTab update(CustomerViewTab customerViewTab)
    {
        return getPersistence().update(customerViewTab);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CustomerViewTab update(CustomerViewTab customerViewTab, ServiceContext serviceContext)
    {
        return getPersistence().update(customerViewTab, serviceContext);
    }


    /**
     * Returns all the customer view tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the customer view tabs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @return the range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the customer view tabs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyId(long companyId, int start, int end, OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the customer view tabs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyId(long companyId, int start, int end, OrderByComparator<CustomerViewTab> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view tab
     * @throws NoSuchCustomerViewTabException if a matching customer view tab could not be
     *             found
     */
    public static CustomerViewTab findByCompanyId_First(long companyId, OrderByComparator<CustomerViewTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public static CustomerViewTab fetchByCompanyId_First(long companyId, OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view tab
     * @throws NoSuchCustomerViewTabException if a matching customer view tab could not be
     *             found
     */
    public static CustomerViewTab findByCompanyId_Last(long companyId, OrderByComparator<CustomerViewTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public static CustomerViewTab fetchByCompanyId_Last(long companyId, OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the customer view tabs before and after the current customer view tab in
     * the ordered set where companyId = &#63;.
     *
     * @param tabIndex the primary key of the current customer view tab
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer view tab
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public static CustomerViewTab[] findByCompanyId_PrevAndNext(long tabIndex, long companyId, OrderByComparator<CustomerViewTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyId_PrevAndNext(tabIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the customer view tabs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of customer view tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer view tabs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns all the customer view tabs where companyId = &#63; and tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @return the matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName)
    {
        return getPersistence().findByCompanyIdAndTabName(companyId, tabName);
    }


    /**
     * Returns a range of all the customer view tabs where companyId = &#63; and tabName =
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
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @return the range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end)
    {
        return getPersistence().findByCompanyIdAndTabName(companyId, tabName, start, end);
    }


    /**
     * Returns an ordered range of all the customer view tabs where companyId = &#63; and
     * tabName = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end,
            OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().findByCompanyIdAndTabName(companyId, tabName, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the customer view tabs where companyId = &#63; and
     * tabName = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer view tabs
     */
    public static List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end,
            OrderByComparator<CustomerViewTab> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyIdAndTabName(companyId, tabName, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first customer view tab in the ordered set where companyId = &#63; and
     * tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view tab
     * @throws NoSuchCustomerViewTabException if a matching customer view tab could not be
     *             found
     */
    public static CustomerViewTab findByCompanyIdAndTabName_First(long companyId, String tabName,
            OrderByComparator<CustomerViewTab> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyIdAndTabName_First(companyId, tabName, orderByComparator);
    }


    /**
     * Returns the first customer view tab in the ordered set where companyId = &#63; and
     * tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public static CustomerViewTab fetchByCompanyIdAndTabName_First(long companyId, String tabName,
            OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyIdAndTabName_First(companyId, tabName, orderByComparator);
    }


    /**
     * Returns the last customer view tab in the ordered set where companyId = &#63; and
     * tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view tab
     * @throws NoSuchCustomerViewTabException if a matching customer view tab could not be
     *             found
     */
    public static CustomerViewTab findByCompanyIdAndTabName_Last(long companyId, String tabName, OrderByComparator<CustomerViewTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyIdAndTabName_Last(companyId, tabName, orderByComparator);
    }


    /**
     * Returns the last customer view tab in the ordered set where companyId = &#63; and
     * tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public static CustomerViewTab fetchByCompanyIdAndTabName_Last(long companyId, String tabName,
            OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyIdAndTabName_Last(companyId, tabName, orderByComparator);
    }


    /**
     * Returns the customer view tabs before and after the current customer view tab in
     * the ordered set where companyId = &#63; and tabName = &#63;.
     *
     * @param tabIndex the primary key of the current customer view tab
     * @param companyId the company ID
     * @param tabName the tab name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer view tab
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public static CustomerViewTab[] findByCompanyIdAndTabName_PrevAndNext(long tabIndex, long companyId, String tabName,
            OrderByComparator<CustomerViewTab> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByCompanyIdAndTabName_PrevAndNext(tabIndex, companyId, tabName, orderByComparator);
    }


    /**
     * Removes all the customer view tabs where companyId = &#63; and tabName = &#63; from
     * the database.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     */
    public static void removeByCompanyIdAndTabName(long companyId, String tabName)
    {
        getPersistence().removeByCompanyIdAndTabName(companyId, tabName);
    }


    /**
     * Returns the number of customer view tabs where companyId = &#63; and tabName =
     * &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @return the number of matching customer view tabs
     */
    public static int countByCompanyIdAndTabName(long companyId, String tabName)
    {
        return getPersistence().countByCompanyIdAndTabName(companyId, tabName);
    }


    /**
     * Caches the customer view tab in the entity cache if it is enabled.
     *
     * @param customerViewTab the customer view tab
     */
    public static void cacheResult(CustomerViewTab customerViewTab)
    {
        getPersistence().cacheResult(customerViewTab);
    }


    /**
     * Caches the customer view tabs in the entity cache if it is enabled.
     *
     * @param customerViewTabs the customer view tabs
     */
    public static void cacheResult(List<CustomerViewTab> customerViewTabs)
    {
        getPersistence().cacheResult(customerViewTabs);
    }


    /**
     * Creates a new customer view tab with the primary key. Does not add the customer
     * view tab to the database.
     *
     * @param tabIndex the primary key for the new customer view tab
     * @return the new customer view tab
     */
    public static CustomerViewTab create(long tabIndex)
    {
        return getPersistence().create(tabIndex);
    }


    /**
     * Removes the customer view tab with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab that was removed
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public static CustomerViewTab remove(long tabIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().remove(tabIndex);
    }


    public static CustomerViewTab updateImpl(CustomerViewTab customerViewTab)
    {
        return getPersistence().updateImpl(customerViewTab);
    }


    /**
     * Returns the customer view tab with the primary key or throws a
     * <code>NoSuchCustomerViewTabException</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public static CustomerViewTab findByPrimaryKey(long tabIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException
    {
        return getPersistence().findByPrimaryKey(tabIndex);
    }


    /**
     * Returns the customer view tab with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab, or <code>null</code> if a customer view tab with the
     *         primary key could not be found
     */
    public static CustomerViewTab fetchByPrimaryKey(long tabIndex)
    {
        return getPersistence().fetchByPrimaryKey(tabIndex);
    }


    /**
     * Returns all the customer view tabs.
     *
     * @return the customer view tabs
     */
    public static List<CustomerViewTab> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the customer view tabs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @return the range of customer view tabs
     */
    public static List<CustomerViewTab> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the customer view tabs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of customer view tabs
     */
    public static List<CustomerViewTab> findAll(int start, int end, OrderByComparator<CustomerViewTab> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the customer view tabs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of customer view tabs
     */
    public static List<CustomerViewTab> findAll(int start, int end, OrderByComparator<CustomerViewTab> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the customer view tabs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of customer view tabs.
     *
     * @return the number of customer view tabs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CustomerViewTabPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CustomerViewTabPersistence, CustomerViewTabPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CustomerViewTabPersistence.class);
        ServiceTracker<CustomerViewTabPersistence, CustomerViewTabPersistence> serviceTracker = new ServiceTracker<CustomerViewTabPersistence, CustomerViewTabPersistence>(
                bundle.getBundleContext(), CustomerViewTabPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}