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
package com.alepo.se.crm.pg.service;

import com.alepo.se.crm.pg.model.PaymentGatewayParameters;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PaymentGatewayParameters. This utility wraps
 * <code>com.alepo.se.crm.pg.service.impl.PaymentGatewayParametersLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParametersLocalService
 * @generated
 */
public class PaymentGatewayParametersLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pg.service.impl.PaymentGatewayParametersLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the payment gateway parameters to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayParameters the payment gateway parameters
     * @return the payment gateway parameters that was added
     */
    public static PaymentGatewayParameters addPaymentGatewayParameters(PaymentGatewayParameters paymentGatewayParameters)
    {
        return getService().addPaymentGatewayParameters(paymentGatewayParameters);
    }


    /**
     * Creates a new payment gateway parameters with the primary key. Does not add the
     * payment gateway parameters to the database.
     *
     * @param parameterIndex the primary key for the new payment gateway parameters
     * @return the new payment gateway parameters
     */
    public static PaymentGatewayParameters createPaymentGatewayParameters(long parameterIndex)
    {
        return getService().createPaymentGatewayParameters(parameterIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    public static void deleteByGatewayIndex(long gatewayIndex) throws Exception
    {
        getService().deleteByGatewayIndex(gatewayIndex);
    }


    /**
     * Deletes the payment gateway parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters that was removed
     * @throws PortalException if a payment gateway parameters with the primary key could
     *             not be found
     */
    public static PaymentGatewayParameters deletePaymentGatewayParameters(long parameterIndex) throws PortalException
    {
        return getService().deletePaymentGatewayParameters(parameterIndex);
    }


    /**
     * Deletes the payment gateway parameters from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayParameters the payment gateway parameters
     * @return the payment gateway parameters that was removed
     */
    public static PaymentGatewayParameters deletePaymentGatewayParameters(PaymentGatewayParameters paymentGatewayParameters)
    {
        return getService().deletePaymentGatewayParameters(paymentGatewayParameters);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static PaymentGatewayParameters fetchPaymentGatewayParameters(long parameterIndex)
    {
        return getService().fetchPaymentGatewayParameters(parameterIndex);
    }


    public static List<PaymentGatewayParameters> findByGatewayIndex(long gatewayIndex)
    {
        return getService().findByGatewayIndex(gatewayIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment gateway parameters with the primary key.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws PortalException if a payment gateway parameters with the primary key could
     *             not be found
     */
    public static PaymentGatewayParameters getPaymentGatewayParameters(long parameterIndex) throws PortalException
    {
        return getService().getPaymentGatewayParameters(parameterIndex);
    }


    /**
     * Returns a range of all the payment gateway parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of payment gateway parameterses
     */
    public static List<PaymentGatewayParameters> getPaymentGatewayParameterses(int start, int end)
    {
        return getService().getPaymentGatewayParameterses(start, end);
    }


    /**
     * Returns the number of payment gateway parameterses.
     *
     * @return the number of payment gateway parameterses
     */
    public static int getPaymentGatewayParametersesCount()
    {
        return getService().getPaymentGatewayParametersesCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the payment gateway parameters in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayParameters the payment gateway parameters
     * @return the payment gateway parameters that was updated
     */
    public static PaymentGatewayParameters updatePaymentGatewayParameters(PaymentGatewayParameters paymentGatewayParameters)
    {
        return getService().updatePaymentGatewayParameters(paymentGatewayParameters);
    }


    public static PaymentGatewayParametersLocalService getService()
    {
        return _service;
    }

    private static volatile PaymentGatewayParametersLocalService _service;
}