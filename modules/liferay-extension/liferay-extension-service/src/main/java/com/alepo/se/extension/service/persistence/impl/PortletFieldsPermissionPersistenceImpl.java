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
package com.alepo.se.extension.service.persistence.impl;

import com.alepo.se.extension.exception.NoSuchPortletFieldsPermissionException;
import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.model.PortletFieldsPermissionTable;
import com.alepo.se.extension.model.impl.PortletFieldsPermissionImpl;
import com.alepo.se.extension.model.impl.PortletFieldsPermissionModelImpl;
import com.alepo.se.extension.service.persistence.PortletFieldsPermissionPersistence;
import com.alepo.se.extension.service.persistence.impl.constants.liferayextensionPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The persistence implementation for the portlet fields permission service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PortletFieldsPermissionPersistence.class, BasePersistence.class})
public class PortletFieldsPermissionPersistenceImpl extends BasePersistenceImpl<PortletFieldsPermission> implements PortletFieldsPermissionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PortletFieldsPermissionUtil</code> to access the portlet fields permission
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PortletFieldsPermissionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPortletNameAndRoleName;
    private FinderPath _finderPathWithoutPaginationFindByPortletNameAndRoleName;
    private FinderPath _finderPathCountByPortletNameAndRoleName;


    /**
     * Returns all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    @Override
    public List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        return findByPortletNameAndRoleName(portletName, roleName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
    @Override
    public List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end)
    {
        return findByPortletNameAndRoleName(portletName, roleName, companyId, start, end, null);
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
    @Override
    public List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return findByPortletNameAndRoleName(portletName, roleName, companyId, start, end, orderByComparator, true);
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
    @Override
    public List<PortletFieldsPermission> findByPortletNameAndRoleName(String portletName, String roleName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache)
    {
        portletName = Objects.toString(portletName, "");
        roleName = Objects.toString(roleName, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPortletNameAndRoleName;
                finderArgs = new Object[]{portletName, roleName, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPortletNameAndRoleName;
            finderArgs = new Object[]{portletName, roleName, companyId, start, end, orderByComparator};
        }
        List<PortletFieldsPermission> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsPermission>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PortletFieldsPermission portletFieldsPermission : list)
                {
                    if (!portletName.equals(portletFieldsPermission.getPortletName()) || !roleName.equals(portletFieldsPermission.getRoleName())
                            || (companyId != portletFieldsPermission.getCompanyId()))
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_PORTLETFIELDSPERMISSION_WHERE);
            boolean bindPortletName = false;
            if (portletName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_3);
            }
            else
            {
                bindPortletName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_2);
            }
            boolean bindRoleName = false;
            if (roleName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_3);
            }
            else
            {
                bindRoleName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_2);
            }
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PortletFieldsPermissionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPortletName)
                {
                    queryPos.add(portletName);
                }
                if (bindRoleName)
                {
                    queryPos.add(roleName);
                }
                queryPos.add(companyId);
                list = (List<PortletFieldsPermission>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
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
    @Override
    public PortletFieldsPermission findByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator) throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = fetchByPortletNameAndRoleName_First(portletName, roleName, companyId, orderByComparator);
        if (portletFieldsPermission != null)
        {
            return portletFieldsPermission;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("portletName=");
        sb.append(portletName);
        sb.append(", roleName=");
        sb.append(roleName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsPermissionException(sb.toString());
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
    @Override
    public PortletFieldsPermission fetchByPortletNameAndRoleName_First(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        List<PortletFieldsPermission> list = findByPortletNameAndRoleName(portletName, roleName, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public PortletFieldsPermission findByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator) throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = fetchByPortletNameAndRoleName_Last(portletName, roleName, companyId, orderByComparator);
        if (portletFieldsPermission != null)
        {
            return portletFieldsPermission;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("portletName=");
        sb.append(portletName);
        sb.append(", roleName=");
        sb.append(roleName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsPermissionException(sb.toString());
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
    @Override
    public PortletFieldsPermission fetchByPortletNameAndRoleName_Last(String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        int count = countByPortletNameAndRoleName(portletName, roleName, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PortletFieldsPermission> list = findByPortletNameAndRoleName(portletName, roleName, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public PortletFieldsPermission[] findByPortletNameAndRoleName_PrevAndNext(long id, String portletName, String roleName, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator) throws NoSuchPortletFieldsPermissionException
    {
        portletName = Objects.toString(portletName, "");
        roleName = Objects.toString(roleName, "");
        PortletFieldsPermission portletFieldsPermission = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsPermission[] array = new PortletFieldsPermissionImpl[3];
            array[0] = getByPortletNameAndRoleName_PrevAndNext(session, portletFieldsPermission, portletName, roleName, companyId, orderByComparator,
                    true);
            array[1] = portletFieldsPermission;
            array[2] = getByPortletNameAndRoleName_PrevAndNext(session, portletFieldsPermission, portletName, roleName, companyId, orderByComparator,
                    false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected PortletFieldsPermission getByPortletNameAndRoleName_PrevAndNext(Session session, PortletFieldsPermission portletFieldsPermission,
            String portletName, String roleName, long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_PORTLETFIELDSPERMISSION_WHERE);
        boolean bindPortletName = false;
        if (portletName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_3);
        }
        else
        {
            bindPortletName = true;
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_2);
        }
        boolean bindRoleName = false;
        if (roleName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_3);
        }
        else
        {
            bindRoleName = true;
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_2);
        }
        sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(PortletFieldsPermissionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindPortletName)
        {
            queryPos.add(portletName);
        }
        if (bindRoleName)
        {
            queryPos.add(roleName);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(portletFieldsPermission))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PortletFieldsPermission> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the portlet fields permissions where portletName = &#63; and roleName =
     * &#63; and companyId = &#63; from the database.
     *
     * @param portletName the portlet name
     * @param roleName the role name
     * @param companyId the company ID
     */
    @Override
    public void removeByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        for (PortletFieldsPermission portletFieldsPermission : findByPortletNameAndRoleName(portletName, roleName, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(portletFieldsPermission);
        }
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
    @Override
    public int countByPortletNameAndRoleName(String portletName, String roleName, long companyId)
    {
        portletName = Objects.toString(portletName, "");
        roleName = Objects.toString(roleName, "");
        FinderPath finderPath = _finderPathCountByPortletNameAndRoleName;
        Object[] finderArgs = new Object[]{portletName, roleName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PORTLETFIELDSPERMISSION_WHERE);
            boolean bindPortletName = false;
            if (portletName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_3);
            }
            else
            {
                bindPortletName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_2);
            }
            boolean bindRoleName = false;
            if (roleName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_3);
            }
            else
            {
                bindRoleName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_2);
            }
            sb.append(_FINDER_COLUMN_PORTLETNAMEANDROLENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPortletName)
                {
                    queryPos.add(portletName);
                }
                if (bindRoleName)
                {
                    queryPos.add(roleName);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_2 = "portletFieldsPermission.portletName = ? AND ";
    private static final String _FINDER_COLUMN_PORTLETNAMEANDROLENAME_PORTLETNAME_3 = "(portletFieldsPermission.portletName IS NULL OR portletFieldsPermission.portletName = '') AND ";
    private static final String _FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_2 = "portletFieldsPermission.roleName = ? AND ";
    private static final String _FINDER_COLUMN_PORTLETNAMEANDROLENAME_ROLENAME_3 = "(portletFieldsPermission.roleName IS NULL OR portletFieldsPermission.roleName = '') AND ";
    private static final String _FINDER_COLUMN_PORTLETNAMEANDROLENAME_COMPANYID_2 = "portletFieldsPermission.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields permissions
     */
    @Override
    public List<PortletFieldsPermission> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
    @Override
    public List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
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
    @Override
    public List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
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
    @Override
    public List<PortletFieldsPermission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsPermission> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCompanyId;
                finderArgs = new Object[]{companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCompanyId;
            finderArgs = new Object[]{companyId, start, end, orderByComparator};
        }
        List<PortletFieldsPermission> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsPermission>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PortletFieldsPermission portletFieldsPermission : list)
                {
                    if (companyId != portletFieldsPermission.getCompanyId())
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(3 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(3);
            }
            sb.append(_SQL_SELECT_PORTLETFIELDSPERMISSION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PortletFieldsPermissionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PortletFieldsPermission>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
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
    @Override
    public PortletFieldsPermission findByCompanyId_First(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = fetchByCompanyId_First(companyId, orderByComparator);
        if (portletFieldsPermission != null)
        {
            return portletFieldsPermission;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsPermissionException(sb.toString());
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
    @Override
    public PortletFieldsPermission fetchByCompanyId_First(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        List<PortletFieldsPermission> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public PortletFieldsPermission findByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
            throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = fetchByCompanyId_Last(companyId, orderByComparator);
        if (portletFieldsPermission != null)
        {
            return portletFieldsPermission;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsPermissionException(sb.toString());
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
    @Override
    public PortletFieldsPermission fetchByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PortletFieldsPermission> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public PortletFieldsPermission[] findByCompanyId_PrevAndNext(long id, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator) throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsPermission[] array = new PortletFieldsPermissionImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, portletFieldsPermission, companyId, orderByComparator, true);
            array[1] = portletFieldsPermission;
            array[2] = getByCompanyId_PrevAndNext(session, portletFieldsPermission, companyId, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected PortletFieldsPermission getByCompanyId_PrevAndNext(Session session, PortletFieldsPermission portletFieldsPermission, long companyId,
            OrderByComparator<PortletFieldsPermission> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    4 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(3);
        }
        sb.append(_SQL_SELECT_PORTLETFIELDSPERMISSION_WHERE);
        sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(PortletFieldsPermissionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(portletFieldsPermission))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PortletFieldsPermission> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the portlet fields permissions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PortletFieldsPermission portletFieldsPermission : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(portletFieldsPermission);
        }
    }


    /**
     * Returns the number of portlet fields permissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields permissions
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PORTLETFIELDSPERMISSION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "portletFieldsPermission.companyId = ?";


    public PortletFieldsPermissionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("portletFieldId", "PortletFieldId");
        dbColumnNames.put("roleName", "RoleName");
        dbColumnNames.put("permission", "Permission");
        dbColumnNames.put("portletName", "PortletName");
        setDBColumnNames(dbColumnNames);
        setModelClass(PortletFieldsPermission.class);
        setModelImplClass(PortletFieldsPermissionImpl.class);
        setModelPKClass(long.class);
        setTable(PortletFieldsPermissionTable.INSTANCE);
    }


    /**
     * Caches the portlet fields permission in the entity cache if it is enabled.
     *
     * @param portletFieldsPermission the portlet fields permission
     */
    @Override
    public void cacheResult(PortletFieldsPermission portletFieldsPermission)
    {
        entityCache.putResult(PortletFieldsPermissionImpl.class, portletFieldsPermission.getPrimaryKey(), portletFieldsPermission);
    }


    /**
     * Caches the portlet fields permissions in the entity cache if it is enabled.
     *
     * @param portletFieldsPermissions the portlet fields permissions
     */
    @Override
    public void cacheResult(List<PortletFieldsPermission> portletFieldsPermissions)
    {
        for (PortletFieldsPermission portletFieldsPermission : portletFieldsPermissions)
        {
            if (entityCache.getResult(PortletFieldsPermissionImpl.class, portletFieldsPermission.getPrimaryKey()) == null)
            {
                cacheResult(portletFieldsPermission);
            }
        }
    }


    /**
     * Clears the cache for all portlet fields permissions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PortletFieldsPermissionImpl.class);
        finderCache.clearCache(PortletFieldsPermissionImpl.class);
    }


    /**
     * Clears the cache for the portlet fields permission.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PortletFieldsPermission portletFieldsPermission)
    {
        entityCache.removeResult(PortletFieldsPermissionImpl.class, portletFieldsPermission);
    }


    @Override
    public void clearCache(List<PortletFieldsPermission> portletFieldsPermissions)
    {
        for (PortletFieldsPermission portletFieldsPermission : portletFieldsPermissions)
        {
            entityCache.removeResult(PortletFieldsPermissionImpl.class, portletFieldsPermission);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PortletFieldsPermissionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PortletFieldsPermissionImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new portlet fields permission with the primary key. Does not add the
     * portlet fields permission to the database.
     *
     * @param id the primary key for the new portlet fields permission
     * @return the new portlet fields permission
     */
    @Override
    public PortletFieldsPermission create(long id)
    {
        PortletFieldsPermission portletFieldsPermission = new PortletFieldsPermissionImpl();
        portletFieldsPermission.setNew(true);
        portletFieldsPermission.setPrimaryKey(id);
        portletFieldsPermission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return portletFieldsPermission;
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
    @Override
    public PortletFieldsPermission remove(long id) throws NoSuchPortletFieldsPermissionException
    {
        return remove((Serializable) id);
    }


    /**
     * Removes the portlet fields permission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the portlet fields permission
     * @return the portlet fields permission that was removed
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    @Override
    public PortletFieldsPermission remove(Serializable primaryKey) throws NoSuchPortletFieldsPermissionException
    {
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsPermission portletFieldsPermission = (PortletFieldsPermission) session.get(PortletFieldsPermissionImpl.class, primaryKey);
            if (portletFieldsPermission == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPortletFieldsPermissionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(portletFieldsPermission);
        }
        catch (NoSuchPortletFieldsPermissionException noSuchEntityException)
        {
            throw noSuchEntityException;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    @Override
    protected PortletFieldsPermission removeImpl(PortletFieldsPermission portletFieldsPermission)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(portletFieldsPermission))
            {
                portletFieldsPermission = (PortletFieldsPermission) session.get(PortletFieldsPermissionImpl.class,
                        portletFieldsPermission.getPrimaryKeyObj());
            }
            if (portletFieldsPermission != null)
            {
                session.delete(portletFieldsPermission);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        if (portletFieldsPermission != null)
        {
            clearCache(portletFieldsPermission);
        }
        return portletFieldsPermission;
    }


    @Override
    public PortletFieldsPermission updateImpl(PortletFieldsPermission portletFieldsPermission)
    {
        boolean isNew = portletFieldsPermission.isNew();
        if (!(portletFieldsPermission instanceof PortletFieldsPermissionModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(portletFieldsPermission.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(portletFieldsPermission);
                throw new IllegalArgumentException("Implement ModelWrapper in portletFieldsPermission proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PortletFieldsPermission implementation " + portletFieldsPermission.getClass());
        }
        PortletFieldsPermissionModelImpl portletFieldsPermissionModelImpl = (PortletFieldsPermissionModelImpl) portletFieldsPermission;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(portletFieldsPermission);
            }
            else
            {
                portletFieldsPermission = (PortletFieldsPermission) session.merge(portletFieldsPermission);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        entityCache.putResult(PortletFieldsPermissionImpl.class, portletFieldsPermissionModelImpl, false, true);
        if (isNew)
        {
            portletFieldsPermission.setNew(false);
        }
        portletFieldsPermission.resetOriginalValues();
        return portletFieldsPermission;
    }


    /**
     * Returns the portlet fields permission with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the portlet fields permission
     * @return the portlet fields permission
     * @throws NoSuchPortletFieldsPermissionException if a portlet fields permission with
     *             the primary key could not be found
     */
    @Override
    public PortletFieldsPermission findByPrimaryKey(Serializable primaryKey) throws NoSuchPortletFieldsPermissionException
    {
        PortletFieldsPermission portletFieldsPermission = fetchByPrimaryKey(primaryKey);
        if (portletFieldsPermission == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPortletFieldsPermissionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return portletFieldsPermission;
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
    @Override
    public PortletFieldsPermission findByPrimaryKey(long id) throws NoSuchPortletFieldsPermissionException
    {
        return findByPrimaryKey((Serializable) id);
    }


    /**
     * Returns the portlet fields permission with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields permission
     * @return the portlet fields permission, or <code>null</code> if a portlet fields
     *         permission with the primary key could not be found
     */
    @Override
    public PortletFieldsPermission fetchByPrimaryKey(long id)
    {
        return fetchByPrimaryKey((Serializable) id);
    }


    /**
     * Returns all the portlet fields permissions.
     *
     * @return the portlet fields permissions
     */
    @Override
    public List<PortletFieldsPermission> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
    @Override
    public List<PortletFieldsPermission> findAll(int start, int end)
    {
        return findAll(start, end, null);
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
    @Override
    public List<PortletFieldsPermission> findAll(int start, int end, OrderByComparator<PortletFieldsPermission> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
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
    @Override
    public List<PortletFieldsPermission> findAll(int start, int end, OrderByComparator<PortletFieldsPermission> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindAll;
                finderArgs = FINDER_ARGS_EMPTY;
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindAll;
            finderArgs = new Object[]{start, end, orderByComparator};
        }
        List<PortletFieldsPermission> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsPermission>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PORTLETFIELDSPERMISSION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PORTLETFIELDSPERMISSION;
                sql = sql.concat(PortletFieldsPermissionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PortletFieldsPermission>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Removes all the portlet fields permissions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PortletFieldsPermission portletFieldsPermission : findAll())
        {
            remove(portletFieldsPermission);
        }
    }


    /**
     * Returns the number of portlet fields permissions.
     *
     * @return the number of portlet fields permissions
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_PORTLETFIELDSPERMISSION);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }


    @Override
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "id";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PORTLETFIELDSPERMISSION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PortletFieldsPermissionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the portlet fields permission persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PortletFieldsPermissionModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPortletNameAndRoleName = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPortletNameAndRoleName", new String[]{String.class.getName(), String.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PortletName", "RoleName", "companyId"}, true);
        _finderPathWithoutPaginationFindByPortletNameAndRoleName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByPortletNameAndRoleName", new String[]{String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"PortletName", "RoleName", "companyId"}, true);
        _finderPathCountByPortletNameAndRoleName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPortletNameAndRoleName",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"PortletName", "RoleName", "companyId"}, false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(PortletFieldsPermissionImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_PORTLETFIELDSPERMISSION = "SELECT portletFieldsPermission FROM PortletFieldsPermission portletFieldsPermission";
    private static final String _SQL_SELECT_PORTLETFIELDSPERMISSION_WHERE = "SELECT portletFieldsPermission FROM PortletFieldsPermission portletFieldsPermission WHERE ";
    private static final String _SQL_COUNT_PORTLETFIELDSPERMISSION = "SELECT COUNT(portletFieldsPermission) FROM PortletFieldsPermission portletFieldsPermission";
    private static final String _SQL_COUNT_PORTLETFIELDSPERMISSION_WHERE = "SELECT COUNT(portletFieldsPermission) FROM PortletFieldsPermission portletFieldsPermission WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "portletFieldsPermission.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PortletFieldsPermission exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PortletFieldsPermission exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PortletFieldsPermissionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"portletFieldId", "roleName", "permission", "portletName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PortletFieldsPermissionModelArgumentsResolver implements ArgumentsResolver
    {

        @Override
        public Object[] getArguments(FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn, boolean original)
        {
            String[] columnNames = finderPath.getColumnNames();
            if ((columnNames == null) || (columnNames.length == 0))
            {
                if (baseModel.isNew())
                {
                    return FINDER_ARGS_EMPTY;
                }
                return null;
            }
            PortletFieldsPermissionModelImpl portletFieldsPermissionModelImpl = (PortletFieldsPermissionModelImpl) baseModel;
            long columnBitmask = portletFieldsPermissionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(portletFieldsPermissionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= portletFieldsPermissionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(portletFieldsPermissionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PortletFieldsPermissionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PortletFieldsPermissionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PortletFieldsPermissionModelImpl portletFieldsPermissionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = portletFieldsPermissionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = portletFieldsPermissionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}