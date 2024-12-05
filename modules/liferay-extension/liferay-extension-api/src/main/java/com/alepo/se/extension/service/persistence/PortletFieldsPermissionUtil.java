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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.model.PortletFieldsPermission;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the portlet fields permission service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.PortletFieldsPermissionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermissionPersistence
 * @generated
 */
public class PortletFieldsPermissionUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(PortletFieldsPermission portletFieldsPermission)
    {
        getPersistence().clearCache(portletFieldsPermission);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, PortletFieldsPermission> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PortletFieldsPermission> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PortletFieldsPermission> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PortletFieldsPermission> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PortletFieldsPermission update(PortletFieldsPermission portletFieldsPermission)
    {
        return getPersistence().update(portletFieldsPermission);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PortletFieldsPermission update(PortletFieldsPermission portletFieldsPermission, ServiceContext serviceContext)
    {
        return getPersistence().update(portletFieldsPermission, serviceContext);
    }


    /**
     * Returns all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        return getPersistence().findByPortletNameAndRoleName(portletName, roleName, companyId);
    }


    /**
     * Returns a range of all the portlet fields permissions where portletName = &#63; and
     * roleName = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @return the range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end)
    {
        return getPersistence().findByPortletNameAndRoleName(portletName, roleName, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().findByPortletNameAndRoleName(portletName, roleName, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPortletNameAndRoleName(portletName, roleName, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first portlet fields permission in the ordered set where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a matching portlet fields
     *             permission could not be found
     */
    public static PortletFieldsPermission findByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByPortletNameAndRoleName_First(portletName, roleName, companyId, orderByComparator);
    }


    /**
     * Returns the first portlet fields permission in the ordered set where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields permission, or <code>null</code> if a
     *         matching portlet fields permission could not be found
     */
    public static PortletFieldsPermission fetchByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().fetchByPortletNameAndRoleName_First(portletName, roleName, companyId, orderByComparator);
    }


    /**
     * Returns the last portlet fields permission in the ordered set where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a matching portlet fields
     *             permission could not be found
     */
    public static PortletFieldsPermission findByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByPortletNameAndRoleName_Last(portletName, roleName, companyId, orderByComparator);
    }


    /**
     * Returns the last portlet fields permission in the ordered set where portletName =
     * &#63; and roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields permission, or <code>null</code> if a
     *         matching portlet fields permission could not be found
     */
    public static PortletFieldsPermission fetchByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().fetchByPortletNameAndRoleName_Last(portletName, roleName, companyId, orderByComparator);
    }


    /**
     * Returns the portlet fields permissions before and after the current portlet fields
     * permission in the ordered set where portletName = &#63; and roleName = &#63; and
     * companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields permission
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public static PortletFieldsPermission[] findByPortletNameAndRoleName_PrevAndNext(long id, String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByPortletNameAndRoleName_PrevAndNext(id, portletName, roleName, companyId, orderByComparator);
    }


    /**
     * Removes all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63; from the database.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     */
    public static void removeByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        getPersistence().removeByPortletNameAndRoleName(portletName, roleName, companyId);
    }


    /**
     * Returns the number of portlet fields permissions where portletName = &#63; and
     * roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @return the number of matching portlet fields permissions
     */
    public static int countByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        return getPersistence().countByPortletNameAndRoleName(portletName, roleName, companyId);
    }


    /**
     * Returns all the portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the portlet fields permissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @return the range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields permissions
     */
    public static List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first portlet fields permission in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a matching portlet fields
     *             permission could not be found
     */
    public static PortletFieldsPermission findByCompanyId_First(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first portlet fields permission in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields permission, or <code>null</code> if a
     *         matching portlet fields permission could not be found
     */
    public static PortletFieldsPermission fetchByCompanyId_First(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last portlet fields permission in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a matching portlet fields
     *             permission could not be found
     */
    public static PortletFieldsPermission findByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last portlet fields permission in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields permission, or <code>null</code> if a
     *         matching portlet fields permission could not be found
     */
    public static PortletFieldsPermission fetchByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the portlet fields permissions before and after the current portlet fields
     * permission in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields permission
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public static PortletFieldsPermission[] findByCompanyId_PrevAndNext(long id, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(id, companyId, orderByComparator);
    }


    /**
     * Removes all the portlet fields permissions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields permissions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the portlet fields permission in the entity cache if it is enabled.
     *
     * @param portletFieldsPermission the portlet fields permission
     */
    public static void cacheResult(PortletFieldsPermission portletFieldsPermission)
    {
        getPersistence().cacheResult(portletFieldsPermission);
    }


    /**
     * Caches the portlet fields permissions in the entity cache if it is enabled.
     *
     * @param portletFieldsPermissions the portlet fields permissions
     */
    public static void cacheResult(List<PortletFieldsPermission> portletFieldsPermissions)
    {
        getPersistence().cacheResult(portletFieldsPermissions);
    }


    /**
     * Creates a new portlet fields permission with the primary key. Does not add the
     * portlet fields permission to the database.
     *
     * @param id the primary key for the new portlet fields permission
     * @return the new portlet fields permission
     */
    public static PortletFieldsPermission create(long id)
    {
        return getPersistence().create(id);
    }


    /**
     * Removes the portlet fields permission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission that was removed
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public static PortletFieldsPermission remove(long id) throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().remove(id);
    }


    public static PortletFieldsPermission updateImpl(PortletFieldsPermission portletFieldsPermission)
    {
        return getPersistence().updateImpl(portletFieldsPermission);
    }


    /**
     * Returns the portlet fields permission with the primary key or throws a
     * <code>NoSuchPortletFieldsPermissionException</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public static PortletFieldsPermission findByPrimaryKey(long id) throws com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException
    {
        return getPersistence().findByPrimaryKey(id);
    }


    /**
     * Returns the portlet fields permission with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission, or <code>null</code> if a portlet fields
     *         permission with the primary key could not be found
     */
    public static PortletFieldsPermission fetchByPrimaryKey(long id)
    {
        return getPersistence().fetchByPrimaryKey(id);
    }


    /**
     * Returns all the portlet fields permissions.
     *
     * @return the portlet fields permissions
     */
    public static List<PortletFieldsPermission> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the portlet fields permissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @return the range of portlet fields permissions
     */
    public static List<PortletFieldsPermission> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of portlet fields permissions
     */
    public static List<PortletFieldsPermission> findAll(int start, int end, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the portlet fields permissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PortletFieldsPermissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields permissions
     * @param end the upper bound of the range of portlet fields permissions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of portlet fields permissions
     */
    public static List<PortletFieldsPermission> findAll(int start, int end, OrderByComparator<PortletFieldsPermission> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the portlet fields permissions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of portlet fields permissions.
     *
     * @return the number of portlet fields permissions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PortletFieldsPermissionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PortletFieldsPermissionPersistence, PortletFieldsPermissionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PortletFieldsPermissionPersistence.class);
        ServiceTracker<PortletFieldsPermissionPersistence, PortletFieldsPermissionPersistence> serviceTracker = new ServiceTracker<PortletFieldsPermissionPersistence, PortletFieldsPermissionPersistence>(
                bundle.getBundleContext(), PortletFieldsPermissionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}