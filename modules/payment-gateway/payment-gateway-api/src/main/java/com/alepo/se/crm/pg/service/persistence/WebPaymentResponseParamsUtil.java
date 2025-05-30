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

import com.alepo.se.crm.pg.model.WebPaymentResponseParams;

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
 * The persistence utility for the web payment response params service. This utility wraps
 * <code>com.alepo.se.crm.pg.service.persistence.impl.WebPaymentResponseParamsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParamsPersistence
 * @generated
 */
public class WebPaymentResponseParamsUtil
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
    public static void clearCache(WebPaymentResponseParams webPaymentResponseParams)
    {
        getPersistence().clearCache(webPaymentResponseParams);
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
    public static Map<Serializable, WebPaymentResponseParams> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebPaymentResponseParams> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebPaymentResponseParams> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebPaymentResponseParams> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebPaymentResponseParams update(WebPaymentResponseParams webPaymentResponseParams)
    {
        return getPersistence().update(webPaymentResponseParams);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebPaymentResponseParams update(WebPaymentResponseParams webPaymentResponseParams, ServiceContext serviceContext)
    {
        return getPersistence().update(webPaymentResponseParams, serviceContext);
    }


    /**
     * Returns all the web payment response paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    public static List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId);
    }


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
    public static List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end);
    }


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
    public static List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebPaymentResponseParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().fetchByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().fetchByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByfetchByPaymentLogIndex_PrevAndNext(parameterIndex, paymentLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the web payment response paramses where paymentLogIndex = &#63; and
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
     * Returns the number of web payment response paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
     */
    public static int countByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return getPersistence().countByfetchByPaymentLogIndex(paymentLogIndex, companyId);
    }


    /**
     * Returns all the web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    public static List<WebPaymentResponseParams> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebPaymentResponseParams findByCompanyId_First(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentResponseParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(parameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the web payment response paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the web payment response params in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParams the web payment response params
     */
    public static void cacheResult(WebPaymentResponseParams webPaymentResponseParams)
    {
        getPersistence().cacheResult(webPaymentResponseParams);
    }


    /**
     * Caches the web payment response paramses in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParamses the web payment response paramses
     */
    public static void cacheResult(List<WebPaymentResponseParams> webPaymentResponseParamses)
    {
        getPersistence().cacheResult(webPaymentResponseParamses);
    }


    /**
     * Creates a new web payment response params with the primary key. Does not add the
     * web payment response params to the database.
     *
     * @param parameterIndex the primary key for the new web payment response params
     * @return the new web payment response params
     */
    public static WebPaymentResponseParams create(long parameterIndex)
    {
        return getPersistence().create(parameterIndex);
    }


    /**
     * Removes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public static WebPaymentResponseParams remove(long parameterIndex) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().remove(parameterIndex);
    }


    public static WebPaymentResponseParams updateImpl(WebPaymentResponseParams webPaymentResponseParams)
    {
        return getPersistence().updateImpl(webPaymentResponseParams);
    }


    /**
     * Returns the web payment response params with the primary key or throws a
     * <code>NoSuchWebPaymentResponseParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    public static WebPaymentResponseParams findByPrimaryKey(long parameterIndex)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException
    {
        return getPersistence().findByPrimaryKey(parameterIndex);
    }


    /**
     * Returns the web payment response params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params, or <code>null</code> if a web payment
     *         response params with the primary key could not be found
     */
    public static WebPaymentResponseParams fetchByPrimaryKey(long parameterIndex)
    {
        return getPersistence().fetchByPrimaryKey(parameterIndex);
    }


    /**
     * Returns all the web payment response paramses.
     *
     * @return the web payment response paramses
     */
    public static List<WebPaymentResponseParams> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<WebPaymentResponseParams> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<WebPaymentResponseParams> findAll(int start, int end, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<WebPaymentResponseParams> findAll(int start, int end, OrderByComparator<WebPaymentResponseParams> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the web payment response paramses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of web payment response paramses.
     *
     * @return the number of web payment response paramses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebPaymentResponseParamsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebPaymentResponseParamsPersistence, WebPaymentResponseParamsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebPaymentResponseParamsPersistence.class);
        ServiceTracker<WebPaymentResponseParamsPersistence, WebPaymentResponseParamsPersistence> serviceTracker = new ServiceTracker<WebPaymentResponseParamsPersistence, WebPaymentResponseParamsPersistence>(
                bundle.getBundleContext(), WebPaymentResponseParamsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}