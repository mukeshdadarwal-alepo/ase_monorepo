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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchRateReferenceTablesException;
import com.alepo.se.crm.rc.model.RateReferenceTables;
import com.alepo.se.crm.rc.model.RateReferenceTablesTable;
import com.alepo.se.crm.rc.model.impl.RateReferenceTablesImpl;
import com.alepo.se.crm.rc.model.impl.RateReferenceTablesModelImpl;
import com.alepo.se.crm.rc.service.persistence.RateReferenceTablesPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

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
 * The persistence implementation for the rate reference tables service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RateReferenceTablesPersistence.class, BasePersistence.class})
public class RateReferenceTablesPersistenceImpl extends BasePersistenceImpl<RateReferenceTables> implements RateReferenceTablesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RateReferenceTablesUtil</code> to access the rate reference tables
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RateReferenceTablesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public RateReferenceTablesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("rateReferenceTableIndex", "RateReferenceTableIndex");
        dbColumnNames.put("referenceTableName", "ReferenceTableName");
        dbColumnNames.put("description", "Description");
        setDBColumnNames(dbColumnNames);
        setModelClass(RateReferenceTables.class);
        setModelImplClass(RateReferenceTablesImpl.class);
        setModelPKClass(long.class);
        setTable(RateReferenceTablesTable.INSTANCE);
    }


    /**
     * Caches the rate reference tables in the entity cache if it is enabled.
     *
     * @param rateReferenceTables the rate reference tables
     */
    @Override
    public void cacheResult(RateReferenceTables rateReferenceTables)
    {
        dummyEntityCache.putResult(RateReferenceTablesImpl.class, rateReferenceTables.getPrimaryKey(), rateReferenceTables);
    }


    /**
     * Caches the rate reference tableses in the entity cache if it is enabled.
     *
     * @param rateReferenceTableses the rate reference tableses
     */
    @Override
    public void cacheResult(List<RateReferenceTables> rateReferenceTableses)
    {
        for (RateReferenceTables rateReferenceTables : rateReferenceTableses)
        {
            if (dummyEntityCache.getResult(RateReferenceTablesImpl.class, rateReferenceTables.getPrimaryKey()) == null)
            {
                cacheResult(rateReferenceTables);
            }
        }
    }


    /**
     * Clears the cache for all rate reference tableses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RateReferenceTablesImpl.class);
        dummyFinderCache.clearCache(RateReferenceTablesImpl.class);
    }


    /**
     * Clears the cache for the rate reference tables.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RateReferenceTables rateReferenceTables)
    {
        dummyEntityCache.removeResult(RateReferenceTablesImpl.class, rateReferenceTables);
    }


    @Override
    public void clearCache(List<RateReferenceTables> rateReferenceTableses)
    {
        for (RateReferenceTables rateReferenceTables : rateReferenceTableses)
        {
            dummyEntityCache.removeResult(RateReferenceTablesImpl.class, rateReferenceTables);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RateReferenceTablesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RateReferenceTablesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new rate reference tables with the primary key. Does not add the rate
     * reference tables to the database.
     *
     * @param rateReferenceTableIndex the primary key for the new rate reference tables
     * @return the new rate reference tables
     */
    @Override
    public RateReferenceTables create(long rateReferenceTableIndex)
    {
        RateReferenceTables rateReferenceTables = new RateReferenceTablesImpl();
        rateReferenceTables.setNew(true);
        rateReferenceTables.setPrimaryKey(rateReferenceTableIndex);
        return rateReferenceTables;
    }


    /**
     * Removes the rate reference tables with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables that was removed
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    @Override
    public RateReferenceTables remove(long rateReferenceTableIndex) throws NoSuchRateReferenceTablesException
    {
        return remove((Serializable) rateReferenceTableIndex);
    }


    /**
     * Removes the rate reference tables with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the rate reference tables
     * @return the rate reference tables that was removed
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    @Override
    public RateReferenceTables remove(Serializable primaryKey) throws NoSuchRateReferenceTablesException
    {
        Session session = null;
        try
        {
            session = openSession();
            RateReferenceTables rateReferenceTables = (RateReferenceTables) session.get(RateReferenceTablesImpl.class, primaryKey);
            if (rateReferenceTables == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRateReferenceTablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(rateReferenceTables);
        }
        catch (NoSuchRateReferenceTablesException noSuchEntityException)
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
    protected RateReferenceTables removeImpl(RateReferenceTables rateReferenceTables)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(rateReferenceTables))
            {
                rateReferenceTables = (RateReferenceTables) session.get(RateReferenceTablesImpl.class, rateReferenceTables.getPrimaryKeyObj());
            }
            if (rateReferenceTables != null)
            {
                session.delete(rateReferenceTables);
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
        if (rateReferenceTables != null)
        {
            clearCache(rateReferenceTables);
        }
        return rateReferenceTables;
    }


    @Override
    public RateReferenceTables updateImpl(RateReferenceTables rateReferenceTables)
    {
        boolean isNew = rateReferenceTables.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(rateReferenceTables);
            }
            else
            {
                rateReferenceTables = (RateReferenceTables) session.merge(rateReferenceTables);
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
        dummyEntityCache.putResult(RateReferenceTablesImpl.class, rateReferenceTables, false, true);
        if (isNew)
        {
            rateReferenceTables.setNew(false);
        }
        rateReferenceTables.resetOriginalValues();
        return rateReferenceTables;
    }


    /**
     * Returns the rate reference tables with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the rate reference tables
     * @return the rate reference tables
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    @Override
    public RateReferenceTables findByPrimaryKey(Serializable primaryKey) throws NoSuchRateReferenceTablesException
    {
        RateReferenceTables rateReferenceTables = fetchByPrimaryKey(primaryKey);
        if (rateReferenceTables == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRateReferenceTablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return rateReferenceTables;
    }


    /**
     * Returns the rate reference tables with the primary key or throws a
     * <code>NoSuchRateReferenceTablesException</code> if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    @Override
    public RateReferenceTables findByPrimaryKey(long rateReferenceTableIndex) throws NoSuchRateReferenceTablesException
    {
        return findByPrimaryKey((Serializable) rateReferenceTableIndex);
    }


    /**
     * Returns the rate reference tables with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables, or <code>null</code> if a rate reference tables
     *         with the primary key could not be found
     */
    @Override
    public RateReferenceTables fetchByPrimaryKey(long rateReferenceTableIndex)
    {
        return fetchByPrimaryKey((Serializable) rateReferenceTableIndex);
    }


    /**
     * Returns all the rate reference tableses.
     *
     * @return the rate reference tableses
     */
    @Override
    public List<RateReferenceTables> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @return the range of rate reference tableses
     */
    @Override
    public List<RateReferenceTables> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate reference tableses
     */
    @Override
    public List<RateReferenceTables> findAll(int start, int end, OrderByComparator<RateReferenceTables> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate reference tableses
     */
    @Override
    public List<RateReferenceTables> findAll(int start, int end, OrderByComparator<RateReferenceTables> orderByComparator, boolean useFinderCache)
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
        List<RateReferenceTables> list = null;
        if (useFinderCache)
        {
            list = (List<RateReferenceTables>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_RATEREFERENCETABLES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_RATEREFERENCETABLES;
                sql = sql.concat(RateReferenceTablesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RateReferenceTables>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the rate reference tableses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RateReferenceTables rateReferenceTables : findAll())
        {
            remove(rateReferenceTables);
        }
    }


    /**
     * Returns the number of rate reference tableses.
     *
     * @return the number of rate reference tableses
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
                Query query = session.createQuery(_SQL_COUNT_RATEREFERENCETABLES);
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
        return "RateReferenceTableIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_RATEREFERENCETABLES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RateReferenceTablesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the rate reference tables persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new RateReferenceTablesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(RateReferenceTablesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_RATEREFERENCETABLES = "SELECT rateReferenceTables FROM RateReferenceTables rateReferenceTables";
    private static final String _SQL_COUNT_RATEREFERENCETABLES = "SELECT COUNT(rateReferenceTables) FROM RateReferenceTables rateReferenceTables";
    private static final String _ORDER_BY_ENTITY_ALIAS = "rateReferenceTables.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RateReferenceTables exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(RateReferenceTablesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"rateReferenceTableIndex", "referenceTableName", "description"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RateReferenceTablesModelArgumentsResolver implements ArgumentsResolver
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
            RateReferenceTablesModelImpl rateReferenceTablesModelImpl = (RateReferenceTablesModelImpl) baseModel;
            long columnBitmask = rateReferenceTablesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(rateReferenceTablesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= rateReferenceTablesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(rateReferenceTablesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RateReferenceTablesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RateReferenceTablesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RateReferenceTablesModelImpl rateReferenceTablesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = rateReferenceTablesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = rateReferenceTablesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}