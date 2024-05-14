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

import com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException;
import com.alepo.se.notification.model.EmailRuleTransactionLog;
import com.alepo.se.notification.model.EmailRuleTransactionLogTable;
import com.alepo.se.notification.model.impl.EmailRuleTransactionLogImpl;
import com.alepo.se.notification.model.impl.EmailRuleTransactionLogModelImpl;
import com.alepo.se.notification.service.persistence.EmailRuleTransactionLogPersistence;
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
 * The persistence implementation for the email rule transaction log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EmailRuleTransactionLogPersistence.class, BasePersistence.class})
public class EmailRuleTransactionLogPersistenceImpl extends BasePersistenceImpl<EmailRuleTransactionLog> implements EmailRuleTransactionLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EmailRuleTransactionLogUtil</code> to access the email rule transaction log
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EmailRuleTransactionLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public EmailRuleTransactionLogPersistenceImpl()
    {
        setModelClass(EmailRuleTransactionLog.class);
        setModelImplClass(EmailRuleTransactionLogImpl.class);
        setModelPKClass(long.class);
        setTable(EmailRuleTransactionLogTable.INSTANCE);
    }


    /**
     * Caches the email rule transaction log in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLog the email rule transaction log
     */
    @Override
    public void cacheResult(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        dummyEntityCache.putResult(EmailRuleTransactionLogImpl.class, emailRuleTransactionLog.getPrimaryKey(), emailRuleTransactionLog);
    }


    /**
     * Caches the email rule transaction logs in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLogs the email rule transaction logs
     */
    @Override
    public void cacheResult(List<EmailRuleTransactionLog> emailRuleTransactionLogs)
    {
        for (EmailRuleTransactionLog emailRuleTransactionLog : emailRuleTransactionLogs)
        {
            if (dummyEntityCache.getResult(EmailRuleTransactionLogImpl.class, emailRuleTransactionLog.getPrimaryKey()) == null)
            {
                cacheResult(emailRuleTransactionLog);
            }
        }
    }


    /**
     * Clears the cache for all email rule transaction logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EmailRuleTransactionLogImpl.class);
        dummyFinderCache.clearCache(EmailRuleTransactionLogImpl.class);
    }


    /**
     * Clears the cache for the email rule transaction log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        dummyEntityCache.removeResult(EmailRuleTransactionLogImpl.class, emailRuleTransactionLog);
    }


    @Override
    public void clearCache(List<EmailRuleTransactionLog> emailRuleTransactionLogs)
    {
        for (EmailRuleTransactionLog emailRuleTransactionLog : emailRuleTransactionLogs)
        {
            dummyEntityCache.removeResult(EmailRuleTransactionLogImpl.class, emailRuleTransactionLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EmailRuleTransactionLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EmailRuleTransactionLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new email rule transaction log with the primary key. Does not add the
     * email rule transaction log to the database.
     *
     * @param emailRuleTransactionLogIndex the primary key for the new email rule
     *            transaction log
     * @return the new email rule transaction log
     */
    @Override
    public EmailRuleTransactionLog create(long emailRuleTransactionLogIndex)
    {
        EmailRuleTransactionLog emailRuleTransactionLog = new EmailRuleTransactionLogImpl();
        emailRuleTransactionLog.setNew(true);
        emailRuleTransactionLog.setPrimaryKey(emailRuleTransactionLogIndex);
        return emailRuleTransactionLog;
    }


    /**
     * Removes the email rule transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log that was removed
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    @Override
    public EmailRuleTransactionLog remove(long emailRuleTransactionLogIndex) throws NoSuchEmailRuleTransactionLogException
    {
        return remove((Serializable) emailRuleTransactionLogIndex);
    }


    /**
     * Removes the email rule transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the email rule transaction log
     * @return the email rule transaction log that was removed
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    @Override
    public EmailRuleTransactionLog remove(Serializable primaryKey) throws NoSuchEmailRuleTransactionLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            EmailRuleTransactionLog emailRuleTransactionLog = (EmailRuleTransactionLog) session.get(EmailRuleTransactionLogImpl.class, primaryKey);
            if (emailRuleTransactionLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEmailRuleTransactionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(emailRuleTransactionLog);
        }
        catch (NoSuchEmailRuleTransactionLogException noSuchEntityException)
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
    protected EmailRuleTransactionLog removeImpl(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(emailRuleTransactionLog))
            {
                emailRuleTransactionLog = (EmailRuleTransactionLog) session.get(EmailRuleTransactionLogImpl.class,
                        emailRuleTransactionLog.getPrimaryKeyObj());
            }
            if (emailRuleTransactionLog != null)
            {
                session.delete(emailRuleTransactionLog);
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
        if (emailRuleTransactionLog != null)
        {
            clearCache(emailRuleTransactionLog);
        }
        return emailRuleTransactionLog;
    }


    @Override
    public EmailRuleTransactionLog updateImpl(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        boolean isNew = emailRuleTransactionLog.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(emailRuleTransactionLog);
            }
            else
            {
                emailRuleTransactionLog = (EmailRuleTransactionLog) session.merge(emailRuleTransactionLog);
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
        dummyEntityCache.putResult(EmailRuleTransactionLogImpl.class, emailRuleTransactionLog, false, true);
        if (isNew)
        {
            emailRuleTransactionLog.setNew(false);
        }
        emailRuleTransactionLog.resetOriginalValues();
        return emailRuleTransactionLog;
    }


    /**
     * Returns the email rule transaction log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the email rule transaction log
     * @return the email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    @Override
    public EmailRuleTransactionLog findByPrimaryKey(Serializable primaryKey) throws NoSuchEmailRuleTransactionLogException
    {
        EmailRuleTransactionLog emailRuleTransactionLog = fetchByPrimaryKey(primaryKey);
        if (emailRuleTransactionLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEmailRuleTransactionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return emailRuleTransactionLog;
    }


    /**
     * Returns the email rule transaction log with the primary key or throws a
     * <code>NoSuchEmailRuleTransactionLogException</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    @Override
    public EmailRuleTransactionLog findByPrimaryKey(long emailRuleTransactionLogIndex) throws NoSuchEmailRuleTransactionLogException
    {
        return findByPrimaryKey((Serializable) emailRuleTransactionLogIndex);
    }


    /**
     * Returns the email rule transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log, or <code>null</code> if a email rule
     *         transaction log with the primary key could not be found
     */
    @Override
    public EmailRuleTransactionLog fetchByPrimaryKey(long emailRuleTransactionLogIndex)
    {
        return fetchByPrimaryKey((Serializable) emailRuleTransactionLogIndex);
    }


    /**
     * Returns all the email rule transaction logs.
     *
     * @return the email rule transaction logs
     */
    @Override
    public List<EmailRuleTransactionLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the email rule transaction logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of email rule transaction logs
     */
    @Override
    public List<EmailRuleTransactionLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule transaction logs
     */
    @Override
    public List<EmailRuleTransactionLog> findAll(int start, int end, OrderByComparator<EmailRuleTransactionLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the email rule transaction logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule transaction logs
     */
    @Override
    public List<EmailRuleTransactionLog> findAll(int start, int end, OrderByComparator<EmailRuleTransactionLog> orderByComparator,
            boolean useFinderCache)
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
        List<EmailRuleTransactionLog> list = null;
        if (useFinderCache)
        {
            list = (List<EmailRuleTransactionLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EMAILRULETRANSACTIONLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EMAILRULETRANSACTIONLOG;
                sql = sql.concat(EmailRuleTransactionLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EmailRuleTransactionLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the email rule transaction logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EmailRuleTransactionLog emailRuleTransactionLog : findAll())
        {
            remove(emailRuleTransactionLog);
        }
    }


    /**
     * Returns the number of email rule transaction logs.
     *
     * @return the number of email rule transaction logs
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
                Query query = session.createQuery(_SQL_COUNT_EMAILRULETRANSACTIONLOG);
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
        return "emailRuleTransactionLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EMAILRULETRANSACTIONLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EmailRuleTransactionLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the email rule transaction log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new EmailRuleTransactionLogModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(EmailRuleTransactionLogImpl.class.getName());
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
    private static final String _SQL_SELECT_EMAILRULETRANSACTIONLOG = "SELECT emailRuleTransactionLog FROM EmailRuleTransactionLog emailRuleTransactionLog";
    private static final String _SQL_COUNT_EMAILRULETRANSACTIONLOG = "SELECT COUNT(emailRuleTransactionLog) FROM EmailRuleTransactionLog emailRuleTransactionLog";
    private static final String _ORDER_BY_ENTITY_ALIAS = "emailRuleTransactionLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EmailRuleTransactionLog exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(EmailRuleTransactionLogPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EmailRuleTransactionLogModelArgumentsResolver implements ArgumentsResolver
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
            EmailRuleTransactionLogModelImpl emailRuleTransactionLogModelImpl = (EmailRuleTransactionLogModelImpl) baseModel;
            long columnBitmask = emailRuleTransactionLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(emailRuleTransactionLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= emailRuleTransactionLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(emailRuleTransactionLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EmailRuleTransactionLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EmailRuleTransactionLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EmailRuleTransactionLogModelImpl emailRuleTransactionLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = emailRuleTransactionLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = emailRuleTransactionLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}