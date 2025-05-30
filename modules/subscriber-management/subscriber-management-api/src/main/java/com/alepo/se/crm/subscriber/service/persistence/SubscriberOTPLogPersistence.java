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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber otp log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLogUtil
 * @generated
 */
@ProviderType
public interface SubscriberOTPLogPersistence extends BasePersistence<SubscriberOTPLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberOTPLogUtil} to access the subscriber otp log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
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
    public SubscriberOTPLog findByEmailOrMobile(String emailOrMobile, long companyId) throws NoSuchSubscriberOTPLogException;


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId);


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
    public SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber otp log where emailOrMobile = &#63; and companyId = &#63;
     * from the database.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the subscriber otp log that was removed
     */
    public SubscriberOTPLog removeByEmailOrMobile(String emailOrMobile, long companyId) throws NoSuchSubscriberOTPLogException;


    /**
     * Returns the number of subscriber otp logs where emailOrMobile = &#63; and companyId
     * = &#63;.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
     */
    public int countByEmailOrMobile(String emailOrMobile, long companyId);


    /**
     * Returns all the subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber otp logs
     */
    public java.util.List<SubscriberOTPLog> findByCompanyId(long companyId);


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
    public java.util.List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator);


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
    public java.util.List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator, boolean useFinderCache);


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
    public SubscriberOTPLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator) throws NoSuchSubscriberOTPLogException;


    /**
     * Returns the first subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public SubscriberOTPLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator);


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
    public SubscriberOTPLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws NoSuchSubscriberOTPLogException;


    /**
     * Returns the last subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    public SubscriberOTPLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator);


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
    public SubscriberOTPLog[] findByCompanyId_PrevAndNext(long logIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator) throws NoSuchSubscriberOTPLogException;


    /**
     * Removes all the subscriber otp logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber otp log in the entity cache if it is enabled.
     *
     * @param subscriberOTPLog the subscriber otp log
     */
    public void cacheResult(SubscriberOTPLog subscriberOTPLog);


    /**
     * Caches the subscriber otp logs in the entity cache if it is enabled.
     *
     * @param subscriberOTPLogs the subscriber otp logs
     */
    public void cacheResult(java.util.List<SubscriberOTPLog> subscriberOTPLogs);


    /**
     * Creates a new subscriber otp log with the primary key. Does not add the subscriber
     * otp log to the database.
     *
     * @param logIndex the primary key for the new subscriber otp log
     * @return the new subscriber otp log
     */
    public SubscriberOTPLog create(long logIndex);


    /**
     * Removes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    public SubscriberOTPLog remove(long logIndex) throws NoSuchSubscriberOTPLogException;


    public SubscriberOTPLog updateImpl(SubscriberOTPLog subscriberOTPLog);


    /**
     * Returns the subscriber otp log with the primary key or throws a
     * <code>NoSuchSubscriberOTPLogException</code> if it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    public SubscriberOTPLog findByPrimaryKey(long logIndex) throws NoSuchSubscriberOTPLogException;


    /**
     * Returns the subscriber otp log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log, or <code>null</code> if a subscriber otp log with
     *         the primary key could not be found
     */
    public SubscriberOTPLog fetchByPrimaryKey(long logIndex);


    /**
     * Returns all the subscriber otp logs.
     *
     * @return the subscriber otp logs
     */
    public java.util.List<SubscriberOTPLog> findAll();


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
    public java.util.List<SubscriberOTPLog> findAll(int start, int end);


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
    public java.util.List<SubscriberOTPLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator);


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
    public java.util.List<SubscriberOTPLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberOTPLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber otp logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber otp logs.
     *
     * @return the number of subscriber otp logs
     */
    public int countAll();
}