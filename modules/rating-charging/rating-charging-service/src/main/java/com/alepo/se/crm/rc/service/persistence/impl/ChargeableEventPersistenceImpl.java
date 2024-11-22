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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchChargeableEventException;
import com.alepo.se.crm.rc.model.ChargeableEvent;
import com.alepo.se.crm.rc.model.ChargeableEventTable;
import com.alepo.se.crm.rc.model.impl.ChargeableEventImpl;
import com.alepo.se.crm.rc.model.impl.ChargeableEventModelImpl;
import com.alepo.se.crm.rc.service.persistence.ChargeableEventPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the chargeable event service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ChargeableEventPersistence.class, BasePersistence.class})
public class ChargeableEventPersistenceImpl extends BasePersistenceImpl<ChargeableEvent> implements ChargeableEventPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ChargeableEventUtil</code> to access the chargeable event persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ChargeableEventImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public ChargeableEventPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("chargeableEventIndex", "ChargeableEventIndex");
        dbColumnNames.put("eventName", "EventName");
        dbColumnNames.put("applicationInterface", "ApplicationInterface");
        dbColumnNames.put("eventDescription", "EventDescription");
        dbColumnNames.put("command", "Command");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("service", "Service");
        dbColumnNames.put("messageType", "MessageType");
        dbColumnNames.put("messageClass", "MessageClass");
        dbColumnNames.put("direction", "Direction");
        dbColumnNames.put("destCategory", "DestCategory");
        dbColumnNames.put("subscriberLocation", "SubscriberLocation");
        dbColumnNames.put("chargingEventLabel", "ChargingEventLabel");
        dbColumnNames.put("configuredRequest", "ConfiguredRequest");
        dbColumnNames.put("generatedRequestScript", "GeneratedRequestScript");
        dbColumnNames.put("generatedScriptHash", "GeneratedScriptHash");
        dbColumnNames.put("modifiedRequestScript", "ModifiedRequestScript");
        dbColumnNames.put("requestLuaUpdatedOn", "RequestLuaUpdatedOn");
        dbColumnNames.put("requestLuaUpdatedby", "RequestLuaUpdatedby");
        dbColumnNames.put("createdOn", "CreatedOn");
        dbColumnNames.put("createdBy", "CreatedBy");
        dbColumnNames.put("lastUpdatedOn", "LastUpdatedOn");
        dbColumnNames.put("lastUpdatedBy", "LastUpdatedBy");
        setDBColumnNames(dbColumnNames);
        setModelClass(ChargeableEvent.class);
        setModelImplClass(ChargeableEventImpl.class);
        setModelPKClass(long.class);
        setTable(ChargeableEventTable.INSTANCE);
    }


    /**
     * Caches the chargeable event in the entity cache if it is enabled.
     *
     * @param chargeableEvent the chargeable event
     */
    @Override
    public void cacheResult(ChargeableEvent chargeableEvent)
    {
        dummyEntityCache.putResult(ChargeableEventImpl.class, chargeableEvent.getPrimaryKey(), chargeableEvent);
    }


    /**
     * Caches the chargeable events in the entity cache if it is enabled.
     *
     * @param chargeableEvents the chargeable events
     */
    @Override
    public void cacheResult(List<ChargeableEvent> chargeableEvents)
    {
        for (ChargeableEvent chargeableEvent : chargeableEvents)
        {
            if (dummyEntityCache.getResult(ChargeableEventImpl.class, chargeableEvent.getPrimaryKey()) == null)
            {
                cacheResult(chargeableEvent);
            }
        }
    }


    /**
     * Clears the cache for all chargeable events.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ChargeableEventImpl.class);
        dummyFinderCache.clearCache(ChargeableEventImpl.class);
    }


    /**
     * Clears the cache for the chargeable event.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ChargeableEvent chargeableEvent)
    {
        dummyEntityCache.removeResult(ChargeableEventImpl.class, chargeableEvent);
    }


    @Override
    public void clearCache(List<ChargeableEvent> chargeableEvents)
    {
        for (ChargeableEvent chargeableEvent : chargeableEvents)
        {
            dummyEntityCache.removeResult(ChargeableEventImpl.class, chargeableEvent);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ChargeableEventImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ChargeableEventImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new chargeable event with the primary key. Does not add the chargeable
     * event to the database.
     *
     * @param chargeableEventIndex the primary key for the new chargeable event
     * @return the new chargeable event
     */
    @Override
    public ChargeableEvent create(long chargeableEventIndex)
    {
        ChargeableEvent chargeableEvent = new ChargeableEventImpl();
        chargeableEvent.setNew(true);
        chargeableEvent.setPrimaryKey(chargeableEventIndex);
        return chargeableEvent;
    }


    /**
     * Removes the chargeable event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event that was removed
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    @Override
    public ChargeableEvent remove(long chargeableEventIndex) throws NoSuchChargeableEventException
    {
        return remove((Serializable) chargeableEventIndex);
    }


    /**
     * Removes the chargeable event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the chargeable event
     * @return the chargeable event that was removed
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    @Override
    public ChargeableEvent remove(Serializable primaryKey) throws NoSuchChargeableEventException
    {
        Session session = null;
        try
        {
            session = openSession();
            ChargeableEvent chargeableEvent = (ChargeableEvent) session.get(ChargeableEventImpl.class, primaryKey);
            if (chargeableEvent == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchChargeableEventException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(chargeableEvent);
        }
        catch (NoSuchChargeableEventException noSuchEntityException)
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
    protected ChargeableEvent removeImpl(ChargeableEvent chargeableEvent)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(chargeableEvent))
            {
                chargeableEvent = (ChargeableEvent) session.get(ChargeableEventImpl.class, chargeableEvent.getPrimaryKeyObj());
            }
            if (chargeableEvent != null)
            {
                session.delete(chargeableEvent);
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
        if (chargeableEvent != null)
        {
            clearCache(chargeableEvent);
        }
        return chargeableEvent;
    }


    @Override
    public ChargeableEvent updateImpl(ChargeableEvent chargeableEvent)
    {
        boolean isNew = chargeableEvent.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(chargeableEvent);
            }
            else
            {
                chargeableEvent = (ChargeableEvent) session.merge(chargeableEvent);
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
        dummyEntityCache.putResult(ChargeableEventImpl.class, chargeableEvent, false, true);
        if (isNew)
        {
            chargeableEvent.setNew(false);
        }
        chargeableEvent.resetOriginalValues();
        return chargeableEvent;
    }


    /**
     * Returns the chargeable event with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the chargeable event
     * @return the chargeable event
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    @Override
    public ChargeableEvent findByPrimaryKey(Serializable primaryKey) throws NoSuchChargeableEventException
    {
        ChargeableEvent chargeableEvent = fetchByPrimaryKey(primaryKey);
        if (chargeableEvent == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchChargeableEventException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return chargeableEvent;
    }


    /**
     * Returns the chargeable event with the primary key or throws a
     * <code>NoSuchChargeableEventException</code> if it could not be found.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    @Override
    public ChargeableEvent findByPrimaryKey(long chargeableEventIndex) throws NoSuchChargeableEventException
    {
        return findByPrimaryKey((Serializable) chargeableEventIndex);
    }


    /**
     * Returns the chargeable event with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event, or <code>null</code> if a chargeable event with the
     *         primary key could not be found
     */
    @Override
    public ChargeableEvent fetchByPrimaryKey(long chargeableEventIndex)
    {
        return fetchByPrimaryKey((Serializable) chargeableEventIndex);
    }


    /**
     * Returns all the chargeable events.
     *
     * @return the chargeable events
     */
    @Override
    public List<ChargeableEvent> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @return the range of chargeable events
     */
    @Override
    public List<ChargeableEvent> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of chargeable events
     */
    @Override
    public List<ChargeableEvent> findAll(int start, int end, OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of chargeable events
     */
    @Override
    public List<ChargeableEvent> findAll(int start, int end, OrderByComparator<ChargeableEvent> orderByComparator, boolean useFinderCache)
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
        List<ChargeableEvent> list = null;
        if (useFinderCache)
        {
            list = (List<ChargeableEvent>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CHARGEABLEEVENT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CHARGEABLEEVENT;
                sql = sql.concat(ChargeableEventModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ChargeableEvent>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the chargeable events from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ChargeableEvent chargeableEvent : findAll())
        {
            remove(chargeableEvent);
        }
    }


    /**
     * Returns the number of chargeable events.
     *
     * @return the number of chargeable events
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
                Query query = session.createQuery(_SQL_COUNT_CHARGEABLEEVENT);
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
        return "ChargeableEventIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CHARGEABLEEVENT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ChargeableEventModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the chargeable event persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ChargeableEventModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ChargeableEventImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CHARGEABLEEVENT = "SELECT chargeableEvent FROM ChargeableEvent chargeableEvent";
    private static final String _SQL_COUNT_CHARGEABLEEVENT = "SELECT COUNT(chargeableEvent) FROM ChargeableEvent chargeableEvent";
    private static final String _ORDER_BY_ENTITY_ALIAS = "chargeableEvent.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ChargeableEvent exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(ChargeableEventPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"chargeableEventIndex", "eventName", "applicationInterface",
            "eventDescription", "command", "priority", "service", "messageType", "messageClass", "direction", "destCategory", "subscriberLocation",
            "chargingEventLabel", "configuredRequest", "generatedRequestScript", "generatedScriptHash", "modifiedRequestScript",
            "requestLuaUpdatedOn", "requestLuaUpdatedby", "createdOn", "createdBy", "lastUpdatedOn", "lastUpdatedBy"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ChargeableEventModelArgumentsResolver implements ArgumentsResolver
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
            ChargeableEventModelImpl chargeableEventModelImpl = (ChargeableEventModelImpl) baseModel;
            long columnBitmask = chargeableEventModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(chargeableEventModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= chargeableEventModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(chargeableEventModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ChargeableEventImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ChargeableEventTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ChargeableEventModelImpl chargeableEventModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = chargeableEventModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = chargeableEventModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}