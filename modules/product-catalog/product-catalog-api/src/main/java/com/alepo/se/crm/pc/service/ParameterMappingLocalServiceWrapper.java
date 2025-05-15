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
 * Provides a wrapper for {@link ParameterMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingLocalService
 * @generated
 */
public class ParameterMappingLocalServiceWrapper implements ParameterMappingLocalService, ServiceWrapper<ParameterMappingLocalService>
{

    public ParameterMappingLocalServiceWrapper(ParameterMappingLocalService parameterMappingLocalService)
    {
        _parameterMappingLocalService = parameterMappingLocalService;
    }


    /**
     * Adds the parameter mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping addParameterMapping(com.alepo.se.crm.pc.model.ParameterMapping parameterMapping)
    {
        return _parameterMappingLocalService.addParameterMapping(parameterMapping);
    }


    /**
     * Clears the cache holding ParameterMapping instances. This method should be called
     * to remove all cached data when updates are made to the parameter mappings.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _parameterMappingLocalService.clearCache();
    }


    /**
     * Creates a new parameter mapping with the primary key. Does not add the parameter
     * mapping to the database.
     *
     * @param parameterMappingIndex the primary key for the new parameter mapping
     * @return the new parameter mapping
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping createParameterMapping(long parameterMappingIndex)
    {
        return _parameterMappingLocalService.createParameterMapping(parameterMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _parameterMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws PortalException if a parameter mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping deleteParameterMapping(long parameterMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _parameterMappingLocalService.deleteParameterMapping(parameterMappingIndex);
    }


    /**
     * Deletes the parameter mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping deleteParameterMapping(com.alepo.se.crm.pc.model.ParameterMapping parameterMapping)
    {
        return _parameterMappingLocalService.deleteParameterMapping(parameterMapping);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _parameterMappingLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _parameterMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _parameterMappingLocalService.dynamicQuery();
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
        return _parameterMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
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
        return _parameterMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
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
        return _parameterMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _parameterMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _parameterMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping fetchParameterMapping(long parameterMappingIndex)
    {
        return _parameterMappingLocalService.fetchParameterMapping(parameterMappingIndex);
    }


    /**
     * Finds a single ParameterMapping entry that matches both the provisioning target and
     * service parameter indices. This method is intended for use cases where a unique
     * parameter mapping is expected for the given criteria.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameterIndex The index of the service parameter.
     * @return The ParameterMapping object if found, or null if no match is
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex,
            long serviceParameterIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _parameterMappingLocalService.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
    }


    /**
     * Finds all ParameterMapping entries that are associated with a given service
     * parameter index. This method is used when it is necessary to locate all parameter
     * mappings that correspond to a particular service parameter.
     *
     * @param serviceParameterIndex The index of the service parameter to search for.
     * @return A list of ParameterMapping objects associated with the service parameter
     *         index.
     * @throws SystemException If there is a problem querying the
     *             datastore. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ParameterMapping> findByServiceParameter(long serviceParameterIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _parameterMappingLocalService.findByServiceParameter(serviceParameterIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _parameterMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _parameterMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _parameterMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the parameter mapping with the primary key.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws PortalException if a parameter mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping getParameterMapping(long parameterMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _parameterMappingLocalService.getParameterMapping(parameterMappingIndex);
    }


    /**
     * Retrieves a list of ParameterMapping objects associated with a specific
     * provisioning target. This method queries the cache or datastore using the
     * provisioning target index to find all related parameter mappings.
     *
     * @param provisioningTargetIndex The index of the provisioning target to look up.
     * @return A list of ParameterMapping objects linked to the specified provisioning
     *         target.
     * @throws SystemException If there is an issue accessing the
     *             datastore. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ParameterMapping> getParameterMappingByProvisioningTarget(long provisioningTargetIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _parameterMappingLocalService.getParameterMappingByProvisioningTarget(provisioningTargetIndex);
    }


    /**
     * Retrieves a list of ParameterMapping objects based on a combination of provisioning
     * target and service parameter indices. This method is useful for finding the
     * specific set of parameter mappings that apply to both a given provisioning target
     * and service parameter.
     *
     * @param provisioningTargetIndex The provisioning target index to match against.
     * @param serviceParameterIndex The service parameter index to match against.
     * @return A list of matching ParameterMapping objects, or an empty list if no matches
     *         are found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ParameterMapping> getParameterMappingByProvisioningTargetAndServiceParameter(
            long provisioningTargetIndex, long serviceParameterIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _parameterMappingLocalService.getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                serviceParameterIndex);
    }


    /**
     * Returns a range of all the parameter mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of parameter mappings
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ParameterMapping> getParameterMappings(int start, int end)
    {
        return _parameterMappingLocalService.getParameterMappings(start, end);
    }


    /**
     * Returns the number of parameter mappings.
     *
     * @return the number of parameter mappings
     */
    @Override
    public int getParameterMappingsCount()
    {
        return _parameterMappingLocalService.getParameterMappingsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _parameterMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the parameter mapping in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ParameterMapping updateParameterMapping(com.alepo.se.crm.pc.model.ParameterMapping parameterMapping)
    {
        return _parameterMappingLocalService.updateParameterMapping(parameterMapping);
    }


    @Override
    public ParameterMappingLocalService getWrappedService()
    {
        return _parameterMappingLocalService;
    }


    @Override
    public void setWrappedService(ParameterMappingLocalService parameterMappingLocalService)
    {
        _parameterMappingLocalService = parameterMappingLocalService;
    }

    private ParameterMappingLocalService _parameterMappingLocalService;
}