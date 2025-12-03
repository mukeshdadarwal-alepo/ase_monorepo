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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException;
import com.alepo.se.crm.inventory.model.AirtimeTransaction;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the airtime transaction service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransactionUtil
 * @generated
 */
@ProviderType
public interface AirtimeTransactionPersistence extends BasePersistence<AirtimeTransaction>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AirtimeTransactionUtil} to access the airtime transaction persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchAirtimeTransactionException</code> if it could not be
     * found.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public AirtimeTransaction findByafiliateIndex(long afiliateIndex, long companyId) throws NoSuchAirtimeTransactionException;


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public AirtimeTransaction fetchByafiliateIndex(long afiliateIndex, long companyId);


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public AirtimeTransaction fetchByafiliateIndex(long afiliateIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the airtime transaction where afiliateIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the airtime transaction that was removed
     */
    public AirtimeTransaction removeByafiliateIndex(long afiliateIndex, long companyId) throws NoSuchAirtimeTransactionException;


    /**
     * Returns the number of airtime transactions where afiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param afiliateIndex the afiliate index
     * @param companyId the company ID
     * @return the number of matching airtime transactions
     */
    public int countByafiliateIndex(long afiliateIndex, long companyId);


    /**
     * Returns all the airtime transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime transactions
     */
    public java.util.List<AirtimeTransaction> findByCompanyId(long companyId);


    /**
     * Returns a range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of matching airtime transactions
     */
    public java.util.List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime transactions
     */
    public java.util.List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator);


    /**
     * Returns an ordered range of all the airtime transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime transactions
     */
    public java.util.List<AirtimeTransaction> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public AirtimeTransaction findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator) throws NoSuchAirtimeTransactionException;


    /**
     * Returns the first airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public AirtimeTransaction fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator);


    /**
     * Returns the last airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    public AirtimeTransaction findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator) throws NoSuchAirtimeTransactionException;


    /**
     * Returns the last airtime transaction in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    public AirtimeTransaction fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator);


    /**
     * Returns the airtime transactions before and after the current airtime transaction
     * in the ordered set where companyId = &#63;.
     *
     * @param airtimeTransactionIndex the primary key of the current airtime transaction
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public AirtimeTransaction[] findByCompanyId_PrevAndNext(long airtimeTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator) throws NoSuchAirtimeTransactionException;


    /**
     * Removes all the airtime transactions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of airtime transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime transactions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the airtime transaction in the entity cache if it is enabled.
     *
     * @param airtimeTransaction the airtime transaction
     */
    public void cacheResult(AirtimeTransaction airtimeTransaction);


    /**
     * Caches the airtime transactions in the entity cache if it is enabled.
     *
     * @param airtimeTransactions the airtime transactions
     */
    public void cacheResult(java.util.List<AirtimeTransaction> airtimeTransactions);


    /**
     * Creates a new airtime transaction with the primary key. Does not add the airtime
     * transaction to the database.
     *
     * @param airtimeTransactionIndex the primary key for the new airtime transaction
     * @return the new airtime transaction
     */
    public AirtimeTransaction create(long airtimeTransactionIndex);


    /**
     * Removes the airtime transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction that was removed
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public AirtimeTransaction remove(long airtimeTransactionIndex) throws NoSuchAirtimeTransactionException;


    public AirtimeTransaction updateImpl(AirtimeTransaction airtimeTransaction);


    /**
     * Returns the airtime transaction with the primary key or throws a
     * <code>NoSuchAirtimeTransactionException</code> if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    public AirtimeTransaction findByPrimaryKey(long airtimeTransactionIndex) throws NoSuchAirtimeTransactionException;


    /**
     * Returns the airtime transaction with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction, or <code>null</code> if a airtime transaction with
     *         the primary key could not be found
     */
    public AirtimeTransaction fetchByPrimaryKey(long airtimeTransactionIndex);


    /**
     * Returns all the airtime transactions.
     *
     * @return the airtime transactions
     */
    public java.util.List<AirtimeTransaction> findAll();


    /**
     * Returns a range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of airtime transactions
     */
    public java.util.List<AirtimeTransaction> findAll(int start, int end);


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime transactions
     */
    public java.util.List<AirtimeTransaction> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator);


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime transactions
     */
    public java.util.List<AirtimeTransaction> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransaction> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the airtime transactions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of airtime transactions.
     *
     * @return the number of airtime transactions
     */
    public int countAll();
}