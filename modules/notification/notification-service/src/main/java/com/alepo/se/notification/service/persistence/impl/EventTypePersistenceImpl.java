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

import com.alepo.se.notification.exception.NoSuchEventTypeException;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.EventTypeTable;
import com.alepo.se.notification.model.impl.EventTypeImpl;
import com.alepo.se.notification.model.impl.EventTypeModelImpl;
import com.alepo.se.notification.service.persistence.EventTypePersistence;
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
 * The persistence implementation for the event type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EventTypePersistence.class, BasePersistence.class})
public class EventTypePersistenceImpl extends BasePersistenceImpl<EventType> implements EventTypePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EventTypeUtil</code> to access the event type persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EventTypeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public EventTypePersistenceImpl()
    {
        setModelClass(EventType.class);
        setModelImplClass(EventTypeImpl.class);
        setModelPKClass(int.class);
        setTable(EventTypeTable.INSTANCE);
    }


    /**
     * Caches the event type in the entity cache if it is enabled.
     *
     * @param eventType the event type
     */
    @Override
    public void cacheResult(EventType eventType)
    {
        dummyEntityCache.putResult(EventTypeImpl.class, eventType.getPrimaryKey(), eventType);
    }


    /**
     * Caches the event types in the entity cache if it is enabled.
     *
     * @param eventTypes the event types
     */
    @Override
    public void cacheResult(List<EventType> eventTypes)
    {
        for (EventType eventType : eventTypes)
        {
            if (dummyEntityCache.getResult(EventTypeImpl.class, eventType.getPrimaryKey()) == null)
            {
                cacheResult(eventType);
            }
        }
    }


    /**
     * Clears the cache for all event types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EventTypeImpl.class);
        dummyFinderCache.clearCache(EventTypeImpl.class);
    }


    /**
     * Clears the cache for the event type.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EventType eventType)
    {
        dummyEntityCache.removeResult(EventTypeImpl.class, eventType);
    }


    @Override
    public void clearCache(List<EventType> eventTypes)
    {
        for (EventType eventType : eventTypes)
        {
            dummyEntityCache.removeResult(EventTypeImpl.class, eventType);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EventTypeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EventTypeImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new event type with the primary key. Does not add the event type to the
     * database.
     *
     * @param eventtypeid the primary key for the new event type
     * @return the new event type
     */
    @Override
    public EventType create(int eventtypeid)
    {
        EventType eventType = new EventTypeImpl();
        eventType.setNew(true);
        eventType.setPrimaryKey(eventtypeid);
        return eventType;
    }


    /**
     * Removes the event type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type that was removed
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    @Override
    public EventType remove(int eventtypeid) throws NoSuchEventTypeException
    {
        return remove((Serializable) eventtypeid);
    }


    /**
     * Removes the event type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the event type
     * @return the event type that was removed
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    @Override
    public EventType remove(Serializable primaryKey) throws NoSuchEventTypeException
    {
        Session session = null;
        try
        {
            session = openSession();
            EventType eventType = (EventType) session.get(EventTypeImpl.class, primaryKey);
            if (eventType == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEventTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(eventType);
        }
        catch (NoSuchEventTypeException noSuchEntityException)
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
    protected EventType removeImpl(EventType eventType)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(eventType))
            {
                eventType = (EventType) session.get(EventTypeImpl.class, eventType.getPrimaryKeyObj());
            }
            if (eventType != null)
            {
                session.delete(eventType);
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
        if (eventType != null)
        {
            clearCache(eventType);
        }
        return eventType;
    }


    @Override
    public EventType updateImpl(EventType eventType)
    {
        boolean isNew = eventType.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(eventType);
            }
            else
            {
                eventType = (EventType) session.merge(eventType);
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
        dummyEntityCache.putResult(EventTypeImpl.class, eventType, false, true);
        if (isNew)
        {
            eventType.setNew(false);
        }
        eventType.resetOriginalValues();
        return eventType;
    }


    /**
     * Returns the event type with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the event type
     * @return the event type
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    @Override
    public EventType findByPrimaryKey(Serializable primaryKey) throws NoSuchEventTypeException
    {
        EventType eventType = fetchByPrimaryKey(primaryKey);
        if (eventType == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEventTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return eventType;
    }


    /**
     * Returns the event type with the primary key or throws a
     * <code>NoSuchEventTypeException</code> if it could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type
     * @throws NoSuchEventTypeException if a event type with the primary key could not be
     *             found
     */
    @Override
    public EventType findByPrimaryKey(int eventtypeid) throws NoSuchEventTypeException
    {
        return findByPrimaryKey((Serializable) eventtypeid);
    }


    /**
     * Returns the event type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type, or <code>null</code> if a event type with the primary key
     *         could not be found
     */
    @Override
    public EventType fetchByPrimaryKey(int eventtypeid)
    {
        return fetchByPrimaryKey((Serializable) eventtypeid);
    }


    /**
     * Returns all the event types.
     *
     * @return the event types
     */
    @Override
    public List<EventType> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @return the range of event types
     */
    @Override
    public List<EventType> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of event types
     */
    @Override
    public List<EventType> findAll(int start, int end, OrderByComparator<EventType> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the event types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of event types
     */
    @Override
    public List<EventType> findAll(int start, int end, OrderByComparator<EventType> orderByComparator, boolean useFinderCache)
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
        List<EventType> list = null;
        if (useFinderCache)
        {
            list = (List<EventType>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EVENTTYPE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EVENTTYPE;
                sql = sql.concat(EventTypeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EventType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the event types from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EventType eventType : findAll())
        {
            remove(eventType);
        }
    }


    /**
     * Returns the number of event types.
     *
     * @return the number of event types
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
                Query query = session.createQuery(_SQL_COUNT_EVENTTYPE);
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
        return "eventtypeid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EVENTTYPE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EventTypeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the event type persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EventTypeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(EventTypeImpl.class.getName());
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
    private static final String _SQL_SELECT_EVENTTYPE = "SELECT eventType FROM EventType eventType";
    private static final String _SQL_COUNT_EVENTTYPE = "SELECT COUNT(eventType) FROM EventType eventType";
    private static final String _ORDER_BY_ENTITY_ALIAS = "eventType.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EventType exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(EventTypePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EventTypeModelArgumentsResolver implements ArgumentsResolver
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
            EventTypeModelImpl eventTypeModelImpl = (EventTypeModelImpl) baseModel;
            long columnBitmask = eventTypeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(eventTypeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= eventTypeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(eventTypeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EventTypeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EventTypeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EventTypeModelImpl eventTypeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = eventTypeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = eventTypeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}