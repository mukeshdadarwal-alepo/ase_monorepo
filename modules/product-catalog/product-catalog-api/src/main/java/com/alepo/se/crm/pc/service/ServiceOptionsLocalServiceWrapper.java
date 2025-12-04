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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServiceOptionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsLocalService
 * @generated
 */
public class ServiceOptionsLocalServiceWrapper implements ServiceOptionsLocalService, ServiceWrapper<ServiceOptionsLocalService>
{

    public ServiceOptionsLocalServiceWrapper(ServiceOptionsLocalService serviceOptionsLocalService)
    {
        _serviceOptionsLocalService = serviceOptionsLocalService;
    }


    /**
     * Adds the service options to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions addServiceOptions(com.alepo.se.crm.pc.model.ServiceOptions serviceOptions)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.addServiceOptions(serviceOptions);
    }


    /**
     * Clones an existing service option to create a new one with a given name. This
     * method is used to duplicate service options while preserving the original's
     * properties.
     *
     * @param newServiceOptionName The name for the new service option.
     * @param oldServiceOptionIndex The index of the service option to be cloned.
     * @return A new ServiceOptions object with properties copied from the original.
     * @throws PortalException If the cloning process encounters any portal-specific
     *             exceptions.
     * @throws SystemException If a system-level error occurs during the cloning
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions cloneServiceOption(String newServiceOptionName, long oldServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.cloneServiceOption(newServiceOptionName, oldServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service options with the primary key. Does not add the service
     * options to the database.
     *
     * @param serviceOptionIndex the primary key for the new service options
     * @return the new service options
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions createServiceOptions(long serviceOptionIndex)
    {
        return _serviceOptionsLocalService.createServiceOptions(serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options that was removed
     * @throws PortalException if a service options with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions deleteServiceOptions(long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsLocalService.deleteServiceOptions(serviceOptionIndex);
    }


    /**
     * Deletes the service options from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions deleteServiceOptions(com.alepo.se.crm.pc.model.ServiceOptions serviceOptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.deleteServiceOptions(serviceOptions);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceOptionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceOptionsLocalService.dynamicQuery();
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
        return _serviceOptionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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
        return _serviceOptionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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
        return _serviceOptionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceOptionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceOptionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOptions(long serviceOptionIndex)
    {
        return _serviceOptionsLocalService.fetchServiceOptions(serviceOptionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceOptionsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceOptionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceOptionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Generates a JSON string representing the priority tokens associated with a service
     * option. The method takes into account the service transaction end date to determine
     * token priorities.
     *
     * @param serviceTxnEndDate The end date of the service transaction.
     * @param serviceOption The service option for which the priority tokens are to be
     *            generated.
     * @return JSON string representation of the priority tokens. @AIGeneratedComment.
     */
    @Override
    public String getPriorityTokensJSON(java.util.Date serviceTxnEndDate, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.getPriorityTokensJSON(serviceTxnEndDate, serviceOption);
    }


    /**
     * Returns the service options with the primary key.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options
     * @throws PortalException if a service options with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions getServiceOptions(long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsLocalService.getServiceOptions(serviceOptionIndex);
    }


    /**
     * Retrieves the ServiceOptions object based on the service option name. Throws a
     * NoSuchServiceOptionsException if the ServiceOptions cannot be found.
     *
     * @param serviceOptionName The name of the service option to retrieve.
     * @return The ServiceOptions object associated with the given name.
     * @throws NoSuchServiceOptionsException if the ServiceOptions does not exist.
     * @throws SystemException if there is a system error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions getServiceOptions(String serviceOptionName)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.getServiceOptions(serviceOptionName);
    }


    /**
     * Retrieves the ServiceOptions object for a specific service name and service option
     * name. Throws a PortalException if the service cannot be found, or a SystemException
     * on other errors.
     *
     * @param serviceName The name of the service.
     * @param serviceOptionName The name of the service option.
     * @return The ServiceOptions object associated with the given service and option
     *         names.
     * @throws PortalException if the service name is not found.
     * @throws SystemException if there is a system error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions getServiceOptions(String serviceName, String serviceOptionName)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.getServiceOptions(serviceName, serviceOptionName);
    }


    /**
     * Retrieves a list of service options associated with a given plan. This method is
     * typically used to display or manage the service options for a particular plan.
     *
     * @param planIndex The index of the plan whose service options are to be retrieved.
     * @return A list of service options associated with the specified plan.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> getServiceOptionsAssociatedWithPlan(Long planIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _serviceOptionsLocalService.getServiceOptionsAssociatedWithPlan(planIndex);
    }


    /**
     * Returns a range of all the service optionses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of service optionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceOptionses(int start, int end)
    {
        return _serviceOptionsLocalService.getServiceOptionses(start, end);
    }


    /**
     * Returns the number of service optionses.
     *
     * @return the number of service optionses
     */
    @Override
    public int getServiceOptionsesCount()
    {
        return _serviceOptionsLocalService.getServiceOptionsesCount();
    }


    /**
     * Checks if a service is associated with the given service index.
     *
     * @param serviceIndex The index of the service to check association for.
     * @return True if the service is associated, false otherwise.
     * @throws SystemException if there is a system error while performing the
     *             check. @AIGeneratedComment.
     */
    @Override
    public boolean isServiceAssociated(Long serviceIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsLocalService.isServiceAssociated(serviceIndex);
    }


    /**
     * Checks whether a given service option is available to a specific user. This method
     * is used to enforce service availability rules based on user eligibility.
     *
     * @param serviceName The name of the service to check for availability.
     * @param serviceOptionName The name of the service option to check within the
     *            service.
     * @param subscriberIndex The index of the subscriber to check for service option
     *            availability.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction. @AIGeneratedComment.
     */
    @Override
    public void isServiceOptionAvailableToUser(String serviceName, String serviceOptionName, Long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _serviceOptionsLocalService.isServiceOptionAvailableToUser(serviceName, serviceOptionName, subscriberIndex);
    }


    /**
     * Updates the service options in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions updateServiceOptions(com.alepo.se.crm.pc.model.ServiceOptions serviceOptions)
    {
        return _serviceOptionsLocalService.updateServiceOptions(serviceOptions);
    }


    /**
     * Validates the number of purchases for a given service option by a subscriber. This
     * method ensures that the subscriber does not exceed the allowed number of purchases
     * within a specified period.
     *
     * @param serviceOptions The service option to validate the purchase count for.
     * @param subscriberIndex The index of the subscriber whose purchases are being
     *            validated.
     * @param currentDate The current date used for validation purposes.
     * @throws AlepoRollBackException If the validation fails and requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void validatePurchaseCount(com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, Long subscriberIndex, java.util.Date currentDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _serviceOptionsLocalService.validatePurchaseCount(serviceOptions, subscriberIndex, currentDate);
    }


    /**
     * Validates the provided ServiceOptions against business rules using the subscriber's
     * token. Throws an exception if validation fails.
     *
     * @param serviceOptions The ServiceOptions to validate.
     * @param subscriberToken The token associated with the subscriber for additional
     *            validation.
     * @throws AlepoRollBackException if validation fails and a rollback is
     *             required. @AIGeneratedComment.
     */
    @Override
    public void validateServices(com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String subscriberToken)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _serviceOptionsLocalService.validateServices(serviceOptions, subscriberToken);
    }


    @Override
    public ServiceOptionsLocalService getWrappedService()
    {
        return _serviceOptionsLocalService;
    }


    @Override
    public void setWrappedService(ServiceOptionsLocalService serviceOptionsLocalService)
    {
        _serviceOptionsLocalService = serviceOptionsLocalService;
    }

    private ServiceOptionsLocalService _serviceOptionsLocalService;
}