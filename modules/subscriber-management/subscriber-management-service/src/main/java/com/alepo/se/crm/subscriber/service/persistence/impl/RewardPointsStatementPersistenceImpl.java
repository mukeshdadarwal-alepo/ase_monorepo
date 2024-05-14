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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchRewardPointsStatementException;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;
import com.alepo.se.crm.subscriber.model.RewardPointsStatementTable;
import com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementImpl;
import com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.RewardPointsStatementPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
 * The persistence implementation for the reward points statement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RewardPointsStatementPersistence.class, BasePersistence.class})
public class RewardPointsStatementPersistenceImpl extends BasePersistenceImpl<RewardPointsStatement> implements RewardPointsStatementPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RewardPointsStatementUtil</code> to access the reward points statement
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RewardPointsStatementImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public RewardPointsStatementPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("paymentNumber", "PaymentNumber");
        setDBColumnNames(dbColumnNames);
        setModelClass(RewardPointsStatement.class);
        setModelImplClass(RewardPointsStatementImpl.class);
        setModelPKClass(long.class);
        setTable(RewardPointsStatementTable.INSTANCE);
    }


    /**
     * Caches the reward points statement in the entity cache if it is enabled.
     *
     * @param rewardPointsStatement the reward points statement
     */
    @Override
    public void cacheResult(RewardPointsStatement rewardPointsStatement)
    {
        dummyEntityCache.putResult(RewardPointsStatementImpl.class, rewardPointsStatement.getPrimaryKey(), rewardPointsStatement);
    }


    /**
     * Caches the reward points statements in the entity cache if it is enabled.
     *
     * @param rewardPointsStatements the reward points statements
     */
    @Override
    public void cacheResult(List<RewardPointsStatement> rewardPointsStatements)
    {
        for (RewardPointsStatement rewardPointsStatement : rewardPointsStatements)
        {
            if (dummyEntityCache.getResult(RewardPointsStatementImpl.class, rewardPointsStatement.getPrimaryKey()) == null)
            {
                cacheResult(rewardPointsStatement);
            }
        }
    }


    /**
     * Clears the cache for all reward points statements.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RewardPointsStatementImpl.class);
        dummyFinderCache.clearCache(RewardPointsStatementImpl.class);
    }


    /**
     * Clears the cache for the reward points statement.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RewardPointsStatement rewardPointsStatement)
    {
        dummyEntityCache.removeResult(RewardPointsStatementImpl.class, rewardPointsStatement);
    }


    @Override
    public void clearCache(List<RewardPointsStatement> rewardPointsStatements)
    {
        for (RewardPointsStatement rewardPointsStatement : rewardPointsStatements)
        {
            dummyEntityCache.removeResult(RewardPointsStatementImpl.class, rewardPointsStatement);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RewardPointsStatementImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RewardPointsStatementImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new reward points statement with the primary key. Does not add the reward
     * points statement to the database.
     *
     * @param historyIndex the primary key for the new reward points statement
     * @return the new reward points statement
     */
    @Override
    public RewardPointsStatement create(long historyIndex)
    {
        RewardPointsStatement rewardPointsStatement = new RewardPointsStatementImpl();
        rewardPointsStatement.setNew(true);
        rewardPointsStatement.setPrimaryKey(historyIndex);
        return rewardPointsStatement;
    }


    /**
     * Removes the reward points statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement that was removed
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    @Override
    public RewardPointsStatement remove(long historyIndex) throws NoSuchRewardPointsStatementException
    {
        return remove((Serializable) historyIndex);
    }


    /**
     * Removes the reward points statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the reward points statement
     * @return the reward points statement that was removed
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    @Override
    public RewardPointsStatement remove(Serializable primaryKey) throws NoSuchRewardPointsStatementException
    {
        Session session = null;
        try
        {
            session = openSession();
            RewardPointsStatement rewardPointsStatement = (RewardPointsStatement) session.get(RewardPointsStatementImpl.class, primaryKey);
            if (rewardPointsStatement == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRewardPointsStatementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(rewardPointsStatement);
        }
        catch (NoSuchRewardPointsStatementException noSuchEntityException)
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
    protected RewardPointsStatement removeImpl(RewardPointsStatement rewardPointsStatement)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(rewardPointsStatement))
            {
                rewardPointsStatement = (RewardPointsStatement) session.get(RewardPointsStatementImpl.class,
                        rewardPointsStatement.getPrimaryKeyObj());
            }
            if (rewardPointsStatement != null)
            {
                session.delete(rewardPointsStatement);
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
        if (rewardPointsStatement != null)
        {
            clearCache(rewardPointsStatement);
        }
        return rewardPointsStatement;
    }


    @Override
    public RewardPointsStatement updateImpl(RewardPointsStatement rewardPointsStatement)
    {
        boolean isNew = rewardPointsStatement.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(rewardPointsStatement);
            }
            else
            {
                rewardPointsStatement = (RewardPointsStatement) session.merge(rewardPointsStatement);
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
        dummyEntityCache.putResult(RewardPointsStatementImpl.class, rewardPointsStatement, false, true);
        if (isNew)
        {
            rewardPointsStatement.setNew(false);
        }
        rewardPointsStatement.resetOriginalValues();
        return rewardPointsStatement;
    }


    /**
     * Returns the reward points statement with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the reward points statement
     * @return the reward points statement
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    @Override
    public RewardPointsStatement findByPrimaryKey(Serializable primaryKey) throws NoSuchRewardPointsStatementException
    {
        RewardPointsStatement rewardPointsStatement = fetchByPrimaryKey(primaryKey);
        if (rewardPointsStatement == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRewardPointsStatementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return rewardPointsStatement;
    }


    /**
     * Returns the reward points statement with the primary key or throws a
     * <code>NoSuchRewardPointsStatementException</code> if it could not be found.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    @Override
    public RewardPointsStatement findByPrimaryKey(long historyIndex) throws NoSuchRewardPointsStatementException
    {
        return findByPrimaryKey((Serializable) historyIndex);
    }


    /**
     * Returns the reward points statement with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement, or <code>null</code> if a reward points
     *         statement with the primary key could not be found
     */
    @Override
    public RewardPointsStatement fetchByPrimaryKey(long historyIndex)
    {
        return fetchByPrimaryKey((Serializable) historyIndex);
    }


    /**
     * Returns all the reward points statements.
     *
     * @return the reward points statements
     */
    @Override
    public List<RewardPointsStatement> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @return the range of reward points statements
     */
    @Override
    public List<RewardPointsStatement> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of reward points statements
     */
    @Override
    public List<RewardPointsStatement> findAll(int start, int end, OrderByComparator<RewardPointsStatement> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of reward points statements
     */
    @Override
    public List<RewardPointsStatement> findAll(int start, int end, OrderByComparator<RewardPointsStatement> orderByComparator, boolean useFinderCache)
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
        List<RewardPointsStatement> list = null;
        if (useFinderCache)
        {
            list = (List<RewardPointsStatement>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_REWARDPOINTSSTATEMENT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_REWARDPOINTSSTATEMENT;
                sql = sql.concat(RewardPointsStatementModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RewardPointsStatement>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the reward points statements from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RewardPointsStatement rewardPointsStatement : findAll())
        {
            remove(rewardPointsStatement);
        }
    }


    /**
     * Returns the number of reward points statements.
     *
     * @return the number of reward points statements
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
                Query query = session.createQuery(_SQL_COUNT_REWARDPOINTSSTATEMENT);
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
        return "historyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_REWARDPOINTSSTATEMENT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RewardPointsStatementModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the reward points statement persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new RewardPointsStatementModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(RewardPointsStatementImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_REWARDPOINTSSTATEMENT = "SELECT rewardPointsStatement FROM RewardPointsStatement rewardPointsStatement";
    private static final String _SQL_COUNT_REWARDPOINTSSTATEMENT = "SELECT COUNT(rewardPointsStatement) FROM RewardPointsStatement rewardPointsStatement";
    private static final String _ORDER_BY_ENTITY_ALIAS = "rewardPointsStatement.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RewardPointsStatement exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(RewardPointsStatementPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"paymentNumber"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RewardPointsStatementModelArgumentsResolver implements ArgumentsResolver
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
            RewardPointsStatementModelImpl rewardPointsStatementModelImpl = (RewardPointsStatementModelImpl) baseModel;
            long columnBitmask = rewardPointsStatementModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(rewardPointsStatementModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= rewardPointsStatementModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(rewardPointsStatementModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RewardPointsStatementImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RewardPointsStatementTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RewardPointsStatementModelImpl rewardPointsStatementModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = rewardPointsStatementModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = rewardPointsStatementModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}