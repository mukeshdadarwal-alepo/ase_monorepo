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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberAccountException;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber account service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccountUtil
 * @generated
 */
@ProviderType
public interface SubscriberAccountPersistence extends BasePersistence<SubscriberAccount>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberAccountUtil} to access the subscriber account persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchSubscriberAccountException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    public SubscriberAccount findBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberAccountException;


    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    public SubscriberAccount fetchBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    public SubscriberAccount fetchBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber account that was removed
     */
    public SubscriberAccount removeBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberAccountException;


    /**
     * Returns the number of subscriber accounts where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber accounts
     */
    public int countBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the subscriber accounts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber accounts
     */
    public java.util.List<SubscriberAccount> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @return the range of matching subscriber accounts
     */
    public java.util.List<SubscriberAccount> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber accounts
     */
    public java.util.List<SubscriberAccount> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber accounts
     */
    public java.util.List<SubscriberAccount> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    public SubscriberAccount findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator) throws NoSuchSubscriberAccountException;


    /**
     * Returns the first subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    public SubscriberAccount fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator);


    /**
     * Returns the last subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    public SubscriberAccount findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator) throws NoSuchSubscriberAccountException;


    /**
     * Returns the last subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    public SubscriberAccount fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator);


    /**
     * Returns the subscriber accounts before and after the current subscriber account in
     * the ordered set where companyId = &#63;.
     *
     * @param accountIndex the primary key of the current subscriber account
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber account
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    public SubscriberAccount[] findByCompanyId_PrevAndNext(long accountIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator) throws NoSuchSubscriberAccountException;


    /**
     * Removes all the subscriber accounts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber accounts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber accounts
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber account in the entity cache if it is enabled.
     *
     * @param subscriberAccount the subscriber account
     */
    public void cacheResult(SubscriberAccount subscriberAccount);


    /**
     * Caches the subscriber accounts in the entity cache if it is enabled.
     *
     * @param subscriberAccounts the subscriber accounts
     */
    public void cacheResult(java.util.List<SubscriberAccount> subscriberAccounts);


    /**
     * Creates a new subscriber account with the primary key. Does not add the subscriber
     * account to the database.
     *
     * @param accountIndex the primary key for the new subscriber account
     * @return the new subscriber account
     */
    public SubscriberAccount create(long accountIndex);


    /**
     * Removes the subscriber account with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account that was removed
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    public SubscriberAccount remove(long accountIndex) throws NoSuchSubscriberAccountException;


    public SubscriberAccount updateImpl(SubscriberAccount subscriberAccount);


    /**
     * Returns the subscriber account with the primary key or throws a
     * <code>NoSuchSubscriberAccountException</code> if it could not be found.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    public SubscriberAccount findByPrimaryKey(long accountIndex) throws NoSuchSubscriberAccountException;


    /**
     * Returns the subscriber account with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account, or <code>null</code> if a subscriber account with
     *         the primary key could not be found
     */
    public SubscriberAccount fetchByPrimaryKey(long accountIndex);


    /**
     * Returns all the subscriber accounts.
     *
     * @return the subscriber accounts
     */
    public java.util.List<SubscriberAccount> findAll();


    /**
     * Returns a range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @return the range of subscriber accounts
     */
    public java.util.List<SubscriberAccount> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber accounts
     */
    public java.util.List<SubscriberAccount> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber accounts
     */
    public java.util.List<SubscriberAccount> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberAccount> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber accounts from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber accounts.
     *
     * @return the number of subscriber accounts
     */
    public int countAll();
}