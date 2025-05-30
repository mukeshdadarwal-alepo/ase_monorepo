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

import com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException;
import com.alepo.se.extension.model.PortletFieldsPermission;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the portlet fields permission service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermissionUtil
 * @generated
 */
@ProviderType
public interface PortletFieldsPermissionPersistence extends BasePersistence<PortletFieldsPermission>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PortletFieldsPermissionUtil} to access the portlet fields permission persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    public java.util.List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId);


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
    public java.util.List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start,
            int end);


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
    public java.util.List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public java.util.List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache);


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
    public PortletFieldsPermission findByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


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
    public PortletFieldsPermission fetchByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public PortletFieldsPermission findByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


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
    public PortletFieldsPermission fetchByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public PortletFieldsPermission[] findByPortletNameAndRoleName_PrevAndNext(long id, String portletName, String roleName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


    /**
     * Removes all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63; from the database.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     */
    public void removeByPortletNameAndRoleName(String portletName, String roleName, long companyId);


    /**
     * Returns the number of portlet fields permissions where portletName = &#63; and
     * roleName = &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @return the number of matching portlet fields permissions
     */
    public int countByPortletNameAndRoleName(String portletName, String roleName, long companyId);


    /**
     * Returns all the portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    public java.util.List<PortletFieldsPermission> findByCompanyId(long companyId);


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
    public java.util.List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public java.util.List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache);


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
    public PortletFieldsPermission findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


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
    public PortletFieldsPermission fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public PortletFieldsPermission findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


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
    public PortletFieldsPermission fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public PortletFieldsPermission[] findByCompanyId_PrevAndNext(long id, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException;


    /**
     * Removes all the portlet fields permissions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields permissions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the portlet fields permission in the entity cache if it is enabled.
     *
     * @param portletFieldsPermission the portlet fields permission
     */
    public void cacheResult(PortletFieldsPermission portletFieldsPermission);


    /**
     * Caches the portlet fields permissions in the entity cache if it is enabled.
     *
     * @param portletFieldsPermissions the portlet fields permissions
     */
    public void cacheResult(java.util.List<PortletFieldsPermission> portletFieldsPermissions);


    /**
     * Creates a new portlet fields permission with the primary key. Does not add the
     * portlet fields permission to the database.
     *
     * @param id the primary key for the new portlet fields permission
     * @return the new portlet fields permission
     */
    public PortletFieldsPermission create(long id);


    /**
     * Removes the portlet fields permission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission that was removed
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public PortletFieldsPermission remove(long id) throws NoSuchPortletFieldsPermissionException;


    public PortletFieldsPermission updateImpl(PortletFieldsPermission portletFieldsPermission);


    /**
     * Returns the portlet fields permission with the primary key or throws a
     * <code>NoSuchPortletFieldsPermissionException</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    public PortletFieldsPermission findByPrimaryKey(long id) throws NoSuchPortletFieldsPermissionException;


    /**
     * Returns the portlet fields permission with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission, or <code>null</code> if a portlet fields
     *         permission with the primary key could not be found
     */
    public PortletFieldsPermission fetchByPrimaryKey(long id);


    /**
     * Returns all the portlet fields permissions.
     *
     * @return the portlet fields permissions
     */
    public java.util.List<PortletFieldsPermission> findAll();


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
    public java.util.List<PortletFieldsPermission> findAll(int start, int end);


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
    public java.util.List<PortletFieldsPermission> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator);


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
    public java.util.List<PortletFieldsPermission> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the portlet fields permissions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of portlet fields permissions.
     *
     * @return the number of portlet fields permissions
     */
    public int countAll();
}