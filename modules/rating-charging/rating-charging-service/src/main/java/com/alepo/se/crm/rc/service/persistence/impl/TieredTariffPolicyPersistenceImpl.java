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

import com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.model.TieredTariffPolicyTable;
import com.alepo.se.crm.rc.model.impl.TieredTariffPolicyImpl;
import com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl;
import com.alepo.se.crm.rc.service.persistence.TieredTariffPolicyPersistence;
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
 * The persistence implementation for the tiered tariff policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TieredTariffPolicyPersistence.class, BasePersistence.class})
public class TieredTariffPolicyPersistenceImpl extends BasePersistenceImpl<TieredTariffPolicy> implements TieredTariffPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TieredTariffPolicyUtil</code> to access the tiered tariff policy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TieredTariffPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public TieredTariffPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("tieredTariffPolicyIndex", "TieredTariffPolicyIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("countFreeTime", "CountFreeTime");
        dbColumnNames.put("nonAccumulated", "NonAccumulated");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("serviceIdentifier", "ServiceIdentifier");
        dbColumnNames.put("ratingGroupidentifier", "RatingGroupidentifier");
        dbColumnNames.put("isActive", "IsActive");
        dbColumnNames.put("usageAccumulator", "UsageAccumulator");
        dbColumnNames.put("serviceUnitType", "ServiceUnitType");
        dbColumnNames.put("isPcrf", "IsPcrf");
        setDBColumnNames(dbColumnNames);
        setModelClass(TieredTariffPolicy.class);
        setModelImplClass(TieredTariffPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(TieredTariffPolicyTable.INSTANCE);
    }


    /**
     * Caches the tiered tariff policy in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicy the tiered tariff policy
     */
    @Override
    public void cacheResult(TieredTariffPolicy tieredTariffPolicy)
    {
        dummyEntityCache.putResult(TieredTariffPolicyImpl.class, tieredTariffPolicy.getPrimaryKey(), tieredTariffPolicy);
    }


    /**
     * Caches the tiered tariff policies in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicies the tiered tariff policies
     */
    @Override
    public void cacheResult(List<TieredTariffPolicy> tieredTariffPolicies)
    {
        for (TieredTariffPolicy tieredTariffPolicy : tieredTariffPolicies)
        {
            if (dummyEntityCache.getResult(TieredTariffPolicyImpl.class, tieredTariffPolicy.getPrimaryKey()) == null)
            {
                cacheResult(tieredTariffPolicy);
            }
        }
    }


    /**
     * Clears the cache for all tiered tariff policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TieredTariffPolicyImpl.class);
        dummyFinderCache.clearCache(TieredTariffPolicyImpl.class);
    }


    /**
     * Clears the cache for the tiered tariff policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TieredTariffPolicy tieredTariffPolicy)
    {
        dummyEntityCache.removeResult(TieredTariffPolicyImpl.class, tieredTariffPolicy);
    }


    @Override
    public void clearCache(List<TieredTariffPolicy> tieredTariffPolicies)
    {
        for (TieredTariffPolicy tieredTariffPolicy : tieredTariffPolicies)
        {
            dummyEntityCache.removeResult(TieredTariffPolicyImpl.class, tieredTariffPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TieredTariffPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TieredTariffPolicyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    @Override
    public TieredTariffPolicy create(long tieredTariffPolicyIndex)
    {
        TieredTariffPolicy tieredTariffPolicy = new TieredTariffPolicyImpl();
        tieredTariffPolicy.setNew(true);
        tieredTariffPolicy.setPrimaryKey(tieredTariffPolicyIndex);
        return tieredTariffPolicy;
    }


    /**
     * Removes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    @Override
    public TieredTariffPolicy remove(long tieredTariffPolicyIndex) throws NoSuchTieredTariffPolicyException
    {
        return remove((Serializable) tieredTariffPolicyIndex);
    }


    /**
     * Removes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    @Override
    public TieredTariffPolicy remove(Serializable primaryKey) throws NoSuchTieredTariffPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            TieredTariffPolicy tieredTariffPolicy = (TieredTariffPolicy) session.get(TieredTariffPolicyImpl.class, primaryKey);
            if (tieredTariffPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTieredTariffPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(tieredTariffPolicy);
        }
        catch (NoSuchTieredTariffPolicyException noSuchEntityException)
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
    protected TieredTariffPolicy removeImpl(TieredTariffPolicy tieredTariffPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(tieredTariffPolicy))
            {
                tieredTariffPolicy = (TieredTariffPolicy) session.get(TieredTariffPolicyImpl.class, tieredTariffPolicy.getPrimaryKeyObj());
            }
            if (tieredTariffPolicy != null)
            {
                session.delete(tieredTariffPolicy);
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
        if (tieredTariffPolicy != null)
        {
            clearCache(tieredTariffPolicy);
        }
        return tieredTariffPolicy;
    }


    @Override
    public TieredTariffPolicy updateImpl(TieredTariffPolicy tieredTariffPolicy)
    {
        boolean isNew = tieredTariffPolicy.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(tieredTariffPolicy);
            }
            else
            {
                tieredTariffPolicy = (TieredTariffPolicy) session.merge(tieredTariffPolicy);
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
        dummyEntityCache.putResult(TieredTariffPolicyImpl.class, tieredTariffPolicy, false, true);
        if (isNew)
        {
            tieredTariffPolicy.setNew(false);
        }
        tieredTariffPolicy.resetOriginalValues();
        return tieredTariffPolicy;
    }


    /**
     * Returns the tiered tariff policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    @Override
    public TieredTariffPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchTieredTariffPolicyException
    {
        TieredTariffPolicy tieredTariffPolicy = fetchByPrimaryKey(primaryKey);
        if (tieredTariffPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTieredTariffPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return tieredTariffPolicy;
    }


    /**
     * Returns the tiered tariff policy with the primary key or throws a
     * <code>NoSuchTieredTariffPolicyException</code> if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    @Override
    public TieredTariffPolicy findByPrimaryKey(long tieredTariffPolicyIndex) throws NoSuchTieredTariffPolicyException
    {
        return findByPrimaryKey((Serializable) tieredTariffPolicyIndex);
    }


    /**
     * Returns the tiered tariff policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy, or <code>null</code> if a tiered tariff policy
     *         with the primary key could not be found
     */
    @Override
    public TieredTariffPolicy fetchByPrimaryKey(long tieredTariffPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) tieredTariffPolicyIndex);
    }


    /**
     * Returns all the tiered tariff policies.
     *
     * @return the tiered tariff policies
     */
    @Override
    public List<TieredTariffPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    @Override
    public List<TieredTariffPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariff policies
     */
    @Override
    public List<TieredTariffPolicy> findAll(int start, int end, OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariff policies
     */
    @Override
    public List<TieredTariffPolicy> findAll(int start, int end, OrderByComparator<TieredTariffPolicy> orderByComparator, boolean useFinderCache)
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
        List<TieredTariffPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<TieredTariffPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TIEREDTARIFFPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TIEREDTARIFFPOLICY;
                sql = sql.concat(TieredTariffPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TieredTariffPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tiered tariff policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TieredTariffPolicy tieredTariffPolicy : findAll())
        {
            remove(tieredTariffPolicy);
        }
    }


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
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
                Query query = session.createQuery(_SQL_COUNT_TIEREDTARIFFPOLICY);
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
        return "TieredTariffPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TIEREDTARIFFPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TieredTariffPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tiered tariff policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TieredTariffPolicyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(TieredTariffPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_TIEREDTARIFFPOLICY = "SELECT tieredTariffPolicy FROM TieredTariffPolicy tieredTariffPolicy";
    private static final String _SQL_COUNT_TIEREDTARIFFPOLICY = "SELECT COUNT(tieredTariffPolicy) FROM TieredTariffPolicy tieredTariffPolicy";
    private static final String _ORDER_BY_ENTITY_ALIAS = "tieredTariffPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TieredTariffPolicy exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(TieredTariffPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"tieredTariffPolicyIndex", "name", "description", "countFreeTime", "nonAccumulated", "affiliateIndex",
                    "serviceIdentifier", "ratingGroupidentifier", "isActive", "usageAccumulator", "serviceUnitType", "isPcrf"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TieredTariffPolicyModelArgumentsResolver implements ArgumentsResolver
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
            TieredTariffPolicyModelImpl tieredTariffPolicyModelImpl = (TieredTariffPolicyModelImpl) baseModel;
            long columnBitmask = tieredTariffPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(tieredTariffPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= tieredTariffPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(tieredTariffPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TieredTariffPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TieredTariffPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TieredTariffPolicyModelImpl tieredTariffPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = tieredTariffPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = tieredTariffPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}