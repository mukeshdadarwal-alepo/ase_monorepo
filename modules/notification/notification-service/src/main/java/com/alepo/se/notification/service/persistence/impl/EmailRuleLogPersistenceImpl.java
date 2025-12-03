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

import com.alepo.se.notification.exception.NoSuchEmailRuleLogException;
import com.alepo.se.notification.model.EmailRuleLog;
import com.alepo.se.notification.model.EmailRuleLogTable;
import com.alepo.se.notification.model.impl.EmailRuleLogImpl;
import com.alepo.se.notification.model.impl.EmailRuleLogModelImpl;
import com.alepo.se.notification.service.persistence.EmailRuleLogPersistence;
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
 * The persistence implementation for the email rule log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EmailRuleLogPersistence.class, BasePersistence.class})
public class EmailRuleLogPersistenceImpl extends BasePersistenceImpl<EmailRuleLog> implements EmailRuleLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EmailRuleLogUtil</code> to access the email rule log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EmailRuleLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public EmailRuleLogPersistenceImpl()
    {
        setModelClass(EmailRuleLog.class);
        setModelImplClass(EmailRuleLogImpl.class);
        setModelPKClass(long.class);
        setTable(EmailRuleLogTable.INSTANCE);
    }


    /**
     * Caches the email rule log in the entity cache if it is enabled.
     *
     * @param emailRuleLog the email rule log
     */
    @Override
    public void cacheResult(EmailRuleLog emailRuleLog)
    {
        dummyEntityCache.putResult(EmailRuleLogImpl.class, emailRuleLog.getPrimaryKey(), emailRuleLog);
    }


    /**
     * Caches the email rule logs in the entity cache if it is enabled.
     *
     * @param emailRuleLogs the email rule logs
     */
    @Override
    public void cacheResult(List<EmailRuleLog> emailRuleLogs)
    {
        for (EmailRuleLog emailRuleLog : emailRuleLogs)
        {
            if (dummyEntityCache.getResult(EmailRuleLogImpl.class, emailRuleLog.getPrimaryKey()) == null)
            {
                cacheResult(emailRuleLog);
            }
        }
    }


    /**
     * Clears the cache for all email rule logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EmailRuleLogImpl.class);
        dummyFinderCache.clearCache(EmailRuleLogImpl.class);
    }


    /**
     * Clears the cache for the email rule log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EmailRuleLog emailRuleLog)
    {
        dummyEntityCache.removeResult(EmailRuleLogImpl.class, emailRuleLog);
    }


    @Override
    public void clearCache(List<EmailRuleLog> emailRuleLogs)
    {
        for (EmailRuleLog emailRuleLog : emailRuleLogs)
        {
            dummyEntityCache.removeResult(EmailRuleLogImpl.class, emailRuleLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EmailRuleLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EmailRuleLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new email rule log with the primary key. Does not add the email rule log
     * to the database.
     *
     * @param emailRuleLogIndex the primary key for the new email rule log
     * @return the new email rule log
     */
    @Override
    public EmailRuleLog create(long emailRuleLogIndex)
    {
        EmailRuleLog emailRuleLog = new EmailRuleLogImpl();
        emailRuleLog.setNew(true);
        emailRuleLog.setPrimaryKey(emailRuleLogIndex);
        return emailRuleLog;
    }


    /**
     * Removes the email rule log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log that was removed
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    @Override
    public EmailRuleLog remove(long emailRuleLogIndex) throws NoSuchEmailRuleLogException
    {
        return remove((Serializable) emailRuleLogIndex);
    }


    /**
     * Removes the email rule log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the email rule log
     * @return the email rule log that was removed
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    @Override
    public EmailRuleLog remove(Serializable primaryKey) throws NoSuchEmailRuleLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            EmailRuleLog emailRuleLog = (EmailRuleLog) session.get(EmailRuleLogImpl.class, primaryKey);
            if (emailRuleLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEmailRuleLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(emailRuleLog);
        }
        catch (NoSuchEmailRuleLogException noSuchEntityException)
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
    protected EmailRuleLog removeImpl(EmailRuleLog emailRuleLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(emailRuleLog))
            {
                emailRuleLog = (EmailRuleLog) session.get(EmailRuleLogImpl.class, emailRuleLog.getPrimaryKeyObj());
            }
            if (emailRuleLog != null)
            {
                session.delete(emailRuleLog);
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
        if (emailRuleLog != null)
        {
            clearCache(emailRuleLog);
        }
        return emailRuleLog;
    }


    @Override
    public EmailRuleLog updateImpl(EmailRuleLog emailRuleLog)
    {
        boolean isNew = emailRuleLog.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(emailRuleLog);
            }
            else
            {
                emailRuleLog = (EmailRuleLog) session.merge(emailRuleLog);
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
        dummyEntityCache.putResult(EmailRuleLogImpl.class, emailRuleLog, false, true);
        if (isNew)
        {
            emailRuleLog.setNew(false);
        }
        emailRuleLog.resetOriginalValues();
        return emailRuleLog;
    }


    /**
     * Returns the email rule log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the email rule log
     * @return the email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    @Override
    public EmailRuleLog findByPrimaryKey(Serializable primaryKey) throws NoSuchEmailRuleLogException
    {
        EmailRuleLog emailRuleLog = fetchByPrimaryKey(primaryKey);
        if (emailRuleLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEmailRuleLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return emailRuleLog;
    }


    /**
     * Returns the email rule log with the primary key or throws a
     * <code>NoSuchEmailRuleLogException</code> if it could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    @Override
    public EmailRuleLog findByPrimaryKey(long emailRuleLogIndex) throws NoSuchEmailRuleLogException
    {
        return findByPrimaryKey((Serializable) emailRuleLogIndex);
    }


    /**
     * Returns the email rule log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log, or <code>null</code> if a email rule log with the
     *         primary key could not be found
     */
    @Override
    public EmailRuleLog fetchByPrimaryKey(long emailRuleLogIndex)
    {
        return fetchByPrimaryKey((Serializable) emailRuleLogIndex);
    }


    /**
     * Returns all the email rule logs.
     *
     * @return the email rule logs
     */
    @Override
    public List<EmailRuleLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of email rule logs
     */
    @Override
    public List<EmailRuleLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule logs
     */
    @Override
    public List<EmailRuleLog> findAll(int start, int end, OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule logs
     */
    @Override
    public List<EmailRuleLog> findAll(int start, int end, OrderByComparator<EmailRuleLog> orderByComparator, boolean useFinderCache)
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
        List<EmailRuleLog> list = null;
        if (useFinderCache)
        {
            list = (List<EmailRuleLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EMAILRULELOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EMAILRULELOG;
                sql = sql.concat(EmailRuleLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EmailRuleLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the email rule logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EmailRuleLog emailRuleLog : findAll())
        {
            remove(emailRuleLog);
        }
    }


    /**
     * Returns the number of email rule logs.
     *
     * @return the number of email rule logs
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
                Query query = session.createQuery(_SQL_COUNT_EMAILRULELOG);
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
        return "emailRuleLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EMAILRULELOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EmailRuleLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the email rule log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EmailRuleLogModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(EmailRuleLogImpl.class.getName());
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
    private static final String _SQL_SELECT_EMAILRULELOG = "SELECT emailRuleLog FROM EmailRuleLog emailRuleLog";
    private static final String _SQL_COUNT_EMAILRULELOG = "SELECT COUNT(emailRuleLog) FROM EmailRuleLog emailRuleLog";
    private static final String _ORDER_BY_ENTITY_ALIAS = "emailRuleLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EmailRuleLog exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(EmailRuleLogPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EmailRuleLogModelArgumentsResolver implements ArgumentsResolver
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
            EmailRuleLogModelImpl emailRuleLogModelImpl = (EmailRuleLogModelImpl) baseModel;
            long columnBitmask = emailRuleLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(emailRuleLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= emailRuleLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(emailRuleLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EmailRuleLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EmailRuleLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EmailRuleLogModelImpl emailRuleLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = emailRuleLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = emailRuleLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}