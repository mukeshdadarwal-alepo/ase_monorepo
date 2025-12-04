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

import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;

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
 * The persistence utility for the web payment retry response service. This utility wraps
 * <code>com.alepo.se.crm.pg.service.persistence.impl.WebPaymentRetryResponsePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRetryResponsePersistence
 * @generated
 */
public class WebPaymentRetryResponseUtil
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
    public static void clearCache(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        getPersistence().clearCache(webPaymentRetryResponse);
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
    public static Map<Serializable, WebPaymentRetryResponse> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebPaymentRetryResponse> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebPaymentRetryResponse> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebPaymentRetryResponse> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebPaymentRetryResponse update(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return getPersistence().update(webPaymentRetryResponse);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebPaymentRetryResponse update(WebPaymentRetryResponse webPaymentRetryResponse, ServiceContext serviceContext)
    {
        return getPersistence().update(webPaymentRetryResponse, serviceContext);
    }


    /**
     * Returns all the web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment retry responses
     */
    public static List<WebPaymentRetryResponse> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebPaymentRetryResponse findByCompanyId_First(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentRetryResponse fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebPaymentRetryResponse findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentRetryResponse fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebPaymentRetryResponse[] findByCompanyId_PrevAndNext(long responseLogIndex, long companyId,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException
    {
        return getPersistence().findByCompanyId_PrevAndNext(responseLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the web payment retry responses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment retry responses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the web payment retry response in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponse the web payment retry response
     */
    public static void cacheResult(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        getPersistence().cacheResult(webPaymentRetryResponse);
    }


    /**
     * Caches the web payment retry responses in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponses the web payment retry responses
     */
    public static void cacheResult(List<WebPaymentRetryResponse> webPaymentRetryResponses)
    {
        getPersistence().cacheResult(webPaymentRetryResponses);
    }


    /**
     * Creates a new web payment retry response with the primary key. Does not add the web
     * payment retry response to the database.
     *
     * @param responseLogIndex the primary key for the new web payment retry response
     * @return the new web payment retry response
     */
    public static WebPaymentRetryResponse create(long responseLogIndex)
    {
        return getPersistence().create(responseLogIndex);
    }


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    public static WebPaymentRetryResponse remove(long responseLogIndex) throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException
    {
        return getPersistence().remove(responseLogIndex);
    }


    public static WebPaymentRetryResponse updateImpl(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return getPersistence().updateImpl(webPaymentRetryResponse);
    }


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>NoSuchWebPaymentRetryResponseException</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    public static WebPaymentRetryResponse findByPrimaryKey(long responseLogIndex)
            throws com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException
    {
        return getPersistence().findByPrimaryKey(responseLogIndex);
    }


    /**
     * Returns the web payment retry response with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response, or <code>null</code> if a web payment retry
     *         response with the primary key could not be found
     */
    public static WebPaymentRetryResponse fetchByPrimaryKey(long responseLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(responseLogIndex);
    }


    /**
     * Returns all the web payment retry responses.
     *
     * @return the web payment retry responses
     */
    public static List<WebPaymentRetryResponse> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<WebPaymentRetryResponse> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the web payment retry responses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of web payment retry responses.
     *
     * @return the number of web payment retry responses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebPaymentRetryResponsePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebPaymentRetryResponsePersistence, WebPaymentRetryResponsePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebPaymentRetryResponsePersistence.class);
        ServiceTracker<WebPaymentRetryResponsePersistence, WebPaymentRetryResponsePersistence> serviceTracker = new ServiceTracker<WebPaymentRetryResponsePersistence, WebPaymentRetryResponsePersistence>(
                bundle.getBundleContext(), WebPaymentRetryResponsePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}