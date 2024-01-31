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
package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchSubSystemsException;
import com.alepo.se.administrator.model.SubSystems;
import com.alepo.se.administrator.model.SubSystemsTable;
import com.alepo.se.administrator.model.impl.SubSystemsImpl;
import com.alepo.se.administrator.model.impl.SubSystemsModelImpl;
import com.alepo.se.administrator.service.persistence.SubSystemsPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
 * The persistence implementation for the sub systems service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubSystemsPersistence.class, BasePersistence.class})
public class SubSystemsPersistenceImpl extends BasePersistenceImpl<SubSystems> implements SubSystemsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubSystemsUtil</code> to access the sub systems persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubSystemsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubSystemId;
    private FinderPath _finderPathCountBySubSystemId;


    /**
     * Returns the sub systems where subSystemId = &#63; or throws a
     * <code>NoSuchSubSystemsException</code> if it could not be found.
     *
     * @param subSystemId the sub system ID
     * @return the matching sub systems
     * @throws NoSuchSubSystemsException if a matching sub systems could not be found
     */
    @Override
    public SubSystems findBySubSystemId(String subSystemId) throws NoSuchSubSystemsException
    {
        SubSystems subSystems = fetchBySubSystemId(subSystemId);
        if (subSystems == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subSystemId=");
            sb.append(subSystemId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubSystemsException(sb.toString());
        }
        return subSystems;
    }


    /**
     * Returns the sub systems where subSystemId = &#63; or returns <code>null</code> if
     * it could not be found. Uses the finder cache.
     *
     * @param subSystemId the sub system ID
     * @return the matching sub systems, or <code>null</code> if a matching sub systems
     *         could not be found
     */
    @Override
    public SubSystems fetchBySubSystemId(String subSystemId)
    {
        return fetchBySubSystemId(subSystemId, true);
    }


    /**
     * Returns the sub systems where subSystemId = &#63; or returns <code>null</code> if
     * it could not be found, optionally using the finder cache.
     *
     * @param subSystemId the sub system ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sub systems, or <code>null</code> if a matching sub systems
     *         could not be found
     */
    @Override
    public SubSystems fetchBySubSystemId(String subSystemId, boolean useFinderCache)
    {
        subSystemId = Objects.toString(subSystemId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subSystemId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchBySubSystemId, finderArgs);
        }
        if (result instanceof SubSystems)
        {
            SubSystems subSystems = (SubSystems) result;
            if (!Objects.equals(subSystemId, subSystems.getSubSystemId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_SUBSYSTEMS_WHERE);
            boolean bindSubSystemId = false;
            if (subSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_3);
            }
            else
            {
                bindSubSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubSystemId)
                {
                    queryPos.add(subSystemId);
                }
                List<SubSystems> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchBySubSystemId, finderArgs, list);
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
                                finderArgs = new Object[]{subSystemId};
                            }
                            _log.warn("SubSystemsPersistenceImpl.fetchBySubSystemId(String, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubSystems subSystems = list.get(0);
                    result = subSystems;
                    cacheResult(subSystems);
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
            return (SubSystems) result;
        }
    }


    /**
     * Removes the sub systems where subSystemId = &#63; from the database.
     *
     * @param subSystemId the sub system ID
     * @return the sub systems that was removed
     */
    @Override
    public SubSystems removeBySubSystemId(String subSystemId) throws NoSuchSubSystemsException
    {
        SubSystems subSystems = findBySubSystemId(subSystemId);
        return remove(subSystems);
    }


    /**
     * Returns the number of sub systemses where subSystemId = &#63;.
     *
     * @param subSystemId the sub system ID
     * @return the number of matching sub systemses
     */
    @Override
    public int countBySubSystemId(String subSystemId)
    {
        subSystemId = Objects.toString(subSystemId, "");
        FinderPath finderPath = _finderPathCountBySubSystemId;
        Object[] finderArgs = new Object[]{subSystemId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SUBSYSTEMS_WHERE);
            boolean bindSubSystemId = false;
            if (subSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_3);
            }
            else
            {
                bindSubSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubSystemId)
                {
                    queryPos.add(subSystemId);
                }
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

    private static final String _FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_2 = "subSystems.subSystemId = ?";
    private static final String _FINDER_COLUMN_SUBSYSTEMID_SUBSYSTEMID_3 = "(subSystems.subSystemId IS NULL OR subSystems.subSystemId = '')";


    public SubSystemsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subSystemIndex", "SubSystemIndex");
        dbColumnNames.put("subSystemId", "SubSystemId");
        dbColumnNames.put("subSystemType", "SubSystemType");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubSystems.class);
        setModelImplClass(SubSystemsImpl.class);
        setModelPKClass(long.class);
        setTable(SubSystemsTable.INSTANCE);
    }


    /**
     * Caches the sub systems in the entity cache if it is enabled.
     *
     * @param subSystems the sub systems
     */
    @Override
    public void cacheResult(SubSystems subSystems)
    {
        entityCache.putResult(SubSystemsImpl.class, subSystems.getPrimaryKey(), subSystems);
        finderCache.putResult(_finderPathFetchBySubSystemId, new Object[]{subSystems.getSubSystemId()}, subSystems);
    }


    /**
     * Caches the sub systemses in the entity cache if it is enabled.
     *
     * @param subSystemses the sub systemses
     */
    @Override
    public void cacheResult(List<SubSystems> subSystemses)
    {
        for (SubSystems subSystems : subSystemses)
        {
            if (entityCache.getResult(SubSystemsImpl.class, subSystems.getPrimaryKey()) == null)
            {
                cacheResult(subSystems);
            }
        }
    }


    /**
     * Clears the cache for all sub systemses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(SubSystemsImpl.class);
        finderCache.clearCache(SubSystemsImpl.class);
    }


    /**
     * Clears the cache for the sub systems.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubSystems subSystems)
    {
        entityCache.removeResult(SubSystemsImpl.class, subSystems);
    }


    @Override
    public void clearCache(List<SubSystems> subSystemses)
    {
        for (SubSystems subSystems : subSystemses)
        {
            entityCache.removeResult(SubSystemsImpl.class, subSystems);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(SubSystemsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(SubSystemsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubSystemsModelImpl subSystemsModelImpl)
    {
        Object[] args = new Object[]{subSystemsModelImpl.getSubSystemId()};
        finderCache.putResult(_finderPathCountBySubSystemId, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchBySubSystemId, args, subSystemsModelImpl);
    }


    /**
     * Creates a new sub systems with the primary key. Does not add the sub systems to the
     * database.
     *
     * @param subSystemIndex the primary key for the new sub systems
     * @return the new sub systems
     */
    @Override
    public SubSystems create(long subSystemIndex)
    {
        SubSystems subSystems = new SubSystemsImpl();
        subSystems.setNew(true);
        subSystems.setPrimaryKey(subSystemIndex);
        return subSystems;
    }


    /**
     * Removes the sub systems with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems that was removed
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    @Override
    public SubSystems remove(long subSystemIndex) throws NoSuchSubSystemsException
    {
        return remove((Serializable) subSystemIndex);
    }


    /**
     * Removes the sub systems with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the sub systems
     * @return the sub systems that was removed
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    @Override
    public SubSystems remove(Serializable primaryKey) throws NoSuchSubSystemsException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubSystems subSystems = (SubSystems) session.get(SubSystemsImpl.class, primaryKey);
            if (subSystems == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubSystemsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subSystems);
        }
        catch (NoSuchSubSystemsException noSuchEntityException)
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
    protected SubSystems removeImpl(SubSystems subSystems)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subSystems))
            {
                subSystems = (SubSystems) session.get(SubSystemsImpl.class, subSystems.getPrimaryKeyObj());
            }
            if (subSystems != null)
            {
                session.delete(subSystems);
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
        if (subSystems != null)
        {
            clearCache(subSystems);
        }
        return subSystems;
    }


    @Override
    public SubSystems updateImpl(SubSystems subSystems)
    {
        boolean isNew = subSystems.isNew();
        if (!(subSystems instanceof SubSystemsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subSystems.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subSystems);
                throw new IllegalArgumentException("Implement ModelWrapper in subSystems proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubSystems implementation " + subSystems.getClass());
        }
        SubSystemsModelImpl subSystemsModelImpl = (SubSystemsModelImpl) subSystems;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subSystems);
            }
            else
            {
                subSystems = (SubSystems) session.merge(subSystems);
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
        entityCache.putResult(SubSystemsImpl.class, subSystemsModelImpl, false, true);
        cacheUniqueFindersCache(subSystemsModelImpl);
        if (isNew)
        {
            subSystems.setNew(false);
        }
        subSystems.resetOriginalValues();
        return subSystems;
    }


    /**
     * Returns the sub systems with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sub systems
     * @return the sub systems
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    @Override
    public SubSystems findByPrimaryKey(Serializable primaryKey) throws NoSuchSubSystemsException
    {
        SubSystems subSystems = fetchByPrimaryKey(primaryKey);
        if (subSystems == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubSystemsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subSystems;
    }


    /**
     * Returns the sub systems with the primary key or throws a
     * <code>NoSuchSubSystemsException</code> if it could not be found.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems
     * @throws NoSuchSubSystemsException if a sub systems with the primary key could not
     *             be found
     */
    @Override
    public SubSystems findByPrimaryKey(long subSystemIndex) throws NoSuchSubSystemsException
    {
        return findByPrimaryKey((Serializable) subSystemIndex);
    }


    /**
     * Returns the sub systems with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subSystemIndex the primary key of the sub systems
     * @return the sub systems, or <code>null</code> if a sub systems with the primary key
     *         could not be found
     */
    @Override
    public SubSystems fetchByPrimaryKey(long subSystemIndex)
    {
        return fetchByPrimaryKey((Serializable) subSystemIndex);
    }


    /**
     * Returns all the sub systemses.
     *
     * @return the sub systemses
     */
    @Override
    public List<SubSystems> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @return the range of sub systemses
     */
    @Override
    public List<SubSystems> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sub systemses
     */
    @Override
    public List<SubSystems> findAll(int start, int end, OrderByComparator<SubSystems> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sub systemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubSystemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sub systemses
     * @param end the upper bound of the range of sub systemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sub systemses
     */
    @Override
    public List<SubSystems> findAll(int start, int end, OrderByComparator<SubSystems> orderByComparator, boolean useFinderCache)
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
        List<SubSystems> list = null;
        if (useFinderCache)
        {
            list = (List<SubSystems>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSYSTEMS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSYSTEMS;
                sql = sql.concat(SubSystemsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubSystems>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sub systemses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubSystems subSystems : findAll())
        {
            remove(subSystems);
        }
    }


    /**
     * Returns the number of sub systemses.
     *
     * @return the number of sub systemses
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
                Query query = session.createQuery(_SQL_COUNT_SUBSYSTEMS);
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
        return "SubSystemIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSYSTEMS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubSystemsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sub systems persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubSystemsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubSystemId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubSystemId", new String[]{String.class.getName()},
                new String[]{"SubSystemId"}, true);
        _finderPathCountBySubSystemId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubSystemId",
                new String[]{String.class.getName()}, new String[]{"SubSystemId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(SubSystemsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_SUBSYSTEMS = "SELECT subSystems FROM SubSystems subSystems";
    private static final String _SQL_SELECT_SUBSYSTEMS_WHERE = "SELECT subSystems FROM SubSystems subSystems WHERE ";
    private static final String _SQL_COUNT_SUBSYSTEMS = "SELECT COUNT(subSystems) FROM SubSystems subSystems";
    private static final String _SQL_COUNT_SUBSYSTEMS_WHERE = "SELECT COUNT(subSystems) FROM SubSystems subSystems WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subSystems.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubSystems exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubSystems exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubSystemsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"subSystemIndex", "subSystemId", "subSystemType"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubSystemsModelArgumentsResolver implements ArgumentsResolver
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
            SubSystemsModelImpl subSystemsModelImpl = (SubSystemsModelImpl) baseModel;
            long columnBitmask = subSystemsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subSystemsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subSystemsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subSystemsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubSystemsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubSystemsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubSystemsModelImpl subSystemsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subSystemsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subSystemsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}