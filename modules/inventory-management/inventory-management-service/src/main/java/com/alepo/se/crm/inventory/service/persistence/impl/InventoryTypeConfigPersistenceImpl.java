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
package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeConfigException;
import com.alepo.se.crm.inventory.model.InventoryTypeConfig;
import com.alepo.se.crm.inventory.model.InventoryTypeConfigTable;
import com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigImpl;
import com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl;
import com.alepo.se.crm.inventory.service.persistence.InventoryTypeConfigPersistence;
import com.alepo.se.crm.inventory.service.persistence.impl.constants.FOOPersistenceConstants;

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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
 * The persistence implementation for the inventory type config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InventoryTypeConfigPersistence.class, BasePersistence.class})
public class InventoryTypeConfigPersistenceImpl extends BasePersistenceImpl<InventoryTypeConfig> implements InventoryTypeConfigPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InventoryTypeConfigUtil</code> to access the inventory type config
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InventoryTypeConfigImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByinventoryTypeIndex;
    private FinderPath _finderPathCountByinventoryTypeIndex;


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchInventoryTypeConfigException</code> if it could not
     * be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    @Override
    public InventoryTypeConfig findByinventoryTypeIndex(long inventoryTypeIndex, long companyId) throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = fetchByinventoryTypeIndex(inventoryTypeIndex, companyId);
        if (inventoryTypeConfig == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryTypeConfigException(sb.toString());
        }
        return inventoryTypeConfig;
    }


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    @Override
    public InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex, long companyId)
    {
        return fetchByinventoryTypeIndex(inventoryTypeIndex, companyId, true);
    }


    /**
     * Returns the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    @Override
    public InventoryTypeConfig fetchByinventoryTypeIndex(long inventoryTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{inventoryTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByinventoryTypeIndex, finderArgs);
        }
        if (result instanceof InventoryTypeConfig)
        {
            InventoryTypeConfig inventoryTypeConfig = (InventoryTypeConfig) result;
            if ((inventoryTypeIndex != inventoryTypeConfig.getInventoryTypeIndex()) || (companyId != inventoryTypeConfig.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYTYPECONFIG_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                queryPos.add(companyId);
                List<InventoryTypeConfig> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByinventoryTypeIndex, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{inventoryTypeIndex, companyId};
                            }
                            _log.warn("InventoryTypeConfigPersistenceImpl.fetchByinventoryTypeIndex(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryTypeConfig inventoryTypeConfig = list.get(0);
                    result = inventoryTypeConfig;
                    cacheResult(inventoryTypeConfig);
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
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (InventoryTypeConfig) result;
        }
    }


    /**
     * Removes the inventory type config where inventoryTypeIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory type config that was removed
     */
    @Override
    public InventoryTypeConfig removeByinventoryTypeIndex(long inventoryTypeIndex, long companyId) throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = findByinventoryTypeIndex(inventoryTypeIndex, companyId);
        return remove(inventoryTypeConfig);
    }


    /**
     * Returns the number of inventory type configs where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory type configs
     */
    @Override
    public int countByinventoryTypeIndex(long inventoryTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByinventoryTypeIndex;
        Object[] finderArgs = new Object[]{inventoryTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYTYPECONFIG_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_INVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2 = "inventoryTypeConfig.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEINDEX_COMPANYID_2 = "inventoryTypeConfig.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the inventory type configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of matching inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory type configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator,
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
        List<InventoryTypeConfig> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryTypeConfig>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryTypeConfig inventoryTypeConfig : list)
                {
                    if (companyId != inventoryTypeConfig.getCompanyId())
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
            sb.append(_SQL_SELECT_INVENTORYTYPECONFIG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InventoryTypeConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    @Override
    public InventoryTypeConfig findByCompanyId_First(long companyId, OrderByComparator<InventoryTypeConfig> orderByComparator)
            throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = fetchByCompanyId_First(companyId, orderByComparator);
        if (inventoryTypeConfig != null)
        {
            return inventoryTypeConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeConfigException(sb.toString());
    }


    /**
     * Returns the first inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type config, or <code>null</code> if a
     *         matching inventory type config could not be found
     */
    @Override
    public InventoryTypeConfig fetchByCompanyId_First(long companyId, OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        List<InventoryTypeConfig> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type config
     * @throws NoSuchInventoryTypeConfigException if a matching inventory type config
     *             could not be found
     */
    @Override
    public InventoryTypeConfig findByCompanyId_Last(long companyId, OrderByComparator<InventoryTypeConfig> orderByComparator)
            throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = fetchByCompanyId_Last(companyId, orderByComparator);
        if (inventoryTypeConfig != null)
        {
            return inventoryTypeConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeConfigException(sb.toString());
    }


    /**
     * Returns the last inventory type config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type config, or <code>null</code> if a matching
     *         inventory type config could not be found
     */
    @Override
    public InventoryTypeConfig fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryTypeConfig> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory type configs before and after the current inventory type
     * config in the ordered set where companyId = &#63;.
     *
     * @param configIndex the primary key of the current inventory type config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    @Override
    public InventoryTypeConfig[] findByCompanyId_PrevAndNext(long configIndex, long companyId,
            OrderByComparator<InventoryTypeConfig> orderByComparator) throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = findByPrimaryKey(configIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryTypeConfig[] array = new InventoryTypeConfigImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, inventoryTypeConfig, companyId, orderByComparator, true);
            array[1] = inventoryTypeConfig;
            array[2] = getByCompanyId_PrevAndNext(session, inventoryTypeConfig, companyId, orderByComparator, false);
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


    protected InventoryTypeConfig getByCompanyId_PrevAndNext(Session session, InventoryTypeConfig inventoryTypeConfig, long companyId,
            OrderByComparator<InventoryTypeConfig> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYTYPECONFIG_WHERE);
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
            sb.append(InventoryTypeConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryTypeConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryTypeConfig> list = query.list();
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
     * Removes all the inventory type configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InventoryTypeConfig inventoryTypeConfig : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryTypeConfig);
        }
    }


    /**
     * Returns the number of inventory type configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory type configs
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_INVENTORYTYPECONFIG_WHERE);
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
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "inventoryTypeConfig.companyId = ?";


    public InventoryTypeConfigPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(InventoryTypeConfig.class);
        setModelImplClass(InventoryTypeConfigImpl.class);
        setModelPKClass(long.class);
        setTable(InventoryTypeConfigTable.INSTANCE);
    }


    /**
     * Caches the inventory type config in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfig the inventory type config
     */
    @Override
    public void cacheResult(InventoryTypeConfig inventoryTypeConfig)
    {
        dummyEntityCache.putResult(InventoryTypeConfigImpl.class, inventoryTypeConfig.getPrimaryKey(), inventoryTypeConfig);
        dummyFinderCache.putResult(_finderPathFetchByinventoryTypeIndex,
                new Object[]{inventoryTypeConfig.getInventoryTypeIndex(), inventoryTypeConfig.getCompanyId()}, inventoryTypeConfig);
    }


    /**
     * Caches the inventory type configs in the entity cache if it is enabled.
     *
     * @param inventoryTypeConfigs the inventory type configs
     */
    @Override
    public void cacheResult(List<InventoryTypeConfig> inventoryTypeConfigs)
    {
        for (InventoryTypeConfig inventoryTypeConfig : inventoryTypeConfigs)
        {
            if (dummyEntityCache.getResult(InventoryTypeConfigImpl.class, inventoryTypeConfig.getPrimaryKey()) == null)
            {
                cacheResult(inventoryTypeConfig);
            }
        }
    }


    /**
     * Clears the cache for all inventory type configs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InventoryTypeConfigImpl.class);
        dummyFinderCache.clearCache(InventoryTypeConfigImpl.class);
    }


    /**
     * Clears the cache for the inventory type config.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InventoryTypeConfig inventoryTypeConfig)
    {
        dummyEntityCache.removeResult(InventoryTypeConfigImpl.class, inventoryTypeConfig);
    }


    @Override
    public void clearCache(List<InventoryTypeConfig> inventoryTypeConfigs)
    {
        for (InventoryTypeConfig inventoryTypeConfig : inventoryTypeConfigs)
        {
            dummyEntityCache.removeResult(InventoryTypeConfigImpl.class, inventoryTypeConfig);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InventoryTypeConfigImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InventoryTypeConfigImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(InventoryTypeConfigModelImpl inventoryTypeConfigModelImpl)
    {
        Object[] args = new Object[]{inventoryTypeConfigModelImpl.getInventoryTypeIndex(), inventoryTypeConfigModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByinventoryTypeIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByinventoryTypeIndex, args, inventoryTypeConfigModelImpl);
    }


    /**
     * Creates a new inventory type config with the primary key. Does not add the
     * inventory type config to the database.
     *
     * @param configIndex the primary key for the new inventory type config
     * @return the new inventory type config
     */
    @Override
    public InventoryTypeConfig create(long configIndex)
    {
        InventoryTypeConfig inventoryTypeConfig = new InventoryTypeConfigImpl();
        inventoryTypeConfig.setNew(true);
        inventoryTypeConfig.setPrimaryKey(configIndex);
        inventoryTypeConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryTypeConfig;
    }


    /**
     * Removes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    @Override
    public InventoryTypeConfig remove(long configIndex) throws NoSuchInventoryTypeConfigException
    {
        return remove((Serializable) configIndex);
    }


    /**
     * Removes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    @Override
    public InventoryTypeConfig remove(Serializable primaryKey) throws NoSuchInventoryTypeConfigException
    {
        Session session = null;
        try
        {
            session = openSession();
            InventoryTypeConfig inventoryTypeConfig = (InventoryTypeConfig) session.get(InventoryTypeConfigImpl.class, primaryKey);
            if (inventoryTypeConfig == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInventoryTypeConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(inventoryTypeConfig);
        }
        catch (NoSuchInventoryTypeConfigException noSuchEntityException)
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
    protected InventoryTypeConfig removeImpl(InventoryTypeConfig inventoryTypeConfig)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(inventoryTypeConfig))
            {
                inventoryTypeConfig = (InventoryTypeConfig) session.get(InventoryTypeConfigImpl.class, inventoryTypeConfig.getPrimaryKeyObj());
            }
            if (inventoryTypeConfig != null)
            {
                session.delete(inventoryTypeConfig);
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
        if (inventoryTypeConfig != null)
        {
            clearCache(inventoryTypeConfig);
        }
        return inventoryTypeConfig;
    }


    @Override
    public InventoryTypeConfig updateImpl(InventoryTypeConfig inventoryTypeConfig)
    {
        boolean isNew = inventoryTypeConfig.isNew();
        if (!(inventoryTypeConfig instanceof InventoryTypeConfigModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(inventoryTypeConfig.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(inventoryTypeConfig);
                throw new IllegalArgumentException("Implement ModelWrapper in inventoryTypeConfig proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom InventoryTypeConfig implementation " + inventoryTypeConfig.getClass());
        }
        InventoryTypeConfigModelImpl inventoryTypeConfigModelImpl = (InventoryTypeConfigModelImpl) inventoryTypeConfig;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(inventoryTypeConfig);
            }
            else
            {
                inventoryTypeConfig = (InventoryTypeConfig) session.merge(inventoryTypeConfig);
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
        dummyEntityCache.putResult(InventoryTypeConfigImpl.class, inventoryTypeConfigModelImpl, false, true);
        cacheUniqueFindersCache(inventoryTypeConfigModelImpl);
        if (isNew)
        {
            inventoryTypeConfig.setNew(false);
        }
        inventoryTypeConfig.resetOriginalValues();
        return inventoryTypeConfig;
    }


    /**
     * Returns the inventory type config with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the inventory type config
     * @return the inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    @Override
    public InventoryTypeConfig findByPrimaryKey(Serializable primaryKey) throws NoSuchInventoryTypeConfigException
    {
        InventoryTypeConfig inventoryTypeConfig = fetchByPrimaryKey(primaryKey);
        if (inventoryTypeConfig == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInventoryTypeConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return inventoryTypeConfig;
    }


    /**
     * Returns the inventory type config with the primary key or throws a
     * <code>NoSuchInventoryTypeConfigException</code> if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config
     * @throws NoSuchInventoryTypeConfigException if a inventory type config with the
     *             primary key could not be found
     */
    @Override
    public InventoryTypeConfig findByPrimaryKey(long configIndex) throws NoSuchInventoryTypeConfigException
    {
        return findByPrimaryKey((Serializable) configIndex);
    }


    /**
     * Returns the inventory type config with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config, or <code>null</code> if a inventory type config
     *         with the primary key could not be found
     */
    @Override
    public InventoryTypeConfig fetchByPrimaryKey(long configIndex)
    {
        return fetchByPrimaryKey((Serializable) configIndex);
    }


    /**
     * Returns all the inventory type configs.
     *
     * @return the inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findAll(int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory type configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory type configs
     */
    @Override
    public List<InventoryTypeConfig> findAll(int start, int end, OrderByComparator<InventoryTypeConfig> orderByComparator, boolean useFinderCache)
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
        List<InventoryTypeConfig> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryTypeConfig>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INVENTORYTYPECONFIG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INVENTORYTYPECONFIG;
                sql = sql.concat(InventoryTypeConfigModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InventoryTypeConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the inventory type configs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InventoryTypeConfig inventoryTypeConfig : findAll())
        {
            remove(inventoryTypeConfig);
        }
    }


    /**
     * Returns the number of inventory type configs.
     *
     * @return the number of inventory type configs
     */
    @Override
    public int countAll()
    {
        Long count = (Long) dummyFinderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_INVENTORYTYPECONFIG);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "configIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INVENTORYTYPECONFIG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InventoryTypeConfigModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the inventory type config persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new InventoryTypeConfigModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByinventoryTypeIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByinventoryTypeIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"InventoryTypeIndex", "companyId"}, true);
        _finderPathCountByinventoryTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByinventoryTypeIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"InventoryTypeIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(InventoryTypeConfigImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = FOOPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_INVENTORYTYPECONFIG = "SELECT inventoryTypeConfig FROM InventoryTypeConfig inventoryTypeConfig";
    private static final String _SQL_SELECT_INVENTORYTYPECONFIG_WHERE = "SELECT inventoryTypeConfig FROM InventoryTypeConfig inventoryTypeConfig WHERE ";
    private static final String _SQL_COUNT_INVENTORYTYPECONFIG = "SELECT COUNT(inventoryTypeConfig) FROM InventoryTypeConfig inventoryTypeConfig";
    private static final String _SQL_COUNT_INVENTORYTYPECONFIG_WHERE = "SELECT COUNT(inventoryTypeConfig) FROM InventoryTypeConfig inventoryTypeConfig WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "inventoryTypeConfig.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InventoryTypeConfig exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InventoryTypeConfig exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InventoryTypeConfigPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"inventoryTypeIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InventoryTypeConfigModelArgumentsResolver implements ArgumentsResolver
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
            InventoryTypeConfigModelImpl inventoryTypeConfigModelImpl = (InventoryTypeConfigModelImpl) baseModel;
            long columnBitmask = inventoryTypeConfigModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(inventoryTypeConfigModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= inventoryTypeConfigModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(inventoryTypeConfigModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InventoryTypeConfigImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InventoryTypeConfigTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InventoryTypeConfigModelImpl inventoryTypeConfigModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = inventoryTypeConfigModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = inventoryTypeConfigModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}