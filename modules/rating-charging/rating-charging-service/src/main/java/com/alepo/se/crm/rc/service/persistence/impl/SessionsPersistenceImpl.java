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

import com.alepo.se.crm.rc.exception.NoSuchSessionsException;
import com.alepo.se.crm.rc.model.Sessions;
import com.alepo.se.crm.rc.model.SessionsTable;
import com.alepo.se.crm.rc.model.impl.SessionsImpl;
import com.alepo.se.crm.rc.model.impl.SessionsModelImpl;
import com.alepo.se.crm.rc.service.persistence.SessionsPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the sessions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SessionsPersistence.class, BasePersistence.class})
public class SessionsPersistenceImpl extends BasePersistenceImpl<Sessions> implements SessionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>SessionsUtil</code>
     * to access the sessions persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SessionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the sessionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sessionses
     */
    @Override
    public List<Sessions> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @return the range of matching sessionses
     */
    @Override
    public List<Sessions> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sessionses
     */
    @Override
    public List<Sessions> findByCompanyId(long companyId, int start, int end, OrderByComparator<Sessions> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sessionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sessionses
     */
    @Override
    public List<Sessions> findByCompanyId(long companyId, int start, int end, OrderByComparator<Sessions> orderByComparator, boolean useFinderCache)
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
        List<Sessions> list = null;
        if (useFinderCache)
        {
            list = (List<Sessions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Sessions sessions : list)
                {
                    if (companyId != sessions.getCompanyId())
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
            sb.append(_SQL_SELECT_SESSIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SessionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Sessions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sessions
     * @throws NoSuchSessionsException if a matching sessions could not be found
     */
    @Override
    public Sessions findByCompanyId_First(long companyId, OrderByComparator<Sessions> orderByComparator) throws NoSuchSessionsException
    {
        Sessions sessions = fetchByCompanyId_First(companyId, orderByComparator);
        if (sessions != null)
        {
            return sessions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSessionsException(sb.toString());
    }


    /**
     * Returns the first sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sessions, or <code>null</code> if a matching sessions
     *         could not be found
     */
    @Override
    public Sessions fetchByCompanyId_First(long companyId, OrderByComparator<Sessions> orderByComparator)
    {
        List<Sessions> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sessions
     * @throws NoSuchSessionsException if a matching sessions could not be found
     */
    @Override
    public Sessions findByCompanyId_Last(long companyId, OrderByComparator<Sessions> orderByComparator) throws NoSuchSessionsException
    {
        Sessions sessions = fetchByCompanyId_Last(companyId, orderByComparator);
        if (sessions != null)
        {
            return sessions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSessionsException(sb.toString());
    }


    /**
     * Returns the last sessions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sessions, or <code>null</code> if a matching sessions
     *         could not be found
     */
    @Override
    public Sessions fetchByCompanyId_Last(long companyId, OrderByComparator<Sessions> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Sessions> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sessionses before and after the current sessions in the ordered set
     * where companyId = &#63;.
     *
     * @param sessionId the primary key of the current sessions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sessions
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    @Override
    public Sessions[] findByCompanyId_PrevAndNext(String sessionId, long companyId, OrderByComparator<Sessions> orderByComparator)
            throws NoSuchSessionsException
    {
        Sessions sessions = findByPrimaryKey(sessionId);
        Session session = null;
        try
        {
            session = openSession();
            Sessions[] array = new SessionsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, sessions, companyId, orderByComparator, true);
            array[1] = sessions;
            array[2] = getByCompanyId_PrevAndNext(session, sessions, companyId, orderByComparator, false);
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


    protected Sessions getByCompanyId_PrevAndNext(Session session, Sessions sessions, long companyId, OrderByComparator<Sessions> orderByComparator,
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
        sb.append(_SQL_SELECT_SESSIONS_WHERE);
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
            sb.append(SessionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(sessions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Sessions> list = query.list();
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
     * Removes all the sessionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Sessions sessions : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(sessions);
        }
    }


    /**
     * Returns the number of sessionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sessionses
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
            sb.append(_SQL_COUNT_SESSIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "sessions.companyId = ?";


    public SessionsPersistenceImpl()
    {
        setModelClass(Sessions.class);
        setModelImplClass(SessionsImpl.class);
        setModelPKClass(String.class);
        setTable(SessionsTable.INSTANCE);
    }


    /**
     * Caches the sessions in the entity cache if it is enabled.
     *
     * @param sessions the sessions
     */
    @Override
    public void cacheResult(Sessions sessions)
    {
        dummyEntityCache.putResult(SessionsImpl.class, sessions.getPrimaryKey(), sessions);
    }


    /**
     * Caches the sessionses in the entity cache if it is enabled.
     *
     * @param sessionses the sessionses
     */
    @Override
    public void cacheResult(List<Sessions> sessionses)
    {
        for (Sessions sessions : sessionses)
        {
            if (dummyEntityCache.getResult(SessionsImpl.class, sessions.getPrimaryKey()) == null)
            {
                cacheResult(sessions);
            }
        }
    }


    /**
     * Clears the cache for all sessionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SessionsImpl.class);
        dummyFinderCache.clearCache(SessionsImpl.class);
    }


    /**
     * Clears the cache for the sessions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Sessions sessions)
    {
        dummyEntityCache.removeResult(SessionsImpl.class, sessions);
    }


    @Override
    public void clearCache(List<Sessions> sessionses)
    {
        for (Sessions sessions : sessionses)
        {
            dummyEntityCache.removeResult(SessionsImpl.class, sessions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SessionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SessionsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new sessions with the primary key. Does not add the sessions to the
     * database.
     *
     * @param sessionId the primary key for the new sessions
     * @return the new sessions
     */
    @Override
    public Sessions create(String sessionId)
    {
        Sessions sessions = new SessionsImpl();
        sessions.setNew(true);
        sessions.setPrimaryKey(sessionId);
        sessions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return sessions;
    }


    /**
     * Removes the sessions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions that was removed
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    @Override
    public Sessions remove(String sessionId) throws NoSuchSessionsException
    {
        return remove((Serializable) sessionId);
    }


    /**
     * Removes the sessions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the sessions
     * @return the sessions that was removed
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    @Override
    public Sessions remove(Serializable primaryKey) throws NoSuchSessionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            Sessions sessions = (Sessions) session.get(SessionsImpl.class, primaryKey);
            if (sessions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSessionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(sessions);
        }
        catch (NoSuchSessionsException noSuchEntityException)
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
    protected Sessions removeImpl(Sessions sessions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(sessions))
            {
                sessions = (Sessions) session.get(SessionsImpl.class, sessions.getPrimaryKeyObj());
            }
            if (sessions != null)
            {
                session.delete(sessions);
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
        if (sessions != null)
        {
            clearCache(sessions);
        }
        return sessions;
    }


    @Override
    public Sessions updateImpl(Sessions sessions)
    {
        boolean isNew = sessions.isNew();
        if (!(sessions instanceof SessionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(sessions.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(sessions);
                throw new IllegalArgumentException("Implement ModelWrapper in sessions proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Sessions implementation " + sessions.getClass());
        }
        SessionsModelImpl sessionsModelImpl = (SessionsModelImpl) sessions;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(sessions);
            }
            else
            {
                sessions = (Sessions) session.merge(sessions);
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
        dummyEntityCache.putResult(SessionsImpl.class, sessionsModelImpl, false, true);
        if (isNew)
        {
            sessions.setNew(false);
        }
        sessions.resetOriginalValues();
        return sessions;
    }


    /**
     * Returns the sessions with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sessions
     * @return the sessions
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    @Override
    public Sessions findByPrimaryKey(Serializable primaryKey) throws NoSuchSessionsException
    {
        Sessions sessions = fetchByPrimaryKey(primaryKey);
        if (sessions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSessionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return sessions;
    }


    /**
     * Returns the sessions with the primary key or throws a
     * <code>NoSuchSessionsException</code> if it could not be found.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions
     * @throws NoSuchSessionsException if a sessions with the primary key could not be
     *             found
     */
    @Override
    public Sessions findByPrimaryKey(String sessionId) throws NoSuchSessionsException
    {
        return findByPrimaryKey((Serializable) sessionId);
    }


    /**
     * Returns the sessions with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions, or <code>null</code> if a sessions with the primary key could
     *         not be found
     */
    @Override
    public Sessions fetchByPrimaryKey(String sessionId)
    {
        return fetchByPrimaryKey((Serializable) sessionId);
    }


    /**
     * Returns all the sessionses.
     *
     * @return the sessionses
     */
    @Override
    public List<Sessions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @return the range of sessionses
     */
    @Override
    public List<Sessions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sessionses
     */
    @Override
    public List<Sessions> findAll(int start, int end, OrderByComparator<Sessions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sessionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sessionses
     */
    @Override
    public List<Sessions> findAll(int start, int end, OrderByComparator<Sessions> orderByComparator, boolean useFinderCache)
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
        List<Sessions> list = null;
        if (useFinderCache)
        {
            list = (List<Sessions>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SESSIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SESSIONS;
                sql = sql.concat(SessionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Sessions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sessionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Sessions sessions : findAll())
        {
            remove(sessions);
        }
    }


    /**
     * Returns the number of sessionses.
     *
     * @return the number of sessionses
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
                Query query = session.createQuery(_SQL_COUNT_SESSIONS);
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
        return "sessionId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SESSIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SessionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sessions persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SessionsModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(SessionsImpl.class.getName());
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
    private static final String _SQL_SELECT_SESSIONS = "SELECT sessions FROM Sessions sessions";
    private static final String _SQL_SELECT_SESSIONS_WHERE = "SELECT sessions FROM Sessions sessions WHERE ";
    private static final String _SQL_COUNT_SESSIONS = "SELECT COUNT(sessions) FROM Sessions sessions";
    private static final String _SQL_COUNT_SESSIONS_WHERE = "SELECT COUNT(sessions) FROM Sessions sessions WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "sessions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Sessions exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Sessions exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SessionsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SessionsModelArgumentsResolver implements ArgumentsResolver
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
            SessionsModelImpl sessionsModelImpl = (SessionsModelImpl) baseModel;
            long columnBitmask = sessionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(sessionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= sessionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(sessionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SessionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SessionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SessionsModelImpl sessionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = sessionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = sessionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}