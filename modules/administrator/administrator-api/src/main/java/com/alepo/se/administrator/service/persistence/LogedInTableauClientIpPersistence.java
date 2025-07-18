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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException;
import com.alepo.se.administrator.model.LogedInTableauClientIp;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the loged in tableau client ip service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogedInTableauClientIpUtil
 * @generated
 */
@ProviderType
public interface LogedInTableauClientIpPersistence extends BasePersistence<LogedInTableauClientIp>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * LogedInTableauClientIpUtil} to access the loged in tableau client ip persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */

    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or throws a <code>NoSuchLogedInTableauClientIpException</code> if it could not be
     * found.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public LogedInTableauClientIp findByClientIp(String clientIp, long companyId) throws NoSuchLogedInTableauClientIpException;


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    public LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId);


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    public LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId, boolean useFinderCache);


    /**
     * Removes the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * from the database.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the loged in tableau client ip that was removed
     */
    public LogedInTableauClientIp removeByClientIp(String clientIp, long companyId) throws NoSuchLogedInTableauClientIpException;


    /**
     * Returns the number of loged in tableau client ips where clientIp = &#63; and
     * companyId = &#63;.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
     */
    public int countByClientIp(String clientIp, long companyId);


    /**
     * Returns all the loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findByCompanyId(long companyId);


    /**
     * Returns a range of all the loged in tableau client ips where companyId = &#63;.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of matching loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator);


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public LogedInTableauClientIp findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator) throws NoSuchLogedInTableauClientIpException;


    /**
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    public LogedInTableauClientIp fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator);


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public LogedInTableauClientIp findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator) throws NoSuchLogedInTableauClientIpException;


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    public LogedInTableauClientIp fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator);


    /**
     * Returns the loged in tableau client ips before and after the current loged in
     * tableau client ip in the ordered set where companyId = &#63;.
     *
     * @param clientIp the primary key of the current loged in tableau client ip
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public LogedInTableauClientIp[] findByCompanyId_PrevAndNext(String clientIp, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator) throws NoSuchLogedInTableauClientIpException;


    /**
     * Removes all the loged in tableau client ips where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the loged in tableau client ip in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     */
    public void cacheResult(LogedInTableauClientIp logedInTableauClientIp);


    /**
     * Caches the loged in tableau client ips in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIps the loged in tableau client ips
     */
    public void cacheResult(java.util.List<LogedInTableauClientIp> logedInTableauClientIps);


    /**
     * Creates a new loged in tableau client ip with the primary key. Does not add the
     * loged in tableau client ip to the database.
     *
     * @param clientIp the primary key for the new loged in tableau client ip
     * @return the new loged in tableau client ip
     */
    public LogedInTableauClientIp create(String clientIp);


    /**
     * Removes the loged in tableau client ip with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public LogedInTableauClientIp remove(String clientIp) throws NoSuchLogedInTableauClientIpException;


    public LogedInTableauClientIp updateImpl(LogedInTableauClientIp logedInTableauClientIp);


    /**
     * Returns the loged in tableau client ip with the primary key or throws a
     * <code>NoSuchLogedInTableauClientIpException</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public LogedInTableauClientIp findByPrimaryKey(String clientIp) throws NoSuchLogedInTableauClientIpException;


    /**
     * Returns the loged in tableau client ip with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip, or <code>null</code> if a loged in tableau
     *         client ip with the primary key could not be found
     */
    public LogedInTableauClientIp fetchByPrimaryKey(String clientIp);


    /**
     * Returns all the loged in tableau client ips.
     *
     * @return the loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findAll();


    /**
     * Returns a range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findAll(int start, int end);


    /**
     * Returns an ordered range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator);


    /**
     * Returns an ordered range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of loged in tableau client ips
     */
    public java.util.List<LogedInTableauClientIp> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<LogedInTableauClientIp> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the loged in tableau client ips from the database.
     */
    public void removeAll();


    /**
     * Returns the number of loged in tableau client ips.
     *
     * @return the number of loged in tableau client ips
     */
    public int countAll();
}