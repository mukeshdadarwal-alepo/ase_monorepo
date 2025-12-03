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

import com.alepo.se.administrator.exception.NoSuchTransactionHandlerException;
import com.alepo.se.administrator.model.TransactionHandler;
import com.alepo.se.administrator.model.TransactionHandlerTable;
import com.alepo.se.administrator.model.impl.TransactionHandlerImpl;
import com.alepo.se.administrator.model.impl.TransactionHandlerModelImpl;
import com.alepo.se.administrator.service.persistence.TransactionHandlerPersistence;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
 * The persistence implementation for the transaction handler service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TransactionHandlerPersistence.class, BasePersistence.class})
public class TransactionHandlerPersistenceImpl extends BasePersistenceImpl<TransactionHandler> implements TransactionHandlerPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TransactionHandlerUtil</code> to access the transaction handler persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TransactionHandlerImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public TransactionHandlerPersistenceImpl()
    {
        setModelClass(TransactionHandler.class);
        setModelImplClass(TransactionHandlerImpl.class);
        setModelPKClass(long.class);
        setTable(TransactionHandlerTable.INSTANCE);
    }


    /**
     * Caches the transaction handler in the entity cache if it is enabled.
     *
     * @param transactionHandler the transaction handler
     */
    @Override
    public void cacheResult(TransactionHandler transactionHandler)
    {
        entityCache.putResult(TransactionHandlerImpl.class, transactionHandler.getPrimaryKey(), transactionHandler);
    }


    /**
     * Caches the transaction handlers in the entity cache if it is enabled.
     *
     * @param transactionHandlers the transaction handlers
     */
    @Override
    public void cacheResult(List<TransactionHandler> transactionHandlers)
    {
        for (TransactionHandler transactionHandler : transactionHandlers)
        {
            if (entityCache.getResult(TransactionHandlerImpl.class, transactionHandler.getPrimaryKey()) == null)
            {
                cacheResult(transactionHandler);
            }
        }
    }


    /**
     * Clears the cache for all transaction handlers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(TransactionHandlerImpl.class);
        finderCache.clearCache(TransactionHandlerImpl.class);
    }


    /**
     * Clears the cache for the transaction handler.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TransactionHandler transactionHandler)
    {
        entityCache.removeResult(TransactionHandlerImpl.class, transactionHandler);
    }


    @Override
    public void clearCache(List<TransactionHandler> transactionHandlers)
    {
        for (TransactionHandler transactionHandler : transactionHandlers)
        {
            entityCache.removeResult(TransactionHandlerImpl.class, transactionHandler);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(TransactionHandlerImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(TransactionHandlerImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new transaction handler with the primary key. Does not add the
     * transaction handler to the database.
     *
     * @param queryId the primary key for the new transaction handler
     * @return the new transaction handler
     */
    @Override
    public TransactionHandler create(long queryId)
    {
        TransactionHandler transactionHandler = new TransactionHandlerImpl();
        transactionHandler.setNew(true);
        transactionHandler.setPrimaryKey(queryId);
        transactionHandler.setCompanyId(CompanyThreadLocal.getCompanyId());
        return transactionHandler;
    }


    /**
     * Removes the transaction handler with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler that was removed
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    @Override
    public TransactionHandler remove(long queryId) throws NoSuchTransactionHandlerException
    {
        return remove((Serializable) queryId);
    }


    /**
     * Removes the transaction handler with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the transaction handler
     * @return the transaction handler that was removed
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    @Override
    public TransactionHandler remove(Serializable primaryKey) throws NoSuchTransactionHandlerException
    {
        Session session = null;
        try
        {
            session = openSession();
            TransactionHandler transactionHandler = (TransactionHandler) session.get(TransactionHandlerImpl.class, primaryKey);
            if (transactionHandler == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTransactionHandlerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(transactionHandler);
        }
        catch (NoSuchTransactionHandlerException noSuchEntityException)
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
    protected TransactionHandler removeImpl(TransactionHandler transactionHandler)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(transactionHandler))
            {
                transactionHandler = (TransactionHandler) session.get(TransactionHandlerImpl.class, transactionHandler.getPrimaryKeyObj());
            }
            if (transactionHandler != null)
            {
                session.delete(transactionHandler);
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
        if (transactionHandler != null)
        {
            clearCache(transactionHandler);
        }
        return transactionHandler;
    }


    @Override
    public TransactionHandler updateImpl(TransactionHandler transactionHandler)
    {
        boolean isNew = transactionHandler.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(transactionHandler);
            }
            else
            {
                transactionHandler = (TransactionHandler) session.merge(transactionHandler);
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
        entityCache.putResult(TransactionHandlerImpl.class, transactionHandler, false, true);
        if (isNew)
        {
            transactionHandler.setNew(false);
        }
        transactionHandler.resetOriginalValues();
        return transactionHandler;
    }


    /**
     * Returns the transaction handler with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the transaction handler
     * @return the transaction handler
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    @Override
    public TransactionHandler findByPrimaryKey(Serializable primaryKey) throws NoSuchTransactionHandlerException
    {
        TransactionHandler transactionHandler = fetchByPrimaryKey(primaryKey);
        if (transactionHandler == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTransactionHandlerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return transactionHandler;
    }


    /**
     * Returns the transaction handler with the primary key or throws a
     * <code>NoSuchTransactionHandlerException</code> if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler
     * @throws NoSuchTransactionHandlerException if a transaction handler with the primary
     *             key could not be found
     */
    @Override
    public TransactionHandler findByPrimaryKey(long queryId) throws NoSuchTransactionHandlerException
    {
        return findByPrimaryKey((Serializable) queryId);
    }


    /**
     * Returns the transaction handler with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler, or <code>null</code> if a transaction handler with
     *         the primary key could not be found
     */
    @Override
    public TransactionHandler fetchByPrimaryKey(long queryId)
    {
        return fetchByPrimaryKey((Serializable) queryId);
    }


    /**
     * Returns all the transaction handlers.
     *
     * @return the transaction handlers
     */
    @Override
    public List<TransactionHandler> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @return the range of transaction handlers
     */
    @Override
    public List<TransactionHandler> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of transaction handlers
     */
    @Override
    public List<TransactionHandler> findAll(int start, int end, OrderByComparator<TransactionHandler> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the transaction handlers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of transaction handlers
     */
    @Override
    public List<TransactionHandler> findAll(int start, int end, OrderByComparator<TransactionHandler> orderByComparator, boolean useFinderCache)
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
        List<TransactionHandler> list = null;
        if (useFinderCache)
        {
            list = (List<TransactionHandler>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TRANSACTIONHANDLER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TRANSACTIONHANDLER;
                sql = sql.concat(TransactionHandlerModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TransactionHandler>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the transaction handlers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TransactionHandler transactionHandler : findAll())
        {
            remove(transactionHandler);
        }
    }


    /**
     * Returns the number of transaction handlers.
     *
     * @return the number of transaction handlers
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
                Query query = session.createQuery(_SQL_COUNT_TRANSACTIONHANDLER);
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
        return "queryId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TRANSACTIONHANDLER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TransactionHandlerModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the transaction handler persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TransactionHandlerModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(TransactionHandlerImpl.class.getName());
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
    private static final String _SQL_SELECT_TRANSACTIONHANDLER = "SELECT transactionHandler FROM TransactionHandler transactionHandler";
    private static final String _SQL_COUNT_TRANSACTIONHANDLER = "SELECT COUNT(transactionHandler) FROM TransactionHandler transactionHandler";
    private static final String _ORDER_BY_ENTITY_ALIAS = "transactionHandler.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TransactionHandler exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(TransactionHandlerPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TransactionHandlerModelArgumentsResolver implements ArgumentsResolver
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
            TransactionHandlerModelImpl transactionHandlerModelImpl = (TransactionHandlerModelImpl) baseModel;
            long columnBitmask = transactionHandlerModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(transactionHandlerModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= transactionHandlerModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(transactionHandlerModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TransactionHandlerImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TransactionHandlerTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TransactionHandlerModelImpl transactionHandlerModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = transactionHandlerModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = transactionHandlerModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}