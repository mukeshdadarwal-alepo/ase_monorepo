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
 * Provides a wrapper for {@link ServiceTransactionsBankMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingLocalService
 * @generated
 */
public class ServiceTransactionsBankMappingLocalServiceWrapper
        implements
            ServiceTransactionsBankMappingLocalService,
            ServiceWrapper<ServiceTransactionsBankMappingLocalService>
{

    public ServiceTransactionsBankMappingLocalServiceWrapper(ServiceTransactionsBankMappingLocalService serviceTransactionsBankMappingLocalService)
    {
        _serviceTransactionsBankMappingLocalService = serviceTransactionsBankMappingLocalService;
    }


    /**
     * Adds the service transactions bank mapping to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping addServiceTransactionsBankMapping(
            com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return _serviceTransactionsBankMappingLocalService.addServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceTransactionsBankMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex,
            long bankInstancesIndex, long bankTypeIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.createServiceBankMapping(serviceTransactionIndex, bankInstancesIndex, bankTypeIndex);
    }


    @Override
    public void createServiceBankMappingForMigration(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _serviceTransactionsBankMappingLocalService.createServiceBankMappingForMigration(serviceTransactionIndex, bankInstancesIndex, bankTypeIndex);
    }


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping createServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        return _serviceTransactionsBankMappingLocalService.createServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceTransactionsBankMappingLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(long serviceTransactionBankIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceTransactionsBankMappingLocalService.deleteServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * Deletes the service transactions bank mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(
            com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return _serviceTransactionsBankMappingLocalService.deleteServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceTransactionsBankMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceTransactionsBankMappingLocalService.dynamicQuery();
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
        return _serviceTransactionsBankMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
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
        return _serviceTransactionsBankMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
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
        return _serviceTransactionsBankMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceTransactionsBankMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceTransactionsBankMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping fetchServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        return _serviceTransactionsBankMappingLocalService.fetchServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping> findByServiceTransactionIndex(
            long serviceTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.findByServiceTransactionIndex(serviceTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceTransactionsBankMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.getAssociatedServiceTransactions(bankInstanceIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping> getAssoiceteServiceTransactions(long bankInstanceIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.getAssoiceteServiceTransactions(bankInstanceIndex);
    }


    @Override
    public java.util.List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.getBankInstanceIndices(serviceTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceTransactionsBankMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceTransactionsBankMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceTransactionsBankMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.getServiceBankMapping(bankInstancesIndex);
    }


    /**
     * Returns the service transactions bank mapping with the primary key.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping getServiceTransactionsBankMapping(long serviceTransactionBankIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceTransactionsBankMappingLocalService.getServiceTransactionsBankMapping(serviceTransactionBankIndex);
    }


    /**
     * Returns a range of all the service transactions bank mappings.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping> getServiceTransactionsBankMappings(int start, int end)
    {
        return _serviceTransactionsBankMappingLocalService.getServiceTransactionsBankMappings(start, end);
    }


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
     */
    @Override
    public int getServiceTransactionsBankMappingsCount()
    {
        return _serviceTransactionsBankMappingLocalService.getServiceTransactionsBankMappingsCount();
    }


    @Override
    public boolean isBankAssociateWithOneService(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.isBankAssociateWithOneService(bankInstanceIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping refresh(
            com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping serviceTransactionsBankMapping)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceTransactionsBankMappingLocalService.refresh(serviceTransactionsBankMapping);
    }


    /**
     * Updates the service transactions bank mapping in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping updateServiceTransactionsBankMapping(
            com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return _serviceTransactionsBankMappingLocalService.updateServiceTransactionsBankMapping(serviceTransactionsBankMapping);
    }


    @Override
    public ServiceTransactionsBankMappingLocalService getWrappedService()
    {
        return _serviceTransactionsBankMappingLocalService;
    }


    @Override
    public void setWrappedService(ServiceTransactionsBankMappingLocalService serviceTransactionsBankMappingLocalService)
    {
        _serviceTransactionsBankMappingLocalService = serviceTransactionsBankMappingLocalService;
    }

    private ServiceTransactionsBankMappingLocalService _serviceTransactionsBankMappingLocalService;
}