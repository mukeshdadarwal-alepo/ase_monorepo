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

import com.alepo.se.config.management.exception.NoSuchLogPathException;
import com.alepo.se.config.management.model.LogPath;
import com.alepo.se.config.management.model.LogPathTable;
import com.alepo.se.config.management.model.impl.LogPathImpl;
import com.alepo.se.config.management.model.impl.LogPathModelImpl;
import com.alepo.se.config.management.service.persistence.LogPathPersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the log path service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {LogPathPersistence.class, BasePersistence.class})
public class LogPathPersistenceImpl extends BasePersistenceImpl<LogPath> implements LogPathPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>LogPathUtil</code>
     * to access the log path persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = LogPathImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the log paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching log paths
     */
    @Override
    public List<LogPath> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of matching log paths
     */
    @Override
    public List<LogPath> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching log paths
     */
    @Override
    public List<LogPath> findByCompanyId(long companyId, int start, int end, OrderByComparator<LogPath> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching log paths
     */
    @Override
    public List<LogPath> findByCompanyId(long companyId, int start, int end, OrderByComparator<LogPath> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCompanyId;
                finderArgs = new Object[]{companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCompanyId;
            finderArgs = new Object[]{companyId, start, end, orderByComparator};
        }
        List<LogPath> list = null;
        if (useFinderCache)
        {
            list = (List<LogPath>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (LogPath logPath : list)
                {
                    if (companyId != logPath.getCompanyId())
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(3 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(3);
            }
            sb.append(_SQL_SELECT_LOGPATH_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(LogPathModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<LogPath>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching log path
     * @throws NoSuchLogPathException if a matching log path could not be found
     */
    @Override
    public LogPath findByCompanyId_First(long companyId, OrderByComparator<LogPath> orderByComparator) throws NoSuchLogPathException
    {
        LogPath logPath = fetchByCompanyId_First(companyId, orderByComparator);
        if (logPath != null)
        {
            return logPath;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLogPathException(sb.toString());
    }


    /**
     * Returns the first log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching log path, or <code>null</code> if a matching log path
     *         could not be found
     */
    @Override
    public LogPath fetchByCompanyId_First(long companyId, OrderByComparator<LogPath> orderByComparator)
    {
        List<LogPath> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching log path
     * @throws NoSuchLogPathException if a matching log path could not be found
     */
    @Override
    public LogPath findByCompanyId_Last(long companyId, OrderByComparator<LogPath> orderByComparator) throws NoSuchLogPathException
    {
        LogPath logPath = fetchByCompanyId_Last(companyId, orderByComparator);
        if (logPath != null)
        {
            return logPath;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLogPathException(sb.toString());
    }


    /**
     * Returns the last log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching log path, or <code>null</code> if a matching log path
     *         could not be found
     */
    @Override
    public LogPath fetchByCompanyId_Last(long companyId, OrderByComparator<LogPath> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<LogPath> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the log paths before and after the current log path in the ordered set
     * where companyId = &#63;.
     *
     * @param recId the primary key of the current log path
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    @Override
    public LogPath[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<LogPath> orderByComparator)
            throws NoSuchLogPathException
    {
        LogPath logPath = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            LogPath[] array = new LogPathImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, logPath, companyId, orderByComparator, true);
            array[1] = logPath;
            array[2] = getByCompanyId_PrevAndNext(session, logPath, companyId, orderByComparator, false);
            return array;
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


    protected LogPath getByCompanyId_PrevAndNext(Session session, LogPath logPath, long companyId, OrderByComparator<LogPath> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    4 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(3);
        }
        sb.append(_SQL_SELECT_LOGPATH_WHERE);
        sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(LogPathModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(logPath))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<LogPath> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the log paths where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (LogPath logPath : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(logPath);
        }
    }


    /**
     * Returns the number of log paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching log paths
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_LOGPATH_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "logPath.companyId = ?";


    public LogPathPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        dbColumnNames.put("path", "path_");
        setDBColumnNames(dbColumnNames);
        setModelClass(LogPath.class);
        setModelImplClass(LogPathImpl.class);
        setModelPKClass(long.class);
        setTable(LogPathTable.INSTANCE);
    }


    /**
     * Caches the log path in the entity cache if it is enabled.
     *
     * @param logPath the log path
     */
    @Override
    public void cacheResult(LogPath logPath)
    {
        dummyEntityCache.putResult(LogPathImpl.class, logPath.getPrimaryKey(), logPath);
    }


    /**
     * Caches the log paths in the entity cache if it is enabled.
     *
     * @param logPaths the log paths
     */
    @Override
    public void cacheResult(List<LogPath> logPaths)
    {
        for (LogPath logPath : logPaths)
        {
            if (dummyEntityCache.getResult(LogPathImpl.class, logPath.getPrimaryKey()) == null)
            {
                cacheResult(logPath);
            }
        }
    }


    /**
     * Clears the cache for all log paths.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(LogPathImpl.class);
        dummyFinderCache.clearCache(LogPathImpl.class);
    }


    /**
     * Clears the cache for the log path.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(LogPath logPath)
    {
        dummyEntityCache.removeResult(LogPathImpl.class, logPath);
    }


    @Override
    public void clearCache(List<LogPath> logPaths)
    {
        for (LogPath logPath : logPaths)
        {
            dummyEntityCache.removeResult(LogPathImpl.class, logPath);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(LogPathImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(LogPathImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new log path with the primary key. Does not add the log path to the
     * database.
     *
     * @param recId the primary key for the new log path
     * @return the new log path
     */
    @Override
    public LogPath create(long recId)
    {
        LogPath logPath = new LogPathImpl();
        logPath.setNew(true);
        logPath.setPrimaryKey(recId);
        logPath.setCompanyId(CompanyThreadLocal.getCompanyId());
        return logPath;
    }


    /**
     * Removes the log path with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param recId the primary key of the log path
     * @return the log path that was removed
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    @Override
    public LogPath remove(long recId) throws NoSuchLogPathException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the log path with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the log path
     * @return the log path that was removed
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    @Override
    public LogPath remove(Serializable primaryKey) throws NoSuchLogPathException
    {
        Session session = null;
        try
        {
            session = openSession();
            LogPath logPath = (LogPath) session.get(LogPathImpl.class, primaryKey);
            if (logPath == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchLogPathException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(logPath);
        }
        catch (NoSuchLogPathException noSuchEntityException)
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
    protected LogPath removeImpl(LogPath logPath)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(logPath))
            {
                logPath = (LogPath) session.get(LogPathImpl.class, logPath.getPrimaryKeyObj());
            }
            if (logPath != null)
            {
                session.delete(logPath);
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
        if (logPath != null)
        {
            clearCache(logPath);
        }
        return logPath;
    }


    @Override
    public LogPath updateImpl(LogPath logPath)
    {
        boolean isNew = logPath.isNew();
        if (!(logPath instanceof LogPathModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(logPath.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(logPath);
                throw new IllegalArgumentException("Implement ModelWrapper in logPath proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom LogPath implementation " + logPath.getClass());
        }
        LogPathModelImpl logPathModelImpl = (LogPathModelImpl) logPath;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(logPath);
            }
            else
            {
                logPath = (LogPath) session.merge(logPath);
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
        dummyEntityCache.putResult(LogPathImpl.class, logPathModelImpl, false, true);
        if (isNew)
        {
            logPath.setNew(false);
        }
        logPath.resetOriginalValues();
        return logPath;
    }


    /**
     * Returns the log path with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the log path
     * @return the log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    @Override
    public LogPath findByPrimaryKey(Serializable primaryKey) throws NoSuchLogPathException
    {
        LogPath logPath = fetchByPrimaryKey(primaryKey);
        if (logPath == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchLogPathException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return logPath;
    }


    /**
     * Returns the log path with the primary key or throws a
     * <code>NoSuchLogPathException</code> if it could not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    @Override
    public LogPath findByPrimaryKey(long recId) throws NoSuchLogPathException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the log path with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path, or <code>null</code> if a log path with the primary key could
     *         not be found
     */
    @Override
    public LogPath fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the log paths.
     *
     * @return the log paths
     */
    @Override
    public List<LogPath> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of log paths
     */
    @Override
    public List<LogPath> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of log paths
     */
    @Override
    public List<LogPath> findAll(int start, int end, OrderByComparator<LogPath> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of log paths
     */
    @Override
    public List<LogPath> findAll(int start, int end, OrderByComparator<LogPath> orderByComparator, boolean useFinderCache)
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
        List<LogPath> list = null;
        if (useFinderCache)
        {
            list = (List<LogPath>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_LOGPATH);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_LOGPATH;
                sql = sql.concat(LogPathModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<LogPath>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the log paths from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (LogPath logPath : findAll())
        {
            remove(logPath);
        }
    }


    /**
     * Returns the number of log paths.
     *
     * @return the number of log paths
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
                Query query = session.createQuery(_SQL_COUNT_LOGPATH);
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
        return _SQL_SELECT_LOGPATH;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return LogPathModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the log path persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new LogPathModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(LogPathImpl.class.getName());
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
    private static final String _SQL_SELECT_LOGPATH = "SELECT logPath FROM LogPath logPath";
    private static final String _SQL_SELECT_LOGPATH_WHERE = "SELECT logPath FROM LogPath logPath WHERE ";
    private static final String _SQL_COUNT_LOGPATH = "SELECT COUNT(logPath) FROM LogPath logPath";
    private static final String _SQL_COUNT_LOGPATH_WHERE = "SELECT COUNT(logPath) FROM LogPath logPath WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "logPath.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No LogPath exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No LogPath exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(LogPathPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId", "path"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class LogPathModelArgumentsResolver implements ArgumentsResolver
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
            LogPathModelImpl logPathModelImpl = (LogPathModelImpl) baseModel;
            long columnBitmask = logPathModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(logPathModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= logPathModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(logPathModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return LogPathImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return LogPathTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(LogPathModelImpl logPathModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = logPathModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = logPathModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}