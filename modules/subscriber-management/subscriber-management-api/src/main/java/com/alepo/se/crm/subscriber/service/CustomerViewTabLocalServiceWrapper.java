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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CustomerViewTabLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTabLocalService
 * @generated
 */
public class CustomerViewTabLocalServiceWrapper implements CustomerViewTabLocalService, ServiceWrapper<CustomerViewTabLocalService>
{

    public CustomerViewTabLocalServiceWrapper(CustomerViewTabLocalService customerViewTabLocalService)
    {
        _customerViewTabLocalService = customerViewTabLocalService;
    }


    /**
     * Adds the customer view tab to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewTabLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewTab the customer view tab
     * @return the customer view tab that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab addCustomerViewTab(com.alepo.se.crm.subscriber.model.CustomerViewTab customerViewTab)
    {
        return _customerViewTabLocalService.addCustomerViewTab(customerViewTab);
    }


    /**
     * Creates a new customer view tab with the primary key. Does not add the customer
     * view tab to the database.
     *
     * @param tabIndex the primary key for the new customer view tab
     * @return the new customer view tab
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab createCustomerViewTab(long tabIndex)
    {
        return _customerViewTabLocalService.createCustomerViewTab(tabIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewTabLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the customer view tab from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewTabLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewTab the customer view tab
     * @return the customer view tab that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab deleteCustomerViewTab(com.alepo.se.crm.subscriber.model.CustomerViewTab customerViewTab)
    {
        return _customerViewTabLocalService.deleteCustomerViewTab(customerViewTab);
    }


    /**
     * Deletes the customer view tab with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewTabLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab that was removed
     * @throws PortalException if a customer view tab with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab deleteCustomerViewTab(long tabIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewTabLocalService.deleteCustomerViewTab(tabIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewTabLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _customerViewTabLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _customerViewTabLocalService.dynamicQuery();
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
        return _customerViewTabLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewTabModelImpl</code>.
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
        return _customerViewTabLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewTabModelImpl</code>.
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
        return _customerViewTabLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _customerViewTabLocalService.dynamicQueryCount(dynamicQuery);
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
        return _customerViewTabLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab fetchCustomerViewTab(long tabIndex)
    {
        return _customerViewTabLocalService.fetchCustomerViewTab(tabIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _customerViewTabLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the customer view tab with the primary key.
     *
     * @param tabIndex the primary key of the customer view tab
     * @return the customer view tab
     * @throws PortalException if a customer view tab with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab getCustomerViewTab(long tabIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewTabLocalService.getCustomerViewTab(tabIndex);
    }


    /**
     * Returns a range of all the customer view tabs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerViewTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view tabs
     * @param end the upper bound of the range of customer view tabs (not inclusive)
     * @return the range of customer view tabs
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CustomerViewTab> getCustomerViewTabs(int start, int end)
    {
        return _customerViewTabLocalService.getCustomerViewTabs(start, end);
    }


    /**
     * Returns the number of customer view tabs.
     *
     * @return the number of customer view tabs
     */
    @Override
    public int getCustomerViewTabsCount()
    {
        return _customerViewTabLocalService.getCustomerViewTabsCount();
    }


    /**
     * Get customer view tabs for a specific company with multi-tenant support. If a tab
     * exists for the current company, it takes precedence over the default (companyId=0).
     *
     * @param companyId The current company ID
     * @return List of CustomerViewTab with tenant-specific overrides applied
     * @throws SystemException
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CustomerViewTab> getCustomerViewTabsForCompany(long companyId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customerViewTabLocalService.getCustomerViewTabsForCompany(companyId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _customerViewTabLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _customerViewTabLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerViewTabLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the customer view tab in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerViewTabLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerViewTab the customer view tab
     * @return the customer view tab that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerViewTab updateCustomerViewTab(com.alepo.se.crm.subscriber.model.CustomerViewTab customerViewTab)
    {
        return _customerViewTabLocalService.updateCustomerViewTab(customerViewTab);
    }


    @Override
    public CustomerViewTabLocalService getWrappedService()
    {
        return _customerViewTabLocalService;
    }


    @Override
    public void setWrappedService(CustomerViewTabLocalService customerViewTabLocalService)
    {
        _customerViewTabLocalService = customerViewTabLocalService;
    }

    private CustomerViewTabLocalService _customerViewTabLocalService;
}