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
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the services transactions service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.ServicesTransactionsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsPersistence
 * @generated
 */
public class ServicesTransactionsUtil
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
    public static void clearCache(ServicesTransactions servicesTransactions)
    {
        getPersistence().clearCache(servicesTransactions);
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
    public static Map<Serializable, ServicesTransactions> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServicesTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServicesTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServicesTransactions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServicesTransactions update(ServicesTransactions servicesTransactions)
    {
        return getPersistence().update(servicesTransactions);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServicesTransactions update(ServicesTransactions servicesTransactions, ServiceContext serviceContext)
    {
        return getPersistence().update(servicesTransactions, serviceContext);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; or throws a <code>NoSuchServicesTransactionsException</code> if it could not
     * be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate) throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate)
    {
        return getPersistence().fetchByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, boolean useFinderCache)
    {
        return getPersistence().fetchByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate,
                useFinderCache);
    }


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @return the services transactions that was removed
     */
    public static ServicesTransactions removeByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate) throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().removeByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;
     * and endDate = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @return the number of matching services transactionses
     */
    public static int countByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            Date endDate)
    {
        return getPersistence().countByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state) throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state)
    {
        return getPersistence().fetchByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, boolean useFinderCache)
    {
        return getPersistence().fetchByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, useFinderCache);
    }


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the services transactions that was removed
     */
    public static ServicesTransactions removeByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state) throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().removeByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state)
    {
        return getPersistence().countByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate)
    {
        return getPersistence().findByActiveServicesTransactions(userIndex, planIndex, state, endDate);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, int start,
            int end)
    {
        return getPersistence().findByActiveServicesTransactions(userIndex, planIndex, state, endDate, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByActiveServicesTransactions(userIndex, planIndex, state, endDate, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByActiveServicesTransactions(userIndex, planIndex, state, endDate, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByActiveServicesTransactions_First(userIndex, planIndex, state, endDate, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByActiveServicesTransactions_First(userIndex, planIndex, state, endDate, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByActiveServicesTransactions_Last(userIndex, planIndex, state, endDate, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByActiveServicesTransactions_Last(userIndex, planIndex, state, endDate, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63; and endDate &ge; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByActiveServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, Date endDate, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByActiveServicesTransactions_PrevAndNext(serviceTransactionIndex, userIndex, planIndex, state, endDate,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     */
    public static void removeByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate)
    {
        getPersistence().removeByActiveServicesTransactions(userIndex, planIndex, state, endDate);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63; and endDate &ge; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @return the number of matching services transactionses
     */
    public static int countByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate)
    {
        return getPersistence().countByActiveServicesTransactions(userIndex, planIndex, state, endDate);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate)
    {
        return getPersistence().findByExpierServicesTransactions(userIndex, planIndex, endDate);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and endDate &lt; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, int start, int end)
    {
        return getPersistence().findByExpierServicesTransactions(userIndex, planIndex, endDate, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByExpierServicesTransactions(userIndex, planIndex, endDate, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByExpierServicesTransactions(userIndex, planIndex, endDate, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByExpierServicesTransactions_First(userIndex, planIndex, endDate, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByExpierServicesTransactions_First(userIndex, planIndex, endDate, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByExpierServicesTransactions_Last(userIndex, planIndex, endDate, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByExpierServicesTransactions_Last(userIndex, planIndex, endDate, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * endDate &lt; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByExpierServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            Date endDate, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByExpierServicesTransactions_PrevAndNext(serviceTransactionIndex, userIndex, planIndex, endDate,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     */
    public static void removeByExpierServicesTransactions(long userIndex, long planIndex, Date endDate)
    {
        getPersistence().removeByExpierServicesTransactions(userIndex, planIndex, endDate);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and endDate &lt; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @return the number of matching services transactionses
     */
    public static int countByExpierServicesTransactions(long userIndex, long planIndex, Date endDate)
    {
        return getPersistence().countByExpierServicesTransactions(userIndex, planIndex, endDate);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state)
    {
        return getPersistence().findByServicesTransactions(userIndex, planIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, int start, int end)
    {
        return getPersistence().findByServicesTransactions(userIndex, planIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServicesTransactions(userIndex, planIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServicesTransactions(userIndex, planIndex, state, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServicesTransactions_First(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactions_First(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServicesTransactions_First(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServicesTransactions_First(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServicesTransactions_Last(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactions_Last(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServicesTransactions_Last(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServicesTransactions_Last(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactions_PrevAndNext(serviceTransactionIndex, userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     */
    public static void removeByServicesTransactions(long userIndex, long planIndex, int state)
    {
        getPersistence().removeByServicesTransactions(userIndex, planIndex, state);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countByServicesTransactions(long userIndex, long planIndex, int state)
    {
        return getPersistence().countByServicesTransactions(userIndex, planIndex, state);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state)
    {
        return getPersistence().findByServicesTransactionsStateNotEqual(userIndex, planIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, int start, int end)
    {
        return getPersistence().findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactionsStateNotEqual_First(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServicesTransactionsStateNotEqual_First(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactionsStateNotEqual_Last(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServicesTransactionsStateNotEqual_Last(userIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state &ne; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServicesTransactionsStateNotEqual_PrevAndNext(long serviceTransactionIndex, long userIndex,
            long planIndex, int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServicesTransactionsStateNotEqual_PrevAndNext(serviceTransactionIndex, userIndex, planIndex, state,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     */
    public static void removeByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state)
    {
        getPersistence().removeByServicesTransactionsStateNotEqual(userIndex, planIndex, state);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state)
    {
        return getPersistence().countByServicesTransactionsStateNotEqual(userIndex, planIndex, state);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state)
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            int start, int end)
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState_First(userIndex, serviceIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceIndexAndUserIndexAndState_First(userIndex, serviceIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState_Last(userIndex, serviceIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceIndexAndUserIndexAndState_Last(userIndex, serviceIndex, planIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServiceIndexAndUserIndexAndState_PrevAndNext(long serviceTransactionIndex, long userIndex,
            int serviceIndex, long planIndex, int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceIndexAndUserIndexAndState_PrevAndNext(serviceTransactionIndex, userIndex, serviceIndex, planIndex, state,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     */
    public static void removeByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state)
    {
        getPersistence().removeByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state)
    {
        return getPersistence().countByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex)
    {
        return getPersistence().findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, int start,
            int end)
    {
        return getPersistence().findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceAndServiceOption_First(userIndex, serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceAndServiceOption_First(userIndex, serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceAndServiceOption_Last(userIndex, serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceAndServiceOption_Last(userIndex, serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServiceAndServiceOption_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceIndex,
            int serviceOptionIndex, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceAndServiceOption_PrevAndNext(serviceTransactionIndex, userIndex, serviceIndex, serviceOptionIndex,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     */
    public static void removeByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex)
    {
        getPersistence().removeByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the number of matching services transactionses
     */
    public static int countByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex)
    {
        return getPersistence().countByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns all the services transactionses where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex)
    {
        return getPersistence().findByServiceTransactionFromServiceIndex(serviceIndex);
    }


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, int start, int end)
    {
        return getPersistence().findByServiceTransactionFromServiceIndex(serviceIndex, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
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
     * @param serviceIndex the service index
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServiceTransactionFromServiceIndex(serviceIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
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
     * @param serviceIndex the service index
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceTransactionFromServiceIndex(serviceIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceTransactionFromServiceIndex_First(int serviceIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceIndex_First(serviceIndex, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceTransactionFromServiceIndex_First(int serviceIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionFromServiceIndex_First(serviceIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceTransactionFromServiceIndex_Last(int serviceIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceIndex_Last(serviceIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceTransactionFromServiceIndex_Last(int serviceIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionFromServiceIndex_Last(serviceIndex, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServiceTransactionFromServiceIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceIndex_PrevAndNext(serviceTransactionIndex, serviceIndex, orderByComparator);
    }


    /**
     * Removes all the services transactionses where serviceIndex = &#63; from the
     * database.
     *
     * @param serviceIndex the service index
     */
    public static void removeByServiceTransactionFromServiceIndex(int serviceIndex)
    {
        getPersistence().removeByServiceTransactionFromServiceIndex(serviceIndex);
    }


    /**
     * Returns the number of services transactionses where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @return the number of matching services transactionses
     */
    public static int countByServiceTransactionFromServiceIndex(int serviceIndex)
    {
        return getPersistence().countByServiceTransactionFromServiceIndex(serviceIndex);
    }


    /**
     * Returns all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex)
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, int start,
            int end)
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex_First(serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionFromServiceOptionIndex_First(serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex_Last(serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionFromServiceOptionIndex_Last(serviceIndex, serviceOptionIndex, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63; and serviceOptionIndex =
     * &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByServiceTransactionFromServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex,
            int serviceOptionIndex, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByServiceTransactionFromServiceOptionIndex_PrevAndNext(serviceTransactionIndex, serviceIndex, serviceOptionIndex,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     */
    public static void removeByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex)
    {
        getPersistence().removeByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the number of services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the number of matching services transactionses
     */
    public static int countByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex)
    {
        return getPersistence().countByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state)
    {
        return getPersistence().findByByServiceOptionIndex(userIndex, serviceOptionIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, int start, int end)
    {
        return getPersistence().findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByByServiceOptionIndex_First(userIndex, serviceOptionIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByByServiceOptionIndex_First(userIndex, serviceOptionIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByByServiceOptionIndex_Last(userIndex, serviceOptionIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchByByServiceOptionIndex_Last(userIndex, serviceOptionIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceOptionIndex =
     * &#63; and state &ne; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findByByServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceOptionIndex,
            int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByByServiceOptionIndex_PrevAndNext(serviceTransactionIndex, userIndex, serviceOptionIndex, state,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     */
    public static void removeByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state)
    {
        getPersistence().removeByByServiceOptionIndex(userIndex, serviceOptionIndex, state);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state)
    {
        return getPersistence().countByByServiceOptionIndex(userIndex, serviceOptionIndex, state);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * or throws a <code>NoSuchServicesTransactionsException</code> if it could not be
     * found.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriberIndexAndServiceIndex(userIndex, serviceIndex);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex)
    {
        return getPersistence().fetchBySubscriberIndexAndServiceIndex(userIndex, serviceIndex);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberIndexAndServiceIndex(userIndex, serviceIndex, useFinderCache);
    }


    /**
     * Removes the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @return the services transactions that was removed
     */
    public static ServicesTransactions removeBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().removeBySubscriberIndexAndServiceIndex(userIndex, serviceIndex);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @return the number of matching services transactionses
     */
    public static int countBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex)
    {
        return getPersistence().countBySubscriberIndexAndServiceIndex(userIndex, serviceIndex);
    }


    /**
     * Returns all the services transactionses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriberIndex(long userIndex)
    {
        return getPersistence().findBySubscriberIndex(userIndex);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriberIndex(long userIndex, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(userIndex, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex =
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriberIndex(long userIndex, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(userIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex =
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriberIndex(long userIndex, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(userIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriberIndex_First(long userIndex, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriberIndex_First(userIndex, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriberIndex_First(long userIndex, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(userIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriberIndex_Last(long userIndex, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriberIndex_Last(userIndex, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriberIndex_Last(long userIndex, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(userIndex, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findBySubscriberIndex_PrevAndNext(long serviceTransactionIndex, long userIndex,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(serviceTransactionIndex, userIndex, orderByComparator);
    }


    /**
     * Removes all the services transactionses where userIndex = &#63; from the database.
     *
     * @param userIndex the user index
     */
    public static void removeBySubscriberIndex(long userIndex)
    {
        getPersistence().removeBySubscriberIndex(userIndex);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the number of matching services transactionses
     */
    public static int countBySubscriberIndex(long userIndex)
    {
        return getPersistence().countBySubscriberIndex(userIndex);
    }


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_First(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_First(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_Last(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_Last(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * &ne; &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findBySubscriptionIdentifierIndex_PrevAndNext(long serviceTransactionIndex, long subscriptionIdentifierIndex,
            int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_PrevAndNext(serviceTransactionIndex, subscriptionIdentifierIndex, state,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     */
    public static void removeBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state)
    {
        getPersistence().removeBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state)
    {
        return getPersistence().countBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, int start,
            int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, start, end);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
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
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    public static List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    public static ServicesTransactions findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    public static ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex, state, orderByComparator);
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long serviceTransactionIndex,
            long subscriptionIdentifierIndex, int state, OrderByComparator<ServicesTransactions> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_PrevAndNext(serviceTransactionIndex, subscriptionIdentifierIndex, state,
                orderByComparator);
    }


    /**
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     */
    public static void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
    {
        getPersistence().removeBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the number of matching services transactionses
     */
    public static int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
    {
        return getPersistence().countBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


    /**
     * Caches the services transactions in the entity cache if it is enabled.
     *
     * @param servicesTransactions the services transactions
     */
    public static void cacheResult(ServicesTransactions servicesTransactions)
    {
        getPersistence().cacheResult(servicesTransactions);
    }


    /**
     * Caches the services transactionses in the entity cache if it is enabled.
     *
     * @param servicesTransactionses the services transactionses
     */
    public static void cacheResult(List<ServicesTransactions> servicesTransactionses)
    {
        getPersistence().cacheResult(servicesTransactionses);
    }


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    public static ServicesTransactions create(long serviceTransactionIndex)
    {
        return getPersistence().create(serviceTransactionIndex);
    }


    /**
     * Removes the services transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions that was removed
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions remove(long serviceTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().remove(serviceTransactionIndex);
    }


    public static ServicesTransactions updateImpl(ServicesTransactions servicesTransactions)
    {
        return getPersistence().updateImpl(servicesTransactions);
    }


    /**
     * Returns the services transactions with the primary key or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    public static ServicesTransactions findByPrimaryKey(long serviceTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException
    {
        return getPersistence().findByPrimaryKey(serviceTransactionIndex);
    }


    /**
     * Returns the services transactions with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions, or <code>null</code> if a services transactions
     *         with the primary key could not be found
     */
    public static ServicesTransactions fetchByPrimaryKey(long serviceTransactionIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceTransactionIndex);
    }


    /**
     * Returns all the services transactionses.
     *
     * @return the services transactionses
     */
    public static List<ServicesTransactions> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<ServicesTransactions> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<ServicesTransactions> findAll(int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<ServicesTransactions> findAll(int start, int end, OrderByComparator<ServicesTransactions> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the services transactionses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServicesTransactionsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServicesTransactionsPersistence, ServicesTransactionsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServicesTransactionsPersistence.class);
        ServiceTracker<ServicesTransactionsPersistence, ServicesTransactionsPersistence> serviceTracker = new ServiceTracker<ServicesTransactionsPersistence, ServicesTransactionsPersistence>(
                bundle.getBundleContext(), ServicesTransactionsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}