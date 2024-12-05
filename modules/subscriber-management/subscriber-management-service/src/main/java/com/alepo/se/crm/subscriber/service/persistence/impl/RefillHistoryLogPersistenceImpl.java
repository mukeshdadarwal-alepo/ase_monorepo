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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;
import com.alepo.se.crm.subscriber.model.RefillHistoryLogTable;
import com.alepo.se.crm.subscriber.model.impl.RefillHistoryLogImpl;
import com.alepo.se.crm.subscriber.model.impl.RefillHistoryLogModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.RefillHistoryLogPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
 * The persistence implementation for the refill history log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RefillHistoryLogPersistence.class, BasePersistence.class})
public class RefillHistoryLogPersistenceImpl extends BasePersistenceImpl<RefillHistoryLog> implements RefillHistoryLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RefillHistoryLogUtil</code> to access the refill history log persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RefillHistoryLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history logs
     */
    @Override
    public List<RefillHistoryLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of matching refill history logs
     */
    @Override
    public List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history logs
     */
    @Override
    public List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history logs
     */
    @Override
    public List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator,
            boolean useFinderCache)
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
        List<RefillHistoryLog> list = null;
        if (useFinderCache)
        {
            list = (List<RefillHistoryLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RefillHistoryLog refillHistoryLog : list)
                {
                    if (companyId != refillHistoryLog.getCompanyId())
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
            sb.append(_SQL_SELECT_REFILLHISTORYLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RefillHistoryLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RefillHistoryLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    @Override
    public RefillHistoryLog findByCompanyId_First(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
            throws NoSuchRefillHistoryLogException
    {
        RefillHistoryLog refillHistoryLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (refillHistoryLog != null)
        {
            return refillHistoryLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRefillHistoryLogException(sb.toString());
    }


    /**
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    @Override
    public RefillHistoryLog fetchByCompanyId_First(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        List<RefillHistoryLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    @Override
    public RefillHistoryLog findByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
            throws NoSuchRefillHistoryLogException
    {
        RefillHistoryLog refillHistoryLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (refillHistoryLog != null)
        {
            return refillHistoryLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRefillHistoryLogException(sb.toString());
    }


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    @Override
    public RefillHistoryLog fetchByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RefillHistoryLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the refill history logs before and after the current refill history log in
     * the ordered set where companyId = &#63;.
     *
     * @param refillhistoryindex the primary key of the current refill history log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    @Override
    public RefillHistoryLog[] findByCompanyId_PrevAndNext(long refillhistoryindex, long companyId,
            OrderByComparator<RefillHistoryLog> orderByComparator) throws NoSuchRefillHistoryLogException
    {
        RefillHistoryLog refillHistoryLog = findByPrimaryKey(refillhistoryindex);
        Session session = null;
        try
        {
            session = openSession();
            RefillHistoryLog[] array = new RefillHistoryLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, refillHistoryLog, companyId, orderByComparator, true);
            array[1] = refillHistoryLog;
            array[2] = getByCompanyId_PrevAndNext(session, refillHistoryLog, companyId, orderByComparator, false);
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


    protected RefillHistoryLog getByCompanyId_PrevAndNext(Session session, RefillHistoryLog refillHistoryLog, long companyId,
            OrderByComparator<RefillHistoryLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_REFILLHISTORYLOG_WHERE);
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
            sb.append(RefillHistoryLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(refillHistoryLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RefillHistoryLog> list = query.list();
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
     * Removes all the refill history logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RefillHistoryLog refillHistoryLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(refillHistoryLog);
        }
    }


    /**
     * Returns the number of refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history logs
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
            sb.append(_SQL_COUNT_REFILLHISTORYLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "refillHistoryLog.companyId = ?";


    public RefillHistoryLogPersistenceImpl()
    {
        setModelClass(RefillHistoryLog.class);
        setModelImplClass(RefillHistoryLogImpl.class);
        setModelPKClass(long.class);
        setTable(RefillHistoryLogTable.INSTANCE);
    }


    /**
     * Caches the refill history log in the entity cache if it is enabled.
     *
     * @param refillHistoryLog the refill history log
     */
    @Override
    public void cacheResult(RefillHistoryLog refillHistoryLog)
    {
        dummyEntityCache.putResult(RefillHistoryLogImpl.class, refillHistoryLog.getPrimaryKey(), refillHistoryLog);
    }


    /**
     * Caches the refill history logs in the entity cache if it is enabled.
     *
     * @param refillHistoryLogs the refill history logs
     */
    @Override
    public void cacheResult(List<RefillHistoryLog> refillHistoryLogs)
    {
        for (RefillHistoryLog refillHistoryLog : refillHistoryLogs)
        {
            if (dummyEntityCache.getResult(RefillHistoryLogImpl.class, refillHistoryLog.getPrimaryKey()) == null)
            {
                cacheResult(refillHistoryLog);
            }
        }
    }


    /**
     * Clears the cache for all refill history logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RefillHistoryLogImpl.class);
        dummyFinderCache.clearCache(RefillHistoryLogImpl.class);
    }


    /**
     * Clears the cache for the refill history log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RefillHistoryLog refillHistoryLog)
    {
        dummyEntityCache.removeResult(RefillHistoryLogImpl.class, refillHistoryLog);
    }


    @Override
    public void clearCache(List<RefillHistoryLog> refillHistoryLogs)
    {
        for (RefillHistoryLog refillHistoryLog : refillHistoryLogs)
        {
            dummyEntityCache.removeResult(RefillHistoryLogImpl.class, refillHistoryLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RefillHistoryLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RefillHistoryLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new refill history log with the primary key. Does not add the refill
     * history log to the database.
     *
     * @param refillhistoryindex the primary key for the new refill history log
     * @return the new refill history log
     */
    @Override
    public RefillHistoryLog create(long refillhistoryindex)
    {
        RefillHistoryLog refillHistoryLog = new RefillHistoryLogImpl();
        refillHistoryLog.setNew(true);
        refillHistoryLog.setPrimaryKey(refillhistoryindex);
        refillHistoryLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return refillHistoryLog;
    }


    /**
     * Removes the refill history log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log that was removed
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    @Override
    public RefillHistoryLog remove(long refillhistoryindex) throws NoSuchRefillHistoryLogException
    {
        return remove((Serializable) refillhistoryindex);
    }


    /**
     * Removes the refill history log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the refill history log
     * @return the refill history log that was removed
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    @Override
    public RefillHistoryLog remove(Serializable primaryKey) throws NoSuchRefillHistoryLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            RefillHistoryLog refillHistoryLog = (RefillHistoryLog) session.get(RefillHistoryLogImpl.class, primaryKey);
            if (refillHistoryLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRefillHistoryLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(refillHistoryLog);
        }
        catch (NoSuchRefillHistoryLogException noSuchEntityException)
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
    protected RefillHistoryLog removeImpl(RefillHistoryLog refillHistoryLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(refillHistoryLog))
            {
                refillHistoryLog = (RefillHistoryLog) session.get(RefillHistoryLogImpl.class, refillHistoryLog.getPrimaryKeyObj());
            }
            if (refillHistoryLog != null)
            {
                session.delete(refillHistoryLog);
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
        if (refillHistoryLog != null)
        {
            clearCache(refillHistoryLog);
        }
        return refillHistoryLog;
    }


    @Override
    public RefillHistoryLog updateImpl(RefillHistoryLog refillHistoryLog)
    {
        boolean isNew = refillHistoryLog.isNew();
        if (!(refillHistoryLog instanceof RefillHistoryLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(refillHistoryLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(refillHistoryLog);
                throw new IllegalArgumentException("Implement ModelWrapper in refillHistoryLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom RefillHistoryLog implementation " + refillHistoryLog.getClass());
        }
        RefillHistoryLogModelImpl refillHistoryLogModelImpl = (RefillHistoryLogModelImpl) refillHistoryLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(refillHistoryLog);
            }
            else
            {
                refillHistoryLog = (RefillHistoryLog) session.merge(refillHistoryLog);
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
        dummyEntityCache.putResult(RefillHistoryLogImpl.class, refillHistoryLogModelImpl, false, true);
        if (isNew)
        {
            refillHistoryLog.setNew(false);
        }
        refillHistoryLog.resetOriginalValues();
        return refillHistoryLog;
    }


    /**
     * Returns the refill history log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the refill history log
     * @return the refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    @Override
    public RefillHistoryLog findByPrimaryKey(Serializable primaryKey) throws NoSuchRefillHistoryLogException
    {
        RefillHistoryLog refillHistoryLog = fetchByPrimaryKey(primaryKey);
        if (refillHistoryLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRefillHistoryLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return refillHistoryLog;
    }


    /**
     * Returns the refill history log with the primary key or throws a
     * <code>NoSuchRefillHistoryLogException</code> if it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    @Override
    public RefillHistoryLog findByPrimaryKey(long refillhistoryindex) throws NoSuchRefillHistoryLogException
    {
        return findByPrimaryKey((Serializable) refillhistoryindex);
    }


    /**
     * Returns the refill history log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log, or <code>null</code> if a refill history log with
     *         the primary key could not be found
     */
    @Override
    public RefillHistoryLog fetchByPrimaryKey(long refillhistoryindex)
    {
        return fetchByPrimaryKey((Serializable) refillhistoryindex);
    }


    /**
     * Returns all the refill history logs.
     *
     * @return the refill history logs
     */
    @Override
    public List<RefillHistoryLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of refill history logs
     */
    @Override
    public List<RefillHistoryLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history logs
     */
    @Override
    public List<RefillHistoryLog> findAll(int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history logs
     */
    @Override
    public List<RefillHistoryLog> findAll(int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator, boolean useFinderCache)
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
        List<RefillHistoryLog> list = null;
        if (useFinderCache)
        {
            list = (List<RefillHistoryLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_REFILLHISTORYLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_REFILLHISTORYLOG;
                sql = sql.concat(RefillHistoryLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RefillHistoryLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the refill history logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RefillHistoryLog refillHistoryLog : findAll())
        {
            remove(refillHistoryLog);
        }
    }


    /**
     * Returns the number of refill history logs.
     *
     * @return the number of refill history logs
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
                Query query = session.createQuery(_SQL_COUNT_REFILLHISTORYLOG);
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
        return "refillhistoryindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_REFILLHISTORYLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RefillHistoryLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the refill history log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new RefillHistoryLogModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(RefillHistoryLogImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_REFILLHISTORYLOG = "SELECT refillHistoryLog FROM RefillHistoryLog refillHistoryLog";
    private static final String _SQL_SELECT_REFILLHISTORYLOG_WHERE = "SELECT refillHistoryLog FROM RefillHistoryLog refillHistoryLog WHERE ";
    private static final String _SQL_COUNT_REFILLHISTORYLOG = "SELECT COUNT(refillHistoryLog) FROM RefillHistoryLog refillHistoryLog";
    private static final String _SQL_COUNT_REFILLHISTORYLOG_WHERE = "SELECT COUNT(refillHistoryLog) FROM RefillHistoryLog refillHistoryLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "refillHistoryLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RefillHistoryLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RefillHistoryLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RefillHistoryLogPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RefillHistoryLogModelArgumentsResolver implements ArgumentsResolver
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
            RefillHistoryLogModelImpl refillHistoryLogModelImpl = (RefillHistoryLogModelImpl) baseModel;
            long columnBitmask = refillHistoryLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(refillHistoryLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= refillHistoryLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(refillHistoryLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RefillHistoryLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RefillHistoryLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RefillHistoryLogModelImpl refillHistoryLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = refillHistoryLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = refillHistoryLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}