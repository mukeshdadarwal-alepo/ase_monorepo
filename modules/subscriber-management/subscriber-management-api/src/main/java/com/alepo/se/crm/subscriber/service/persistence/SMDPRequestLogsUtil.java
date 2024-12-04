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

import com.alepo.se.crm.subscriber.model.SMDPRequestLogs;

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
 * The persistence utility for the smdp request logs service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SMDPRequestLogsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMDPRequestLogsPersistence
 * @generated
 */
public class SMDPRequestLogsUtil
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
    public static void clearCache(SMDPRequestLogs smdpRequestLogs)
    {
        getPersistence().clearCache(smdpRequestLogs);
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
    public static Map<Serializable, SMDPRequestLogs> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SMDPRequestLogs> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SMDPRequestLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SMDPRequestLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SMDPRequestLogs update(SMDPRequestLogs smdpRequestLogs)
    {
        return getPersistence().update(smdpRequestLogs);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SMDPRequestLogs update(SMDPRequestLogs smdpRequestLogs, ServiceContext serviceContext)
    {
        return getPersistence().update(smdpRequestLogs, serviceContext);
    }


    /**
     * Returns all the smdp request logses where subscriberId = &#63; and apiName = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @return the matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName)
    {
        return getPersistence().findBySMDPSubscriberLogs(subscriberId, apiName);
    }


    /**
     * Returns a range of all the smdp request logses where subscriberId = &#63; and
     * apiName = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, int start, int end)
    {
        return getPersistence().findBySMDPSubscriberLogs(subscriberId, apiName, start, end);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().findBySMDPSubscriberLogs(subscriberId, apiName, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySMDPSubscriberLogs(subscriberId, apiName, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySMDPSubscriberLogs_First(String subscriberId, String apiName,
            OrderByComparator<SMDPRequestLogs> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySMDPSubscriberLogs_First(subscriberId, apiName, orderByComparator);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySMDPSubscriberLogs_First(String subscriberId, String apiName,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySMDPSubscriberLogs_First(subscriberId, apiName, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySMDPSubscriberLogs_Last(String subscriberId, String apiName,
            OrderByComparator<SMDPRequestLogs> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySMDPSubscriberLogs_Last(subscriberId, apiName, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySMDPSubscriberLogs_Last(String subscriberId, String apiName,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySMDPSubscriberLogs_Last(subscriberId, apiName, orderByComparator);
    }


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberId = &#63; and apiName = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public static SMDPRequestLogs[] findBySMDPSubscriberLogs_PrevAndNext(long smdpRequestLogIndex, String subscriberId, String apiName,
            OrderByComparator<SMDPRequestLogs> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySMDPSubscriberLogs_PrevAndNext(smdpRequestLogIndex, subscriberId, apiName, orderByComparator);
    }


    /**
     * Removes all the smdp request logses where subscriberId = &#63; and apiName = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     */
    public static void removeBySMDPSubscriberLogs(String subscriberId, String apiName)
    {
        getPersistence().removeBySMDPSubscriberLogs(subscriberId, apiName);
    }


    /**
     * Returns the number of smdp request logses where subscriberId = &#63; and apiName =
     * &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @return the number of matching smdp request logses
     */
    public static int countBySMDPSubscriberLogs(String subscriberId, String apiName)
    {
        return getPersistence().countBySMDPSubscriberLogs(subscriberId, apiName);
    }


    /**
     * Returns the smdp request logs where transactionId = &#63; or throws a
     * <code>NoSuchSMDPRequestLogsException</code> if it could not be found.
     *
     * @param transactionId the transaction ID
     * @return the matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBytransactionId(String transactionId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBytransactionId(transactionId);
    }


    /**
     * Returns the smdp request logs where transactionId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param transactionId the transaction ID
     * @return the matching smdp request logs, or <code>null</code> if a matching smdp
     *         request logs could not be found
     */
    public static SMDPRequestLogs fetchBytransactionId(String transactionId)
    {
        return getPersistence().fetchBytransactionId(transactionId);
    }


    /**
     * Returns the smdp request logs where transactionId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param transactionId the transaction ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching smdp request logs, or <code>null</code> if a matching smdp
     *         request logs could not be found
     */
    public static SMDPRequestLogs fetchBytransactionId(String transactionId, boolean useFinderCache)
    {
        return getPersistence().fetchBytransactionId(transactionId, useFinderCache);
    }


    /**
     * Removes the smdp request logs where transactionId = &#63; from the database.
     *
     * @param transactionId the transaction ID
     * @return the smdp request logs that was removed
     */
    public static SMDPRequestLogs removeBytransactionId(String transactionId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().removeBytransactionId(transactionId);
    }


    /**
     * Returns the number of smdp request logses where transactionId = &#63;.
     *
     * @param transactionId the transaction ID
     * @return the number of matching smdp request logses
     */
    public static int countBytransactionId(String transactionId)
    {
        return getPersistence().countBytransactionId(transactionId);
    }


    /**
     * Returns all the smdp request logses where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberId(String subscriberId)
    {
        return getPersistence().findBySubscriberId(subscriberId);
    }


    /**
     * Returns a range of all the smdp request logses where subscriberId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberId(String subscriberId, int start, int end)
    {
        return getPersistence().findBySubscriberId(subscriberId, start, end);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberId(String subscriberId, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().findBySubscriberId(subscriberId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberId(String subscriberId, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberId(subscriberId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySubscriberId_First(String subscriberId, OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberId_First(subscriberId, orderByComparator);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySubscriberId_First(String subscriberId, OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySubscriberId_First(subscriberId, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySubscriberId_Last(String subscriberId, OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberId_Last(subscriberId, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySubscriberId_Last(String subscriberId, OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySubscriberId_Last(subscriberId, orderByComparator);
    }


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberId = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberId the subscriber ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public static SMDPRequestLogs[] findBySubscriberId_PrevAndNext(long smdpRequestLogIndex, String subscriberId,
            OrderByComparator<SMDPRequestLogs> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberId_PrevAndNext(smdpRequestLogIndex, subscriberId, orderByComparator);
    }


    /**
     * Removes all the smdp request logses where subscriberId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     */
    public static void removeBySubscriberId(String subscriberId)
    {
        getPersistence().removeBySubscriberId(subscriberId);
    }


    /**
     * Returns the number of smdp request logses where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the number of matching smdp request logses
     */
    public static int countBySubscriberId(String subscriberId)
    {
        return getPersistence().countBySubscriberId(subscriberId);
    }


    /**
     * Returns all the smdp request logses where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex);
    }


    /**
     * Returns a range of all the smdp request logses where subscriberIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, start, end);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberIndex =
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smdp request logses where subscriberIndex =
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public static List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, int start, int end,
            OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySubscriberIndex_First(long subscriberIndex, OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberIndex_First(subscriberIndex, orderByComparator);
    }


    /**
     * Returns the first smdp request logs in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySubscriberIndex_First(long subscriberIndex, OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(subscriberIndex, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public static SMDPRequestLogs findBySubscriberIndex_Last(long subscriberIndex, OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberIndex_Last(subscriberIndex, orderByComparator);
    }


    /**
     * Returns the last smdp request logs in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public static SMDPRequestLogs fetchBySubscriberIndex_Last(long subscriberIndex, OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(subscriberIndex, orderByComparator);
    }


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberIndex = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public static SMDPRequestLogs[] findBySubscriberIndex_PrevAndNext(long smdpRequestLogIndex, long subscriberIndex,
            OrderByComparator<SMDPRequestLogs> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(smdpRequestLogIndex, subscriberIndex, orderByComparator);
    }


    /**
     * Removes all the smdp request logses where subscriberIndex = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     */
    public static void removeBySubscriberIndex(long subscriberIndex)
    {
        getPersistence().removeBySubscriberIndex(subscriberIndex);
    }


    /**
     * Returns the number of smdp request logses where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the number of matching smdp request logses
     */
    public static int countBySubscriberIndex(long subscriberIndex)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex);
    }


    /**
     * Caches the smdp request logs in the entity cache if it is enabled.
     *
     * @param smdpRequestLogs the smdp request logs
     */
    public static void cacheResult(SMDPRequestLogs smdpRequestLogs)
    {
        getPersistence().cacheResult(smdpRequestLogs);
    }


    /**
     * Caches the smdp request logses in the entity cache if it is enabled.
     *
     * @param smdpRequestLogses the smdp request logses
     */
    public static void cacheResult(List<SMDPRequestLogs> smdpRequestLogses)
    {
        getPersistence().cacheResult(smdpRequestLogses);
    }


    /**
     * Creates a new smdp request logs with the primary key. Does not add the smdp request
     * logs to the database.
     *
     * @param smdpRequestLogIndex the primary key for the new smdp request logs
     * @return the new smdp request logs
     */
    public static SMDPRequestLogs create(long smdpRequestLogIndex)
    {
        return getPersistence().create(smdpRequestLogIndex);
    }


    /**
     * Removes the smdp request logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs that was removed
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public static SMDPRequestLogs remove(long smdpRequestLogIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().remove(smdpRequestLogIndex);
    }


    public static SMDPRequestLogs updateImpl(SMDPRequestLogs smdpRequestLogs)
    {
        return getPersistence().updateImpl(smdpRequestLogs);
    }


    /**
     * Returns the smdp request logs with the primary key or throws a
     * <code>NoSuchSMDPRequestLogsException</code> if it could not be found.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public static SMDPRequestLogs findByPrimaryKey(long smdpRequestLogIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return getPersistence().findByPrimaryKey(smdpRequestLogIndex);
    }


    /**
     * Returns the smdp request logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs, or <code>null</code> if a smdp request logs with the
     *         primary key could not be found
     */
    public static SMDPRequestLogs fetchByPrimaryKey(long smdpRequestLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(smdpRequestLogIndex);
    }


    /**
     * Returns all the smdp request logses.
     *
     * @return the smdp request logses
     */
    public static List<SMDPRequestLogs> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the smdp request logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of smdp request logses
     */
    public static List<SMDPRequestLogs> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the smdp request logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of smdp request logses
     */
    public static List<SMDPRequestLogs> findAll(int start, int end, OrderByComparator<SMDPRequestLogs> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the smdp request logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of smdp request logses
     */
    public static List<SMDPRequestLogs> findAll(int start, int end, OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the smdp request logses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of smdp request logses.
     *
     * @return the number of smdp request logses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SMDPRequestLogsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SMDPRequestLogsPersistence, SMDPRequestLogsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SMDPRequestLogsPersistence.class);
        ServiceTracker<SMDPRequestLogsPersistence, SMDPRequestLogsPersistence> serviceTracker = new ServiceTracker<SMDPRequestLogsPersistence, SMDPRequestLogsPersistence>(
                bundle.getBundleContext(), SMDPRequestLogsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}