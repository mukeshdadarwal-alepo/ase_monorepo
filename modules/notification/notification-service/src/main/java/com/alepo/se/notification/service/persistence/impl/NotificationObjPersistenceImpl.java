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

import com.alepo.se.notification.exception.NoSuchNotificationObjException;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.model.NotificationObjTable;
import com.alepo.se.notification.model.impl.NotificationObjImpl;
import com.alepo.se.notification.model.impl.NotificationObjModelImpl;
import com.alepo.se.notification.service.persistence.NotificationObjPersistence;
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
 * The persistence implementation for the notification obj service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {NotificationObjPersistence.class, BasePersistence.class})
public class NotificationObjPersistenceImpl extends BasePersistenceImpl<NotificationObj> implements NotificationObjPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>NotificationObjUtil</code> to access the notification obj persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = NotificationObjImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public NotificationObjPersistenceImpl()
    {
        setModelClass(NotificationObj.class);
        setModelImplClass(NotificationObjImpl.class);
        setModelPKClass(long.class);
        setTable(NotificationObjTable.INSTANCE);
    }


    /**
     * Caches the notification obj in the entity cache if it is enabled.
     *
     * @param notificationObj the notification obj
     */
    @Override
    public void cacheResult(NotificationObj notificationObj)
    {
        dummyEntityCache.putResult(NotificationObjImpl.class, notificationObj.getPrimaryKey(), notificationObj);
    }


    /**
     * Caches the notification objs in the entity cache if it is enabled.
     *
     * @param notificationObjs the notification objs
     */
    @Override
    public void cacheResult(List<NotificationObj> notificationObjs)
    {
        for (NotificationObj notificationObj : notificationObjs)
        {
            if (dummyEntityCache.getResult(NotificationObjImpl.class, notificationObj.getPrimaryKey()) == null)
            {
                cacheResult(notificationObj);
            }
        }
    }


    /**
     * Clears the cache for all notification objs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(NotificationObjImpl.class);
        dummyFinderCache.clearCache(NotificationObjImpl.class);
    }


    /**
     * Clears the cache for the notification obj.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(NotificationObj notificationObj)
    {
        dummyEntityCache.removeResult(NotificationObjImpl.class, notificationObj);
    }


    @Override
    public void clearCache(List<NotificationObj> notificationObjs)
    {
        for (NotificationObj notificationObj : notificationObjs)
        {
            dummyEntityCache.removeResult(NotificationObjImpl.class, notificationObj);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(NotificationObjImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(NotificationObjImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new notification obj with the primary key. Does not add the notification
     * obj to the database.
     *
     * @param notificationId the primary key for the new notification obj
     * @return the new notification obj
     */
    @Override
    public NotificationObj create(long notificationId)
    {
        NotificationObj notificationObj = new NotificationObjImpl();
        notificationObj.setNew(true);
        notificationObj.setPrimaryKey(notificationId);
        return notificationObj;
    }


    /**
     * Removes the notification obj with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj that was removed
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    @Override
    public NotificationObj remove(long notificationId) throws NoSuchNotificationObjException
    {
        return remove((Serializable) notificationId);
    }


    /**
     * Removes the notification obj with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the notification obj
     * @return the notification obj that was removed
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    @Override
    public NotificationObj remove(Serializable primaryKey) throws NoSuchNotificationObjException
    {
        Session session = null;
        try
        {
            session = openSession();
            NotificationObj notificationObj = (NotificationObj) session.get(NotificationObjImpl.class, primaryKey);
            if (notificationObj == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchNotificationObjException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(notificationObj);
        }
        catch (NoSuchNotificationObjException noSuchEntityException)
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
    protected NotificationObj removeImpl(NotificationObj notificationObj)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(notificationObj))
            {
                notificationObj = (NotificationObj) session.get(NotificationObjImpl.class, notificationObj.getPrimaryKeyObj());
            }
            if (notificationObj != null)
            {
                session.delete(notificationObj);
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
        if (notificationObj != null)
        {
            clearCache(notificationObj);
        }
        return notificationObj;
    }


    @Override
    public NotificationObj updateImpl(NotificationObj notificationObj)
    {
        boolean isNew = notificationObj.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(notificationObj);
            }
            else
            {
                notificationObj = (NotificationObj) session.merge(notificationObj);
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
        dummyEntityCache.putResult(NotificationObjImpl.class, notificationObj, false, true);
        if (isNew)
        {
            notificationObj.setNew(false);
        }
        notificationObj.resetOriginalValues();
        return notificationObj;
    }


    /**
     * Returns the notification obj with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the notification obj
     * @return the notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    @Override
    public NotificationObj findByPrimaryKey(Serializable primaryKey) throws NoSuchNotificationObjException
    {
        NotificationObj notificationObj = fetchByPrimaryKey(primaryKey);
        if (notificationObj == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchNotificationObjException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return notificationObj;
    }


    /**
     * Returns the notification obj with the primary key or throws a
     * <code>NoSuchNotificationObjException</code> if it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    @Override
    public NotificationObj findByPrimaryKey(long notificationId) throws NoSuchNotificationObjException
    {
        return findByPrimaryKey((Serializable) notificationId);
    }


    /**
     * Returns the notification obj with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj, or <code>null</code> if a notification obj with the
     *         primary key could not be found
     */
    @Override
    public NotificationObj fetchByPrimaryKey(long notificationId)
    {
        return fetchByPrimaryKey((Serializable) notificationId);
    }


    /**
     * Returns all the notification objs.
     *
     * @return the notification objs
     */
    @Override
    public List<NotificationObj> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of notification objs
     */
    @Override
    public List<NotificationObj> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification objs
     */
    @Override
    public List<NotificationObj> findAll(int start, int end, OrderByComparator<NotificationObj> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification objs
     */
    @Override
    public List<NotificationObj> findAll(int start, int end, OrderByComparator<NotificationObj> orderByComparator, boolean useFinderCache)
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
        List<NotificationObj> list = null;
        if (useFinderCache)
        {
            list = (List<NotificationObj>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_NOTIFICATIONOBJ);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_NOTIFICATIONOBJ;
                sql = sql.concat(NotificationObjModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<NotificationObj>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the notification objs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (NotificationObj notificationObj : findAll())
        {
            remove(notificationObj);
        }
    }


    /**
     * Returns the number of notification objs.
     *
     * @return the number of notification objs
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
                Query query = session.createQuery(_SQL_COUNT_NOTIFICATIONOBJ);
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
        return "notificationId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_NOTIFICATIONOBJ;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return NotificationObjModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the notification obj persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new NotificationObjModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(NotificationObjImpl.class.getName());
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
    private static final String _SQL_SELECT_NOTIFICATIONOBJ = "SELECT notificationObj FROM NotificationObj notificationObj";
    private static final String _SQL_COUNT_NOTIFICATIONOBJ = "SELECT COUNT(notificationObj) FROM NotificationObj notificationObj";
    private static final String _ORDER_BY_ENTITY_ALIAS = "notificationObj.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No NotificationObj exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(NotificationObjPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class NotificationObjModelArgumentsResolver implements ArgumentsResolver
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
            NotificationObjModelImpl notificationObjModelImpl = (NotificationObjModelImpl) baseModel;
            long columnBitmask = notificationObjModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(notificationObjModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= notificationObjModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(notificationObjModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return NotificationObjImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return NotificationObjTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(NotificationObjModelImpl notificationObjModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = notificationObjModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = notificationObjModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}