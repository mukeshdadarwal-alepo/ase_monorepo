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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CustomerViewHistoryTabLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewHistoryTabLocalService
 * @generated
 */
public class CustomerViewHistoryTabLocalServiceWrapper
        implements
            CustomerViewHistoryTabLocalService,
            ServiceWrapper<CustomerViewHistoryTabLocalService>
{

    public CustomerViewHistoryTabLocalServiceWrapper(CustomerViewHistoryTabLocalService customerViewHistoryTabLocalService)
    {
        _customerViewHistoryTabLocalService = customerViewHistoryTabLocalService;
    }


    /**
     * Adds the customer view history tab to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewHistoryTabLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewHistoryTab the customer view history tab
     * @return the customer view history tab that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab addCustomerViewHistoryTab(
            com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab customerViewHistoryTab)
    {
        return _customerViewHistoryTabLocalService.addCustomerViewHistoryTab(customerViewHistoryTab);
    }


    /**
     * Creates a new customer view history tab with the primary key. Does not add the
     * customer view history tab to the database.
     *
     * @param tabIndex the primary key for the new customer view history tab
     * @return the new customer view history tab
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab createCustomerViewHistoryTab(long tabIndex)
    {
        return _customerViewHistoryTabLocalService.createCustomerViewHistoryTab(tabIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewHistoryTabLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the customer view history tab from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewHistoryTabLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewHistoryTab the customer view history tab
     * @return the customer view history tab that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab deleteCustomerViewHistoryTab(
            com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab customerViewHistoryTab)
    {
        return _customerViewHistoryTabLocalService.deleteCustomerViewHistoryTab(customerViewHistoryTab);
    }


    /**
     * Deletes the customer view history tab with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewHistoryTabLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab that was removed
     * @throws PortalException if a customer view history tab with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab deleteCustomerViewHistoryTab(long tabIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewHistoryTabLocalService.deleteCustomerViewHistoryTab(tabIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewHistoryTabLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _customerViewHistoryTabLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _customerViewHistoryTabLocalService.dynamicQuery();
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
        return _customerViewHistoryTabLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewHistoryTabModelImpl</code>.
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
        return _customerViewHistoryTabLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewHistoryTabModelImpl</code>.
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
        return _customerViewHistoryTabLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _customerViewHistoryTabLocalService.dynamicQueryCount(dynamicQuery);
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
        return _customerViewHistoryTabLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab fetchCustomerViewHistoryTab(long tabIndex)
    {
        return _customerViewHistoryTabLocalService.fetchCustomerViewHistoryTab(tabIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _customerViewHistoryTabLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the customer view history tab with the primary key.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab
     * @throws PortalException if a customer view history tab with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab getCustomerViewHistoryTab(long tabIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewHistoryTabLocalService.getCustomerViewHistoryTab(tabIndex);
    }


    /**
     * Returns a range of all the customer view history tabs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @return the range of customer view history tabs
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab> getCustomerViewHistoryTabs(int start, int end)
    {
        return _customerViewHistoryTabLocalService.getCustomerViewHistoryTabs(start, end);
    }


    /**
     * Returns the number of customer view history tabs.
     *
     * @return the number of customer view history tabs
     */
    @Override
    public int getCustomerViewHistoryTabsCount()
    {
        return _customerViewHistoryTabLocalService.getCustomerViewHistoryTabsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _customerViewHistoryTabLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _customerViewHistoryTabLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewHistoryTabLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the customer view history tab in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewHistoryTabLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewHistoryTab the customer view history tab
     * @return the customer view history tab that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab updateCustomerViewHistoryTab(
            com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab customerViewHistoryTab)
    {
        return _customerViewHistoryTabLocalService.updateCustomerViewHistoryTab(customerViewHistoryTab);
    }


    @Override
    public CustomerViewHistoryTabLocalService getWrappedService()
    {
        return _customerViewHistoryTabLocalService;
    }


    @Override
    public void setWrappedService(CustomerViewHistoryTabLocalService customerViewHistoryTabLocalService)
    {
        _customerViewHistoryTabLocalService = customerViewHistoryTabLocalService;
    }

    private CustomerViewHistoryTabLocalService _customerViewHistoryTabLocalService;
}