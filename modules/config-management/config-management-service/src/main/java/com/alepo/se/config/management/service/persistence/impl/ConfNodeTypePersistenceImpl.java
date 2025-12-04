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
package com.alepo.se.config.management.service.persistence.impl;

import com.alepo.se.config.management.exception.NoSuchConfNodeTypeException;
import com.alepo.se.config.management.model.ConfNodeType;
import com.alepo.se.config.management.model.ConfNodeTypeTable;
import com.alepo.se.config.management.model.impl.ConfNodeTypeImpl;
import com.alepo.se.config.management.model.impl.ConfNodeTypeModelImpl;
import com.alepo.se.config.management.service.persistence.ConfNodeTypePersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the conf node type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ConfNodeTypePersistence.class, BasePersistence.class})
public class ConfNodeTypePersistenceImpl extends BasePersistenceImpl<ConfNodeType> implements ConfNodeTypePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ConfNodeTypeUtil</code> to access the conf node type persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ConfNodeTypeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public ConfNodeTypePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        setDBColumnNames(dbColumnNames);
        setModelClass(ConfNodeType.class);
        setModelImplClass(ConfNodeTypeImpl.class);
        setModelPKClass(long.class);
        setTable(ConfNodeTypeTable.INSTANCE);
    }


    /**
     * Caches the conf node type in the entity cache if it is enabled.
     *
     * @param confNodeType the conf node type
     */
    @Override
    public void cacheResult(ConfNodeType confNodeType)
    {
        dummyEntityCache.putResult(ConfNodeTypeImpl.class, confNodeType.getPrimaryKey(), confNodeType);
    }


    /**
     * Caches the conf node types in the entity cache if it is enabled.
     *
     * @param confNodeTypes the conf node types
     */
    @Override
    public void cacheResult(List<ConfNodeType> confNodeTypes)
    {
        for (ConfNodeType confNodeType : confNodeTypes)
        {
            if (dummyEntityCache.getResult(ConfNodeTypeImpl.class, confNodeType.getPrimaryKey()) == null)
            {
                cacheResult(confNodeType);
            }
        }
    }


    /**
     * Clears the cache for all conf node types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ConfNodeTypeImpl.class);
        dummyFinderCache.clearCache(ConfNodeTypeImpl.class);
    }


    /**
     * Clears the cache for the conf node type.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ConfNodeType confNodeType)
    {
        dummyEntityCache.removeResult(ConfNodeTypeImpl.class, confNodeType);
    }


    @Override
    public void clearCache(List<ConfNodeType> confNodeTypes)
    {
        for (ConfNodeType confNodeType : confNodeTypes)
        {
            dummyEntityCache.removeResult(ConfNodeTypeImpl.class, confNodeType);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ConfNodeTypeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ConfNodeTypeImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new conf node type with the primary key. Does not add the conf node type
     * to the database.
     *
     * @param recId the primary key for the new conf node type
     * @return the new conf node type
     */
    @Override
    public ConfNodeType create(long recId)
    {
        ConfNodeType confNodeType = new ConfNodeTypeImpl();
        confNodeType.setNew(true);
        confNodeType.setPrimaryKey(recId);
        return confNodeType;
    }


    /**
     * Removes the conf node type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type that was removed
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    @Override
    public ConfNodeType remove(long recId) throws NoSuchConfNodeTypeException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the conf node type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the conf node type
     * @return the conf node type that was removed
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    @Override
    public ConfNodeType remove(Serializable primaryKey) throws NoSuchConfNodeTypeException
    {
        Session session = null;
        try
        {
            session = openSession();
            ConfNodeType confNodeType = (ConfNodeType) session.get(ConfNodeTypeImpl.class, primaryKey);
            if (confNodeType == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchConfNodeTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(confNodeType);
        }
        catch (NoSuchConfNodeTypeException noSuchEntityException)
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
    protected ConfNodeType removeImpl(ConfNodeType confNodeType)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(confNodeType))
            {
                confNodeType = (ConfNodeType) session.get(ConfNodeTypeImpl.class, confNodeType.getPrimaryKeyObj());
            }
            if (confNodeType != null)
            {
                session.delete(confNodeType);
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
        if (confNodeType != null)
        {
            clearCache(confNodeType);
        }
        return confNodeType;
    }


    @Override
    public ConfNodeType updateImpl(ConfNodeType confNodeType)
    {
        boolean isNew = confNodeType.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(confNodeType);
            }
            else
            {
                confNodeType = (ConfNodeType) session.merge(confNodeType);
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
        dummyEntityCache.putResult(ConfNodeTypeImpl.class, confNodeType, false, true);
        if (isNew)
        {
            confNodeType.setNew(false);
        }
        confNodeType.resetOriginalValues();
        return confNodeType;
    }


    /**
     * Returns the conf node type with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the conf node type
     * @return the conf node type
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    @Override
    public ConfNodeType findByPrimaryKey(Serializable primaryKey) throws NoSuchConfNodeTypeException
    {
        ConfNodeType confNodeType = fetchByPrimaryKey(primaryKey);
        if (confNodeType == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchConfNodeTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return confNodeType;
    }


    /**
     * Returns the conf node type with the primary key or throws a
     * <code>NoSuchConfNodeTypeException</code> if it could not be found.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    @Override
    public ConfNodeType findByPrimaryKey(long recId) throws NoSuchConfNodeTypeException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the conf node type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type, or <code>null</code> if a conf node type with the
     *         primary key could not be found
     */
    @Override
    public ConfNodeType fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the conf node types.
     *
     * @return the conf node types
     */
    @Override
    public List<ConfNodeType> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @return the range of conf node types
     */
    @Override
    public List<ConfNodeType> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf node types
     */
    @Override
    public List<ConfNodeType> findAll(int start, int end, OrderByComparator<ConfNodeType> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf node types
     */
    @Override
    public List<ConfNodeType> findAll(int start, int end, OrderByComparator<ConfNodeType> orderByComparator, boolean useFinderCache)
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
        List<ConfNodeType> list = null;
        if (useFinderCache)
        {
            list = (List<ConfNodeType>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CONFNODETYPE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CONFNODETYPE;
                sql = sql.concat(ConfNodeTypeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ConfNodeType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the conf node types from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ConfNodeType confNodeType : findAll())
        {
            remove(confNodeType);
        }
    }


    /**
     * Returns the number of conf node types.
     *
     * @return the number of conf node types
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
                Query query = session.createQuery(_SQL_COUNT_CONFNODETYPE);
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
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CONFNODETYPE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ConfNodeTypeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the conf node type persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ConfNodeTypeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ConfNodeTypeImpl.class.getName());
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
    private static final String _SQL_SELECT_CONFNODETYPE = "SELECT confNodeType FROM ConfNodeType confNodeType";
    private static final String _SQL_COUNT_CONFNODETYPE = "SELECT COUNT(confNodeType) FROM ConfNodeType confNodeType";
    private static final String _ORDER_BY_ENTITY_ALIAS = "confNodeType.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ConfNodeType exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(ConfNodeTypePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ConfNodeTypeModelArgumentsResolver implements ArgumentsResolver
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
            ConfNodeTypeModelImpl confNodeTypeModelImpl = (ConfNodeTypeModelImpl) baseModel;
            long columnBitmask = confNodeTypeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(confNodeTypeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= confNodeTypeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(confNodeTypeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ConfNodeTypeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ConfNodeTypeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ConfNodeTypeModelImpl confNodeTypeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = confNodeTypeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = confNodeTypeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}