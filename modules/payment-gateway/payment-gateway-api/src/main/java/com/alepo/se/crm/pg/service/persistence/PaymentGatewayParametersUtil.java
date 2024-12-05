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

import com.alepo.se.crm.pg.model.PaymentGatewayParameters;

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
 * The persistence utility for the payment gateway parameters service. This utility wraps
 * <code>com.alepo.se.crm.pg.service.persistence.impl.PaymentGatewayParametersPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParametersPersistence
 * @generated
 */
public class PaymentGatewayParametersUtil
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
    public static void clearCache(PaymentGatewayParameters paymentGatewayParameters)
    {
        getPersistence().clearCache(paymentGatewayParameters);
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
    public static Map<Serializable, PaymentGatewayParameters> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PaymentGatewayParameters> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PaymentGatewayParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PaymentGatewayParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PaymentGatewayParameters update(PaymentGatewayParameters paymentGatewayParameters)
    {
        return getPersistence().update(paymentGatewayParameters);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PaymentGatewayParameters update(PaymentGatewayParameters paymentGatewayParameters, ServiceContext serviceContext)
    {
        return getPersistence().update(paymentGatewayParameters, serviceContext);
    }


    /**
     * Returns all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        return getPersistence().findByfetchByGatewayIndex(gatewayIndex, companyId);
    }


    /**
     * Returns a range of all the payment gateway parameterses where gatewayIndex = &#63;
     * and companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end)
    {
        return getPersistence().findByfetchByGatewayIndex(gatewayIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
     * = &#63; and companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().findByfetchByGatewayIndex(gatewayIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
     * = &#63; and companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByfetchByGatewayIndex(gatewayIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public static PaymentGatewayParameters findByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByfetchByGatewayIndex_First(gatewayIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public static PaymentGatewayParameters fetchByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().fetchByfetchByGatewayIndex_First(gatewayIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public static PaymentGatewayParameters findByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByfetchByGatewayIndex_Last(gatewayIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public static PaymentGatewayParameters fetchByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().fetchByfetchByGatewayIndex_Last(gatewayIndex, companyId, orderByComparator);
    }


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where gatewayIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public static PaymentGatewayParameters[] findByfetchByGatewayIndex_PrevAndNext(long parameterIndex, long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByfetchByGatewayIndex_PrevAndNext(parameterIndex, gatewayIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     */
    public static void removeByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        getPersistence().removeByfetchByGatewayIndex(gatewayIndex, companyId);
    }


    /**
     * Returns the number of payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
     */
    public static int countByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        return getPersistence().countByfetchByGatewayIndex(gatewayIndex, companyId);
    }


    /**
     * Returns all the payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the payment gateway parameterses where companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public static PaymentGatewayParameters findByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public static PaymentGatewayParameters fetchByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public static PaymentGatewayParameters findByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public static PaymentGatewayParameters fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public static PaymentGatewayParameters[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByCompanyId_PrevAndNext(parameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment gateway parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the payment gateway parameters in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameters the payment gateway parameters
     */
    public static void cacheResult(PaymentGatewayParameters paymentGatewayParameters)
    {
        getPersistence().cacheResult(paymentGatewayParameters);
    }


    /**
     * Caches the payment gateway parameterses in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameterses the payment gateway parameterses
     */
    public static void cacheResult(List<PaymentGatewayParameters> paymentGatewayParameterses)
    {
        getPersistence().cacheResult(paymentGatewayParameterses);
    }


    /**
     * Creates a new payment gateway parameters with the primary key. Does not add the
     * payment gateway parameters to the database.
     *
     * @param parameterIndex the primary key for the new payment gateway parameters
     * @return the new payment gateway parameters
     */
    public static PaymentGatewayParameters create(long parameterIndex)
    {
        return getPersistence().create(parameterIndex);
    }


    /**
     * Removes the payment gateway parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters that was removed
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public static PaymentGatewayParameters remove(long parameterIndex) throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().remove(parameterIndex);
    }


    public static PaymentGatewayParameters updateImpl(PaymentGatewayParameters paymentGatewayParameters)
    {
        return getPersistence().updateImpl(paymentGatewayParameters);
    }


    /**
     * Returns the payment gateway parameters with the primary key or throws a
     * <code>NoSuchPaymentGatewayParametersException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public static PaymentGatewayParameters findByPrimaryKey(long parameterIndex)
            throws com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException
    {
        return getPersistence().findByPrimaryKey(parameterIndex);
    }


    /**
     * Returns the payment gateway parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters, or <code>null</code> if a payment gateway
     *         parameters with the primary key could not be found
     */
    public static PaymentGatewayParameters fetchByPrimaryKey(long parameterIndex)
    {
        return getPersistence().fetchByPrimaryKey(parameterIndex);
    }


    /**
     * Returns all the payment gateway parameterses.
     *
     * @return the payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findAll(int start, int end, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> findAll(int start, int end, OrderByComparator<PaymentGatewayParameters> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the payment gateway parameterses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of payment gateway parameterses.
     *
     * @return the number of payment gateway parameterses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PaymentGatewayParametersPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PaymentGatewayParametersPersistence, PaymentGatewayParametersPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PaymentGatewayParametersPersistence.class);
        ServiceTracker<PaymentGatewayParametersPersistence, PaymentGatewayParametersPersistence> serviceTracker = new ServiceTracker<PaymentGatewayParametersPersistence, PaymentGatewayParametersPersistence>(
                bundle.getBundleContext(), PaymentGatewayParametersPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}