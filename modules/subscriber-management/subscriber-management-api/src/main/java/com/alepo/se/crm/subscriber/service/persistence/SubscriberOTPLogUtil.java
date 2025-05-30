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

import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;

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
 * The persistence utility for the subscriber otp log service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberOTPLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLogPersistence
 * @generated
 */
public class SubscriberOTPLogUtil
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
    public static void clearCache(SubscriberOTPLog subscriberOTPLog)
    {
        getPersistence().clearCache(subscriberOTPLog);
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
    public static Map<Serializable, SubscriberOTPLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberOTPLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberOTPLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberOTPLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberOTPLog update(SubscriberOTPLog subscriberOTPLog)
    {
        return getPersistence().update(subscriberOTPLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberOTPLog update(SubscriberOTPLog subscriberOTPLog, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberOTPLog, serviceContext);
    }


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSubscriberOTPLogException</code> if it could not be found.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    public static SubscriberOTPLog findByEmailOrMobile(String emailOrMobile, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().findByEmailOrMobile(emailOrMobile, companyId);
    }


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public static SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId)
    {
        return getPersistence().fetchByEmailOrMobile(emailOrMobile, companyId);
    }


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public static SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByEmailOrMobile(emailOrMobile, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber otp log where emailOrMobile = &#63; and companyId = &#63;
     * from the database.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the subscriber otp log that was removed
     */
    public static SubscriberOTPLog removeByEmailOrMobile(String emailOrMobile, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().removeByEmailOrMobile(emailOrMobile, companyId);
    }


    /**
     * Returns the number of subscriber otp logs where emailOrMobile = &#63; and companyId
     * = &#63;.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
     */
    public static int countByEmailOrMobile(String emailOrMobile, long companyId)
    {
        return getPersistence().countByEmailOrMobile(emailOrMobile, companyId);
    }


    /**
     * Returns all the subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber otp logs
     */
    public static List<SubscriberOTPLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of matching subscriber otp logs
     */
    public static List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber otp logs
     */
    public static List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber otp logs
     */
    public static List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    public static SubscriberOTPLog findByCompanyId_First(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public static SubscriberOTPLog fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    public static SubscriberOTPLog findByCompanyId_Last(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public static SubscriberOTPLog fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber otp logs before and after the current subscriber otp log in
     * the ordered set where companyId = &#63;.
     *
     * @param logIndex the primary key of the current subscriber otp log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    public static SubscriberOTPLog[] findByCompanyId_PrevAndNext(long logIndex, long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(logIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber otp logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber otp log in the entity cache if it is enabled.
     *
     * @param subscriberOTPLog the subscriber otp log
     */
    public static void cacheResult(SubscriberOTPLog subscriberOTPLog)
    {
        getPersistence().cacheResult(subscriberOTPLog);
    }


    /**
     * Caches the subscriber otp logs in the entity cache if it is enabled.
     *
     * @param subscriberOTPLogs the subscriber otp logs
     */
    public static void cacheResult(List<SubscriberOTPLog> subscriberOTPLogs)
    {
        getPersistence().cacheResult(subscriberOTPLogs);
    }


    /**
     * Creates a new subscriber otp log with the primary key. Does not add the subscriber
     * otp log to the database.
     *
     * @param logIndex the primary key for the new subscriber otp log
     * @return the new subscriber otp log
     */
    public static SubscriberOTPLog create(long logIndex)
    {
        return getPersistence().create(logIndex);
    }


    /**
     * Removes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    public static SubscriberOTPLog remove(long logIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().remove(logIndex);
    }


    public static SubscriberOTPLog updateImpl(SubscriberOTPLog subscriberOTPLog)
    {
        return getPersistence().updateImpl(subscriberOTPLog);
    }


    /**
     * Returns the subscriber otp log with the primary key or throws a
     * <code>NoSuchSubscriberOTPLogException</code> if it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    public static SubscriberOTPLog findByPrimaryKey(long logIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException
    {
        return getPersistence().findByPrimaryKey(logIndex);
    }


    /**
     * Returns the subscriber otp log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log, or <code>null</code> if a subscriber otp log with
     *         the primary key could not be found
     */
    public static SubscriberOTPLog fetchByPrimaryKey(long logIndex)
    {
        return getPersistence().fetchByPrimaryKey(logIndex);
    }


    /**
     * Returns all the subscriber otp logs.
     *
     * @return the subscriber otp logs
     */
    public static List<SubscriberOTPLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of subscriber otp logs
     */
    public static List<SubscriberOTPLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber otp logs
     */
    public static List<SubscriberOTPLog> findAll(int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber otp logs
     */
    public static List<SubscriberOTPLog> findAll(int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber otp logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber otp logs.
     *
     * @return the number of subscriber otp logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberOTPLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberOTPLogPersistence, SubscriberOTPLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberOTPLogPersistence.class);
        ServiceTracker<SubscriberOTPLogPersistence, SubscriberOTPLogPersistence> serviceTracker = new ServiceTracker<SubscriberOTPLogPersistence, SubscriberOTPLogPersistence>(
                bundle.getBundleContext(), SubscriberOTPLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}