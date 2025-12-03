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
package com.alepo.se.config.management.service.persistence.impl;

import com.alepo.se.config.management.exception.NoSuchConfigurationNodesException;
import com.alepo.se.config.management.model.ConfigurationNodes;
import com.alepo.se.config.management.model.ConfigurationNodesTable;
import com.alepo.se.config.management.model.impl.ConfigurationNodesImpl;
import com.alepo.se.config.management.model.impl.ConfigurationNodesModelImpl;
import com.alepo.se.config.management.service.persistence.ConfigurationNodesPersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the configuration nodes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ConfigurationNodesPersistence.class, BasePersistence.class})
public class ConfigurationNodesPersistenceImpl extends BasePersistenceImpl<ConfigurationNodes> implements ConfigurationNodesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ConfigurationNodesUtil</code> to access the configuration nodes persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ConfigurationNodesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @return the range of matching configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the configuration nodeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator,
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
        List<ConfigurationNodes> list = null;
        if (useFinderCache)
        {
            list = (List<ConfigurationNodes>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ConfigurationNodes configurationNodes : list)
                {
                    if (companyId != configurationNodes.getCompanyId())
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
            sb.append(_SQL_SELECT_CONFIGURATIONNODES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ConfigurationNodesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ConfigurationNodes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configuration nodes
     * @throws NoSuchConfigurationNodesException if a matching configuration nodes could
     *             not be found
     */
    @Override
    public ConfigurationNodes findByCompanyId_First(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
            throws NoSuchConfigurationNodesException
    {
        ConfigurationNodes configurationNodes = fetchByCompanyId_First(companyId, orderByComparator);
        if (configurationNodes != null)
        {
            return configurationNodes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchConfigurationNodesException(sb.toString());
    }


    /**
     * Returns the first configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    @Override
    public ConfigurationNodes fetchByCompanyId_First(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        List<ConfigurationNodes> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configuration nodes
     * @throws NoSuchConfigurationNodesException if a matching configuration nodes could
     *             not be found
     */
    @Override
    public ConfigurationNodes findByCompanyId_Last(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
            throws NoSuchConfigurationNodesException
    {
        ConfigurationNodes configurationNodes = fetchByCompanyId_Last(companyId, orderByComparator);
        if (configurationNodes != null)
        {
            return configurationNodes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchConfigurationNodesException(sb.toString());
    }


    /**
     * Returns the last configuration nodes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configuration nodes, or <code>null</code> if a matching
     *         configuration nodes could not be found
     */
    @Override
    public ConfigurationNodes fetchByCompanyId_Last(long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ConfigurationNodes> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the configuration nodeses before and after the current configuration nodes
     * in the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current configuration nodes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    @Override
    public ConfigurationNodes[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<ConfigurationNodes> orderByComparator)
            throws NoSuchConfigurationNodesException
    {
        ConfigurationNodes configurationNodes = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            ConfigurationNodes[] array = new ConfigurationNodesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, configurationNodes, companyId, orderByComparator, true);
            array[1] = configurationNodes;
            array[2] = getByCompanyId_PrevAndNext(session, configurationNodes, companyId, orderByComparator, false);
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


    protected ConfigurationNodes getByCompanyId_PrevAndNext(Session session, ConfigurationNodes configurationNodes, long companyId,
            OrderByComparator<ConfigurationNodes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CONFIGURATIONNODES_WHERE);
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
            sb.append(ConfigurationNodesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(configurationNodes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ConfigurationNodes> list = query.list();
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
     * Removes all the configuration nodeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ConfigurationNodes configurationNodes : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(configurationNodes);
        }
    }


    /**
     * Returns the number of configuration nodeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching configuration nodeses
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
            sb.append(_SQL_COUNT_CONFIGURATIONNODES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "configurationNodes.companyId = ?";


    public ConfigurationNodesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        setDBColumnNames(dbColumnNames);
        setModelClass(ConfigurationNodes.class);
        setModelImplClass(ConfigurationNodesImpl.class);
        setModelPKClass(long.class);
        setTable(ConfigurationNodesTable.INSTANCE);
    }


    /**
     * Caches the configuration nodes in the entity cache if it is enabled.
     *
     * @param configurationNodes the configuration nodes
     */
    @Override
    public void cacheResult(ConfigurationNodes configurationNodes)
    {
        dummyEntityCache.putResult(ConfigurationNodesImpl.class, configurationNodes.getPrimaryKey(), configurationNodes);
    }


    /**
     * Caches the configuration nodeses in the entity cache if it is enabled.
     *
     * @param configurationNodeses the configuration nodeses
     */
    @Override
    public void cacheResult(List<ConfigurationNodes> configurationNodeses)
    {
        for (ConfigurationNodes configurationNodes : configurationNodeses)
        {
            if (dummyEntityCache.getResult(ConfigurationNodesImpl.class, configurationNodes.getPrimaryKey()) == null)
            {
                cacheResult(configurationNodes);
            }
        }
    }


    /**
     * Clears the cache for all configuration nodeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ConfigurationNodesImpl.class);
        dummyFinderCache.clearCache(ConfigurationNodesImpl.class);
    }


    /**
     * Clears the cache for the configuration nodes.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ConfigurationNodes configurationNodes)
    {
        dummyEntityCache.removeResult(ConfigurationNodesImpl.class, configurationNodes);
    }


    @Override
    public void clearCache(List<ConfigurationNodes> configurationNodeses)
    {
        for (ConfigurationNodes configurationNodes : configurationNodeses)
        {
            dummyEntityCache.removeResult(ConfigurationNodesImpl.class, configurationNodes);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ConfigurationNodesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ConfigurationNodesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new configuration nodes with the primary key. Does not add the
     * configuration nodes to the database.
     *
     * @param recId the primary key for the new configuration nodes
     * @return the new configuration nodes
     */
    @Override
    public ConfigurationNodes create(long recId)
    {
        ConfigurationNodes configurationNodes = new ConfigurationNodesImpl();
        configurationNodes.setNew(true);
        configurationNodes.setPrimaryKey(recId);
        configurationNodes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return configurationNodes;
    }


    /**
     * Removes the configuration nodes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes that was removed
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    @Override
    public ConfigurationNodes remove(long recId) throws NoSuchConfigurationNodesException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the configuration nodes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the configuration nodes
     * @return the configuration nodes that was removed
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    @Override
    public ConfigurationNodes remove(Serializable primaryKey) throws NoSuchConfigurationNodesException
    {
        Session session = null;
        try
        {
            session = openSession();
            ConfigurationNodes configurationNodes = (ConfigurationNodes) session.get(ConfigurationNodesImpl.class, primaryKey);
            if (configurationNodes == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchConfigurationNodesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(configurationNodes);
        }
        catch (NoSuchConfigurationNodesException noSuchEntityException)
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
    protected ConfigurationNodes removeImpl(ConfigurationNodes configurationNodes)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(configurationNodes))
            {
                configurationNodes = (ConfigurationNodes) session.get(ConfigurationNodesImpl.class, configurationNodes.getPrimaryKeyObj());
            }
            if (configurationNodes != null)
            {
                session.delete(configurationNodes);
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
        if (configurationNodes != null)
        {
            clearCache(configurationNodes);
        }
        return configurationNodes;
    }


    @Override
    public ConfigurationNodes updateImpl(ConfigurationNodes configurationNodes)
    {
        boolean isNew = configurationNodes.isNew();
        if (!(configurationNodes instanceof ConfigurationNodesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(configurationNodes.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(configurationNodes);
                throw new IllegalArgumentException("Implement ModelWrapper in configurationNodes proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ConfigurationNodes implementation " + configurationNodes.getClass());
        }
        ConfigurationNodesModelImpl configurationNodesModelImpl = (ConfigurationNodesModelImpl) configurationNodes;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(configurationNodes);
            }
            else
            {
                configurationNodes = (ConfigurationNodes) session.merge(configurationNodes);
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
        dummyEntityCache.putResult(ConfigurationNodesImpl.class, configurationNodesModelImpl, false, true);
        if (isNew)
        {
            configurationNodes.setNew(false);
        }
        configurationNodes.resetOriginalValues();
        return configurationNodes;
    }


    /**
     * Returns the configuration nodes with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the configuration nodes
     * @return the configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    @Override
    public ConfigurationNodes findByPrimaryKey(Serializable primaryKey) throws NoSuchConfigurationNodesException
    {
        ConfigurationNodes configurationNodes = fetchByPrimaryKey(primaryKey);
        if (configurationNodes == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchConfigurationNodesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return configurationNodes;
    }


    /**
     * Returns the configuration nodes with the primary key or throws a
     * <code>NoSuchConfigurationNodesException</code> if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes
     * @throws NoSuchConfigurationNodesException if a configuration nodes with the primary
     *             key could not be found
     */
    @Override
    public ConfigurationNodes findByPrimaryKey(long recId) throws NoSuchConfigurationNodesException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the configuration nodes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the configuration nodes
     * @return the configuration nodes, or <code>null</code> if a configuration nodes with
     *         the primary key could not be found
     */
    @Override
    public ConfigurationNodes fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the configuration nodeses.
     *
     * @return the configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @return the range of configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findAll(int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the configuration nodeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationNodesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configuration nodeses
     * @param end the upper bound of the range of configuration nodeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of configuration nodeses
     */
    @Override
    public List<ConfigurationNodes> findAll(int start, int end, OrderByComparator<ConfigurationNodes> orderByComparator, boolean useFinderCache)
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
        List<ConfigurationNodes> list = null;
        if (useFinderCache)
        {
            list = (List<ConfigurationNodes>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CONFIGURATIONNODES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CONFIGURATIONNODES;
                sql = sql.concat(ConfigurationNodesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ConfigurationNodes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the configuration nodeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ConfigurationNodes configurationNodes : findAll())
        {
            remove(configurationNodes);
        }
    }


    /**
     * Returns the number of configuration nodeses.
     *
     * @return the number of configuration nodeses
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
                Query query = session.createQuery(_SQL_COUNT_CONFIGURATIONNODES);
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
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CONFIGURATIONNODES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ConfigurationNodesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the configuration nodes persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ConfigurationNodesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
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
        dummyEntityCache.removeCache(ConfigurationNodesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = asePersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CONFIGURATIONNODES = "SELECT configurationNodes FROM ConfigurationNodes configurationNodes";
    private static final String _SQL_SELECT_CONFIGURATIONNODES_WHERE = "SELECT configurationNodes FROM ConfigurationNodes configurationNodes WHERE ";
    private static final String _SQL_COUNT_CONFIGURATIONNODES = "SELECT COUNT(configurationNodes) FROM ConfigurationNodes configurationNodes";
    private static final String _SQL_COUNT_CONFIGURATIONNODES_WHERE = "SELECT COUNT(configurationNodes) FROM ConfigurationNodes configurationNodes WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "configurationNodes.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ConfigurationNodes exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ConfigurationNodes exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ConfigurationNodesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ConfigurationNodesModelArgumentsResolver implements ArgumentsResolver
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
            ConfigurationNodesModelImpl configurationNodesModelImpl = (ConfigurationNodesModelImpl) baseModel;
            long columnBitmask = configurationNodesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(configurationNodesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= configurationNodesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(configurationNodesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ConfigurationNodesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ConfigurationNodesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ConfigurationNodesModelImpl configurationNodesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = configurationNodesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = configurationNodesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}