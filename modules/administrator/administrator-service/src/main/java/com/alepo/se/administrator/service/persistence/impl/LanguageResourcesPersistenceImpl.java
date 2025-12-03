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

import com.alepo.se.administrator.exception.NoSuchLanguageResourcesException;
import com.alepo.se.administrator.model.LanguageResources;
import com.alepo.se.administrator.model.LanguageResourcesTable;
import com.alepo.se.administrator.model.impl.LanguageResourcesImpl;
import com.alepo.se.administrator.model.impl.LanguageResourcesModelImpl;
import com.alepo.se.administrator.service.persistence.LanguageResourcesPK;
import com.alepo.se.administrator.service.persistence.LanguageResourcesPersistence;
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
import com.liferay.portal.kernel.util.SetUtil;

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
 * The persistence implementation for the language resources service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {LanguageResourcesPersistence.class, BasePersistence.class})
public class LanguageResourcesPersistenceImpl extends BasePersistenceImpl<LanguageResources> implements LanguageResourcesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>LanguageResourcesUtil</code> to access the language resources persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = LanguageResourcesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public LanguageResourcesPersistenceImpl()
    {
        setModelClass(LanguageResources.class);
        setModelImplClass(LanguageResourcesImpl.class);
        setModelPKClass(LanguageResourcesPK.class);
        setTable(LanguageResourcesTable.INSTANCE);
    }


    /**
     * Caches the language resources in the entity cache if it is enabled.
     *
     * @param languageResources the language resources
     */
    @Override
    public void cacheResult(LanguageResources languageResources)
    {
        entityCache.putResult(LanguageResourcesImpl.class, languageResources.getPrimaryKey(), languageResources);
    }


    /**
     * Caches the language resourceses in the entity cache if it is enabled.
     *
     * @param languageResourceses the language resourceses
     */
    @Override
    public void cacheResult(List<LanguageResources> languageResourceses)
    {
        for (LanguageResources languageResources : languageResourceses)
        {
            if (entityCache.getResult(LanguageResourcesImpl.class, languageResources.getPrimaryKey()) == null)
            {
                cacheResult(languageResources);
            }
        }
    }


    /**
     * Clears the cache for all language resourceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(LanguageResourcesImpl.class);
        finderCache.clearCache(LanguageResourcesImpl.class);
    }


    /**
     * Clears the cache for the language resources.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(LanguageResources languageResources)
    {
        entityCache.removeResult(LanguageResourcesImpl.class, languageResources);
    }


    @Override
    public void clearCache(List<LanguageResources> languageResourceses)
    {
        for (LanguageResources languageResources : languageResourceses)
        {
            entityCache.removeResult(LanguageResourcesImpl.class, languageResources);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(LanguageResourcesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(LanguageResourcesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new language resources with the primary key. Does not add the language
     * resources to the database.
     *
     * @param languageResourcesPK the primary key for the new language resources
     * @return the new language resources
     */
    @Override
    public LanguageResources create(LanguageResourcesPK languageResourcesPK)
    {
        LanguageResources languageResources = new LanguageResourcesImpl();
        languageResources.setNew(true);
        languageResources.setPrimaryKey(languageResourcesPK);
        languageResources.setCompanyId(CompanyThreadLocal.getCompanyId());
        return languageResources;
    }


    /**
     * Removes the language resources with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources that was removed
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    @Override
    public LanguageResources remove(LanguageResourcesPK languageResourcesPK) throws NoSuchLanguageResourcesException
    {
        return remove((Serializable) languageResourcesPK);
    }


    /**
     * Removes the language resources with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the language resources
     * @return the language resources that was removed
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    @Override
    public LanguageResources remove(Serializable primaryKey) throws NoSuchLanguageResourcesException
    {
        Session session = null;
        try
        {
            session = openSession();
            LanguageResources languageResources = (LanguageResources) session.get(LanguageResourcesImpl.class, primaryKey);
            if (languageResources == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchLanguageResourcesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(languageResources);
        }
        catch (NoSuchLanguageResourcesException noSuchEntityException)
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
    protected LanguageResources removeImpl(LanguageResources languageResources)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(languageResources))
            {
                languageResources = (LanguageResources) session.get(LanguageResourcesImpl.class, languageResources.getPrimaryKeyObj());
            }
            if (languageResources != null)
            {
                session.delete(languageResources);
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
        if (languageResources != null)
        {
            clearCache(languageResources);
        }
        return languageResources;
    }


    @Override
    public LanguageResources updateImpl(LanguageResources languageResources)
    {
        boolean isNew = languageResources.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(languageResources);
            }
            else
            {
                languageResources = (LanguageResources) session.merge(languageResources);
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
        entityCache.putResult(LanguageResourcesImpl.class, languageResources, false, true);
        if (isNew)
        {
            languageResources.setNew(false);
        }
        languageResources.resetOriginalValues();
        return languageResources;
    }


    /**
     * Returns the language resources with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the language resources
     * @return the language resources
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    @Override
    public LanguageResources findByPrimaryKey(Serializable primaryKey) throws NoSuchLanguageResourcesException
    {
        LanguageResources languageResources = fetchByPrimaryKey(primaryKey);
        if (languageResources == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchLanguageResourcesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return languageResources;
    }


    /**
     * Returns the language resources with the primary key or throws a
     * <code>NoSuchLanguageResourcesException</code> if it could not be found.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    @Override
    public LanguageResources findByPrimaryKey(LanguageResourcesPK languageResourcesPK) throws NoSuchLanguageResourcesException
    {
        return findByPrimaryKey((Serializable) languageResourcesPK);
    }


    /**
     * Returns the language resources with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources, or <code>null</code> if a language resources with
     *         the primary key could not be found
     */
    @Override
    public LanguageResources fetchByPrimaryKey(LanguageResourcesPK languageResourcesPK)
    {
        return fetchByPrimaryKey((Serializable) languageResourcesPK);
    }


    /**
     * Returns all the language resourceses.
     *
     * @return the language resourceses
     */
    @Override
    public List<LanguageResources> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @return the range of language resourceses
     */
    @Override
    public List<LanguageResources> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of language resourceses
     */
    @Override
    public List<LanguageResources> findAll(int start, int end, OrderByComparator<LanguageResources> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of language resourceses
     */
    @Override
    public List<LanguageResources> findAll(int start, int end, OrderByComparator<LanguageResources> orderByComparator, boolean useFinderCache)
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
        List<LanguageResources> list = null;
        if (useFinderCache)
        {
            list = (List<LanguageResources>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_LANGUAGERESOURCES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_LANGUAGERESOURCES;
                sql = sql.concat(LanguageResourcesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<LanguageResources>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the language resourceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (LanguageResources languageResources : findAll())
        {
            remove(languageResources);
        }
    }


    /**
     * Returns the number of language resourceses.
     *
     * @return the number of language resourceses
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
                Query query = session.createQuery(_SQL_COUNT_LANGUAGERESOURCES);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "languageResourcesPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_LANGUAGERESOURCES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return LanguageResourcesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the language resources persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new LanguageResourcesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(LanguageResourcesImpl.class.getName());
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
    private static final String _SQL_SELECT_LANGUAGERESOURCES = "SELECT languageResources FROM LanguageResources languageResources";
    private static final String _SQL_COUNT_LANGUAGERESOURCES = "SELECT COUNT(languageResources) FROM LanguageResources languageResources";
    private static final String _ORDER_BY_ENTITY_ALIAS = "languageResources.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No LanguageResources exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(LanguageResourcesPersistenceImpl.class);
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"languageKey", "locale"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class LanguageResourcesModelArgumentsResolver implements ArgumentsResolver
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
            LanguageResourcesModelImpl languageResourcesModelImpl = (LanguageResourcesModelImpl) baseModel;
            long columnBitmask = languageResourcesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(languageResourcesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= languageResourcesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(languageResourcesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return LanguageResourcesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return LanguageResourcesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(LanguageResourcesModelImpl languageResourcesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = languageResourcesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = languageResourcesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}