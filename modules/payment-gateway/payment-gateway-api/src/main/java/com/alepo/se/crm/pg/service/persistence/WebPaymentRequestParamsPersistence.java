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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the web payment request params service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRequestParamsUtil
 * @generated
 */
@ProviderType
public interface WebPaymentRequestParamsPersistence extends BasePersistence<WebPaymentRequestParams>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebPaymentRequestParamsUtil} to access the web payment request params persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns a range of all the web payment request paramses where paymentLogIndex =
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
     * include the default ORDER BY logic from
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment request paramses where
     * paymentLogIndex = &#63; and companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment request paramses where
     * paymentLogIndex = &#63; and companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    public WebPaymentRequestParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Returns the first web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    public WebPaymentRequestParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns the last web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    public WebPaymentRequestParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Returns the last web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    public WebPaymentRequestParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns the web payment request paramses before and after the current web payment
     * request params in the ordered set where paymentLogIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current web payment request params
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public WebPaymentRequestParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Removes all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     */
    public void removeByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns the number of web payment request paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
     */
    public int countByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns all the web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByCompanyId(long companyId);


    /**
     * Returns a range of all the web payment request paramses where companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment request paramses where companyId =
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment request paramses where companyId =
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    public WebPaymentRequestParams findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Returns the first web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    public WebPaymentRequestParams fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns the last web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    public WebPaymentRequestParams findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Returns the last web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    public WebPaymentRequestParams fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns the web payment request paramses before and after the current web payment
     * request params in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current web payment request params
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public WebPaymentRequestParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException;


    /**
     * Removes all the web payment request paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the web payment request params in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParams the web payment request params
     */
    public void cacheResult(WebPaymentRequestParams webPaymentRequestParams);


    /**
     * Caches the web payment request paramses in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParamses the web payment request paramses
     */
    public void cacheResult(java.util.List<WebPaymentRequestParams> webPaymentRequestParamses);


    /**
     * Creates a new web payment request params with the primary key. Does not add the web
     * payment request params to the database.
     *
     * @param parameterIndex the primary key for the new web payment request params
     * @return the new web payment request params
     */
    public WebPaymentRequestParams create(long parameterIndex);


    /**
     * Removes the web payment request params with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params that was removed
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public WebPaymentRequestParams remove(long parameterIndex) throws NoSuchWebPaymentRequestParamsException;


    public WebPaymentRequestParams updateImpl(WebPaymentRequestParams webPaymentRequestParams);


    /**
     * Returns the web payment request params with the primary key or throws a
     * <code>NoSuchWebPaymentRequestParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public WebPaymentRequestParams findByPrimaryKey(long parameterIndex) throws NoSuchWebPaymentRequestParamsException;


    /**
     * Returns the web payment request params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params, or <code>null</code> if a web payment
     *         request params with the primary key could not be found
     */
    public WebPaymentRequestParams fetchByPrimaryKey(long parameterIndex);


    /**
     * Returns all the web payment request paramses.
     *
     * @return the web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findAll();


    /**
     * Returns a range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findAll(int start, int end);


    /**
     * Returns an ordered range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment request paramses
     */
    public java.util.List<WebPaymentRequestParams> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the web payment request paramses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of web payment request paramses.
     *
     * @return the number of web payment request paramses
     */
    public int countAll();
}