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

import com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException;
import com.alepo.se.crm.rc.model.PublicHolidays;
import com.alepo.se.crm.rc.model.PublicHolidaysTable;
import com.alepo.se.crm.rc.model.impl.PublicHolidaysImpl;
import com.alepo.se.crm.rc.model.impl.PublicHolidaysModelImpl;
import com.alepo.se.crm.rc.service.persistence.PublicHolidaysPersistence;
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
 * The persistence implementation for the public holidays service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PublicHolidaysPersistence.class, BasePersistence.class})
public class PublicHolidaysPersistenceImpl extends BasePersistenceImpl<PublicHolidays> implements PublicHolidaysPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PublicHolidaysUtil</code> to access the public holidays persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PublicHolidaysImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public PublicHolidaysPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("publicHolidayIndex", "PublicHolidayIndex");
        dbColumnNames.put("holidayTitle", "HolidayTitle");
        dbColumnNames.put("holidayDate", "HolidayDate");
        dbColumnNames.put("holidayPolicyIndex", "HolidayPolicyIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(PublicHolidays.class);
        setModelImplClass(PublicHolidaysImpl.class);
        setModelPKClass(long.class);
        setTable(PublicHolidaysTable.INSTANCE);
    }


    /**
     * Caches the public holidays in the entity cache if it is enabled.
     *
     * @param publicHolidays the public holidays
     */
    @Override
    public void cacheResult(PublicHolidays publicHolidays)
    {
        dummyEntityCache.putResult(PublicHolidaysImpl.class, publicHolidays.getPrimaryKey(), publicHolidays);
    }


    /**
     * Caches the public holidayses in the entity cache if it is enabled.
     *
     * @param publicHolidayses the public holidayses
     */
    @Override
    public void cacheResult(List<PublicHolidays> publicHolidayses)
    {
        for (PublicHolidays publicHolidays : publicHolidayses)
        {
            if (dummyEntityCache.getResult(PublicHolidaysImpl.class, publicHolidays.getPrimaryKey()) == null)
            {
                cacheResult(publicHolidays);
            }
        }
    }


    /**
     * Clears the cache for all public holidayses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PublicHolidaysImpl.class);
        dummyFinderCache.clearCache(PublicHolidaysImpl.class);
    }


    /**
     * Clears the cache for the public holidays.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PublicHolidays publicHolidays)
    {
        dummyEntityCache.removeResult(PublicHolidaysImpl.class, publicHolidays);
    }


    @Override
    public void clearCache(List<PublicHolidays> publicHolidayses)
    {
        for (PublicHolidays publicHolidays : publicHolidayses)
        {
            dummyEntityCache.removeResult(PublicHolidaysImpl.class, publicHolidays);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PublicHolidaysImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PublicHolidaysImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new public holidays with the primary key. Does not add the public
     * holidays to the database.
     *
     * @param publicHolidayIndex the primary key for the new public holidays
     * @return the new public holidays
     */
    @Override
    public PublicHolidays create(long publicHolidayIndex)
    {
        PublicHolidays publicHolidays = new PublicHolidaysImpl();
        publicHolidays.setNew(true);
        publicHolidays.setPrimaryKey(publicHolidayIndex);
        return publicHolidays;
    }


    /**
     * Removes the public holidays with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays that was removed
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    @Override
    public PublicHolidays remove(long publicHolidayIndex) throws NoSuchPublicHolidaysException
    {
        return remove((Serializable) publicHolidayIndex);
    }


    /**
     * Removes the public holidays with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the public holidays
     * @return the public holidays that was removed
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    @Override
    public PublicHolidays remove(Serializable primaryKey) throws NoSuchPublicHolidaysException
    {
        Session session = null;
        try
        {
            session = openSession();
            PublicHolidays publicHolidays = (PublicHolidays) session.get(PublicHolidaysImpl.class, primaryKey);
            if (publicHolidays == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPublicHolidaysException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(publicHolidays);
        }
        catch (NoSuchPublicHolidaysException noSuchEntityException)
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
    protected PublicHolidays removeImpl(PublicHolidays publicHolidays)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(publicHolidays))
            {
                publicHolidays = (PublicHolidays) session.get(PublicHolidaysImpl.class, publicHolidays.getPrimaryKeyObj());
            }
            if (publicHolidays != null)
            {
                session.delete(publicHolidays);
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
        if (publicHolidays != null)
        {
            clearCache(publicHolidays);
        }
        return publicHolidays;
    }


    @Override
    public PublicHolidays updateImpl(PublicHolidays publicHolidays)
    {
        boolean isNew = publicHolidays.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(publicHolidays);
            }
            else
            {
                publicHolidays = (PublicHolidays) session.merge(publicHolidays);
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
        dummyEntityCache.putResult(PublicHolidaysImpl.class, publicHolidays, false, true);
        if (isNew)
        {
            publicHolidays.setNew(false);
        }
        publicHolidays.resetOriginalValues();
        return publicHolidays;
    }


    /**
     * Returns the public holidays with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the public holidays
     * @return the public holidays
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    @Override
    public PublicHolidays findByPrimaryKey(Serializable primaryKey) throws NoSuchPublicHolidaysException
    {
        PublicHolidays publicHolidays = fetchByPrimaryKey(primaryKey);
        if (publicHolidays == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPublicHolidaysException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return publicHolidays;
    }


    /**
     * Returns the public holidays with the primary key or throws a
     * <code>NoSuchPublicHolidaysException</code> if it could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    @Override
    public PublicHolidays findByPrimaryKey(long publicHolidayIndex) throws NoSuchPublicHolidaysException
    {
        return findByPrimaryKey((Serializable) publicHolidayIndex);
    }


    /**
     * Returns the public holidays with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays, or <code>null</code> if a public holidays with the
     *         primary key could not be found
     */
    @Override
    public PublicHolidays fetchByPrimaryKey(long publicHolidayIndex)
    {
        return fetchByPrimaryKey((Serializable) publicHolidayIndex);
    }


    /**
     * Returns all the public holidayses.
     *
     * @return the public holidayses
     */
    @Override
    public List<PublicHolidays> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @return the range of public holidayses
     */
    @Override
    public List<PublicHolidays> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of public holidayses
     */
    @Override
    public List<PublicHolidays> findAll(int start, int end, OrderByComparator<PublicHolidays> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of public holidayses
     */
    @Override
    public List<PublicHolidays> findAll(int start, int end, OrderByComparator<PublicHolidays> orderByComparator, boolean useFinderCache)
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
        List<PublicHolidays> list = null;
        if (useFinderCache)
        {
            list = (List<PublicHolidays>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PUBLICHOLIDAYS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PUBLICHOLIDAYS;
                sql = sql.concat(PublicHolidaysModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PublicHolidays>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the public holidayses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PublicHolidays publicHolidays : findAll())
        {
            remove(publicHolidays);
        }
    }


    /**
     * Returns the number of public holidayses.
     *
     * @return the number of public holidayses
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
                Query query = session.createQuery(_SQL_COUNT_PUBLICHOLIDAYS);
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
        return "PublicHolidayIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PUBLICHOLIDAYS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PublicHolidaysModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the public holidays persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PublicHolidaysModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(PublicHolidaysImpl.class.getName());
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
    private static final String _SQL_SELECT_PUBLICHOLIDAYS = "SELECT publicHolidays FROM PublicHolidays publicHolidays";
    private static final String _SQL_COUNT_PUBLICHOLIDAYS = "SELECT COUNT(publicHolidays) FROM PublicHolidays publicHolidays";
    private static final String _ORDER_BY_ENTITY_ALIAS = "publicHolidays.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PublicHolidays exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(PublicHolidaysPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"publicHolidayIndex", "holidayTitle", "holidayDate", "holidayPolicyIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PublicHolidaysModelArgumentsResolver implements ArgumentsResolver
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
            PublicHolidaysModelImpl publicHolidaysModelImpl = (PublicHolidaysModelImpl) baseModel;
            long columnBitmask = publicHolidaysModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(publicHolidaysModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= publicHolidaysModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(publicHolidaysModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PublicHolidaysImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PublicHolidaysTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PublicHolidaysModelImpl publicHolidaysModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = publicHolidaysModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = publicHolidaysModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}