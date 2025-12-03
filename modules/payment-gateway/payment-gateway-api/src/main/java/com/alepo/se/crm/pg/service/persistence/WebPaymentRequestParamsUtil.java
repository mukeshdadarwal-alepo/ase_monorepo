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

import com.alepo.se.crm.pg.model.WebPaymentRequestParams;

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
 * The persistence utility for the web payment request params service. This utility wraps
 * <code>com.alepo.se.crm.pg.service.persistence.impl.WebPaymentRequestParamsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRequestParamsPersistence
 * @generated
 */
public class WebPaymentRequestParamsUtil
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
    public static void clearCache(WebPaymentRequestParams webPaymentRequestParams)
    {
        getPersistence().clearCache(webPaymentRequestParams);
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
    public static Map<Serializable, WebPaymentRequestParams> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebPaymentRequestParams> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebPaymentRequestParams> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebPaymentRequestParams> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebPaymentRequestParams update(WebPaymentRequestParams webPaymentRequestParams)
    {
        return getPersistence().update(webPaymentRequestParams);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebPaymentRequestParams update(WebPaymentRequestParams webPaymentRequestParams, ServiceContext serviceContext)
    {
        return getPersistence().update(webPaymentRequestParams, serviceContext);
    }


    /**
     * Returns all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    public static List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId);
    }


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
    public static List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end);
    }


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
    public static List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebPaymentRequestParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().fetchByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().fetchByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_PrevAndNext(parameterIndex, paymentLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     */
    public static void removeByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        getPersistence().removeByfetchByPaymentLogIndex(paymentLogIndex, companyId);
    }


    /**
     * Returns the number of web payment request paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
     */
    public static int countByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return getPersistence().countByfetchByPaymentLogIndex(paymentLogIndex, companyId);
    }


    /**
     * Returns all the web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    public static List<WebPaymentRequestParams> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebPaymentRequestParams findByCompanyId_First(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentRequestParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(parameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the web payment request paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the web payment request params in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParams the web payment request params
     */
    public static void cacheResult(WebPaymentRequestParams webPaymentRequestParams)
    {
        getPersistence().cacheResult(webPaymentRequestParams);
    }


    /**
     * Caches the web payment request paramses in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParamses the web payment request paramses
     */
    public static void cacheResult(List<WebPaymentRequestParams> webPaymentRequestParamses)
    {
        getPersistence().cacheResult(webPaymentRequestParamses);
    }


    /**
     * Creates a new web payment request params with the primary key. Does not add the web
     * payment request params to the database.
     *
     * @param parameterIndex the primary key for the new web payment request params
     * @return the new web payment request params
     */
    public static WebPaymentRequestParams create(long parameterIndex)
    {
        return getPersistence().create(parameterIndex);
    }


    /**
     * Removes the web payment request params with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params that was removed
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public static WebPaymentRequestParams remove(long parameterIndex) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().remove(parameterIndex);
    }


    public static WebPaymentRequestParams updateImpl(WebPaymentRequestParams webPaymentRequestParams)
    {
        return getPersistence().updateImpl(webPaymentRequestParams);
    }


    /**
     * Returns the web payment request params with the primary key or throws a
     * <code>NoSuchWebPaymentRequestParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    public static WebPaymentRequestParams findByPrimaryKey(long parameterIndex)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException
    {
        return getPersistence().findByPrimaryKey(parameterIndex);
    }


    /**
     * Returns the web payment request params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params, or <code>null</code> if a web payment
     *         request params with the primary key could not be found
     */
    public static WebPaymentRequestParams fetchByPrimaryKey(long parameterIndex)
    {
        return getPersistence().fetchByPrimaryKey(parameterIndex);
    }


    /**
     * Returns all the web payment request paramses.
     *
     * @return the web payment request paramses
     */
    public static List<WebPaymentRequestParams> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<WebPaymentRequestParams> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<WebPaymentRequestParams> findAll(int start, int end, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<WebPaymentRequestParams> findAll(int start, int end, OrderByComparator<WebPaymentRequestParams> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the web payment request paramses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of web payment request paramses.
     *
     * @return the number of web payment request paramses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebPaymentRequestParamsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebPaymentRequestParamsPersistence, WebPaymentRequestParamsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebPaymentRequestParamsPersistence.class);
        ServiceTracker<WebPaymentRequestParamsPersistence, WebPaymentRequestParamsPersistence> serviceTracker = new ServiceTracker<WebPaymentRequestParamsPersistence, WebPaymentRequestParamsPersistence>(
                bundle.getBundleContext(), WebPaymentRequestParamsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}