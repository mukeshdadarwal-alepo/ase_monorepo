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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PaymentGatewayParametersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParametersLocalService
 * @generated
 */
public class PaymentGatewayParametersLocalServiceWrapper
        implements
            PaymentGatewayParametersLocalService,
            ServiceWrapper<PaymentGatewayParametersLocalService>
{

    public PaymentGatewayParametersLocalServiceWrapper(PaymentGatewayParametersLocalService paymentGatewayParametersLocalService)
    {
        _paymentGatewayParametersLocalService = paymentGatewayParametersLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters addPaymentGatewayParameters(
            com.alepo.se.crm.pg.model.PaymentGatewayParameters paymentGatewayParameters)
    {
        return _paymentGatewayParametersLocalService.addPaymentGatewayParameters(paymentGatewayParameters);
    }


    /**
     * Creates a new payment gateway parameters with the primary key. Does not add the
     * payment gateway parameters to the database.
     *
     * @param parameterIndex the primary key for the new payment gateway parameters
     * @return the new payment gateway parameters
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters createPaymentGatewayParameters(long parameterIndex)
    {
        return _paymentGatewayParametersLocalService.createPaymentGatewayParameters(parameterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayParametersLocalService.createPersistedModel(primaryKeyObj);
    }


    @Override
    public void deleteByGatewayIndex(long gatewayIndex) throws Exception
    {
        _paymentGatewayParametersLocalService.deleteByGatewayIndex(gatewayIndex);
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
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters deletePaymentGatewayParameters(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayParametersLocalService.deletePaymentGatewayParameters(parameterIndex);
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
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters deletePaymentGatewayParameters(
            com.alepo.se.crm.pg.model.PaymentGatewayParameters paymentGatewayParameters)
    {
        return _paymentGatewayParametersLocalService.deletePaymentGatewayParameters(paymentGatewayParameters);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayParametersLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentGatewayParametersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentGatewayParametersLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _paymentGatewayParametersLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _paymentGatewayParametersLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _paymentGatewayParametersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _paymentGatewayParametersLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _paymentGatewayParametersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters fetchPaymentGatewayParameters(long parameterIndex)
    {
        return _paymentGatewayParametersLocalService.fetchPaymentGatewayParameters(parameterIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pg.model.PaymentGatewayParameters> findByGatewayIndex(long gatewayIndex)
    {
        return _paymentGatewayParametersLocalService.findByGatewayIndex(gatewayIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentGatewayParametersLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentGatewayParametersLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentGatewayParametersLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment gateway parameters with the primary key.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws PortalException if a payment gateway parameters with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters getPaymentGatewayParameters(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayParametersLocalService.getPaymentGatewayParameters(parameterIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.PaymentGatewayParameters> getPaymentGatewayParameterses(int start, int end)
    {
        return _paymentGatewayParametersLocalService.getPaymentGatewayParameterses(start, end);
    }


    /**
     * Returns the number of payment gateway parameterses.
     *
     * @return the number of payment gateway parameterses
     */
    @Override
    public int getPaymentGatewayParametersesCount()
    {
        return _paymentGatewayParametersLocalService.getPaymentGatewayParametersesCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayParametersLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayParameters updatePaymentGatewayParameters(
            com.alepo.se.crm.pg.model.PaymentGatewayParameters paymentGatewayParameters)
    {
        return _paymentGatewayParametersLocalService.updatePaymentGatewayParameters(paymentGatewayParameters);
    }


    @Override
    public PaymentGatewayParametersLocalService getWrappedService()
    {
        return _paymentGatewayParametersLocalService;
    }


    @Override
    public void setWrappedService(PaymentGatewayParametersLocalService paymentGatewayParametersLocalService)
    {
        _paymentGatewayParametersLocalService = paymentGatewayParametersLocalService;
    }

    private PaymentGatewayParametersLocalService _paymentGatewayParametersLocalService;
}