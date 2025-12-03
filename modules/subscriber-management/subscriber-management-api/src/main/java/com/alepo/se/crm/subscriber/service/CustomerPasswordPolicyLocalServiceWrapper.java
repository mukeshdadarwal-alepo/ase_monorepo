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
 * Provides a wrapper for {@link CustomerPasswordPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerPasswordPolicyLocalService
 * @generated
 */
public class CustomerPasswordPolicyLocalServiceWrapper
        implements
            CustomerPasswordPolicyLocalService,
            ServiceWrapper<CustomerPasswordPolicyLocalService>
{

    public CustomerPasswordPolicyLocalServiceWrapper(CustomerPasswordPolicyLocalService customerPasswordPolicyLocalService)
    {
        _customerPasswordPolicyLocalService = customerPasswordPolicyLocalService;
    }


    /**
     * Adds the customer password policy to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerPasswordPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerPasswordPolicy the customer password policy
     * @return the customer password policy that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy addCustomerPasswordPolicy(
            com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy customerPasswordPolicy)
    {
        return _customerPasswordPolicyLocalService.addCustomerPasswordPolicy(customerPasswordPolicy);
    }


    /**
     * Creates a new customer password policy with the primary key. Does not add the
     * customer password policy to the database.
     *
     * @param policyIndex the primary key for the new customer password policy
     * @return the new customer password policy
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy createCustomerPasswordPolicy(long policyIndex)
    {
        return _customerPasswordPolicyLocalService.createCustomerPasswordPolicy(policyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerPasswordPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the customer password policy from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerPasswordPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerPasswordPolicy the customer password policy
     * @return the customer password policy that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy deleteCustomerPasswordPolicy(
            com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy customerPasswordPolicy)
    {
        return _customerPasswordPolicyLocalService.deleteCustomerPasswordPolicy(customerPasswordPolicy);
    }


    /**
     * Deletes the customer password policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerPasswordPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy that was removed
     * @throws PortalException if a customer password policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy deleteCustomerPasswordPolicy(long policyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerPasswordPolicyLocalService.deleteCustomerPasswordPolicy(policyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerPasswordPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _customerPasswordPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _customerPasswordPolicyLocalService.dynamicQuery();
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
        return _customerPasswordPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerPasswordPolicyModelImpl</code>.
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
        return _customerPasswordPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerPasswordPolicyModelImpl</code>.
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
        return _customerPasswordPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _customerPasswordPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _customerPasswordPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy fetchCustomerPasswordPolicy(long policyIndex)
    {
        return _customerPasswordPolicyLocalService.fetchCustomerPasswordPolicy(policyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _customerPasswordPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the customer password policies.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @return the range of customer password policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy> getCustomerPasswordPolicies(int start, int end)
    {
        return _customerPasswordPolicyLocalService.getCustomerPasswordPolicies(start, end);
    }


    /**
     * Returns the number of customer password policies.
     *
     * @return the number of customer password policies
     */
    @Override
    public int getCustomerPasswordPoliciesCount()
    {
        return _customerPasswordPolicyLocalService.getCustomerPasswordPoliciesCount();
    }


    /**
     * Returns the customer password policy with the primary key.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy
     * @throws PortalException if a customer password policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy getCustomerPasswordPolicy(long policyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerPasswordPolicyLocalService.getCustomerPasswordPolicy(policyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _customerPasswordPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _customerPasswordPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customerPasswordPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the customer password policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomerPasswordPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customerPasswordPolicy the customer password policy
     * @return the customer password policy that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy updateCustomerPasswordPolicy(
            com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy customerPasswordPolicy)
    {
        return _customerPasswordPolicyLocalService.updateCustomerPasswordPolicy(customerPasswordPolicy);
    }


    @Override
    public CustomerPasswordPolicyLocalService getWrappedService()
    {
        return _customerPasswordPolicyLocalService;
    }


    @Override
    public void setWrappedService(CustomerPasswordPolicyLocalService customerPasswordPolicyLocalService)
    {
        _customerPasswordPolicyLocalService = customerPasswordPolicyLocalService;
    }

    private CustomerPasswordPolicyLocalService _customerPasswordPolicyLocalService;
}