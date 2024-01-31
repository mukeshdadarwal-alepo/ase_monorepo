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
package com.alepo.se.extension.service.persistence.impl;

import com.alepo.se.extension.exception.NoSuchUserGroupOwnerException;
import com.alepo.se.extension.model.UserGroupOwner;
import com.alepo.se.extension.model.UserGroupOwnerTable;
import com.alepo.se.extension.model.impl.UserGroupOwnerImpl;
import com.alepo.se.extension.model.impl.UserGroupOwnerModelImpl;
import com.alepo.se.extension.service.persistence.UserGroupOwnerPersistence;
import com.alepo.se.extension.service.persistence.impl.constants.liferayextensionPersistenceConstants;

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
 * The persistence implementation for the user group owner service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {UserGroupOwnerPersistence.class, BasePersistence.class})
public class UserGroupOwnerPersistenceImpl extends BasePersistenceImpl<UserGroupOwner> implements UserGroupOwnerPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>UserGroupOwnerUtil</code> to access the user group owner persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = UserGroupOwnerImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public UserGroupOwnerPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("userGroupIdIndex", "UserGroupOwnerIndex");
        dbColumnNames.put("userGroupId", "UserGroupId");
        dbColumnNames.put("userId", "UserId");
        setDBColumnNames(dbColumnNames);
        setModelClass(UserGroupOwner.class);
        setModelImplClass(UserGroupOwnerImpl.class);
        setModelPKClass(long.class);
        setTable(UserGroupOwnerTable.INSTANCE);
    }


    /**
     * Caches the user group owner in the entity cache if it is enabled.
     *
     * @param userGroupOwner the user group owner
     */
    @Override
    public void cacheResult(UserGroupOwner userGroupOwner)
    {
        entityCache.putResult(UserGroupOwnerImpl.class, userGroupOwner.getPrimaryKey(), userGroupOwner);
    }


    /**
     * Caches the user group owners in the entity cache if it is enabled.
     *
     * @param userGroupOwners the user group owners
     */
    @Override
    public void cacheResult(List<UserGroupOwner> userGroupOwners)
    {
        for (UserGroupOwner userGroupOwner : userGroupOwners)
        {
            if (entityCache.getResult(UserGroupOwnerImpl.class, userGroupOwner.getPrimaryKey()) == null)
            {
                cacheResult(userGroupOwner);
            }
        }
    }


    /**
     * Clears the cache for all user group owners.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(UserGroupOwnerImpl.class);
        finderCache.clearCache(UserGroupOwnerImpl.class);
    }


    /**
     * Clears the cache for the user group owner.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(UserGroupOwner userGroupOwner)
    {
        entityCache.removeResult(UserGroupOwnerImpl.class, userGroupOwner);
    }


    @Override
    public void clearCache(List<UserGroupOwner> userGroupOwners)
    {
        for (UserGroupOwner userGroupOwner : userGroupOwners)
        {
            entityCache.removeResult(UserGroupOwnerImpl.class, userGroupOwner);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(UserGroupOwnerImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(UserGroupOwnerImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new user group owner with the primary key. Does not add the user group
     * owner to the database.
     *
     * @param userGroupIdIndex the primary key for the new user group owner
     * @return the new user group owner
     */
    @Override
    public UserGroupOwner create(long userGroupIdIndex)
    {
        UserGroupOwner userGroupOwner = new UserGroupOwnerImpl();
        userGroupOwner.setNew(true);
        userGroupOwner.setPrimaryKey(userGroupIdIndex);
        return userGroupOwner;
    }


    /**
     * Removes the user group owner with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner that was removed
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    @Override
    public UserGroupOwner remove(long userGroupIdIndex) throws NoSuchUserGroupOwnerException
    {
        return remove((Serializable) userGroupIdIndex);
    }


    /**
     * Removes the user group owner with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the user group owner
     * @return the user group owner that was removed
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    @Override
    public UserGroupOwner remove(Serializable primaryKey) throws NoSuchUserGroupOwnerException
    {
        Session session = null;
        try
        {
            session = openSession();
            UserGroupOwner userGroupOwner = (UserGroupOwner) session.get(UserGroupOwnerImpl.class, primaryKey);
            if (userGroupOwner == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchUserGroupOwnerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(userGroupOwner);
        }
        catch (NoSuchUserGroupOwnerException noSuchEntityException)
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
    protected UserGroupOwner removeImpl(UserGroupOwner userGroupOwner)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(userGroupOwner))
            {
                userGroupOwner = (UserGroupOwner) session.get(UserGroupOwnerImpl.class, userGroupOwner.getPrimaryKeyObj());
            }
            if (userGroupOwner != null)
            {
                session.delete(userGroupOwner);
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
        if (userGroupOwner != null)
        {
            clearCache(userGroupOwner);
        }
        return userGroupOwner;
    }


    @Override
    public UserGroupOwner updateImpl(UserGroupOwner userGroupOwner)
    {
        boolean isNew = userGroupOwner.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(userGroupOwner);
            }
            else
            {
                userGroupOwner = (UserGroupOwner) session.merge(userGroupOwner);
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
        entityCache.putResult(UserGroupOwnerImpl.class, userGroupOwner, false, true);
        if (isNew)
        {
            userGroupOwner.setNew(false);
        }
        userGroupOwner.resetOriginalValues();
        return userGroupOwner;
    }


    /**
     * Returns the user group owner with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the user group owner
     * @return the user group owner
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    @Override
    public UserGroupOwner findByPrimaryKey(Serializable primaryKey) throws NoSuchUserGroupOwnerException
    {
        UserGroupOwner userGroupOwner = fetchByPrimaryKey(primaryKey);
        if (userGroupOwner == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchUserGroupOwnerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return userGroupOwner;
    }


    /**
     * Returns the user group owner with the primary key or throws a
     * <code>NoSuchUserGroupOwnerException</code> if it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner
     * @throws NoSuchUserGroupOwnerException if a user group owner with the primary key
     *             could not be found
     */
    @Override
    public UserGroupOwner findByPrimaryKey(long userGroupIdIndex) throws NoSuchUserGroupOwnerException
    {
        return findByPrimaryKey((Serializable) userGroupIdIndex);
    }


    /**
     * Returns the user group owner with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner, or <code>null</code> if a user group owner with the
     *         primary key could not be found
     */
    @Override
    public UserGroupOwner fetchByPrimaryKey(long userGroupIdIndex)
    {
        return fetchByPrimaryKey((Serializable) userGroupIdIndex);
    }


    /**
     * Returns all the user group owners.
     *
     * @return the user group owners
     */
    @Override
    public List<UserGroupOwner> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @return the range of user group owners
     */
    @Override
    public List<UserGroupOwner> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user group owners
     */
    @Override
    public List<UserGroupOwner> findAll(int start, int end, OrderByComparator<UserGroupOwner> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user group owners.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user group owners
     */
    @Override
    public List<UserGroupOwner> findAll(int start, int end, OrderByComparator<UserGroupOwner> orderByComparator, boolean useFinderCache)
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
        List<UserGroupOwner> list = null;
        if (useFinderCache)
        {
            list = (List<UserGroupOwner>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_USERGROUPOWNER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_USERGROUPOWNER;
                sql = sql.concat(UserGroupOwnerModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<UserGroupOwner>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the user group owners from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (UserGroupOwner userGroupOwner : findAll())
        {
            remove(userGroupOwner);
        }
    }


    /**
     * Returns the number of user group owners.
     *
     * @return the number of user group owners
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
                Query query = session.createQuery(_SQL_COUNT_USERGROUPOWNER);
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
        return "UserGroupOwnerIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_USERGROUPOWNER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return UserGroupOwnerModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the user group owner persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new UserGroupOwnerModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(UserGroupOwnerImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_USERGROUPOWNER = "SELECT userGroupOwner FROM UserGroupOwner userGroupOwner";
    private static final String _SQL_COUNT_USERGROUPOWNER = "SELECT COUNT(userGroupOwner) FROM UserGroupOwner userGroupOwner";
    private static final String _ORDER_BY_ENTITY_ALIAS = "userGroupOwner.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No UserGroupOwner exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(UserGroupOwnerPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"userGroupIdIndex", "userGroupId", "userId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class UserGroupOwnerModelArgumentsResolver implements ArgumentsResolver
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
            UserGroupOwnerModelImpl userGroupOwnerModelImpl = (UserGroupOwnerModelImpl) baseModel;
            long columnBitmask = userGroupOwnerModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(userGroupOwnerModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= userGroupOwnerModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(userGroupOwnerModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return UserGroupOwnerImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return UserGroupOwnerTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(UserGroupOwnerModelImpl userGroupOwnerModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = userGroupOwnerModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = userGroupOwnerModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}