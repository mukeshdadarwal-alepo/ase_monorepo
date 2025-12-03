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
 * Provides a wrapper for {@link PaymentGatewayConfigLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayConfigLocalService
 * @generated
 */
public class PaymentGatewayConfigLocalServiceWrapper implements PaymentGatewayConfigLocalService, ServiceWrapper<PaymentGatewayConfigLocalService>
{

    public PaymentGatewayConfigLocalServiceWrapper(PaymentGatewayConfigLocalService paymentGatewayConfigLocalService)
    {
        _paymentGatewayConfigLocalService = paymentGatewayConfigLocalService;
    }


    /**
     * Adds the payment gateway config to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayConfig the payment gateway config
     * @return the payment gateway config that was added
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig addPaymentGatewayConfig(com.alepo.se.crm.pg.model.PaymentGatewayConfig paymentGatewayConfig)
    {
        return _paymentGatewayConfigLocalService.addPaymentGatewayConfig(paymentGatewayConfig);
    }


    /**
     * Creates a new payment gateway config with the primary key. Does not add the payment
     * gateway config to the database.
     *
     * @param gatewayIndex the primary key for the new payment gateway config
     * @return the new payment gateway config
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig createPaymentGatewayConfig(long gatewayIndex)
    {
        return _paymentGatewayConfigLocalService.createPaymentGatewayConfig(gatewayIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayConfigLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the payment gateway config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config that was removed
     * @throws PortalException if a payment gateway config with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig deletePaymentGatewayConfig(long gatewayIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayConfigLocalService.deletePaymentGatewayConfig(gatewayIndex);
    }


    /**
     * Deletes the payment gateway config from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayConfig the payment gateway config
     * @return the payment gateway config that was removed
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig deletePaymentGatewayConfig(
            com.alepo.se.crm.pg.model.PaymentGatewayConfig paymentGatewayConfig)
    {
        return _paymentGatewayConfigLocalService.deletePaymentGatewayConfig(paymentGatewayConfig);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayConfigLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentGatewayConfigLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentGatewayConfigLocalService.dynamicQuery();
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
        return _paymentGatewayConfigLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayConfigModelImpl</code>.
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
        return _paymentGatewayConfigLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayConfigModelImpl</code>.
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
        return _paymentGatewayConfigLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _paymentGatewayConfigLocalService.dynamicQueryCount(dynamicQuery);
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
        return _paymentGatewayConfigLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig fetchPaymentGatewayConfig(long gatewayIndex)
    {
        return _paymentGatewayConfigLocalService.fetchPaymentGatewayConfig(gatewayIndex);
    }


    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig findByName(String name) throws Exception
    {
        return _paymentGatewayConfigLocalService.findByName(name);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentGatewayConfigLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentGatewayConfigLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentGatewayConfigLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment gateway config with the primary key.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config
     * @throws PortalException if a payment gateway config with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig getPaymentGatewayConfig(long gatewayIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayConfigLocalService.getPaymentGatewayConfig(gatewayIndex);
    }


    /**
     * Returns a range of all the payment gateway configs.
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
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @return the range of payment gateway configs
     */
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.PaymentGatewayConfig> getPaymentGatewayConfigs(int start, int end)
    {
        return _paymentGatewayConfigLocalService.getPaymentGatewayConfigs(start, end);
    }


    /**
     * Returns the number of payment gateway configs.
     *
     * @return the number of payment gateway configs
     */
    @Override
    public int getPaymentGatewayConfigsCount()
    {
        return _paymentGatewayConfigLocalService.getPaymentGatewayConfigsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentGatewayConfigLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the payment gateway config in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentGatewayConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentGatewayConfig the payment gateway config
     * @return the payment gateway config that was updated
     */
    @Override
    public com.alepo.se.crm.pg.model.PaymentGatewayConfig updatePaymentGatewayConfig(
            com.alepo.se.crm.pg.model.PaymentGatewayConfig paymentGatewayConfig)
    {
        return _paymentGatewayConfigLocalService.updatePaymentGatewayConfig(paymentGatewayConfig);
    }


    @Override
    public PaymentGatewayConfigLocalService getWrappedService()
    {
        return _paymentGatewayConfigLocalService;
    }


    @Override
    public void setWrappedService(PaymentGatewayConfigLocalService paymentGatewayConfigLocalService)
    {
        _paymentGatewayConfigLocalService = paymentGatewayConfigLocalService;
    }

    private PaymentGatewayConfigLocalService _paymentGatewayConfigLocalService;
}