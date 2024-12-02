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
 * Provides a wrapper for {@link ServiceOptionContractFeesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesLocalService
 * @generated
 */
public class ServiceOptionContractFeesLocalServiceWrapper
        implements
            ServiceOptionContractFeesLocalService,
            ServiceWrapper<ServiceOptionContractFeesLocalService>
{

    public ServiceOptionContractFeesLocalServiceWrapper(ServiceOptionContractFeesLocalService serviceOptionContractFeesLocalService)
    {
        _serviceOptionContractFeesLocalService = serviceOptionContractFeesLocalService;
    }


    /**
     * Adds the service option contract fees to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees addServiceOptionContractFees(
            com.alepo.se.crm.pc.model.ServiceOptionContractFees serviceOptionContractFees)
    {
        return _serviceOptionContractFeesLocalService.addServiceOptionContractFees(serviceOptionContractFees);
    }


    /**
     * Clones the contract fees associated with an old service option to a new service
     * option. This method is used when creating a new service option that should inherit
     * the contract fees from an existing service option.
     *
     * @param oldServiceOptionIndex The index of the old service option whose contract
     *            fees are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the
     *            contract fees will be associated.
     * @throws SystemException If there is a system-level error during the cloning
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    @Override
    public void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _serviceOptionContractFeesLocalService.cloneServiceOptionContractFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionContractFeesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees createServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        return _serviceOptionContractFeesLocalService.createServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionContractFeesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees deleteServiceOptionContractFees(long serviceOptionContractFeeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionContractFeesLocalService.deleteServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Deletes the service option contract fees from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees deleteServiceOptionContractFees(
            com.alepo.se.crm.pc.model.ServiceOptionContractFees serviceOptionContractFees)
    {
        return _serviceOptionContractFeesLocalService.deleteServiceOptionContractFees(serviceOptionContractFees);
    }


    /**
     * Deletes all contract fees associated with a specific service option. This method is
     * typically called when a service option is being removed and all related contract
     * fees need to be cleaned up to maintain data integrity.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    @Override
    public void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _serviceOptionContractFeesLocalService.deleteServiceOptionContractFeesByServiceOption(serviceOptionIndex);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceOptionContractFeesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceOptionContractFeesLocalService.dynamicQuery();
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
        return _serviceOptionContractFeesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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
        return _serviceOptionContractFeesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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
        return _serviceOptionContractFeesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceOptionContractFeesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceOptionContractFeesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees fetchServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        return _serviceOptionContractFeesLocalService.fetchServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Retrieves a specific service option contract fee entry based on the service option
     * index, GL code, and contract index. This method is used to locate a particular
     * contract fee entry that matches the given criteria, typically for display or
     * further processing.
     *
     * @param serviceOptionIndex The index of the service option to search within.
     * @param glCode The GL code associated with the contract fee.
     * @param contractIndex The index of the contract to which the fee is associated.
     * @return The matching ServiceOptionContractFees entry, or null if no match is found.
     * @throws SystemException If there is a system-level error during the search
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionContractFeesLocalService.findByContractSpecificFee(serviceOptionIndex, glCode, contractIndex);
    }


    /**
     * Finds all contract fee entries associated with a given service option. This method
     * is typically used to retrieve all fees for a particular service option, for
     * example, when displaying them to an administrator or processing them as part of a
     * billing routine.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be retrieved.
     * @return A list of ServiceOptionContractFees associated with the specified service
     *         option. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex)
    {
        return _serviceOptionContractFeesLocalService.findByServiceOption(serviceOptionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceOptionContractFeesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceOptionContractFeesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceOptionContractFeesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionContractFeesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the service option contract fees with the primary key.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees getServiceOptionContractFees(long serviceOptionContractFeeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionContractFeesLocalService.getServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Returns a range of all the service option contract feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptionContractFees> getServiceOptionContractFeeses(int start, int end)
    {
        return _serviceOptionContractFeesLocalService.getServiceOptionContractFeeses(start, end);
    }


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
     */
    @Override
    public int getServiceOptionContractFeesesCount()
    {
        return _serviceOptionContractFeesLocalService.getServiceOptionContractFeesesCount();
    }


    /**
     * Updates the service option contract fees in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionContractFees updateServiceOptionContractFees(
            com.alepo.se.crm.pc.model.ServiceOptionContractFees serviceOptionContractFees)
    {
        return _serviceOptionContractFeesLocalService.updateServiceOptionContractFees(serviceOptionContractFees);
    }


    @Override
    public ServiceOptionContractFeesLocalService getWrappedService()
    {
        return _serviceOptionContractFeesLocalService;
    }


    @Override
    public void setWrappedService(ServiceOptionContractFeesLocalService serviceOptionContractFeesLocalService)
    {
        _serviceOptionContractFeesLocalService = serviceOptionContractFeesLocalService;
    }

    private ServiceOptionContractFeesLocalService _serviceOptionContractFeesLocalService;
}