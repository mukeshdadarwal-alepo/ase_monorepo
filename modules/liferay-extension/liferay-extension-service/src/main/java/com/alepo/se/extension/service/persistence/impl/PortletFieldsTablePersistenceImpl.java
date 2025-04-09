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

import com.alepo.se.extension.exception.NoSuchPortletFieldsTableException;
import com.alepo.se.extension.model.PortletFieldsTable;
import com.alepo.se.extension.model.PortletFieldsTableTable;
import com.alepo.se.extension.model.impl.PortletFieldsTableImpl;
import com.alepo.se.extension.model.impl.PortletFieldsTableModelImpl;
import com.alepo.se.extension.service.persistence.PortletFieldsTablePersistence;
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
 * The persistence implementation for the portlet fields table service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PortletFieldsTablePersistence.class, BasePersistence.class})
public class PortletFieldsTablePersistenceImpl extends BasePersistenceImpl<PortletFieldsTable> implements PortletFieldsTablePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PortletFieldsTableUtil</code> to access the portlet fields table persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PortletFieldsTableImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPortletName;
    private FinderPath _finderPathWithoutPaginationFindByPortletName;
    private FinderPath _finderPathCountByPortletName;


    /**
     * Returns all the portlet fields tables where portletName = &#63; and companyId =
     * &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByPortletName(String portletName, long companyId)
    {
        return findByPortletName(portletName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the portlet fields tables where portletName = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end)
    {
        return findByPortletName(portletName, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the portlet fields tables where portletName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return findByPortletName(portletName, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the portlet fields tables where portletName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache)
    {
        portletName = Objects.toString(portletName, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPortletName;
                finderArgs = new Object[]{portletName, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPortletName;
            finderArgs = new Object[]{portletName, companyId, start, end, orderByComparator};
        }
        List<PortletFieldsTable> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsTable>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PortletFieldsTable portletFieldsTable : list)
                {
                    if (!portletName.equals(portletFieldsTable.getPortletName()) || (companyId != portletFieldsTable.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_PORTLETFIELDSTABLE_WHERE);
            boolean bindPortletName = false;
            if (portletName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_3);
            }
            else
            {
                bindPortletName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_2);
            }
            sb.append(_FINDER_COLUMN_PORTLETNAME_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PortletFieldsTableModelImpl.ORDER_BY_JPQL);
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
                queryPos.add(companyId);
                list = (List<PortletFieldsTable>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    @Override
    public PortletFieldsTable findByPortletName_First(String portletName, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = fetchByPortletName_First(portletName, companyId, orderByComparator);
        if (portletFieldsTable != null)
        {
            return portletFieldsTable;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("portletName=");
        sb.append(portletName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsTableException(sb.toString());
    }


    /**
     * Returns the first portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    @Override
    public PortletFieldsTable fetchByPortletName_First(String portletName, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        List<PortletFieldsTable> list = findByPortletName(portletName, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    @Override
    public PortletFieldsTable findByPortletName_Last(String portletName, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = fetchByPortletName_Last(portletName, companyId, orderByComparator);
        if (portletFieldsTable != null)
        {
            return portletFieldsTable;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("portletName=");
        sb.append(portletName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsTableException(sb.toString());
    }


    /**
     * Returns the last portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    @Override
    public PortletFieldsTable fetchByPortletName_Last(String portletName, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        int count = countByPortletName(portletName, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PortletFieldsTable> list = findByPortletName(portletName, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the portlet fields tables before and after the current portlet fields table
     * in the ordered set where portletName = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields table
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable[] findByPortletName_PrevAndNext(long id, String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException
    {
        portletName = Objects.toString(portletName, "");
        PortletFieldsTable portletFieldsTable = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsTable[] array = new PortletFieldsTableImpl[3];
            array[0] = getByPortletName_PrevAndNext(session, portletFieldsTable, portletName, companyId, orderByComparator, true);
            array[1] = portletFieldsTable;
            array[2] = getByPortletName_PrevAndNext(session, portletFieldsTable, portletName, companyId, orderByComparator, false);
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


    protected PortletFieldsTable getByPortletName_PrevAndNext(Session session, PortletFieldsTable portletFieldsTable, String portletName,
            long companyId, OrderByComparator<PortletFieldsTable> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_PORTLETFIELDSTABLE_WHERE);
        boolean bindPortletName = false;
        if (portletName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_3);
        }
        else
        {
            bindPortletName = true;
            sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_2);
        }
        sb.append(_FINDER_COLUMN_PORTLETNAME_COMPANYID_2);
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
            sb.append(PortletFieldsTableModelImpl.ORDER_BY_JPQL);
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
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(portletFieldsTable))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PortletFieldsTable> list = query.list();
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
     * Removes all the portlet fields tables where portletName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     */
    @Override
    public void removeByPortletName(String portletName, long companyId)
    {
        for (PortletFieldsTable portletFieldsTable : findByPortletName(portletName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(portletFieldsTable);
        }
    }


    /**
     * Returns the number of portlet fields tables where portletName = &#63; and companyId
     * = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
     */
    @Override
    public int countByPortletName(String portletName, long companyId)
    {
        portletName = Objects.toString(portletName, "");
        FinderPath finderPath = _finderPathCountByPortletName;
        Object[] finderArgs = new Object[]{portletName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PORTLETFIELDSTABLE_WHERE);
            boolean bindPortletName = false;
            if (portletName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_3);
            }
            else
            {
                bindPortletName = true;
                sb.append(_FINDER_COLUMN_PORTLETNAME_PORTLETNAME_2);
            }
            sb.append(_FINDER_COLUMN_PORTLETNAME_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_PORTLETNAME_PORTLETNAME_2 = "portletFieldsTable.portletName = ? AND ";
    private static final String _FINDER_COLUMN_PORTLETNAME_PORTLETNAME_3 = "(portletFieldsTable.portletName IS NULL OR portletFieldsTable.portletName = '') AND ";
    private static final String _FINDER_COLUMN_PORTLETNAME_COMPANYID_2 = "portletFieldsTable.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator,
            boolean useFinderCache)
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
        List<PortletFieldsTable> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsTable>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PortletFieldsTable portletFieldsTable : list)
                {
                    if (companyId != portletFieldsTable.getCompanyId())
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
            sb.append(_SQL_SELECT_PORTLETFIELDSTABLE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PortletFieldsTableModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PortletFieldsTable>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    @Override
    public PortletFieldsTable findByCompanyId_First(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = fetchByCompanyId_First(companyId, orderByComparator);
        if (portletFieldsTable != null)
        {
            return portletFieldsTable;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsTableException(sb.toString());
    }


    /**
     * Returns the first portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    @Override
    public PortletFieldsTable fetchByCompanyId_First(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        List<PortletFieldsTable> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    @Override
    public PortletFieldsTable findByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = fetchByCompanyId_Last(companyId, orderByComparator);
        if (portletFieldsTable != null)
        {
            return portletFieldsTable;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPortletFieldsTableException(sb.toString());
    }


    /**
     * Returns the last portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    @Override
    public PortletFieldsTable fetchByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PortletFieldsTable> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the portlet fields tables before and after the current portlet fields table
     * in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields table
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable[] findByCompanyId_PrevAndNext(long id, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsTable[] array = new PortletFieldsTableImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, portletFieldsTable, companyId, orderByComparator, true);
            array[1] = portletFieldsTable;
            array[2] = getByCompanyId_PrevAndNext(session, portletFieldsTable, companyId, orderByComparator, false);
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


    protected PortletFieldsTable getByCompanyId_PrevAndNext(Session session, PortletFieldsTable portletFieldsTable, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PORTLETFIELDSTABLE_WHERE);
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
            sb.append(PortletFieldsTableModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(portletFieldsTable))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PortletFieldsTable> list = query.list();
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
     * Removes all the portlet fields tables where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PortletFieldsTable portletFieldsTable : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(portletFieldsTable);
        }
    }


    /**
     * Returns the number of portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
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
            sb.append(_SQL_COUNT_PORTLETFIELDSTABLE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "portletFieldsTable.companyId = ?";


    public PortletFieldsTablePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("portletName", "PortletName");
        dbColumnNames.put("controllName", "ControllName");
        dbColumnNames.put("controllType", "ControllType");
        dbColumnNames.put("controllKey", "ControllKey");
        dbColumnNames.put("mandatory", "Mandatory");
        dbColumnNames.put("systemMandatory", "SystemMandatory");
        dbColumnNames.put("hidden", "Hidden");
        dbColumnNames.put("deployedOn", "DeployedOn");
        setDBColumnNames(dbColumnNames);
        setModelClass(PortletFieldsTable.class);
        setModelImplClass(PortletFieldsTableImpl.class);
        setModelPKClass(long.class);
        setTable(PortletFieldsTableTable.INSTANCE);
    }


    /**
     * Caches the portlet fields table in the entity cache if it is enabled.
     *
     * @param portletFieldsTable the portlet fields table
     */
    @Override
    public void cacheResult(PortletFieldsTable portletFieldsTable)
    {
        entityCache.putResult(PortletFieldsTableImpl.class, portletFieldsTable.getPrimaryKey(), portletFieldsTable);
    }


    /**
     * Caches the portlet fields tables in the entity cache if it is enabled.
     *
     * @param portletFieldsTables the portlet fields tables
     */
    @Override
    public void cacheResult(List<PortletFieldsTable> portletFieldsTables)
    {
        for (PortletFieldsTable portletFieldsTable : portletFieldsTables)
        {
            if (entityCache.getResult(PortletFieldsTableImpl.class, portletFieldsTable.getPrimaryKey()) == null)
            {
                cacheResult(portletFieldsTable);
            }
        }
    }


    /**
     * Clears the cache for all portlet fields tables.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PortletFieldsTableImpl.class);
        finderCache.clearCache(PortletFieldsTableImpl.class);
    }


    /**
     * Clears the cache for the portlet fields table.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PortletFieldsTable portletFieldsTable)
    {
        entityCache.removeResult(PortletFieldsTableImpl.class, portletFieldsTable);
    }


    @Override
    public void clearCache(List<PortletFieldsTable> portletFieldsTables)
    {
        for (PortletFieldsTable portletFieldsTable : portletFieldsTables)
        {
            entityCache.removeResult(PortletFieldsTableImpl.class, portletFieldsTable);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PortletFieldsTableImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PortletFieldsTableImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new portlet fields table with the primary key. Does not add the portlet
     * fields table to the database.
     *
     * @param id the primary key for the new portlet fields table
     * @return the new portlet fields table
     */
    @Override
    public PortletFieldsTable create(long id)
    {
        PortletFieldsTable portletFieldsTable = new PortletFieldsTableImpl();
        portletFieldsTable.setNew(true);
        portletFieldsTable.setPrimaryKey(id);
        portletFieldsTable.setCompanyId(CompanyThreadLocal.getCompanyId());
        return portletFieldsTable;
    }


    /**
     * Removes the portlet fields table with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table that was removed
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable remove(long id) throws NoSuchPortletFieldsTableException
    {
        return remove((Serializable) id);
    }


    /**
     * Removes the portlet fields table with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the portlet fields table
     * @return the portlet fields table that was removed
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable remove(Serializable primaryKey) throws NoSuchPortletFieldsTableException
    {
        Session session = null;
        try
        {
            session = openSession();
            PortletFieldsTable portletFieldsTable = (PortletFieldsTable) session.get(PortletFieldsTableImpl.class, primaryKey);
            if (portletFieldsTable == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPortletFieldsTableException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(portletFieldsTable);
        }
        catch (NoSuchPortletFieldsTableException noSuchEntityException)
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
    protected PortletFieldsTable removeImpl(PortletFieldsTable portletFieldsTable)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(portletFieldsTable))
            {
                portletFieldsTable = (PortletFieldsTable) session.get(PortletFieldsTableImpl.class, portletFieldsTable.getPrimaryKeyObj());
            }
            if (portletFieldsTable != null)
            {
                session.delete(portletFieldsTable);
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
        if (portletFieldsTable != null)
        {
            clearCache(portletFieldsTable);
        }
        return portletFieldsTable;
    }


    @Override
    public PortletFieldsTable updateImpl(PortletFieldsTable portletFieldsTable)
    {
        boolean isNew = portletFieldsTable.isNew();
        if (!(portletFieldsTable instanceof PortletFieldsTableModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(portletFieldsTable.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(portletFieldsTable);
                throw new IllegalArgumentException("Implement ModelWrapper in portletFieldsTable proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PortletFieldsTable implementation " + portletFieldsTable.getClass());
        }
        PortletFieldsTableModelImpl portletFieldsTableModelImpl = (PortletFieldsTableModelImpl) portletFieldsTable;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(portletFieldsTable);
            }
            else
            {
                portletFieldsTable = (PortletFieldsTable) session.merge(portletFieldsTable);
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
        entityCache.putResult(PortletFieldsTableImpl.class, portletFieldsTableModelImpl, false, true);
        if (isNew)
        {
            portletFieldsTable.setNew(false);
        }
        portletFieldsTable.resetOriginalValues();
        return portletFieldsTable;
    }


    /**
     * Returns the portlet fields table with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the portlet fields table
     * @return the portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable findByPrimaryKey(Serializable primaryKey) throws NoSuchPortletFieldsTableException
    {
        PortletFieldsTable portletFieldsTable = fetchByPrimaryKey(primaryKey);
        if (portletFieldsTable == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPortletFieldsTableException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return portletFieldsTable;
    }


    /**
     * Returns the portlet fields table with the primary key or throws a
     * <code>NoSuchPortletFieldsTableException</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    @Override
    public PortletFieldsTable findByPrimaryKey(long id) throws NoSuchPortletFieldsTableException
    {
        return findByPrimaryKey((Serializable) id);
    }


    /**
     * Returns the portlet fields table with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table, or <code>null</code> if a portlet fields table
     *         with the primary key could not be found
     */
    @Override
    public PortletFieldsTable fetchByPrimaryKey(long id)
    {
        return fetchByPrimaryKey((Serializable) id);
    }


    /**
     * Returns all the portlet fields tables.
     *
     * @return the portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findAll(int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of portlet fields tables
     */
    @Override
    public List<PortletFieldsTable> findAll(int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache)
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
        List<PortletFieldsTable> list = null;
        if (useFinderCache)
        {
            list = (List<PortletFieldsTable>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PORTLETFIELDSTABLE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PORTLETFIELDSTABLE;
                sql = sql.concat(PortletFieldsTableModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PortletFieldsTable>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the portlet fields tables from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PortletFieldsTable portletFieldsTable : findAll())
        {
            remove(portletFieldsTable);
        }
    }


    /**
     * Returns the number of portlet fields tables.
     *
     * @return the number of portlet fields tables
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
                Query query = session.createQuery(_SQL_COUNT_PORTLETFIELDSTABLE);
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
        return _SQL_SELECT_PORTLETFIELDSTABLE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PortletFieldsTableModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the portlet fields table persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PortletFieldsTableModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPortletName = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPortletName", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PortletName", "companyId"}, true);
        _finderPathWithoutPaginationFindByPortletName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPortletName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"PortletName", "companyId"}, true);
        _finderPathCountByPortletName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPortletName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"PortletName", "companyId"}, false);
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
        entityCache.removeCache(PortletFieldsTableImpl.class.getName());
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
    private static final String _SQL_SELECT_PORTLETFIELDSTABLE = "SELECT portletFieldsTable FROM PortletFieldsTable portletFieldsTable";
    private static final String _SQL_SELECT_PORTLETFIELDSTABLE_WHERE = "SELECT portletFieldsTable FROM PortletFieldsTable portletFieldsTable WHERE ";
    private static final String _SQL_COUNT_PORTLETFIELDSTABLE = "SELECT COUNT(portletFieldsTable) FROM PortletFieldsTable portletFieldsTable";
    private static final String _SQL_COUNT_PORTLETFIELDSTABLE_WHERE = "SELECT COUNT(portletFieldsTable) FROM PortletFieldsTable portletFieldsTable WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "portletFieldsTable.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PortletFieldsTable exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PortletFieldsTable exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PortletFieldsTablePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"portletName", "controllName", "controllType", "controllKey", "mandatory", "systemMandatory", "hidden", "deployedOn"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PortletFieldsTableModelArgumentsResolver implements ArgumentsResolver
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
            PortletFieldsTableModelImpl portletFieldsTableModelImpl = (PortletFieldsTableModelImpl) baseModel;
            long columnBitmask = portletFieldsTableModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(portletFieldsTableModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= portletFieldsTableModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(portletFieldsTableModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PortletFieldsTableImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PortletFieldsTableTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PortletFieldsTableModelImpl portletFieldsTableModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = portletFieldsTableModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = portletFieldsTableModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}