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
package com.alepo.se.crm.pg.service.persistence;

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentLogsException;
import com.alepo.se.crm.pg.model.WebPaymentLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the web payment logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentLogsUtil
 * @generated
 */
@ProviderType
public interface WebPaymentLogsPersistence extends BasePersistence<WebPaymentLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebPaymentLogsUtil} to access the web payment logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the web payment logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment logses
     */
    public java.util.List<WebPaymentLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @return the range of matching web payment logses
     */
    public java.util.List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment logses
     */
    public java.util.List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator);


    /**
     * Returns an ordered range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment logses
     */
    public java.util.List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment logs
     * @throws NoSuchWebPaymentLogsException if a matching web payment logs could not be
     *             found
     */
    public WebPaymentLogs findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator)
            throws NoSuchWebPaymentLogsException;


    /**
     * Returns the first web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment logs, or <code>null</code> if a matching web
     *         payment logs could not be found
     */
    public WebPaymentLogs fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator);


    /**
     * Returns the last web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment logs
     * @throws NoSuchWebPaymentLogsException if a matching web payment logs could not be
     *             found
     */
    public WebPaymentLogs findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator)
            throws NoSuchWebPaymentLogsException;


    /**
     * Returns the last web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment logs, or <code>null</code> if a matching web
     *         payment logs could not be found
     */
    public WebPaymentLogs fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator);


    /**
     * Returns the web payment logses before and after the current web payment logs in the
     * ordered set where companyId = &#63;.
     *
     * @param paymentLogIndex the primary key of the current web payment logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment logs
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    public WebPaymentLogs[] findByCompanyId_PrevAndNext(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator) throws NoSuchWebPaymentLogsException;


    /**
     * Removes all the web payment logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of web payment logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the web payment logs in the entity cache if it is enabled.
     *
     * @param webPaymentLogs the web payment logs
     */
    public void cacheResult(WebPaymentLogs webPaymentLogs);


    /**
     * Caches the web payment logses in the entity cache if it is enabled.
     *
     * @param webPaymentLogses the web payment logses
     */
    public void cacheResult(java.util.List<WebPaymentLogs> webPaymentLogses);


    /**
     * Creates a new web payment logs with the primary key. Does not add the web payment
     * logs to the database.
     *
     * @param paymentLogIndex the primary key for the new web payment logs
     * @return the new web payment logs
     */
    public WebPaymentLogs create(long paymentLogIndex);


    /**
     * Removes the web payment logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs that was removed
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    public WebPaymentLogs remove(long paymentLogIndex) throws NoSuchWebPaymentLogsException;


    public WebPaymentLogs updateImpl(WebPaymentLogs webPaymentLogs);


    /**
     * Returns the web payment logs with the primary key or throws a
     * <code>NoSuchWebPaymentLogsException</code> if it could not be found.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    public WebPaymentLogs findByPrimaryKey(long paymentLogIndex) throws NoSuchWebPaymentLogsException;


    /**
     * Returns the web payment logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs, or <code>null</code> if a web payment logs with the
     *         primary key could not be found
     */
    public WebPaymentLogs fetchByPrimaryKey(long paymentLogIndex);


    /**
     * Returns all the web payment logses.
     *
     * @return the web payment logses
     */
    public java.util.List<WebPaymentLogs> findAll();


    /**
     * Returns a range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @return the range of web payment logses
     */
    public java.util.List<WebPaymentLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment logses
     */
    public java.util.List<WebPaymentLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator);


    /**
     * Returns an ordered range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment logses
     */
    public java.util.List<WebPaymentLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the web payment logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of web payment logses.
     *
     * @return the number of web payment logses
     */
    public int countAll();
}