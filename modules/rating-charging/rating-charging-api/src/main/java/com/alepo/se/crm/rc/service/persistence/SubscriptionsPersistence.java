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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchSubscriptionsException;
import com.alepo.se.crm.rc.model.Subscriptions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriptions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsUtil
 * @generated
 */
@ProviderType
public interface SubscriptionsPersistence extends BasePersistence<Subscriptions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriptionsUtil} to access the subscriptions persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the subscriptionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriptionses
     */
    public java.util.List<Subscriptions> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriptionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @return the range of matching subscriptionses
     */
    public java.util.List<Subscriptions> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriptionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriptionses
     */
    public java.util.List<Subscriptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator);


    /**
     * Returns an ordered range of all the subscriptionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriptionses
     */
    public java.util.List<Subscriptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriptions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriptions
     * @throws NoSuchSubscriptionsException if a matching subscriptions could not be found
     */
    public Subscriptions findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator)
            throws NoSuchSubscriptionsException;


    /**
     * Returns the first subscriptions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriptions, or <code>null</code> if a matching
     *         subscriptions could not be found
     */
    public Subscriptions fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator);


    /**
     * Returns the last subscriptions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriptions
     * @throws NoSuchSubscriptionsException if a matching subscriptions could not be found
     */
    public Subscriptions findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator)
            throws NoSuchSubscriptionsException;


    /**
     * Returns the last subscriptions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriptions, or <code>null</code> if a matching
     *         subscriptions could not be found
     */
    public Subscriptions fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator);


    /**
     * Returns the subscriptionses before and after the current subscriptions in the
     * ordered set where companyId = &#63;.
     *
     * @param subscriptionIndex the primary key of the current subscriptions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriptions
     * @throws NoSuchSubscriptionsException if a subscriptions with the primary key could
     *             not be found
     */
    public Subscriptions[] findByCompanyId_PrevAndNext(long subscriptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator) throws NoSuchSubscriptionsException;


    /**
     * Removes all the subscriptionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriptionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriptionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriptions in the entity cache if it is enabled.
     *
     * @param subscriptions the subscriptions
     */
    public void cacheResult(Subscriptions subscriptions);


    /**
     * Caches the subscriptionses in the entity cache if it is enabled.
     *
     * @param subscriptionses the subscriptionses
     */
    public void cacheResult(java.util.List<Subscriptions> subscriptionses);


    /**
     * Creates a new subscriptions with the primary key. Does not add the subscriptions to
     * the database.
     *
     * @param subscriptionIndex the primary key for the new subscriptions
     * @return the new subscriptions
     */
    public Subscriptions create(long subscriptionIndex);


    /**
     * Removes the subscriptions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions that was removed
     * @throws NoSuchSubscriptionsException if a subscriptions with the primary key could
     *             not be found
     */
    public Subscriptions remove(long subscriptionIndex) throws NoSuchSubscriptionsException;


    public Subscriptions updateImpl(Subscriptions subscriptions);


    /**
     * Returns the subscriptions with the primary key or throws a
     * <code>NoSuchSubscriptionsException</code> if it could not be found.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions
     * @throws NoSuchSubscriptionsException if a subscriptions with the primary key could
     *             not be found
     */
    public Subscriptions findByPrimaryKey(long subscriptionIndex) throws NoSuchSubscriptionsException;


    /**
     * Returns the subscriptions with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions, or <code>null</code> if a subscriptions with the primary
     *         key could not be found
     */
    public Subscriptions fetchByPrimaryKey(long subscriptionIndex);


    /**
     * Returns all the subscriptionses.
     *
     * @return the subscriptionses
     */
    public java.util.List<Subscriptions> findAll();


    /**
     * Returns a range of all the subscriptionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @return the range of subscriptionses
     */
    public java.util.List<Subscriptions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriptionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriptionses
     */
    public java.util.List<Subscriptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator);


    /**
     * Returns an ordered range of all the subscriptionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriptionses
     */
    public java.util.List<Subscriptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Subscriptions> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriptionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriptionses.
     *
     * @return the number of subscriptionses
     */
    public int countAll();
}