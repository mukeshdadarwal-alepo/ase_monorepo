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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the web payment response params service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParamsUtil
 * @generated
 */
@ProviderType
public interface WebPaymentResponseParamsPersistence extends BasePersistence<WebPaymentResponseParams>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebPaymentResponseParamsUtil} to access the web payment response params
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the web payment response paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns a range of all the web payment response paramses where paymentLogIndex =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment response paramses where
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment response paramses where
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    public WebPaymentResponseParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Returns the first web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    public WebPaymentResponseParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns the last web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    public WebPaymentResponseParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Returns the last web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    public WebPaymentResponseParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns the web payment response paramses before and after the current web payment
     * response params in the ordered set where paymentLogIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current web payment response params
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public WebPaymentResponseParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Removes all the web payment response paramses where paymentLogIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     */
    public void removeByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns the number of web payment response paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
     */
    public int countByfetchByPaymentLogIndex(long paymentLogIndex, long companyId);


    /**
     * Returns all the web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByCompanyId(long companyId);


    /**
     * Returns a range of all the web payment response paramses where companyId = &#63;.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the web payment response paramses where companyId =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment response paramses where companyId =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    public WebPaymentResponseParams findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Returns the first web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    public WebPaymentResponseParams fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns the last web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    public WebPaymentResponseParams findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Returns the last web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    public WebPaymentResponseParams fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns the web payment response paramses before and after the current web payment
     * response params in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current web payment response params
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public WebPaymentResponseParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException;


    /**
     * Removes all the web payment response paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the web payment response params in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParams the web payment response params
     */
    public void cacheResult(WebPaymentResponseParams webPaymentResponseParams);


    /**
     * Caches the web payment response paramses in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParamses the web payment response paramses
     */
    public void cacheResult(java.util.List<WebPaymentResponseParams> webPaymentResponseParamses);


    /**
     * Creates a new web payment response params with the primary key. Does not add the
     * web payment response params to the database.
     *
     * @param parameterIndex the primary key for the new web payment response params
     * @return the new web payment response params
     */
    public WebPaymentResponseParams create(long parameterIndex);


    /**
     * Removes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public WebPaymentResponseParams remove(long parameterIndex) throws NoSuchWebPaymentResponseParamsException;


    public WebPaymentResponseParams updateImpl(WebPaymentResponseParams webPaymentResponseParams);


    /**
     * Returns the web payment response params with the primary key or throws a
     * <code>NoSuchWebPaymentResponseParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public WebPaymentResponseParams findByPrimaryKey(long parameterIndex) throws NoSuchWebPaymentResponseParamsException;


    /**
     * Returns the web payment response params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params, or <code>null</code> if a web payment
     *         response params with the primary key could not be found
     */
    public WebPaymentResponseParams fetchByPrimaryKey(long parameterIndex);


    /**
     * Returns all the web payment response paramses.
     *
     * @return the web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findAll();


    /**
     * Returns a range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findAll(int start, int end);


    /**
     * Returns an ordered range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator);


    /**
     * Returns an ordered range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment response paramses
     */
    public java.util.List<WebPaymentResponseParams> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the web payment response paramses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of web payment response paramses.
     *
     * @return the number of web payment response paramses
     */
    public int countAll();
}