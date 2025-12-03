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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the web payment retry response service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRetryResponseUtil
 * @generated
 */
@ProviderType
public interface WebPaymentRetryResponsePersistence extends BasePersistence<WebPaymentRetryResponse>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebPaymentRetryResponseUtil} to access the web payment retry response persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findByCompanyId(long companyId);


    /**
     * Returns a range of all the web payment retry responses where companyId = &#63;.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of matching web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment retry responses where companyId =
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator);


    /**
     * Returns an ordered range of all the web payment retry responses where companyId =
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a matching web payment retry
     *             response could not be found
     */
    public WebPaymentRetryResponse findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws NoSuchWebPaymentRetryResponseException;


    /**
     * Returns the first web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment retry response, or <code>null</code> if a
     *         matching web payment retry response could not be found
     */
    public WebPaymentRetryResponse fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator);


    /**
     * Returns the last web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a matching web payment retry
     *             response could not be found
     */
    public WebPaymentRetryResponse findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws NoSuchWebPaymentRetryResponseException;


    /**
     * Returns the last web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment retry response, or <code>null</code> if a
     *         matching web payment retry response could not be found
     */
    public WebPaymentRetryResponse fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator);


    /**
     * Returns the web payment retry responses before and after the current web payment
     * retry response in the ordered set where companyId = &#63;.
     *
     * @param responseLogIndex the primary key of the current web payment retry response
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    public WebPaymentRetryResponse[] findByCompanyId_PrevAndNext(long responseLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws NoSuchWebPaymentRetryResponseException;


    /**
     * Removes all the web payment retry responses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment retry responses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the web payment retry response in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponse the web payment retry response
     */
    public void cacheResult(WebPaymentRetryResponse webPaymentRetryResponse);


    /**
     * Caches the web payment retry responses in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponses the web payment retry responses
     */
    public void cacheResult(java.util.List<WebPaymentRetryResponse> webPaymentRetryResponses);


    /**
     * Creates a new web payment retry response with the primary key. Does not add the web
     * payment retry response to the database.
     *
     * @param responseLogIndex the primary key for the new web payment retry response
     * @return the new web payment retry response
     */
    public WebPaymentRetryResponse create(long responseLogIndex);


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    public WebPaymentRetryResponse remove(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException;


    public WebPaymentRetryResponse updateImpl(WebPaymentRetryResponse webPaymentRetryResponse);


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>NoSuchWebPaymentRetryResponseException</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    public WebPaymentRetryResponse findByPrimaryKey(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException;


    /**
     * Returns the web payment retry response with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response, or <code>null</code> if a web payment retry
     *         response with the primary key could not be found
     */
    public WebPaymentRetryResponse fetchByPrimaryKey(long responseLogIndex);


    /**
     * Returns all the web payment retry responses.
     *
     * @return the web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findAll();


    /**
     * Returns a range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findAll(int start, int end);


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator);


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment retry responses
     */
    public java.util.List<WebPaymentRetryResponse> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRetryResponse> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the web payment retry responses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of web payment retry responses.
     *
     * @return the number of web payment retry responses
     */
    public int countAll();
}