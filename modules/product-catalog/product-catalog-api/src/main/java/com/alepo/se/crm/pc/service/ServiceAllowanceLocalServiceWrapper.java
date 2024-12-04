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
 * Provides a wrapper for {@link ServiceAllowanceLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowanceLocalService
 * @generated
 */
public class ServiceAllowanceLocalServiceWrapper implements ServiceAllowanceLocalService, ServiceWrapper<ServiceAllowanceLocalService>
{

    public ServiceAllowanceLocalServiceWrapper(ServiceAllowanceLocalService serviceAllowanceLocalService)
    {
        _serviceAllowanceLocalService = serviceAllowanceLocalService;
    }


    /**
     * Adds the service allowance to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance addServiceAllowance(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.addServiceAllowance(serviceAllowance);
    }


    /**
     * Clears the cache of service allowances. This method should be called when the
     * cached data is no longer valid or needs to be refreshed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _serviceAllowanceLocalService.clearCache();
    }


    /**
     * Clones the service allowance from one service option to another. This method copies
     * the allowance configurations from an existing service option to a new one.
     *
     * @param oldServiceOptionIndex The index of the service option from which to clone
     *            allowances.
     * @param newServiceOptionIndex The index of the service option to which the
     *            allowances will be cloned.
     * @throws SystemException if there is an error during the cloning
     *             process. @AIGeneratedComment.
     */
    @Override
    public void cloneServiceAllowance(long oldServiceOptionIndex, long newServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _serviceAllowanceLocalService.cloneServiceAllowance(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceAllowanceLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service allowance with the primary key. Does not add the service
     * allowance to the database.
     *
     * @param ServiceAllowanceIndex the primary key for the new service allowance
     * @return the new service allowance
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance createServiceAllowance(long ServiceAllowanceIndex)
    {
        return _serviceAllowanceLocalService.createServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceAllowanceLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws PortalException if a service allowance with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance deleteServiceAllowance(long ServiceAllowanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceAllowanceLocalService.deleteServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * Deletes the service allowance from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance deleteServiceAllowance(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.deleteServiceAllowance(serviceAllowance);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceAllowanceLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceAllowanceLocalService.dynamicQuery();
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
        return _serviceAllowanceLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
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
        return _serviceAllowanceLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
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
        return _serviceAllowanceLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceAllowanceLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceAllowanceLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance fetchServiceAllowance(long ServiceAllowanceIndex)
    {
        return _serviceAllowanceLocalService.fetchServiceAllowance(ServiceAllowanceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceAllowanceLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceAllowanceLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceAllowanceLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceAllowanceLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the service allowance with the primary key.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance
     * @throws PortalException if a service allowance with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance getServiceAllowance(long ServiceAllowanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceAllowanceLocalService.getServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * Returns a range of all the service allowances.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of service allowances
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceAllowance> getServiceAllowances(int start, int end)
    {
        return _serviceAllowanceLocalService.getServiceAllowances(start, end);
    }


    /**
     * Returns the number of service allowances.
     *
     * @return the number of service allowances
     */
    @Override
    public int getServiceAllowancesCount()
    {
        return _serviceAllowanceLocalService.getServiceAllowancesCount();
    }


    /**
     * Retrieves a specific service bank based on the bank type and service option
     * indices. This method fetches a single service allowance bank from the system using
     * its identifying indices.
     *
     * @param bankTyeIndex The index of the bank type.
     * @param serviceOptionIndex The index of the service option.
     * @return The retrieved service allowance bank object, or null if not found.
     * @throws SystemException if there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance getServiceBank(Long bankTyeIndex, Long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.getServiceBank(bankTyeIndex, serviceOptionIndex);
    }


    /**
     * Retrieves all service banks associated with a given service option. This method
     * fetches a list of all service allowance banks linked to a specific service option.
     *
     * @param serviceOptionIndex The index of the service option for which to retrieve the
     *            banks.
     * @return A list of service allowance banks associated with the specified service
     *         option.
     * @throws SystemException if there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceAllowance> getServiceOptionBanks(long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.getServiceOptionBanks(serviceOptionIndex);
    }


    /**
     * Adds a new service bank with the specified value to a service option. This method
     * creates a new service allowance bank and associates it with the given service
     * option.
     *
     * @param bankValue The value to assign to the new service bank.
     * @param serviceOptionIndex The index of the service option to which the new bank
     *            will be added.
     * @return The newly created service allowance bank object.
     * @throws SystemException if there is an error during the creation process.
     * @throws AlepoRollBackException if a rollback occurs during the process.
     * @throws PortalException if a portal-specific exception occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance serviceBankAdd(String bankValue, Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.serviceBankAdd(bankValue, serviceOptionIndex);
    }


    /**
     * Deletes all service banks associated with the specified service option. This method
     * removes all service allowance banks linked to a service option from persistent
     * storage.
     *
     * @param serviceOptionIndex The index of the service option whose banks are to be
     *            deleted.
     * @throws SystemException if there is an error during the deletion
     *             process. @AIGeneratedComment.
     */
    @Override
    public void serviceBanksDelete(Long serviceOptionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _serviceAllowanceLocalService.serviceBanksDelete(serviceOptionIndex);
    }


    /**
     * Updates the service allowance in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceAllowance updateServiceAllowance(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceAllowanceLocalService.updateServiceAllowance(serviceAllowance);
    }


    @Override
    public ServiceAllowanceLocalService getWrappedService()
    {
        return _serviceAllowanceLocalService;
    }


    @Override
    public void setWrappedService(ServiceAllowanceLocalService serviceAllowanceLocalService)
    {
        _serviceAllowanceLocalService = serviceAllowanceLocalService;
    }

    private ServiceAllowanceLocalService _serviceAllowanceLocalService;
}