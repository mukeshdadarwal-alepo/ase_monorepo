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

import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab;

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
 * The persistence utility for the customer view history tab service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.CustomerViewHistoryTabPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewHistoryTabPersistence
 * @generated
 */
public class CustomerViewHistoryTabUtil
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
    public static void clearCache(CustomerViewHistoryTab customerViewHistoryTab)
    {
        getPersistence().clearCache(customerViewHistoryTab);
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
    public static Map<Serializable, CustomerViewHistoryTab> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CustomerViewHistoryTab> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CustomerViewHistoryTab> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CustomerViewHistoryTab> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CustomerViewHistoryTab update(CustomerViewHistoryTab customerViewHistoryTab)
    {
        return getPersistence().update(customerViewHistoryTab);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CustomerViewHistoryTab update(CustomerViewHistoryTab customerViewHistoryTab, ServiceContext serviceContext)
    {
        return getPersistence().update(customerViewHistoryTab, serviceContext);
    }


    /**
     * Returns all the customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the customer view history tabs where companyId = &#63;.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @return the range of matching customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the customer view history tabs where companyId =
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the customer view history tabs where companyId =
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a matching customer view history
     *             tab could not be found
     */
    public static CustomerViewHistoryTab findByCompanyId_First(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view history tab, or <code>null</code> if a
     *         matching customer view history tab could not be found
     */
    public static CustomerViewHistoryTab fetchByCompanyId_First(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a matching customer view history
     *             tab could not be found
     */
    public static CustomerViewHistoryTab findByCompanyId_Last(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view history tab, or <code>null</code> if a
     *         matching customer view history tab could not be found
     */
    public static CustomerViewHistoryTab fetchByCompanyId_Last(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the customer view history tabs before and after the current customer view
     * history tab in the ordered set where companyId = &#63;.
     *
     * @param tabIndex the primary key of the current customer view history tab
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    public static CustomerViewHistoryTab[] findByCompanyId_PrevAndNext(long tabIndex, long companyId,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException
    {
        return getPersistence().findByCompanyId_PrevAndNext(tabIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the customer view history tabs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer view history tabs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the customer view history tab in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTab the customer view history tab
     */
    public static void cacheResult(CustomerViewHistoryTab customerViewHistoryTab)
    {
        getPersistence().cacheResult(customerViewHistoryTab);
    }


    /**
     * Caches the customer view history tabs in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTabs the customer view history tabs
     */
    public static void cacheResult(List<CustomerViewHistoryTab> customerViewHistoryTabs)
    {
        getPersistence().cacheResult(customerViewHistoryTabs);
    }


    /**
     * Creates a new customer view history tab with the primary key. Does not add the
     * customer view history tab to the database.
     *
     * @param tabIndex the primary key for the new customer view history tab
     * @return the new customer view history tab
     */
    public static CustomerViewHistoryTab create(long tabIndex)
    {
        return getPersistence().create(tabIndex);
    }


    /**
     * Removes the customer view history tab with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab that was removed
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    public static CustomerViewHistoryTab remove(long tabIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException
    {
        return getPersistence().remove(tabIndex);
    }


    public static CustomerViewHistoryTab updateImpl(CustomerViewHistoryTab customerViewHistoryTab)
    {
        return getPersistence().updateImpl(customerViewHistoryTab);
    }


    /**
     * Returns the customer view history tab with the primary key or throws a
     * <code>NoSuchCustomerViewHistoryTabException</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    public static CustomerViewHistoryTab findByPrimaryKey(long tabIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException
    {
        return getPersistence().findByPrimaryKey(tabIndex);
    }


    /**
     * Returns the customer view history tab with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab, or <code>null</code> if a customer view
     *         history tab with the primary key could not be found
     */
    public static CustomerViewHistoryTab fetchByPrimaryKey(long tabIndex)
    {
        return getPersistence().fetchByPrimaryKey(tabIndex);
    }


    /**
     * Returns all the customer view history tabs.
     *
     * @return the customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @return the range of customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findAll(int start, int end, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of customer view history tabs
     */
    public static List<CustomerViewHistoryTab> findAll(int start, int end, OrderByComparator<CustomerViewHistoryTab> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the customer view history tabs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of customer view history tabs.
     *
     * @return the number of customer view history tabs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CustomerViewHistoryTabPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CustomerViewHistoryTabPersistence, CustomerViewHistoryTabPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CustomerViewHistoryTabPersistence.class);
        ServiceTracker<CustomerViewHistoryTabPersistence, CustomerViewHistoryTabPersistence> serviceTracker = new ServiceTracker<CustomerViewHistoryTabPersistence, CustomerViewHistoryTabPersistence>(
                bundle.getBundleContext(), CustomerViewHistoryTabPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}