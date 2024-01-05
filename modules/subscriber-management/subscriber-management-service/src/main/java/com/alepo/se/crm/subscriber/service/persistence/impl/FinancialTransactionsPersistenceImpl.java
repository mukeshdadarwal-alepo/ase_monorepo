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

import com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;
import com.alepo.se.crm.subscriber.model.FinancialTransactionsTable;
import com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsImpl;
import com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.FinancialTransactionsPersistence;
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
 * The persistence implementation for the financial transactions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FinancialTransactionsPersistence.class, BasePersistence.class})
public class FinancialTransactionsPersistenceImpl extends BasePersistenceImpl<FinancialTransactions> implements FinancialTransactionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>FinancialTransactionsUtil</code> to access the financial transactions
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FinancialTransactionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public FinancialTransactionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "userIndex");
        dbColumnNames.put("totalInPreferredCurrency", "totalinpreferredcurrency");
        dbColumnNames.put("isActive", "IsActive");
        dbColumnNames.put("lastUpdateDate", "LastUpdateDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(FinancialTransactions.class);
        setModelImplClass(FinancialTransactionsImpl.class);
        setModelPKClass(long.class);
        setTable(FinancialTransactionsTable.INSTANCE);
    }


    /**
     * Caches the financial transactions in the entity cache if it is enabled.
     *
     * @param financialTransactions the financial transactions
     */
    @Override
    public void cacheResult(FinancialTransactions financialTransactions)
    {
        entityCache.putResult(FinancialTransactionsImpl.class, financialTransactions.getPrimaryKey(), financialTransactions);
    }


    /**
     * Caches the financial transactionses in the entity cache if it is enabled.
     *
     * @param financialTransactionses the financial transactionses
     */
    @Override
    public void cacheResult(List<FinancialTransactions> financialTransactionses)
    {
        for (FinancialTransactions financialTransactions : financialTransactionses)
        {
            if (entityCache.getResult(FinancialTransactionsImpl.class, financialTransactions.getPrimaryKey()) == null)
            {
                cacheResult(financialTransactions);
            }
        }
    }


    /**
     * Clears the cache for all financial transactionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(FinancialTransactionsImpl.class);
        finderCache.clearCache(FinancialTransactionsImpl.class);
    }


    /**
     * Clears the cache for the financial transactions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FinancialTransactions financialTransactions)
    {
        entityCache.removeResult(FinancialTransactionsImpl.class, financialTransactions);
    }


    @Override
    public void clearCache(List<FinancialTransactions> financialTransactionses)
    {
        for (FinancialTransactions financialTransactions : financialTransactionses)
        {
            entityCache.removeResult(FinancialTransactionsImpl.class, financialTransactions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(FinancialTransactionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(FinancialTransactionsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new financial transactions with the primary key. Does not add the
     * financial transactions to the database.
     *
     * @param financialTransactionIndex the primary key for the new financial transactions
     * @return the new financial transactions
     */
    @Override
    public FinancialTransactions create(long financialTransactionIndex)
    {
        FinancialTransactions financialTransactions = new FinancialTransactionsImpl();
        financialTransactions.setNew(true);
        financialTransactions.setPrimaryKey(financialTransactionIndex);
        return financialTransactions;
    }


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions remove(long financialTransactionIndex) throws NoSuchFinancialTransactionsException
    {
        return remove((Serializable) financialTransactionIndex);
    }


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions remove(Serializable primaryKey) throws NoSuchFinancialTransactionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            FinancialTransactions financialTransactions = (FinancialTransactions) session.get(FinancialTransactionsImpl.class, primaryKey);
            if (financialTransactions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFinancialTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(financialTransactions);
        }
        catch (NoSuchFinancialTransactionsException noSuchEntityException)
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
    protected FinancialTransactions removeImpl(FinancialTransactions financialTransactions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(financialTransactions))
            {
                financialTransactions = (FinancialTransactions) session.get(FinancialTransactionsImpl.class,
                        financialTransactions.getPrimaryKeyObj());
            }
            if (financialTransactions != null)
            {
                session.delete(financialTransactions);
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
        if (financialTransactions != null)
        {
            clearCache(financialTransactions);
        }
        return financialTransactions;
    }


    @Override
    public FinancialTransactions updateImpl(FinancialTransactions financialTransactions)
    {
        boolean isNew = financialTransactions.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(financialTransactions);
            }
            else
            {
                financialTransactions = (FinancialTransactions) session.merge(financialTransactions);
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
        entityCache.putResult(FinancialTransactionsImpl.class, financialTransactions, false, true);
        if (isNew)
        {
            financialTransactions.setNew(false);
        }
        financialTransactions.resetOriginalValues();
        return financialTransactions;
    }


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions findByPrimaryKey(Serializable primaryKey) throws NoSuchFinancialTransactionsException
    {
        FinancialTransactions financialTransactions = fetchByPrimaryKey(primaryKey);
        if (financialTransactions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFinancialTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return financialTransactions;
    }


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>NoSuchFinancialTransactionsException</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions findByPrimaryKey(long financialTransactionIndex) throws NoSuchFinancialTransactionsException
    {
        return findByPrimaryKey((Serializable) financialTransactionIndex);
    }


    /**
     * Returns the financial transactions with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions, or <code>null</code> if a financial
     *         transactions with the primary key could not be found
     */
    @Override
    public FinancialTransactions fetchByPrimaryKey(long financialTransactionIndex)
    {
        return fetchByPrimaryKey((Serializable) financialTransactionIndex);
    }


    /**
     * Returns all the financial transactionses.
     *
     * @return the financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator, boolean useFinderCache)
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
        List<FinancialTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<FinancialTransactions>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FINANCIALTRANSACTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FINANCIALTRANSACTIONS;
                sql = sql.concat(FinancialTransactionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FinancialTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the financial transactionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FinancialTransactions financialTransactions : findAll())
        {
            remove(financialTransactions);
        }
    }


    /**
     * Returns the number of financial transactionses.
     *
     * @return the number of financial transactionses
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
                Query query = session.createQuery(_SQL_COUNT_FINANCIALTRANSACTIONS);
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
        return "financialTransactionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FINANCIALTRANSACTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FinancialTransactionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the financial transactions persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new FinancialTransactionsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(FinancialTransactionsImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_FINANCIALTRANSACTIONS = "SELECT financialTransactions FROM FinancialTransactions financialTransactions";
    private static final String _SQL_COUNT_FINANCIALTRANSACTIONS = "SELECT COUNT(financialTransactions) FROM FinancialTransactions financialTransactions";
    private static final String _ORDER_BY_ENTITY_ALIAS = "financialTransactions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FinancialTransactions exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(FinancialTransactionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"subscriberIndex", "totalInPreferredCurrency", "isActive", "lastUpdateDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FinancialTransactionsModelArgumentsResolver implements ArgumentsResolver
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
            FinancialTransactionsModelImpl financialTransactionsModelImpl = (FinancialTransactionsModelImpl) baseModel;
            long columnBitmask = financialTransactionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(financialTransactionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= financialTransactionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(financialTransactionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FinancialTransactionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FinancialTransactionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FinancialTransactionsModelImpl financialTransactionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = financialTransactionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = financialTransactionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}