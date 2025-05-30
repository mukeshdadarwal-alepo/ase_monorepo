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
 * Provides a wrapper for {@link PortletFieldsPermissionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermissionLocalService
 * @generated
 */
public class PortletFieldsPermissionLocalServiceWrapper
        implements
            PortletFieldsPermissionLocalService,
            ServiceWrapper<PortletFieldsPermissionLocalService>
{

    public PortletFieldsPermissionLocalServiceWrapper(PortletFieldsPermissionLocalService portletFieldsPermissionLocalService)
    {
        _portletFieldsPermissionLocalService = portletFieldsPermissionLocalService;
    }


    /**
     * Adds the portlet fields permission to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsPermissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsPermission the portlet fields permission
     * @return the portlet fields permission that was added
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission addPortletFieldsPermission(
            com.alepo.se.extension.model.PortletFieldsPermission portletFieldsPermission)
    {
        return _portletFieldsPermissionLocalService.addPortletFieldsPermission(portletFieldsPermission);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsPermissionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new portlet fields permission with the primary key. Does not add the
     * portlet fields permission to the database.
     *
     * @param id the primary key for the new portlet fields permission
     * @return the new portlet fields permission
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission createPortletFieldsPermission(long id)
    {
        return _portletFieldsPermissionLocalService.createPortletFieldsPermission(id);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsPermissionLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the portlet fields permission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsPermissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission that was removed
     * @throws PortalException if a portlet fields permission with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission deletePortletFieldsPermission(long id)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsPermissionLocalService.deletePortletFieldsPermission(id);
    }


    /**
     * Deletes the portlet fields permission from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsPermissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsPermission the portlet fields permission
     * @return the portlet fields permission that was removed
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission deletePortletFieldsPermission(
            com.alepo.se.extension.model.PortletFieldsPermission portletFieldsPermission)
    {
        return _portletFieldsPermissionLocalService.deletePortletFieldsPermission(portletFieldsPermission);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _portletFieldsPermissionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _portletFieldsPermissionLocalService.dynamicQuery();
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
        return _portletFieldsPermissionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsPermissionModelImpl</code>.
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
        return _portletFieldsPermissionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsPermissionModelImpl</code>.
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
        return _portletFieldsPermissionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _portletFieldsPermissionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _portletFieldsPermissionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission fetchPortletFieldsPermission(long id)
    {
        return _portletFieldsPermissionLocalService.fetchPortletFieldsPermission(id);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _portletFieldsPermissionLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of PortletFieldsPermission objects associated with a given portlet
     * name and role name. This method is used to determine the permissions that a certain
     * role has on the fields of a specific portlet. It queries the underlying storage for
     * the permissions and returns them.
     *
     * @param portletName The name of the portlet for which permissions are being queried.
     * @param roleName The name of the role for which permissions are being queried.
     * @return A list of PortletFieldsPermission objects representing the permissions
     *         found, or an empty list if no permissions are associated with the given
     *         parameters.
     * @throws SystemException If there is an issue accessing the data
     *             store. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.PortletFieldsPermission> getByPortletNameAndRoleName(String portletName, String roleName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _portletFieldsPermissionLocalService.getByPortletNameAndRoleName(portletName, roleName);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _portletFieldsPermissionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _portletFieldsPermissionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsPermissionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the portlet fields permission with the primary key.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission
     * @throws PortalException if a portlet fields permission with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission getPortletFieldsPermission(long id)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portletFieldsPermissionLocalService.getPortletFieldsPermission(id);
    }


    /**
     * Returns a range of all the portlet fields permissions.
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
     * <code>com.alepo.se.extension.model.impl.PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @return the range of portlet fields permissions
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.PortletFieldsPermission> getPortletFieldsPermissions(int start, int end)
    {
        return _portletFieldsPermissionLocalService.getPortletFieldsPermissions(start, end);
    }


    /**
     * Returns the number of portlet fields permissions.
     *
     * @return the number of portlet fields permissions
     */
    @Override
    public int getPortletFieldsPermissionsCount()
    {
        return _portletFieldsPermissionLocalService.getPortletFieldsPermissionsCount();
    }


    /**
     * Updates the portlet fields permission in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortletFieldsPermissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portletFieldsPermission the portlet fields permission
     * @return the portlet fields permission that was updated
     */
    @Override
    public com.alepo.se.extension.model.PortletFieldsPermission updatePortletFieldsPermission(
            com.alepo.se.extension.model.PortletFieldsPermission portletFieldsPermission)
    {
        return _portletFieldsPermissionLocalService.updatePortletFieldsPermission(portletFieldsPermission);
    }


    @Override
    public PortletFieldsPermissionLocalService getWrappedService()
    {
        return _portletFieldsPermissionLocalService;
    }


    @Override
    public void setWrappedService(PortletFieldsPermissionLocalService portletFieldsPermissionLocalService)
    {
        _portletFieldsPermissionLocalService = portletFieldsPermissionLocalService;
    }

    private PortletFieldsPermissionLocalService _portletFieldsPermissionLocalService;
}