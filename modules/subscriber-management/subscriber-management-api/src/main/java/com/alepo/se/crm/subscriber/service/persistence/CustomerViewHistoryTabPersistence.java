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

import com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException;
import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the customer view history tab service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewHistoryTabUtil
 * @generated
 */
@ProviderType
public interface CustomerViewHistoryTabPersistence extends BasePersistence<CustomerViewHistoryTab>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CustomerViewHistoryTabUtil} to access the customer view history tab persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer view history tabs
     */
    public java.util.List<CustomerViewHistoryTab> findByCompanyId(long companyId);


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
    public java.util.List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator);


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
    public java.util.List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator, boolean useFinderCache);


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
    public CustomerViewHistoryTab findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator) throws NoSuchCustomerViewHistoryTabException;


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
    public CustomerViewHistoryTab fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator);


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
    public CustomerViewHistoryTab findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator) throws NoSuchCustomerViewHistoryTabException;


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
    public CustomerViewHistoryTab fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator);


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
    public CustomerViewHistoryTab[] findByCompanyId_PrevAndNext(long tabIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator) throws NoSuchCustomerViewHistoryTabException;


    /**
     * Removes all the customer view history tabs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer view history tabs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the customer view history tab in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTab the customer view history tab
     */
    public void cacheResult(CustomerViewHistoryTab customerViewHistoryTab);


    /**
     * Caches the customer view history tabs in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTabs the customer view history tabs
     */
    public void cacheResult(java.util.List<CustomerViewHistoryTab> customerViewHistoryTabs);


    /**
     * Creates a new customer view history tab with the primary key. Does not add the
     * customer view history tab to the database.
     *
     * @param tabIndex the primary key for the new customer view history tab
     * @return the new customer view history tab
     */
    public CustomerViewHistoryTab create(long tabIndex);


    /**
     * Removes the customer view history tab with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab that was removed
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    public CustomerViewHistoryTab remove(long tabIndex) throws NoSuchCustomerViewHistoryTabException;


    public CustomerViewHistoryTab updateImpl(CustomerViewHistoryTab customerViewHistoryTab);


    /**
     * Returns the customer view history tab with the primary key or throws a
     * <code>NoSuchCustomerViewHistoryTabException</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    public CustomerViewHistoryTab findByPrimaryKey(long tabIndex) throws NoSuchCustomerViewHistoryTabException;


    /**
     * Returns the customer view history tab with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab, or <code>null</code> if a customer view
     *         history tab with the primary key could not be found
     */
    public CustomerViewHistoryTab fetchByPrimaryKey(long tabIndex);


    /**
     * Returns all the customer view history tabs.
     *
     * @return the customer view history tabs
     */
    public java.util.List<CustomerViewHistoryTab> findAll();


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
    public java.util.List<CustomerViewHistoryTab> findAll(int start, int end);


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
    public java.util.List<CustomerViewHistoryTab> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator);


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
    public java.util.List<CustomerViewHistoryTab> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerViewHistoryTab> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the customer view history tabs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of customer view history tabs.
     *
     * @return the number of customer view history tabs
     */
    public int countAll();
}