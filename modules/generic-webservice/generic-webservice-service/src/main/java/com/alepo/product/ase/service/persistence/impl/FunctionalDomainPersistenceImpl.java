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
package com.alepo.product.ase.service.persistence.impl;

import com.alepo.product.ase.exception.NoSuchFunctionalDomainException;
import com.alepo.product.ase.model.FunctionalDomain;
import com.alepo.product.ase.model.FunctionalDomainTable;
import com.alepo.product.ase.model.impl.FunctionalDomainImpl;
import com.alepo.product.ase.model.impl.FunctionalDomainModelImpl;
import com.alepo.product.ase.service.persistence.FunctionalDomainPersistence;
import com.alepo.product.ase.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the functional domain service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FunctionalDomainPersistence.class, BasePersistence.class})
public class FunctionalDomainPersistenceImpl extends BasePersistenceImpl<FunctionalDomain> implements FunctionalDomainPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>FunctionalDomainUtil</code> to access the functional domain persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FunctionalDomainImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public FunctionalDomainPersistenceImpl()
    {
        setModelClass(FunctionalDomain.class);
        setModelImplClass(FunctionalDomainImpl.class);
        setModelPKClass(long.class);
        setTable(FunctionalDomainTable.INSTANCE);
    }


    /**
     * Caches the functional domain in the entity cache if it is enabled.
     *
     * @param functionalDomain the functional domain
     */
    @Override
    public void cacheResult(FunctionalDomain functionalDomain)
    {
        entityCache.putResult(FunctionalDomainImpl.class, functionalDomain.getPrimaryKey(), functionalDomain);
    }


    /**
     * Caches the functional domains in the entity cache if it is enabled.
     *
     * @param functionalDomains the functional domains
     */
    @Override
    public void cacheResult(List<FunctionalDomain> functionalDomains)
    {
        for (FunctionalDomain functionalDomain : functionalDomains)
        {
            if (entityCache.getResult(FunctionalDomainImpl.class, functionalDomain.getPrimaryKey()) == null)
            {
                cacheResult(functionalDomain);
            }
        }
    }


    /**
     * Clears the cache for all functional domains.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(FunctionalDomainImpl.class);
        finderCache.clearCache(FunctionalDomainImpl.class);
    }


    /**
     * Clears the cache for the functional domain.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FunctionalDomain functionalDomain)
    {
        entityCache.removeResult(FunctionalDomainImpl.class, functionalDomain);
    }


    @Override
    public void clearCache(List<FunctionalDomain> functionalDomains)
    {
        for (FunctionalDomain functionalDomain : functionalDomains)
        {
            entityCache.removeResult(FunctionalDomainImpl.class, functionalDomain);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(FunctionalDomainImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(FunctionalDomainImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new functional domain with the primary key. Does not add the functional
     * domain to the database.
     *
     * @param WebserivceIndex the primary key for the new functional domain
     * @return the new functional domain
     */
    @Override
    public FunctionalDomain create(long WebserivceIndex)
    {
        FunctionalDomain functionalDomain = new FunctionalDomainImpl();
        functionalDomain.setNew(true);
        functionalDomain.setPrimaryKey(WebserivceIndex);
        return functionalDomain;
    }


    /**
     * Removes the functional domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain that was removed
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    @Override
    public FunctionalDomain remove(long WebserivceIndex) throws NoSuchFunctionalDomainException
    {
        return remove((Serializable) WebserivceIndex);
    }


    /**
     * Removes the functional domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the functional domain
     * @return the functional domain that was removed
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    @Override
    public FunctionalDomain remove(Serializable primaryKey) throws NoSuchFunctionalDomainException
    {
        Session session = null;
        try
        {
            session = openSession();
            FunctionalDomain functionalDomain = (FunctionalDomain) session.get(FunctionalDomainImpl.class, primaryKey);
            if (functionalDomain == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFunctionalDomainException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(functionalDomain);
        }
        catch (NoSuchFunctionalDomainException noSuchEntityException)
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
    protected FunctionalDomain removeImpl(FunctionalDomain functionalDomain)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(functionalDomain))
            {
                functionalDomain = (FunctionalDomain) session.get(FunctionalDomainImpl.class, functionalDomain.getPrimaryKeyObj());
            }
            if (functionalDomain != null)
            {
                session.delete(functionalDomain);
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
        if (functionalDomain != null)
        {
            clearCache(functionalDomain);
        }
        return functionalDomain;
    }


    @Override
    public FunctionalDomain updateImpl(FunctionalDomain functionalDomain)
    {
        boolean isNew = functionalDomain.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(functionalDomain);
            }
            else
            {
                functionalDomain = (FunctionalDomain) session.merge(functionalDomain);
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
        entityCache.putResult(FunctionalDomainImpl.class, functionalDomain, false, true);
        if (isNew)
        {
            functionalDomain.setNew(false);
        }
        functionalDomain.resetOriginalValues();
        return functionalDomain;
    }


    /**
     * Returns the functional domain with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the functional domain
     * @return the functional domain
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    @Override
    public FunctionalDomain findByPrimaryKey(Serializable primaryKey) throws NoSuchFunctionalDomainException
    {
        FunctionalDomain functionalDomain = fetchByPrimaryKey(primaryKey);
        if (functionalDomain == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFunctionalDomainException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return functionalDomain;
    }


    /**
     * Returns the functional domain with the primary key or throws a
     * <code>NoSuchFunctionalDomainException</code> if it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    @Override
    public FunctionalDomain findByPrimaryKey(long WebserivceIndex) throws NoSuchFunctionalDomainException
    {
        return findByPrimaryKey((Serializable) WebserivceIndex);
    }


    /**
     * Returns the functional domain with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain, or <code>null</code> if a functional domain with the
     *         primary key could not be found
     */
    @Override
    public FunctionalDomain fetchByPrimaryKey(long WebserivceIndex)
    {
        return fetchByPrimaryKey((Serializable) WebserivceIndex);
    }


    /**
     * Returns all the functional domains.
     *
     * @return the functional domains
     */
    @Override
    public List<FunctionalDomain> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @return the range of functional domains
     */
    @Override
    public List<FunctionalDomain> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of functional domains
     */
    @Override
    public List<FunctionalDomain> findAll(int start, int end, OrderByComparator<FunctionalDomain> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of functional domains
     */
    @Override
    public List<FunctionalDomain> findAll(int start, int end, OrderByComparator<FunctionalDomain> orderByComparator, boolean useFinderCache)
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
        List<FunctionalDomain> list = null;
        if (useFinderCache)
        {
            list = (List<FunctionalDomain>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FUNCTIONALDOMAIN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FUNCTIONALDOMAIN;
                sql = sql.concat(FunctionalDomainModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FunctionalDomain>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the functional domains from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FunctionalDomain functionalDomain : findAll())
        {
            remove(functionalDomain);
        }
    }


    /**
     * Returns the number of functional domains.
     *
     * @return the number of functional domains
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
                Query query = session.createQuery(_SQL_COUNT_FUNCTIONALDOMAIN);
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
        return "WebserivceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FUNCTIONALDOMAIN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FunctionalDomainModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the functional domain persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new FunctionalDomainModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(FunctionalDomainImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_FUNCTIONALDOMAIN = "SELECT functionalDomain FROM FunctionalDomain functionalDomain";
    private static final String _SQL_COUNT_FUNCTIONALDOMAIN = "SELECT COUNT(functionalDomain) FROM FunctionalDomain functionalDomain";
    private static final String _ORDER_BY_ENTITY_ALIAS = "functionalDomain.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FunctionalDomain exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(FunctionalDomainPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FunctionalDomainModelArgumentsResolver implements ArgumentsResolver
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
            FunctionalDomainModelImpl functionalDomainModelImpl = (FunctionalDomainModelImpl) baseModel;
            long columnBitmask = functionalDomainModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(functionalDomainModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= functionalDomainModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(functionalDomainModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FunctionalDomainImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FunctionalDomainTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FunctionalDomainModelImpl functionalDomainModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = functionalDomainModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = functionalDomainModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}