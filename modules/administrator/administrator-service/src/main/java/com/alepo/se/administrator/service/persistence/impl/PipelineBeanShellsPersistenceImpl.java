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

import com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException;
import com.alepo.se.administrator.model.PipelineBeanShells;
import com.alepo.se.administrator.model.PipelineBeanShellsTable;
import com.alepo.se.administrator.model.impl.PipelineBeanShellsImpl;
import com.alepo.se.administrator.model.impl.PipelineBeanShellsModelImpl;
import com.alepo.se.administrator.service.persistence.PipelineBeanShellsPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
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

import java.io.Serializable;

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
 * The persistence implementation for the pipeline bean shells service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PipelineBeanShellsPersistence.class, BasePersistence.class})
public class PipelineBeanShellsPersistenceImpl extends BasePersistenceImpl<PipelineBeanShells> implements PipelineBeanShellsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PipelineBeanShellsUtil</code> to access the pipeline bean shells persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PipelineBeanShellsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public PipelineBeanShellsPersistenceImpl()
    {
        setModelClass(PipelineBeanShells.class);
        setModelImplClass(PipelineBeanShellsImpl.class);
        setModelPKClass(long.class);
        setTable(PipelineBeanShellsTable.INSTANCE);
    }


    /**
     * Caches the pipeline bean shells in the entity cache if it is enabled.
     *
     * @param pipelineBeanShells the pipeline bean shells
     */
    @Override
    public void cacheResult(PipelineBeanShells pipelineBeanShells)
    {
        entityCache.putResult(PipelineBeanShellsImpl.class, pipelineBeanShells.getPrimaryKey(), pipelineBeanShells);
    }


    /**
     * Caches the pipeline bean shellses in the entity cache if it is enabled.
     *
     * @param pipelineBeanShellses the pipeline bean shellses
     */
    @Override
    public void cacheResult(List<PipelineBeanShells> pipelineBeanShellses)
    {
        for (PipelineBeanShells pipelineBeanShells : pipelineBeanShellses)
        {
            if (entityCache.getResult(PipelineBeanShellsImpl.class, pipelineBeanShells.getPrimaryKey()) == null)
            {
                cacheResult(pipelineBeanShells);
            }
        }
    }


    /**
     * Clears the cache for all pipeline bean shellses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PipelineBeanShellsImpl.class);
        finderCache.clearCache(PipelineBeanShellsImpl.class);
    }


    /**
     * Clears the cache for the pipeline bean shells.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PipelineBeanShells pipelineBeanShells)
    {
        entityCache.removeResult(PipelineBeanShellsImpl.class, pipelineBeanShells);
    }


    @Override
    public void clearCache(List<PipelineBeanShells> pipelineBeanShellses)
    {
        for (PipelineBeanShells pipelineBeanShells : pipelineBeanShellses)
        {
            entityCache.removeResult(PipelineBeanShellsImpl.class, pipelineBeanShells);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PipelineBeanShellsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PipelineBeanShellsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new pipeline bean shells with the primary key. Does not add the pipeline
     * bean shells to the database.
     *
     * @param processorIndex the primary key for the new pipeline bean shells
     * @return the new pipeline bean shells
     */
    @Override
    public PipelineBeanShells create(long processorIndex)
    {
        PipelineBeanShells pipelineBeanShells = new PipelineBeanShellsImpl();
        pipelineBeanShells.setNew(true);
        pipelineBeanShells.setPrimaryKey(processorIndex);
        return pipelineBeanShells;
    }


    /**
     * Removes the pipeline bean shells with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells that was removed
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    @Override
    public PipelineBeanShells remove(long processorIndex) throws NoSuchPipelineBeanShellsException
    {
        return remove((Serializable) processorIndex);
    }


    /**
     * Removes the pipeline bean shells with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the pipeline bean shells
     * @return the pipeline bean shells that was removed
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    @Override
    public PipelineBeanShells remove(Serializable primaryKey) throws NoSuchPipelineBeanShellsException
    {
        Session session = null;
        try
        {
            session = openSession();
            PipelineBeanShells pipelineBeanShells = (PipelineBeanShells) session.get(PipelineBeanShellsImpl.class, primaryKey);
            if (pipelineBeanShells == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPipelineBeanShellsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(pipelineBeanShells);
        }
        catch (NoSuchPipelineBeanShellsException noSuchEntityException)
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
    protected PipelineBeanShells removeImpl(PipelineBeanShells pipelineBeanShells)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(pipelineBeanShells))
            {
                pipelineBeanShells = (PipelineBeanShells) session.get(PipelineBeanShellsImpl.class, pipelineBeanShells.getPrimaryKeyObj());
            }
            if (pipelineBeanShells != null)
            {
                session.delete(pipelineBeanShells);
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
        if (pipelineBeanShells != null)
        {
            clearCache(pipelineBeanShells);
        }
        return pipelineBeanShells;
    }


    @Override
    public PipelineBeanShells updateImpl(PipelineBeanShells pipelineBeanShells)
    {
        boolean isNew = pipelineBeanShells.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(pipelineBeanShells);
            }
            else
            {
                pipelineBeanShells = (PipelineBeanShells) session.merge(pipelineBeanShells);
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
        entityCache.putResult(PipelineBeanShellsImpl.class, pipelineBeanShells, false, true);
        if (isNew)
        {
            pipelineBeanShells.setNew(false);
        }
        pipelineBeanShells.resetOriginalValues();
        return pipelineBeanShells;
    }


    /**
     * Returns the pipeline bean shells with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the pipeline bean shells
     * @return the pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    @Override
    public PipelineBeanShells findByPrimaryKey(Serializable primaryKey) throws NoSuchPipelineBeanShellsException
    {
        PipelineBeanShells pipelineBeanShells = fetchByPrimaryKey(primaryKey);
        if (pipelineBeanShells == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPipelineBeanShellsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return pipelineBeanShells;
    }


    /**
     * Returns the pipeline bean shells with the primary key or throws a
     * <code>NoSuchPipelineBeanShellsException</code> if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    @Override
    public PipelineBeanShells findByPrimaryKey(long processorIndex) throws NoSuchPipelineBeanShellsException
    {
        return findByPrimaryKey((Serializable) processorIndex);
    }


    /**
     * Returns the pipeline bean shells with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells, or <code>null</code> if a pipeline bean shells
     *         with the primary key could not be found
     */
    @Override
    public PipelineBeanShells fetchByPrimaryKey(long processorIndex)
    {
        return fetchByPrimaryKey((Serializable) processorIndex);
    }


    /**
     * Returns all the pipeline bean shellses.
     *
     * @return the pipeline bean shellses
     */
    @Override
    public List<PipelineBeanShells> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of pipeline bean shellses
     */
    @Override
    public List<PipelineBeanShells> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline bean shellses
     */
    @Override
    public List<PipelineBeanShells> findAll(int start, int end, OrderByComparator<PipelineBeanShells> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline bean shellses
     */
    @Override
    public List<PipelineBeanShells> findAll(int start, int end, OrderByComparator<PipelineBeanShells> orderByComparator, boolean useFinderCache)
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
        List<PipelineBeanShells> list = null;
        if (useFinderCache)
        {
            list = (List<PipelineBeanShells>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PIPELINEBEANSHELLS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PIPELINEBEANSHELLS;
                sql = sql.concat(PipelineBeanShellsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PipelineBeanShells>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the pipeline bean shellses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PipelineBeanShells pipelineBeanShells : findAll())
        {
            remove(pipelineBeanShells);
        }
    }


    /**
     * Returns the number of pipeline bean shellses.
     *
     * @return the number of pipeline bean shellses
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
                Query query = session.createQuery(_SQL_COUNT_PIPELINEBEANSHELLS);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "processorIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PIPELINEBEANSHELLS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PipelineBeanShellsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the pipeline bean shells persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PipelineBeanShellsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(PipelineBeanShellsImpl.class.getName());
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
    private static final String _SQL_SELECT_PIPELINEBEANSHELLS = "SELECT pipelineBeanShells FROM PipelineBeanShells pipelineBeanShells";
    private static final String _SQL_COUNT_PIPELINEBEANSHELLS = "SELECT COUNT(pipelineBeanShells) FROM PipelineBeanShells pipelineBeanShells";
    private static final String _ORDER_BY_ENTITY_ALIAS = "pipelineBeanShells.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PipelineBeanShells exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(PipelineBeanShellsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PipelineBeanShellsModelArgumentsResolver implements ArgumentsResolver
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
            PipelineBeanShellsModelImpl pipelineBeanShellsModelImpl = (PipelineBeanShellsModelImpl) baseModel;
            long columnBitmask = pipelineBeanShellsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(pipelineBeanShellsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= pipelineBeanShellsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(pipelineBeanShellsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PipelineBeanShellsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PipelineBeanShellsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PipelineBeanShellsModelImpl pipelineBeanShellsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = pipelineBeanShellsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = pipelineBeanShellsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}