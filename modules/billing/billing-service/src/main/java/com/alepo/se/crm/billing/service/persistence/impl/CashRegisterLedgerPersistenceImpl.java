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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchCashRegisterLedgerException;
import com.alepo.se.crm.billing.model.CashRegisterLedger;
import com.alepo.se.crm.billing.model.CashRegisterLedgerTable;
import com.alepo.se.crm.billing.model.impl.CashRegisterLedgerImpl;
import com.alepo.se.crm.billing.model.impl.CashRegisterLedgerModelImpl;
import com.alepo.se.crm.billing.service.persistence.CashRegisterLedgerPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the cash register ledger service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CashRegisterLedgerPersistence.class, BasePersistence.class})
public class CashRegisterLedgerPersistenceImpl extends BasePersistenceImpl<CashRegisterLedger> implements CashRegisterLedgerPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CashRegisterLedgerUtil</code> to access the cash register ledger persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CashRegisterLedgerImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public CashRegisterLedgerPersistenceImpl()
    {
        setModelClass(CashRegisterLedger.class);
        setModelImplClass(CashRegisterLedgerImpl.class);
        setModelPKClass(long.class);
        setTable(CashRegisterLedgerTable.INSTANCE);
    }


    /**
     * Caches the cash register ledger in the entity cache if it is enabled.
     *
     * @param cashRegisterLedger the cash register ledger
     */
    @Override
    public void cacheResult(CashRegisterLedger cashRegisterLedger)
    {
        dummyEntityCache.putResult(CashRegisterLedgerImpl.class, cashRegisterLedger.getPrimaryKey(), cashRegisterLedger);
    }


    /**
     * Caches the cash register ledgers in the entity cache if it is enabled.
     *
     * @param cashRegisterLedgers the cash register ledgers
     */
    @Override
    public void cacheResult(List<CashRegisterLedger> cashRegisterLedgers)
    {
        for (CashRegisterLedger cashRegisterLedger : cashRegisterLedgers)
        {
            if (dummyEntityCache.getResult(CashRegisterLedgerImpl.class, cashRegisterLedger.getPrimaryKey()) == null)
            {
                cacheResult(cashRegisterLedger);
            }
        }
    }


    /**
     * Clears the cache for all cash register ledgers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CashRegisterLedgerImpl.class);
        dummyFinderCache.clearCache(CashRegisterLedgerImpl.class);
    }


    /**
     * Clears the cache for the cash register ledger.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CashRegisterLedger cashRegisterLedger)
    {
        dummyEntityCache.removeResult(CashRegisterLedgerImpl.class, cashRegisterLedger);
    }


    @Override
    public void clearCache(List<CashRegisterLedger> cashRegisterLedgers)
    {
        for (CashRegisterLedger cashRegisterLedger : cashRegisterLedgers)
        {
            dummyEntityCache.removeResult(CashRegisterLedgerImpl.class, cashRegisterLedger);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CashRegisterLedgerImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CashRegisterLedgerImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new cash register ledger with the primary key. Does not add the cash
     * register ledger to the database.
     *
     * @param ledgerIndex the primary key for the new cash register ledger
     * @return the new cash register ledger
     */
    @Override
    public CashRegisterLedger create(long ledgerIndex)
    {
        CashRegisterLedger cashRegisterLedger = new CashRegisterLedgerImpl();
        cashRegisterLedger.setNew(true);
        cashRegisterLedger.setPrimaryKey(ledgerIndex);
        return cashRegisterLedger;
    }


    /**
     * Removes the cash register ledger with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger that was removed
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    @Override
    public CashRegisterLedger remove(long ledgerIndex) throws NoSuchCashRegisterLedgerException
    {
        return remove((Serializable) ledgerIndex);
    }


    /**
     * Removes the cash register ledger with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the cash register ledger
     * @return the cash register ledger that was removed
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    @Override
    public CashRegisterLedger remove(Serializable primaryKey) throws NoSuchCashRegisterLedgerException
    {
        Session session = null;
        try
        {
            session = openSession();
            CashRegisterLedger cashRegisterLedger = (CashRegisterLedger) session.get(CashRegisterLedgerImpl.class, primaryKey);
            if (cashRegisterLedger == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCashRegisterLedgerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(cashRegisterLedger);
        }
        catch (NoSuchCashRegisterLedgerException noSuchEntityException)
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
    protected CashRegisterLedger removeImpl(CashRegisterLedger cashRegisterLedger)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(cashRegisterLedger))
            {
                cashRegisterLedger = (CashRegisterLedger) session.get(CashRegisterLedgerImpl.class, cashRegisterLedger.getPrimaryKeyObj());
            }
            if (cashRegisterLedger != null)
            {
                session.delete(cashRegisterLedger);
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
        if (cashRegisterLedger != null)
        {
            clearCache(cashRegisterLedger);
        }
        return cashRegisterLedger;
    }


    @Override
    public CashRegisterLedger updateImpl(CashRegisterLedger cashRegisterLedger)
    {
        boolean isNew = cashRegisterLedger.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(cashRegisterLedger);
            }
            else
            {
                cashRegisterLedger = (CashRegisterLedger) session.merge(cashRegisterLedger);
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
        dummyEntityCache.putResult(CashRegisterLedgerImpl.class, cashRegisterLedger, false, true);
        if (isNew)
        {
            cashRegisterLedger.setNew(false);
        }
        cashRegisterLedger.resetOriginalValues();
        return cashRegisterLedger;
    }


    /**
     * Returns the cash register ledger with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    @Override
    public CashRegisterLedger findByPrimaryKey(Serializable primaryKey) throws NoSuchCashRegisterLedgerException
    {
        CashRegisterLedger cashRegisterLedger = fetchByPrimaryKey(primaryKey);
        if (cashRegisterLedger == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCashRegisterLedgerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return cashRegisterLedger;
    }


    /**
     * Returns the cash register ledger with the primary key or throws a
     * <code>NoSuchCashRegisterLedgerException</code> if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws NoSuchCashRegisterLedgerException if a cash register ledger with the
     *             primary key could not be found
     */
    @Override
    public CashRegisterLedger findByPrimaryKey(long ledgerIndex) throws NoSuchCashRegisterLedgerException
    {
        return findByPrimaryKey((Serializable) ledgerIndex);
    }


    /**
     * Returns the cash register ledger with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger, or <code>null</code> if a cash register ledger
     *         with the primary key could not be found
     */
    @Override
    public CashRegisterLedger fetchByPrimaryKey(long ledgerIndex)
    {
        return fetchByPrimaryKey((Serializable) ledgerIndex);
    }


    /**
     * Returns all the cash register ledgers.
     *
     * @return the cash register ledgers
     */
    @Override
    public List<CashRegisterLedger> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of cash register ledgers
     */
    @Override
    public List<CashRegisterLedger> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash register ledgers
     */
    @Override
    public List<CashRegisterLedger> findAll(int start, int end, OrderByComparator<CashRegisterLedger> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the cash register ledgers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash register ledgers
     */
    @Override
    public List<CashRegisterLedger> findAll(int start, int end, OrderByComparator<CashRegisterLedger> orderByComparator, boolean useFinderCache)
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
        List<CashRegisterLedger> list = null;
        if (useFinderCache)
        {
            list = (List<CashRegisterLedger>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CASHREGISTERLEDGER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CASHREGISTERLEDGER;
                sql = sql.concat(CashRegisterLedgerModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CashRegisterLedger>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the cash register ledgers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CashRegisterLedger cashRegisterLedger : findAll())
        {
            remove(cashRegisterLedger);
        }
    }


    /**
     * Returns the number of cash register ledgers.
     *
     * @return the number of cash register ledgers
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
                Query query = session.createQuery(_SQL_COUNT_CASHREGISTERLEDGER);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "ledgerIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CASHREGISTERLEDGER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CashRegisterLedgerModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the cash register ledger persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CashRegisterLedgerModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(CashRegisterLedgerImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CASHREGISTERLEDGER = "SELECT cashRegisterLedger FROM CashRegisterLedger cashRegisterLedger";
    private static final String _SQL_COUNT_CASHREGISTERLEDGER = "SELECT COUNT(cashRegisterLedger) FROM CashRegisterLedger cashRegisterLedger";
    private static final String _ORDER_BY_ENTITY_ALIAS = "cashRegisterLedger.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CashRegisterLedger exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(CashRegisterLedgerPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CashRegisterLedgerModelArgumentsResolver implements ArgumentsResolver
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
            CashRegisterLedgerModelImpl cashRegisterLedgerModelImpl = (CashRegisterLedgerModelImpl) baseModel;
            long columnBitmask = cashRegisterLedgerModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(cashRegisterLedgerModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= cashRegisterLedgerModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(cashRegisterLedgerModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CashRegisterLedgerImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CashRegisterLedgerTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CashRegisterLedgerModelImpl cashRegisterLedgerModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = cashRegisterLedgerModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = cashRegisterLedgerModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}