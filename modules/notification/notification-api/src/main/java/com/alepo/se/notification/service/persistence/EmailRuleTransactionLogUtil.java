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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.model.EmailRuleTransactionLog;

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
 * The persistence utility for the email rule transaction log service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EmailRuleTransactionLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleTransactionLogPersistence
 * @generated
 */
public class EmailRuleTransactionLogUtil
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
    public static void clearCache(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        getPersistence().clearCache(emailRuleTransactionLog);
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
    public static Map<Serializable, EmailRuleTransactionLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EmailRuleTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EmailRuleTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EmailRuleTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EmailRuleTransactionLog update(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return getPersistence().update(emailRuleTransactionLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EmailRuleTransactionLog update(EmailRuleTransactionLog emailRuleTransactionLog, ServiceContext serviceContext)
    {
        return getPersistence().update(emailRuleTransactionLog, serviceContext);
    }


    /**
     * Returns all the email rule transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the email rule transaction logs where companyId = &#63;.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of matching email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs where companyId =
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs where companyId =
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<EmailRuleTransactionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a matching email rule transaction
     *             log could not be found
     */
    public static EmailRuleTransactionLog findByCompanyId_First(long companyId, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule transaction log, or <code>null</code> if a
     *         matching email rule transaction log could not be found
     */
    public static EmailRuleTransactionLog fetchByCompanyId_First(long companyId, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a matching email rule transaction
     *             log could not be found
     */
    public static EmailRuleTransactionLog findByCompanyId_Last(long companyId, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule transaction log, or <code>null</code> if a
     *         matching email rule transaction log could not be found
     */
    public static EmailRuleTransactionLog fetchByCompanyId_Last(long companyId, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the email rule transaction logs before and after the current email rule
     * transaction log in the ordered set where companyId = &#63;.
     *
     * @param emailRuleTransactionLogIndex the primary key of the current email rule
     *            transaction log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public static EmailRuleTransactionLog[] findByCompanyId_PrevAndNext(long emailRuleTransactionLogIndex, long companyId,
            OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(emailRuleTransactionLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the email rule transaction logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of email rule transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rule transaction logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the email rule transaction log in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLog the email rule transaction log
     */
    public static void cacheResult(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        getPersistence().cacheResult(emailRuleTransactionLog);
    }


    /**
     * Caches the email rule transaction logs in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLogs the email rule transaction logs
     */
    public static void cacheResult(List<EmailRuleTransactionLog> emailRuleTransactionLogs)
    {
        getPersistence().cacheResult(emailRuleTransactionLogs);
    }


    /**
     * Creates a new email rule transaction log with the primary key. Does not add the
     * email rule transaction log to the database.
     *
     * @param emailRuleTransactionLogIndex the primary key for the new email rule
     *            transaction log
     * @return the new email rule transaction log
     */
    public static EmailRuleTransactionLog create(long emailRuleTransactionLogIndex)
    {
        return getPersistence().create(emailRuleTransactionLogIndex);
    }


    /**
     * Removes the email rule transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log that was removed
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public static EmailRuleTransactionLog remove(long emailRuleTransactionLogIndex)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException
    {
        return getPersistence().remove(emailRuleTransactionLogIndex);
    }


    public static EmailRuleTransactionLog updateImpl(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return getPersistence().updateImpl(emailRuleTransactionLog);
    }


    /**
     * Returns the email rule transaction log with the primary key or throws a
     * <code>NoSuchEmailRuleTransactionLogException</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public static EmailRuleTransactionLog findByPrimaryKey(long emailRuleTransactionLogIndex)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException
    {
        return getPersistence().findByPrimaryKey(emailRuleTransactionLogIndex);
    }


    /**
     * Returns the email rule transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log, or <code>null</code> if a email rule
     *         transaction log with the primary key could not be found
     */
    public static EmailRuleTransactionLog fetchByPrimaryKey(long emailRuleTransactionLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(emailRuleTransactionLogIndex);
    }


    /**
     * Returns all the email rule transaction logs.
     *
     * @return the email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findAll(int start, int end, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule transaction logs
     */
    public static List<EmailRuleTransactionLog> findAll(int start, int end, OrderByComparator<EmailRuleTransactionLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the email rule transaction logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of email rule transaction logs.
     *
     * @return the number of email rule transaction logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EmailRuleTransactionLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EmailRuleTransactionLogPersistence, EmailRuleTransactionLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EmailRuleTransactionLogPersistence.class);
        ServiceTracker<EmailRuleTransactionLogPersistence, EmailRuleTransactionLogPersistence> serviceTracker = new ServiceTracker<EmailRuleTransactionLogPersistence, EmailRuleTransactionLogPersistence>(
                bundle.getBundleContext(), EmailRuleTransactionLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}