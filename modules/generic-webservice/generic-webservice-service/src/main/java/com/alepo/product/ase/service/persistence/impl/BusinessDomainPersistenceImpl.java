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

import com.alepo.product.ase.exception.NoSuchBusinessDomainException;
import com.alepo.product.ase.model.BusinessDomain;
import com.alepo.product.ase.model.BusinessDomainTable;
import com.alepo.product.ase.model.impl.BusinessDomainImpl;
import com.alepo.product.ase.model.impl.BusinessDomainModelImpl;
import com.alepo.product.ase.service.persistence.BusinessDomainPersistence;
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
 * The persistence implementation for the business domain service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BusinessDomainPersistence.class, BasePersistence.class})
public class BusinessDomainPersistenceImpl extends BasePersistenceImpl<BusinessDomain> implements BusinessDomainPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BusinessDomainUtil</code> to access the business domain persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BusinessDomainImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public BusinessDomainPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("webserivceIndex", "WebserivceIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(BusinessDomain.class);
        setModelImplClass(BusinessDomainImpl.class);
        setModelPKClass(long.class);
        setTable(BusinessDomainTable.INSTANCE);
    }


    /**
     * Caches the business domain in the entity cache if it is enabled.
     *
     * @param businessDomain the business domain
     */
    @Override
    public void cacheResult(BusinessDomain businessDomain)
    {
        entityCache.putResult(BusinessDomainImpl.class, businessDomain.getPrimaryKey(), businessDomain);
    }


    /**
     * Caches the business domains in the entity cache if it is enabled.
     *
     * @param businessDomains the business domains
     */
    @Override
    public void cacheResult(List<BusinessDomain> businessDomains)
    {
        for (BusinessDomain businessDomain : businessDomains)
        {
            if (entityCache.getResult(BusinessDomainImpl.class, businessDomain.getPrimaryKey()) == null)
            {
                cacheResult(businessDomain);
            }
        }
    }


    /**
     * Clears the cache for all business domains.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(BusinessDomainImpl.class);
        finderCache.clearCache(BusinessDomainImpl.class);
    }


    /**
     * Clears the cache for the business domain.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BusinessDomain businessDomain)
    {
        entityCache.removeResult(BusinessDomainImpl.class, businessDomain);
    }


    @Override
    public void clearCache(List<BusinessDomain> businessDomains)
    {
        for (BusinessDomain businessDomain : businessDomains)
        {
            entityCache.removeResult(BusinessDomainImpl.class, businessDomain);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(BusinessDomainImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(BusinessDomainImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new business domain with the primary key. Does not add the business
     * domain to the database.
     *
     * @param webserivceIndex the primary key for the new business domain
     * @return the new business domain
     */
    @Override
    public BusinessDomain create(long webserivceIndex)
    {
        BusinessDomain businessDomain = new BusinessDomainImpl();
        businessDomain.setNew(true);
        businessDomain.setPrimaryKey(webserivceIndex);
        return businessDomain;
    }


    /**
     * Removes the business domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain that was removed
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    @Override
    public BusinessDomain remove(long webserivceIndex) throws NoSuchBusinessDomainException
    {
        return remove((Serializable) webserivceIndex);
    }


    /**
     * Removes the business domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the business domain
     * @return the business domain that was removed
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    @Override
    public BusinessDomain remove(Serializable primaryKey) throws NoSuchBusinessDomainException
    {
        Session session = null;
        try
        {
            session = openSession();
            BusinessDomain businessDomain = (BusinessDomain) session.get(BusinessDomainImpl.class, primaryKey);
            if (businessDomain == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBusinessDomainException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(businessDomain);
        }
        catch (NoSuchBusinessDomainException noSuchEntityException)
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
    protected BusinessDomain removeImpl(BusinessDomain businessDomain)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(businessDomain))
            {
                businessDomain = (BusinessDomain) session.get(BusinessDomainImpl.class, businessDomain.getPrimaryKeyObj());
            }
            if (businessDomain != null)
            {
                session.delete(businessDomain);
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
        if (businessDomain != null)
        {
            clearCache(businessDomain);
        }
        return businessDomain;
    }


    @Override
    public BusinessDomain updateImpl(BusinessDomain businessDomain)
    {
        boolean isNew = businessDomain.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(businessDomain);
            }
            else
            {
                businessDomain = (BusinessDomain) session.merge(businessDomain);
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
        entityCache.putResult(BusinessDomainImpl.class, businessDomain, false, true);
        if (isNew)
        {
            businessDomain.setNew(false);
        }
        businessDomain.resetOriginalValues();
        return businessDomain;
    }


    /**
     * Returns the business domain with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the business domain
     * @return the business domain
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    @Override
    public BusinessDomain findByPrimaryKey(Serializable primaryKey) throws NoSuchBusinessDomainException
    {
        BusinessDomain businessDomain = fetchByPrimaryKey(primaryKey);
        if (businessDomain == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBusinessDomainException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return businessDomain;
    }


    /**
     * Returns the business domain with the primary key or throws a
     * <code>NoSuchBusinessDomainException</code> if it could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    @Override
    public BusinessDomain findByPrimaryKey(long webserivceIndex) throws NoSuchBusinessDomainException
    {
        return findByPrimaryKey((Serializable) webserivceIndex);
    }


    /**
     * Returns the business domain with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain, or <code>null</code> if a business domain with the
     *         primary key could not be found
     */
    @Override
    public BusinessDomain fetchByPrimaryKey(long webserivceIndex)
    {
        return fetchByPrimaryKey((Serializable) webserivceIndex);
    }


    /**
     * Returns all the business domains.
     *
     * @return the business domains
     */
    @Override
    public List<BusinessDomain> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @return the range of business domains
     */
    @Override
    public List<BusinessDomain> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of business domains
     */
    @Override
    public List<BusinessDomain> findAll(int start, int end, OrderByComparator<BusinessDomain> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of business domains
     */
    @Override
    public List<BusinessDomain> findAll(int start, int end, OrderByComparator<BusinessDomain> orderByComparator, boolean useFinderCache)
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
        List<BusinessDomain> list = null;
        if (useFinderCache)
        {
            list = (List<BusinessDomain>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BUSINESSDOMAIN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BUSINESSDOMAIN;
                sql = sql.concat(BusinessDomainModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BusinessDomain>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the business domains from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BusinessDomain businessDomain : findAll())
        {
            remove(businessDomain);
        }
    }


    /**
     * Returns the number of business domains.
     *
     * @return the number of business domains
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
                Query query = session.createQuery(_SQL_COUNT_BUSINESSDOMAIN);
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
        return "WebserivceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BUSINESSDOMAIN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BusinessDomainModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the business domain persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BusinessDomainModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(BusinessDomainImpl.class.getName());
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
    private static final String _SQL_SELECT_BUSINESSDOMAIN = "SELECT businessDomain FROM BusinessDomain businessDomain";
    private static final String _SQL_COUNT_BUSINESSDOMAIN = "SELECT COUNT(businessDomain) FROM BusinessDomain businessDomain";
    private static final String _ORDER_BY_ENTITY_ALIAS = "businessDomain.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BusinessDomain exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(BusinessDomainPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"webserivceIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BusinessDomainModelArgumentsResolver implements ArgumentsResolver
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
            BusinessDomainModelImpl businessDomainModelImpl = (BusinessDomainModelImpl) baseModel;
            long columnBitmask = businessDomainModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(businessDomainModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= businessDomainModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(businessDomainModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BusinessDomainImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BusinessDomainTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BusinessDomainModelImpl businessDomainModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = businessDomainModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = businessDomainModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}