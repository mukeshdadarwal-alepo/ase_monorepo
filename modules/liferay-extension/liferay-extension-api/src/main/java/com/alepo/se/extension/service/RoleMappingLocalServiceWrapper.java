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
package com.alepo.se.extension.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link RoleMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RoleMappingLocalService
 * @generated
 */
public class RoleMappingLocalServiceWrapper implements RoleMappingLocalService, ServiceWrapper<RoleMappingLocalService>
{

    public RoleMappingLocalServiceWrapper(RoleMappingLocalService roleMappingLocalService)
    {
        _roleMappingLocalService = roleMappingLocalService;
    }


    /**
     * Adds the role mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RoleMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param roleMapping the role mapping
     * @return the role mapping that was added
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping addRoleMapping(com.alepo.se.extension.model.RoleMapping roleMapping)
    {
        return _roleMappingLocalService.addRoleMapping(roleMapping);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _roleMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new role mapping with the primary key. Does not add the role mapping to
     * the database.
     *
     * @param mappingIndex the primary key for the new role mapping
     * @return the new role mapping
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping createRoleMapping(long mappingIndex)
    {
        return _roleMappingLocalService.createRoleMapping(mappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _roleMappingLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the role mapping with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RoleMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping that was removed
     * @throws PortalException if a role mapping with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping deleteRoleMapping(long mappingIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _roleMappingLocalService.deleteRoleMapping(mappingIndex);
    }


    /**
     * Deletes the role mapping from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RoleMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param roleMapping the role mapping
     * @return the role mapping that was removed
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping deleteRoleMapping(com.alepo.se.extension.model.RoleMapping roleMapping)
    {
        return _roleMappingLocalService.deleteRoleMapping(roleMapping);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _roleMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _roleMappingLocalService.dynamicQuery();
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
        return _roleMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.RoleMappingModelImpl</code>.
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
        return _roleMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.RoleMappingModelImpl</code>.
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
        return _roleMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _roleMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _roleMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.RoleMapping fetchRoleMapping(long mappingIndex)
    {
        return _roleMappingLocalService.fetchRoleMapping(mappingIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _roleMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _roleMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _roleMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _roleMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the role mapping with the primary key.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping
     * @throws PortalException if a role mapping with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping getRoleMapping(long mappingIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _roleMappingLocalService.getRoleMapping(mappingIndex);
    }


    /**
     * Returns a range of all the role mappings.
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
     * <code>com.alepo.se.extension.model.impl.RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @return the range of role mappings
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.RoleMapping> getRoleMappings(int start, int end)
    {
        return _roleMappingLocalService.getRoleMappings(start, end);
    }


    /**
     * Returns the number of role mappings.
     *
     * @return the number of role mappings
     */
    @Override
    public int getRoleMappingsCount()
    {
        return _roleMappingLocalService.getRoleMappingsCount();
    }


    /**
     * Updates the role mapping in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RoleMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param roleMapping the role mapping
     * @return the role mapping that was updated
     */
    @Override
    public com.alepo.se.extension.model.RoleMapping updateRoleMapping(com.alepo.se.extension.model.RoleMapping roleMapping)
    {
        return _roleMappingLocalService.updateRoleMapping(roleMapping);
    }


    @Override
    public RoleMappingLocalService getWrappedService()
    {
        return _roleMappingLocalService;
    }


    @Override
    public void setWrappedService(RoleMappingLocalService roleMappingLocalService)
    {
        _roleMappingLocalService = roleMappingLocalService;
    }

    private RoleMappingLocalService _roleMappingLocalService;
}