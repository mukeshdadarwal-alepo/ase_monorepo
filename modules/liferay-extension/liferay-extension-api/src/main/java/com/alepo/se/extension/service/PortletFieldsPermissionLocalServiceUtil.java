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

import com.alepo.se.extension.model.PortletFieldsPermission;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PortletFieldsPermission. This utility wraps
 * <code>com.alepo.se.extension.service.impl.PortletFieldsPermissionLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermissionLocalService
 * @generated
 */
public class PortletFieldsPermissionLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.extension.service.impl.PortletFieldsPermissionLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static PortletFieldsPermission addPortletFieldsPermission(PortletFieldsPermission portletFieldsPermission)
    {
        return getService().addPortletFieldsPermission(portletFieldsPermission);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new portlet fields permission with the primary key. Does not add the
     * portlet fields permission to the database.
     *
     * @param id the primary key for the new portlet fields permission
     * @return the new portlet fields permission
     */
    public static PortletFieldsPermission createPortletFieldsPermission(long id)
    {
        return getService().createPortletFieldsPermission(id);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static PortletFieldsPermission deletePortletFieldsPermission(long id) throws PortalException
    {
        return getService().deletePortletFieldsPermission(id);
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
    public static PortletFieldsPermission deletePortletFieldsPermission(PortletFieldsPermission portletFieldsPermission)
    {
        return getService().deletePortletFieldsPermission(portletFieldsPermission);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static PortletFieldsPermission fetchPortletFieldsPermission(long id)
    {
        return getService().fetchPortletFieldsPermission(id);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static List<PortletFieldsPermission> getByPortletNameAndRoleName(String portletName, String roleName) throws SystemException
    {
        return getService().getByPortletNameAndRoleName(portletName, roleName);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the portlet fields permission with the primary key.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission
     * @throws PortalException if a portlet fields permission with the primary key could
     *             not be found
     */
    public static PortletFieldsPermission getPortletFieldsPermission(long id) throws PortalException
    {
        return getService().getPortletFieldsPermission(id);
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
    public static List<PortletFieldsPermission> getPortletFieldsPermissions(int start, int end)
    {
        return getService().getPortletFieldsPermissions(start, end);
    }


    /**
     * Returns the number of portlet fields permissions.
     *
     * @return the number of portlet fields permissions
     */
    public static int getPortletFieldsPermissionsCount()
    {
        return getService().getPortletFieldsPermissionsCount();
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
    public static PortletFieldsPermission updatePortletFieldsPermission(PortletFieldsPermission portletFieldsPermission)
    {
        return getService().updatePortletFieldsPermission(portletFieldsPermission);
    }


    public static PortletFieldsPermissionLocalService getService()
    {
        return _service;
    }

    private static volatile PortletFieldsPermissionLocalService _service;
}