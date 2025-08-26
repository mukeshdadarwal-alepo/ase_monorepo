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

import com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewTabException;
import com.alepo.se.crm.subscriber.model.CustomerViewTab;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the customer view tab service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTabUtil
 * @generated
 */
@ProviderType
public interface CustomerViewTabPersistence extends BasePersistence<CustomerViewTab>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CustomerViewTabUtil} to access the customer view tab persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the customer view tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer view tabs
     */
    public java.util.List<CustomerViewTab> findByCompanyId(long companyId);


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
    public java.util.List<CustomerViewTab> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<CustomerViewTab> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public java.util.List<CustomerViewTab> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator, boolean useFinderCache);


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
    public CustomerViewTab findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator)
            throws NoSuchCustomerViewTabException;


    /**
     * Returns the first customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public CustomerViewTab fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public CustomerViewTab findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator)
            throws NoSuchCustomerViewTabException;


    /**
     * Returns the last customer view tab in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view tab, or <code>null</code> if a matching
     *         customer view tab could not be found
     */
    public CustomerViewTab fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public CustomerViewTab[] findByCompanyId_PrevAndNext(long tabIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator) throws NoSuchCustomerViewTabException;


    /**
     * Removes all the customer view tabs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of customer view tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer view tabs
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns all the customer view tabs where companyId = &#63; and tabName = &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @return the matching customer view tabs
     */
    public java.util.List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName);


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
    public java.util.List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end);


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
    public java.util.List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public java.util.List<CustomerViewTab> findByCompanyIdAndTabName(long companyId, String tabName, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator, boolean useFinderCache);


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
    public CustomerViewTab findByCompanyIdAndTabName_First(long companyId, String tabName,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator) throws NoSuchCustomerViewTabException;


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
    public CustomerViewTab fetchByCompanyIdAndTabName_First(long companyId, String tabName,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public CustomerViewTab findByCompanyIdAndTabName_Last(long companyId, String tabName,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator) throws NoSuchCustomerViewTabException;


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
    public CustomerViewTab fetchByCompanyIdAndTabName_Last(long companyId, String tabName,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public CustomerViewTab[] findByCompanyIdAndTabName_PrevAndNext(long tabIndex, long companyId, String tabName,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator) throws NoSuchCustomerViewTabException;


    /**
     * Removes all the customer view tabs where companyId = &#63; and tabName = &#63; from
     * the database.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     */
    public void removeByCompanyIdAndTabName(long companyId, String tabName);


    /**
     * Returns the number of customer view tabs where companyId = &#63; and tabName =
     * &#63;.
     *
     * @param companyId the company ID
     * @param tabName the tab name
     * @return the number of matching customer view tabs
     */
    public int countByCompanyIdAndTabName(long companyId, String tabName);


    /**
     * Caches the customer view tab in the entity cache if it is enabled.
     *
     * @param customerViewTab the customer view tab
     */
    public void cacheResult(CustomerViewTab customerViewTab);


    /**
     * Caches the customer view tabs in the entity cache if it is enabled.
     *
     * @param customerViewTabs the customer view tabs
     */
    public void cacheResult(java.util.List<CustomerViewTab> customerViewTabs);


    /**
     * Creates a new customer view tab with the primary key. Does not add the customer
     * view tab to the database.
     *
     * @param tabIndex the primary key for the new customer view tab
     * @return the new customer view tab
     */
    public CustomerViewTab create(long tabIndex);


    /**
     * Removes the customer view tab with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab that was removed
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public CustomerViewTab remove(long tabIndex) throws NoSuchCustomerViewTabException;


    public CustomerViewTab updateImpl(CustomerViewTab customerViewTab);


    /**
     * Returns the customer view tab with the primary key or throws a
     * <code>NoSuchCustomerViewTabException</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab
     * @throws NoSuchCustomerViewTabException if a customer view tab with the primary key
     *             could not be found
     */
    public CustomerViewTab findByPrimaryKey(long tabIndex) throws NoSuchCustomerViewTabException;


    /**
     * Returns the customer view tab with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab, or <code>null</code> if a customer view tab with the
     *         primary key could not be found
     */
    public CustomerViewTab fetchByPrimaryKey(long tabIndex);


    /**
     * Returns all the customer view tabs.
     *
     * @return the customer view tabs
     */
    public java.util.List<CustomerViewTab> findAll();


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
    public java.util.List<CustomerViewTab> findAll(int start, int end);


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
    public java.util.List<CustomerViewTab> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator);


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
    public java.util.List<CustomerViewTab> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewTab> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the customer view tabs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of customer view tabs.
     *
     * @return the number of customer view tabs
     */
    public int countAll();
}