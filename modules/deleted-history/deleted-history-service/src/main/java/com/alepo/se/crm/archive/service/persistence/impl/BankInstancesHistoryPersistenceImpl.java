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
package com.alepo.se.crm.archive.service.persistence.impl;

import com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException;
import com.alepo.se.crm.archive.model.BankInstancesHistory;
import com.alepo.se.crm.archive.model.BankInstancesHistoryTable;
import com.alepo.se.crm.archive.model.impl.BankInstancesHistoryImpl;
import com.alepo.se.crm.archive.model.impl.BankInstancesHistoryModelImpl;
import com.alepo.se.crm.archive.service.persistence.BankInstancesHistoryPersistence;
import com.alepo.se.crm.archive.service.persistence.impl.constants.deletedhistoryPersistenceConstants;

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
 * The persistence implementation for the bank instances history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BankInstancesHistoryPersistence.class, BasePersistence.class})
public class BankInstancesHistoryPersistenceImpl extends BasePersistenceImpl<BankInstancesHistory> implements BankInstancesHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BankInstancesHistoryUtil</code> to access the bank instances history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BankInstancesHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public BankInstancesHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("bankInstanceIndex", "BankInstanceIndex");
        dbColumnNames.put("subscriptionIndex", "SubscriptionIndex");
        dbColumnNames.put("bankTypeIndex", "BankTypeIndex");
        dbColumnNames.put("crmSystemId", "CrmSystemId");
        dbColumnNames.put("balance", "Balance");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("validityDate", "ValidityDate");
        dbColumnNames.put("accumulatedUsage", "AccumulatedUsage");
        dbColumnNames.put("creditLimit", "CreditLimit");
        dbColumnNames.put("creditLine", "CreditLine");
        dbColumnNames.put("associatedServices", "AssociatedServices");
        dbColumnNames.put("isUnlimitedBank", "IsUnlimitedBank");
        dbColumnNames.put("reservedUnits", "ReservedUnits");
        dbColumnNames.put("subscriptionIdentifierIndex", "SubscriptionIdentifierIndex");
        dbColumnNames.put("features", "Features");
        dbColumnNames.put("previousBalance", "PreviousBalance");
        dbColumnNames.put("recurringBalance", "RecurringBalance");
        dbColumnNames.put("historyDate", "HistoryDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(BankInstancesHistory.class);
        setModelImplClass(BankInstancesHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(BankInstancesHistoryTable.INSTANCE);
    }


    /**
     * Caches the bank instances history in the entity cache if it is enabled.
     *
     * @param bankInstancesHistory the bank instances history
     */
    @Override
    public void cacheResult(BankInstancesHistory bankInstancesHistory)
    {
        dummyEntityCache.putResult(BankInstancesHistoryImpl.class, bankInstancesHistory.getPrimaryKey(), bankInstancesHistory);
    }


    /**
     * Caches the bank instances histories in the entity cache if it is enabled.
     *
     * @param bankInstancesHistories the bank instances histories
     */
    @Override
    public void cacheResult(List<BankInstancesHistory> bankInstancesHistories)
    {
        for (BankInstancesHistory bankInstancesHistory : bankInstancesHistories)
        {
            if (dummyEntityCache.getResult(BankInstancesHistoryImpl.class, bankInstancesHistory.getPrimaryKey()) == null)
            {
                cacheResult(bankInstancesHistory);
            }
        }
    }


    /**
     * Clears the cache for all bank instances histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BankInstancesHistoryImpl.class);
        dummyFinderCache.clearCache(BankInstancesHistoryImpl.class);
    }


    /**
     * Clears the cache for the bank instances history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BankInstancesHistory bankInstancesHistory)
    {
        dummyEntityCache.removeResult(BankInstancesHistoryImpl.class, bankInstancesHistory);
    }


    @Override
    public void clearCache(List<BankInstancesHistory> bankInstancesHistories)
    {
        for (BankInstancesHistory bankInstancesHistory : bankInstancesHistories)
        {
            dummyEntityCache.removeResult(BankInstancesHistoryImpl.class, bankInstancesHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BankInstancesHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BankInstancesHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new bank instances history with the primary key. Does not add the bank
     * instances history to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances history
     * @return the new bank instances history
     */
    @Override
    public BankInstancesHistory create(long bankInstanceIndex)
    {
        BankInstancesHistory bankInstancesHistory = new BankInstancesHistoryImpl();
        bankInstancesHistory.setNew(true);
        bankInstancesHistory.setPrimaryKey(bankInstanceIndex);
        return bankInstancesHistory;
    }


    /**
     * Removes the bank instances history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history that was removed
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    @Override
    public BankInstancesHistory remove(long bankInstanceIndex) throws NoSuchBankInstancesHistoryException
    {
        return remove((Serializable) bankInstanceIndex);
    }


    /**
     * Removes the bank instances history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the bank instances history
     * @return the bank instances history that was removed
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    @Override
    public BankInstancesHistory remove(Serializable primaryKey) throws NoSuchBankInstancesHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            BankInstancesHistory bankInstancesHistory = (BankInstancesHistory) session.get(BankInstancesHistoryImpl.class, primaryKey);
            if (bankInstancesHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBankInstancesHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(bankInstancesHistory);
        }
        catch (NoSuchBankInstancesHistoryException noSuchEntityException)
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
    protected BankInstancesHistory removeImpl(BankInstancesHistory bankInstancesHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(bankInstancesHistory))
            {
                bankInstancesHistory = (BankInstancesHistory) session.get(BankInstancesHistoryImpl.class, bankInstancesHistory.getPrimaryKeyObj());
            }
            if (bankInstancesHistory != null)
            {
                session.delete(bankInstancesHistory);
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
        if (bankInstancesHistory != null)
        {
            clearCache(bankInstancesHistory);
        }
        return bankInstancesHistory;
    }


    @Override
    public BankInstancesHistory updateImpl(BankInstancesHistory bankInstancesHistory)
    {
        boolean isNew = bankInstancesHistory.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(bankInstancesHistory);
            }
            else
            {
                bankInstancesHistory = (BankInstancesHistory) session.merge(bankInstancesHistory);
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
        dummyEntityCache.putResult(BankInstancesHistoryImpl.class, bankInstancesHistory, false, true);
        if (isNew)
        {
            bankInstancesHistory.setNew(false);
        }
        bankInstancesHistory.resetOriginalValues();
        return bankInstancesHistory;
    }


    /**
     * Returns the bank instances history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bank instances history
     * @return the bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    @Override
    public BankInstancesHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchBankInstancesHistoryException
    {
        BankInstancesHistory bankInstancesHistory = fetchByPrimaryKey(primaryKey);
        if (bankInstancesHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBankInstancesHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return bankInstancesHistory;
    }


    /**
     * Returns the bank instances history with the primary key or throws a
     * <code>NoSuchBankInstancesHistoryException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    @Override
    public BankInstancesHistory findByPrimaryKey(long bankInstanceIndex) throws NoSuchBankInstancesHistoryException
    {
        return findByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns the bank instances history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history, or <code>null</code> if a bank instances
     *         history with the primary key could not be found
     */
    @Override
    public BankInstancesHistory fetchByPrimaryKey(long bankInstanceIndex)
    {
        return fetchByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns all the bank instances histories.
     *
     * @return the bank instances histories
     */
    @Override
    public List<BankInstancesHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of bank instances histories
     */
    @Override
    public List<BankInstancesHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank instances histories
     */
    @Override
    public List<BankInstancesHistory> findAll(int start, int end, OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank instances histories
     */
    @Override
    public List<BankInstancesHistory> findAll(int start, int end, OrderByComparator<BankInstancesHistory> orderByComparator, boolean useFinderCache)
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
        List<BankInstancesHistory> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstancesHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BANKINSTANCESHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BANKINSTANCESHISTORY;
                sql = sql.concat(BankInstancesHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BankInstancesHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bank instances histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BankInstancesHistory bankInstancesHistory : findAll())
        {
            remove(bankInstancesHistory);
        }
    }


    /**
     * Returns the number of bank instances histories.
     *
     * @return the number of bank instances histories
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
                Query query = session.createQuery(_SQL_COUNT_BANKINSTANCESHISTORY);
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
        return "BankInstanceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BANKINSTANCESHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BankInstancesHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bank instances history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new BankInstancesHistoryModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(BankInstancesHistoryImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_BANKINSTANCESHISTORY = "SELECT bankInstancesHistory FROM BankInstancesHistory bankInstancesHistory";
    private static final String _SQL_COUNT_BANKINSTANCESHISTORY = "SELECT COUNT(bankInstancesHistory) FROM BankInstancesHistory bankInstancesHistory";
    private static final String _ORDER_BY_ENTITY_ALIAS = "bankInstancesHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BankInstancesHistory exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(BankInstancesHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"bankInstanceIndex", "subscriptionIndex", "bankTypeIndex",
            "crmSystemId", "balance", "startDate", "validityDate", "accumulatedUsage", "creditLimit", "creditLine", "associatedServices",
            "isUnlimitedBank", "reservedUnits", "subscriptionIdentifierIndex", "features", "previousBalance", "recurringBalance", "historyDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BankInstancesHistoryModelArgumentsResolver implements ArgumentsResolver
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
            BankInstancesHistoryModelImpl bankInstancesHistoryModelImpl = (BankInstancesHistoryModelImpl) baseModel;
            long columnBitmask = bankInstancesHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(bankInstancesHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= bankInstancesHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(bankInstancesHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BankInstancesHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BankInstancesHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BankInstancesHistoryModelImpl bankInstancesHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = bankInstancesHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = bankInstancesHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}