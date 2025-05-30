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

import com.alepo.se.crm.subscriber.exception.NoSuchUserBankLogException;
import com.alepo.se.crm.subscriber.model.UserBankLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user bank log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLogUtil
 * @generated
 */
@ProviderType
public interface UserBankLogPersistence extends BasePersistence<UserBankLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserBankLogUtil} to access the user bank log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the user bank logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user bank logs
     */
    public java.util.List<UserBankLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @return the range of matching user bank logs
     */
    public java.util.List<UserBankLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user bank logs
     */
    public java.util.List<UserBankLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator);


    /**
     * Returns an ordered range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user bank logs
     */
    public java.util.List<UserBankLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user bank log
     * @throws NoSuchUserBankLogException if a matching user bank log could not be found
     */
    public UserBankLog findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator)
            throws NoSuchUserBankLogException;


    /**
     * Returns the first user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user bank log, or <code>null</code> if a matching user
     *         bank log could not be found
     */
    public UserBankLog fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator);


    /**
     * Returns the last user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user bank log
     * @throws NoSuchUserBankLogException if a matching user bank log could not be found
     */
    public UserBankLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator)
            throws NoSuchUserBankLogException;


    /**
     * Returns the last user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user bank log, or <code>null</code> if a matching user
     *         bank log could not be found
     */
    public UserBankLog fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator);


    /**
     * Returns the user bank logs before and after the current user bank log in the
     * ordered set where companyId = &#63;.
     *
     * @param userBanklogIndex the primary key of the current user bank log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user bank log
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    public UserBankLog[] findByCompanyId_PrevAndNext(long userBanklogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator) throws NoSuchUserBankLogException;


    /**
     * Removes all the user bank logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user bank logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user bank logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user bank log in the entity cache if it is enabled.
     *
     * @param userBankLog the user bank log
     */
    public void cacheResult(UserBankLog userBankLog);


    /**
     * Caches the user bank logs in the entity cache if it is enabled.
     *
     * @param userBankLogs the user bank logs
     */
    public void cacheResult(java.util.List<UserBankLog> userBankLogs);


    /**
     * Creates a new user bank log with the primary key. Does not add the user bank log to
     * the database.
     *
     * @param userBanklogIndex the primary key for the new user bank log
     * @return the new user bank log
     */
    public UserBankLog create(long userBanklogIndex);


    /**
     * Removes the user bank log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log that was removed
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    public UserBankLog remove(long userBanklogIndex) throws NoSuchUserBankLogException;


    public UserBankLog updateImpl(UserBankLog userBankLog);


    /**
     * Returns the user bank log with the primary key or throws a
     * <code>NoSuchUserBankLogException</code> if it could not be found.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    public UserBankLog findByPrimaryKey(long userBanklogIndex) throws NoSuchUserBankLogException;


    /**
     * Returns the user bank log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log, or <code>null</code> if a user bank log with the primary
     *         key could not be found
     */
    public UserBankLog fetchByPrimaryKey(long userBanklogIndex);


    /**
     * Returns all the user bank logs.
     *
     * @return the user bank logs
     */
    public java.util.List<UserBankLog> findAll();


    /**
     * Returns a range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @return the range of user bank logs
     */
    public java.util.List<UserBankLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user bank logs
     */
    public java.util.List<UserBankLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator);


    /**
     * Returns an ordered range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user bank logs
     */
    public java.util.List<UserBankLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<UserBankLog> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the user bank logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user bank logs.
     *
     * @return the number of user bank logs
     */
    public int countAll();
}