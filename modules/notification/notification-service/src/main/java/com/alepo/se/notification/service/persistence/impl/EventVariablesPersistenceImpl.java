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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchEventVariablesException;
import com.alepo.se.notification.model.EventVariables;
import com.alepo.se.notification.model.EventVariablesTable;
import com.alepo.se.notification.model.impl.EventVariablesImpl;
import com.alepo.se.notification.model.impl.EventVariablesModelImpl;
import com.alepo.se.notification.service.persistence.EventVariablesPersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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
 * The persistence implementation for the event variables service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EventVariablesPersistence.class, BasePersistence.class})
public class EventVariablesPersistenceImpl extends BasePersistenceImpl<EventVariables> implements EventVariablesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EventVariablesUtil</code> to access the event variables persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EventVariablesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public EventVariablesPersistenceImpl()
    {
        setModelClass(EventVariables.class);
        setModelImplClass(EventVariablesImpl.class);
        setModelPKClass(String.class);
        setTable(EventVariablesTable.INSTANCE);
    }


    /**
     * Caches the event variables in the entity cache if it is enabled.
     *
     * @param eventVariables the event variables
     */
    @Override
    public void cacheResult(EventVariables eventVariables)
    {
        dummyEntityCache.putResult(EventVariablesImpl.class, eventVariables.getPrimaryKey(), eventVariables);
    }


    /**
     * Caches the event variableses in the entity cache if it is enabled.
     *
     * @param eventVariableses the event variableses
     */
    @Override
    public void cacheResult(List<EventVariables> eventVariableses)
    {
        for (EventVariables eventVariables : eventVariableses)
        {
            if (dummyEntityCache.getResult(EventVariablesImpl.class, eventVariables.getPrimaryKey()) == null)
            {
                cacheResult(eventVariables);
            }
        }
    }


    /**
     * Clears the cache for all event variableses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EventVariablesImpl.class);
        dummyFinderCache.clearCache(EventVariablesImpl.class);
    }


    /**
     * Clears the cache for the event variables.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EventVariables eventVariables)
    {
        dummyEntityCache.removeResult(EventVariablesImpl.class, eventVariables);
    }


    @Override
    public void clearCache(List<EventVariables> eventVariableses)
    {
        for (EventVariables eventVariables : eventVariableses)
        {
            dummyEntityCache.removeResult(EventVariablesImpl.class, eventVariables);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EventVariablesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EventVariablesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new event variables with the primary key. Does not add the event
     * variables to the database.
     *
     * @param variableName the primary key for the new event variables
     * @return the new event variables
     */
    @Override
    public EventVariables create(String variableName)
    {
        EventVariables eventVariables = new EventVariablesImpl();
        eventVariables.setNew(true);
        eventVariables.setPrimaryKey(variableName);
        return eventVariables;
    }


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables remove(String variableName) throws NoSuchEventVariablesException
    {
        return remove((Serializable) variableName);
    }


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables remove(Serializable primaryKey) throws NoSuchEventVariablesException
    {
        Session session = null;
        try
        {
            session = openSession();
            EventVariables eventVariables = (EventVariables) session.get(EventVariablesImpl.class, primaryKey);
            if (eventVariables == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEventVariablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(eventVariables);
        }
        catch (NoSuchEventVariablesException noSuchEntityException)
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
    protected EventVariables removeImpl(EventVariables eventVariables)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(eventVariables))
            {
                eventVariables = (EventVariables) session.get(EventVariablesImpl.class, eventVariables.getPrimaryKeyObj());
            }
            if (eventVariables != null)
            {
                session.delete(eventVariables);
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
        if (eventVariables != null)
        {
            clearCache(eventVariables);
        }
        return eventVariables;
    }


    @Override
    public EventVariables updateImpl(EventVariables eventVariables)
    {
        boolean isNew = eventVariables.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(eventVariables);
            }
            else
            {
                eventVariables = (EventVariables) session.merge(eventVariables);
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
        dummyEntityCache.putResult(EventVariablesImpl.class, eventVariables, false, true);
        if (isNew)
        {
            eventVariables.setNew(false);
        }
        eventVariables.resetOriginalValues();
        return eventVariables;
    }


    /**
     * Returns the event variables with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables findByPrimaryKey(Serializable primaryKey) throws NoSuchEventVariablesException
    {
        EventVariables eventVariables = fetchByPrimaryKey(primaryKey);
        if (eventVariables == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEventVariablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return eventVariables;
    }


    /**
     * Returns the event variables with the primary key or throws a
     * <code>NoSuchEventVariablesException</code> if it could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables findByPrimaryKey(String variableName) throws NoSuchEventVariablesException
    {
        return findByPrimaryKey((Serializable) variableName);
    }


    /**
     * Returns the event variables with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables, or <code>null</code> if a event variables with the
     *         primary key could not be found
     */
    @Override
    public EventVariables fetchByPrimaryKey(String variableName)
    {
        return fetchByPrimaryKey((Serializable) variableName);
    }


    /**
     * Returns all the event variableses.
     *
     * @return the event variableses
     */
    @Override
    public List<EventVariables> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator, boolean useFinderCache)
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
        List<EventVariables> list = null;
        if (useFinderCache)
        {
            list = (List<EventVariables>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EVENTVARIABLES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EVENTVARIABLES;
                sql = sql.concat(EventVariablesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EventVariables>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the event variableses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EventVariables eventVariables : findAll())
        {
            remove(eventVariables);
        }
    }


    /**
     * Returns the number of event variableses.
     *
     * @return the number of event variableses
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
                Query query = session.createQuery(_SQL_COUNT_EVENTVARIABLES);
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
        return "variableName";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EVENTVARIABLES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EventVariablesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the event variables persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EventVariablesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(EventVariablesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_EVENTVARIABLES = "SELECT eventVariables FROM EventVariables eventVariables";
    private static final String _SQL_COUNT_EVENTVARIABLES = "SELECT COUNT(eventVariables) FROM EventVariables eventVariables";
    private static final String _ORDER_BY_ENTITY_ALIAS = "eventVariables.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EventVariables exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(EventVariablesPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EventVariablesModelArgumentsResolver implements ArgumentsResolver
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
            EventVariablesModelImpl eventVariablesModelImpl = (EventVariablesModelImpl) baseModel;
            long columnBitmask = eventVariablesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(eventVariablesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= eventVariablesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(eventVariablesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EventVariablesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EventVariablesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EventVariablesModelImpl eventVariablesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = eventVariablesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = eventVariablesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}