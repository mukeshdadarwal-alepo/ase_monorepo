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

import com.alepo.product.ase.exception.NoSuchNotificationException;
import com.alepo.product.ase.model.Notification;
import com.alepo.product.ase.model.NotificationTable;
import com.alepo.product.ase.model.impl.NotificationImpl;
import com.alepo.product.ase.model.impl.NotificationModelImpl;
import com.alepo.product.ase.service.persistence.NotificationPersistence;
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
 * The persistence implementation for the notification service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {NotificationPersistence.class, BasePersistence.class})
public class NotificationPersistenceImpl extends BasePersistenceImpl<Notification> implements NotificationPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>NotificationUtil</code> to access the notification persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = NotificationImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public NotificationPersistenceImpl()
    {
        setModelClass(Notification.class);
        setModelImplClass(NotificationImpl.class);
        setModelPKClass(long.class);
        setTable(NotificationTable.INSTANCE);
    }


    /**
     * Caches the notification in the entity cache if it is enabled.
     *
     * @param notification the notification
     */
    @Override
    public void cacheResult(Notification notification)
    {
        entityCache.putResult(NotificationImpl.class, notification.getPrimaryKey(), notification);
    }


    /**
     * Caches the notifications in the entity cache if it is enabled.
     *
     * @param notifications the notifications
     */
    @Override
    public void cacheResult(List<Notification> notifications)
    {
        for (Notification notification : notifications)
        {
            if (entityCache.getResult(NotificationImpl.class, notification.getPrimaryKey()) == null)
            {
                cacheResult(notification);
            }
        }
    }


    /**
     * Clears the cache for all notifications.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(NotificationImpl.class);
        finderCache.clearCache(NotificationImpl.class);
    }


    /**
     * Clears the cache for the notification.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Notification notification)
    {
        entityCache.removeResult(NotificationImpl.class, notification);
    }


    @Override
    public void clearCache(List<Notification> notifications)
    {
        for (Notification notification : notifications)
        {
            entityCache.removeResult(NotificationImpl.class, notification);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(NotificationImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(NotificationImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new notification with the primary key. Does not add the notification to
     * the database.
     *
     * @param WebserivceIndex the primary key for the new notification
     * @return the new notification
     */
    @Override
    public Notification create(long WebserivceIndex)
    {
        Notification notification = new NotificationImpl();
        notification.setNew(true);
        notification.setPrimaryKey(WebserivceIndex);
        return notification;
    }


    /**
     * Removes the notification with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param WebserivceIndex the primary key of the notification
     * @return the notification that was removed
     * @throws NoSuchNotificationException if a notification with the primary key could
     *             not be found
     */
    @Override
    public Notification remove(long WebserivceIndex) throws NoSuchNotificationException
    {
        return remove((Serializable) WebserivceIndex);
    }


    /**
     * Removes the notification with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the notification
     * @return the notification that was removed
     * @throws NoSuchNotificationException if a notification with the primary key could
     *             not be found
     */
    @Override
    public Notification remove(Serializable primaryKey) throws NoSuchNotificationException
    {
        Session session = null;
        try
        {
            session = openSession();
            Notification notification = (Notification) session.get(NotificationImpl.class, primaryKey);
            if (notification == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchNotificationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(notification);
        }
        catch (NoSuchNotificationException noSuchEntityException)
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
    protected Notification removeImpl(Notification notification)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(notification))
            {
                notification = (Notification) session.get(NotificationImpl.class, notification.getPrimaryKeyObj());
            }
            if (notification != null)
            {
                session.delete(notification);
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
        if (notification != null)
        {
            clearCache(notification);
        }
        return notification;
    }


    @Override
    public Notification updateImpl(Notification notification)
    {
        boolean isNew = notification.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(notification);
            }
            else
            {
                notification = (Notification) session.merge(notification);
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
        entityCache.putResult(NotificationImpl.class, notification, false, true);
        if (isNew)
        {
            notification.setNew(false);
        }
        notification.resetOriginalValues();
        return notification;
    }


    /**
     * Returns the notification with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the notification
     * @return the notification
     * @throws NoSuchNotificationException if a notification with the primary key could
     *             not be found
     */
    @Override
    public Notification findByPrimaryKey(Serializable primaryKey) throws NoSuchNotificationException
    {
        Notification notification = fetchByPrimaryKey(primaryKey);
        if (notification == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchNotificationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return notification;
    }


    /**
     * Returns the notification with the primary key or throws a
     * <code>NoSuchNotificationException</code> if it could not be found.
     *
     * @param WebserivceIndex the primary key of the notification
     * @return the notification
     * @throws NoSuchNotificationException if a notification with the primary key could
     *             not be found
     */
    @Override
    public Notification findByPrimaryKey(long WebserivceIndex) throws NoSuchNotificationException
    {
        return findByPrimaryKey((Serializable) WebserivceIndex);
    }


    /**
     * Returns the notification with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param WebserivceIndex the primary key of the notification
     * @return the notification, or <code>null</code> if a notification with the primary
     *         key could not be found
     */
    @Override
    public Notification fetchByPrimaryKey(long WebserivceIndex)
    {
        return fetchByPrimaryKey((Serializable) WebserivceIndex);
    }


    /**
     * Returns all the notifications.
     *
     * @return the notifications
     */
    @Override
    public List<Notification> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notifications
     * @param end the upper bound of the range of notifications (not inclusive)
     * @return the range of notifications
     */
    @Override
    public List<Notification> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notifications
     * @param end the upper bound of the range of notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notifications
     */
    @Override
    public List<Notification> findAll(int start, int end, OrderByComparator<Notification> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notifications
     * @param end the upper bound of the range of notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notifications
     */
    @Override
    public List<Notification> findAll(int start, int end, OrderByComparator<Notification> orderByComparator, boolean useFinderCache)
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
        List<Notification> list = null;
        if (useFinderCache)
        {
            list = (List<Notification>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_NOTIFICATION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_NOTIFICATION;
                sql = sql.concat(NotificationModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Notification>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the notifications from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Notification notification : findAll())
        {
            remove(notification);
        }
    }


    /**
     * Returns the number of notifications.
     *
     * @return the number of notifications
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
                Query query = session.createQuery(_SQL_COUNT_NOTIFICATION);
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
        return _SQL_SELECT_NOTIFICATION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return NotificationModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the notification persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new NotificationModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(NotificationImpl.class.getName());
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
    private static final String _SQL_SELECT_NOTIFICATION = "SELECT notification FROM Notification notification";
    private static final String _SQL_COUNT_NOTIFICATION = "SELECT COUNT(notification) FROM Notification notification";
    private static final String _ORDER_BY_ENTITY_ALIAS = "notification.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Notification exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(NotificationPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class NotificationModelArgumentsResolver implements ArgumentsResolver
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
            NotificationModelImpl notificationModelImpl = (NotificationModelImpl) baseModel;
            long columnBitmask = notificationModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(notificationModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= notificationModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(notificationModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return NotificationImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return NotificationTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(NotificationModelImpl notificationModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = notificationModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = notificationModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}