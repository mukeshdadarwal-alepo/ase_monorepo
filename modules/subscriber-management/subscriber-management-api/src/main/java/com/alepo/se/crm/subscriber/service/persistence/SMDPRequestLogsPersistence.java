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

import com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException;
import com.alepo.se.crm.subscriber.model.SMDPRequestLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the smdp request logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMDPRequestLogsUtil
 * @generated
 */
@ProviderType
public interface SMDPRequestLogsPersistence extends BasePersistence<SMDPRequestLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SMDPRequestLogsUtil} to access the smdp request logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the smdp request logses where subscriberId = &#63; and apiName = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @return the matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId);


    /**
     * Returns a range of all the smdp request logses where subscriberId = &#63; and
     * apiName = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySMDPSubscriberLogs_First(String subscriberId, String apiName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySMDPSubscriberLogs_First(String subscriberId, String apiName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySMDPSubscriberLogs_Last(String subscriberId, String apiName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and apiName = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySMDPSubscriberLogs_Last(String subscriberId, String apiName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberId = &#63; and apiName = &#63; and companyId =
     * &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs[] findBySMDPSubscriberLogs_PrevAndNext(long smdpRequestLogIndex, String subscriberId, String apiName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Removes all the smdp request logses where subscriberId = &#63; and apiName = &#63;
     * and companyId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     */
    public void removeBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId);


    /**
     * Returns the number of smdp request logses where subscriberId = &#63; and apiName =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param apiName the api name
     * @param companyId the company ID
     * @return the number of matching smdp request logses
     */
    public int countBySMDPSubscriberLogs(String subscriberId, String apiName, long companyId);


    /**
     * Returns the smdp request logs where transactionId = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSMDPRequestLogsException</code> if it could not be found.
     *
     * @param transactionId the transaction ID
     * @param companyId the company ID
     * @return the matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBytransactionId(String transactionId, long companyId) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the smdp request logs where transactionId = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param transactionId the transaction ID
     * @param companyId the company ID
     * @return the matching smdp request logs, or <code>null</code> if a matching smdp
     *         request logs could not be found
     */
    public SMDPRequestLogs fetchBytransactionId(String transactionId, long companyId);


    /**
     * Returns the smdp request logs where transactionId = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param transactionId the transaction ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching smdp request logs, or <code>null</code> if a matching smdp
     *         request logs could not be found
     */
    public SMDPRequestLogs fetchBytransactionId(String transactionId, long companyId, boolean useFinderCache);


    /**
     * Removes the smdp request logs where transactionId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param transactionId the transaction ID
     * @param companyId the company ID
     * @return the smdp request logs that was removed
     */
    public SMDPRequestLogs removeBytransactionId(String transactionId, long companyId) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the number of smdp request logses where transactionId = &#63; and companyId
     * = &#63;.
     *
     * @param transactionId the transaction ID
     * @param companyId the company ID
     * @return the number of matching smdp request logses
     */
    public int countBytransactionId(String transactionId, long companyId);


    /**
     * Returns all the smdp request logses where subscriberId = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns a range of all the smdp request logses where subscriberId = &#63; and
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberId = &#63;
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySubscriberId_First(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the first smdp request logs in the ordered set where subscriberId = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySubscriberId_First(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySubscriberId_Last(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the last smdp request logs in the ordered set where subscriberId = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySubscriberId_Last(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberId = &#63; and companyId = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs[] findBySubscriberId_PrevAndNext(long smdpRequestLogIndex, String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Removes all the smdp request logses where subscriberId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     */
    public void removeBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns the number of smdp request logses where subscriberId = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching smdp request logses
     */
    public int countBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns all the smdp request logses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the smdp request logses where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberIndex =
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns an ordered range of all the smdp request logses where subscriberIndex =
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
     * include the default ORDER BY logic from <code>SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first smdp request logs in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the first smdp request logs in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the last smdp request logs in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the last smdp request logs in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs[] findBySubscriberIndex_PrevAndNext(long smdpRequestLogIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Removes all the smdp request logses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of smdp request logses where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching smdp request logses
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the smdp request logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the smdp request logses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the smdp request logses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns an ordered range of all the smdp request logses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first smdp request logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the first smdp request logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the last smdp request logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a matching smdp request logs could not be
     *             found
     */
    public SMDPRequestLogs findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator)
            throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the last smdp request logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smdp request logs, or <code>null</code> if a matching
     *         smdp request logs could not be found
     */
    public SMDPRequestLogs fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


    /**
     * Returns the smdp request logses before and after the current smdp request logs in
     * the ordered set where companyId = &#63;.
     *
     * @param smdpRequestLogIndex the primary key of the current smdp request logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs[] findByCompanyId_PrevAndNext(long smdpRequestLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator) throws NoSuchSMDPRequestLogsException;


    /**
     * Removes all the smdp request logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of smdp request logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching smdp request logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the smdp request logs in the entity cache if it is enabled.
     *
     * @param smdpRequestLogs the smdp request logs
     */
    public void cacheResult(SMDPRequestLogs smdpRequestLogs);


    /**
     * Caches the smdp request logses in the entity cache if it is enabled.
     *
     * @param smdpRequestLogses the smdp request logses
     */
    public void cacheResult(java.util.List<SMDPRequestLogs> smdpRequestLogses);


    /**
     * Creates a new smdp request logs with the primary key. Does not add the smdp request
     * logs to the database.
     *
     * @param smdpRequestLogIndex the primary key for the new smdp request logs
     * @return the new smdp request logs
     */
    public SMDPRequestLogs create(long smdpRequestLogIndex);


    /**
     * Removes the smdp request logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs that was removed
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs remove(long smdpRequestLogIndex) throws NoSuchSMDPRequestLogsException;


    public SMDPRequestLogs updateImpl(SMDPRequestLogs smdpRequestLogs);


    /**
     * Returns the smdp request logs with the primary key or throws a
     * <code>NoSuchSMDPRequestLogsException</code> if it could not be found.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs
     * @throws NoSuchSMDPRequestLogsException if a smdp request logs with the primary key
     *             could not be found
     */
    public SMDPRequestLogs findByPrimaryKey(long smdpRequestLogIndex) throws NoSuchSMDPRequestLogsException;


    /**
     * Returns the smdp request logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs, or <code>null</code> if a smdp request logs with the
     *         primary key could not be found
     */
    public SMDPRequestLogs fetchByPrimaryKey(long smdpRequestLogIndex);


    /**
     * Returns all the smdp request logses.
     *
     * @return the smdp request logses
     */
    public java.util.List<SMDPRequestLogs> findAll();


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
    public java.util.List<SMDPRequestLogs> findAll(int start, int end);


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
    public java.util.List<SMDPRequestLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator);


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
    public java.util.List<SMDPRequestLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMDPRequestLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the smdp request logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of smdp request logses.
     *
     * @return the number of smdp request logses
     */
    public int countAll();
}