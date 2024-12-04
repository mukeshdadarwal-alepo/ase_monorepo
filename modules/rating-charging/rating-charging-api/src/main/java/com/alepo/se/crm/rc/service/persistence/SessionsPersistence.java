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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchSessionsException;
import com.alepo.se.crm.rc.model.Sessions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sessions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SessionsUtil
 * @generated
 */
@ProviderType
public interface SessionsPersistence extends BasePersistence<Sessions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link SessionsUtil}
     * to access the sessions persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the sessionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sessionses
     */
    public java.util.List<Sessions> findByCompanyId(long companyId);


    /**
     * Returns a range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @return the range of matching sessionses
     */
    public java.util.List<Sessions> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sessionses
     */
    public java.util.List<Sessions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator);


    /**
     * Returns an ordered range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sessionses
     */
    public java.util.List<Sessions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sessions
     * @throws NoSuchSessionsException if a matching sessions could not be found
     */
    public Sessions findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator)
            throws NoSuchSessionsException;


    /**
     * Returns the first sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sessions, or <code>null</code> if a matching sessions
     *         could not be found
     */
    public Sessions fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator);


    /**
     * Returns the last sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sessions
     * @throws NoSuchSessionsException if a matching sessions could not be found
     */
    public Sessions findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator)
            throws NoSuchSessionsException;


    /**
     * Returns the last sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sessions, or <code>null</code> if a matching sessions
     *         could not be found
     */
    public Sessions fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator);


    /**
     * Returns the sessionses before and after the current sessions in the ordered set
     * where companyId = &#63;.
     *
     * @param sessionId the primary key of the current sessions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sessions
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    public Sessions[] findByCompanyId_PrevAndNext(String sessionId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator) throws NoSuchSessionsException;


    /**
     * Removes all the sessionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sessionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sessionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sessions in the entity cache if it is enabled.
     *
     * @param sessions the sessions
     */
    public void cacheResult(Sessions sessions);


    /**
     * Caches the sessionses in the entity cache if it is enabled.
     *
     * @param sessionses the sessionses
     */
    public void cacheResult(java.util.List<Sessions> sessionses);


    /**
     * Creates a new sessions with the primary key. Does not add the sessions to the
     * database.
     *
     * @param sessionId the primary key for the new sessions
     * @return the new sessions
     */
    public Sessions create(String sessionId);


    /**
     * Removes the sessions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions that was removed
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    public Sessions remove(String sessionId) throws NoSuchSessionsException;


    public Sessions updateImpl(Sessions sessions);


    /**
     * Returns the sessions with the primary key or throws a
     * <code>NoSuchSessionsException</code> if it could not be found.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    public Sessions findByPrimaryKey(String sessionId) throws NoSuchSessionsException;


    /**
     * Returns the sessions with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions, or <code>null</code> if a sessions with the primary key could
     *         not be found
     */
    public Sessions fetchByPrimaryKey(String sessionId);


    /**
     * Returns all the sessionses.
     *
     * @return the sessionses
     */
    public java.util.List<Sessions> findAll();


    /**
     * Returns a range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @return the range of sessionses
     */
    public java.util.List<Sessions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sessionses
     */
    public java.util.List<Sessions> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator);


    /**
     * Returns an ordered range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sessionses
     */
    public java.util.List<Sessions> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Sessions> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the sessionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sessionses.
     *
     * @return the number of sessionses
     */
    public int countAll();
}