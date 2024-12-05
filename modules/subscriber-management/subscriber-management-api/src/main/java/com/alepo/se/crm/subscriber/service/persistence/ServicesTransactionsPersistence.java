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

import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the services transactions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUtil
 * @generated
 */
@ProviderType
public interface ServicesTransactionsPersistence extends BasePersistence<ServicesTransactions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServicesTransactionsUtil} to access the services transactions persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            Date endDate, long companyId) throws NoSuchServicesTransactionsException;


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId);


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId, boolean useFinderCache);


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    public ServicesTransactions removeByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId) throws NoSuchServicesTransactionsException;


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;
     * and endDate = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state, Date endDate,
            long companyId);


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or throws a <code>NoSuchServicesTransactionsException</code> if it could
     * not be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            long companyId) throws NoSuchServicesTransactionsException;


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId);


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId, boolean useFinderCache);


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    public ServicesTransactions removeByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId) throws NoSuchServicesTransactionsException;


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate,
            long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByActiveServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, Date endDate, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     */
    public void removeByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * endDate &lt; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByExpierServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            Date endDate, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     */
    public void removeByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServicesTransactions_First(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServicesTransactions_First(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServicesTransactions_Last(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServicesTransactions_Last(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex, int state,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeByServicesTransactions(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServicesTransactions(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServicesTransactionsStateNotEqual_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServiceIndexAndUserIndexAndState_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceIndex,
            long planIndex, int state, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex,
            long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServiceAndServiceOption_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceIndex,
            int serviceOptionIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns all the services transactionses where serviceIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId);


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceTransactionFromServiceIndex_First(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServiceTransactionFromServiceIndex_First(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceTransactionFromServiceIndex_Last(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServiceTransactionFromServiceIndex_Last(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServiceTransactionFromServiceIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where serviceIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     */
    public void removeByServiceTransactionFromServiceIndex(int serviceIndex, long companyId);


    /**
     * Returns the number of services transactionses where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServiceTransactionFromServiceIndex(int serviceIndex, long companyId);


    /**
     * Returns all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex,
            long companyId);


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByServiceTransactionFromServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex,
            int serviceOptionIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the number of services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceOptionIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByByServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceOptionIndex,
            int state, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId);


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or throws a <code>NoSuchServicesTransactionsException</code>
     * if it could not be found.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
            throws NoSuchServicesTransactionsException;


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId);


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    public ServicesTransactions removeBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
            throws NoSuchServicesTransactionsException;


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId);


    /**
     * Returns all the services transactionses where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriberIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriberIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriberIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriberIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findBySubscriberIndex_PrevAndNext(long serviceTransactionIndex, long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns the number of services transactionses where userIndex = &#63; and companyId
     * = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countBySubscriberIndex(long userIndex, long companyId);


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findBySubscriptionIdentifierIndex_PrevAndNext(long serviceTransactionIndex, long subscriptionIdentifierIndex,
            int state, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63; and companyId = &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId);


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long serviceTransactionIndex,
            long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63; and companyId = &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns all the services transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByCompanyId(long companyId);


    /**
     * Returns a range of all the services transactionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the services transactionses where companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses where companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public java.util.List<ServicesTransactions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the first services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public ServicesTransactions fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the last services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public ServicesTransactions findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Returns the last services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public ServicesTransactions fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions[] findByCompanyId_PrevAndNext(long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException;


    /**
     * Removes all the services transactionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of services transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the services transactions in the entity cache if it is enabled.
     *
     * @param servicesTransactions the services transactions
     */
    public void cacheResult(ServicesTransactions servicesTransactions);


    /**
     * Caches the services transactionses in the entity cache if it is enabled.
     *
     * @param servicesTransactionses the services transactionses
     */
    public void cacheResult(java.util.List<ServicesTransactions> servicesTransactionses);


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    public ServicesTransactions create(long serviceTransactionIndex);


    /**
     * Removes the services transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions that was removed
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions remove(long serviceTransactionIndex) throws NoSuchServicesTransactionsException;


    public ServicesTransactions updateImpl(ServicesTransactions servicesTransactions);


    /**
     * Returns the services transactions with the primary key or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public ServicesTransactions findByPrimaryKey(long serviceTransactionIndex) throws NoSuchServicesTransactionsException;


    /**
     * Returns the services transactions with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions, or <code>null</code> if a services transactions
     *         with the primary key could not be found
     */
    public ServicesTransactions fetchByPrimaryKey(long serviceTransactionIndex);


    /**
     * Returns all the services transactionses.
     *
     * @return the services transactionses
     */
    public java.util.List<ServicesTransactions> findAll();


    /**
     * Returns a range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of services transactionses
     */
    public java.util.List<ServicesTransactions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of services transactionses
     */
    public java.util.List<ServicesTransactions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator);


    /**
     * Returns an ordered range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of services transactionses
     */
    public java.util.List<ServicesTransactions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the services transactionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
     */
    public int countAll();
}