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
package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchOperationsErrorHistoryException;
import com.alepo.se.administrator.model.OperationsErrorHistory;
import com.alepo.se.administrator.model.OperationsErrorHistoryTable;
import com.alepo.se.administrator.model.impl.OperationsErrorHistoryImpl;
import com.alepo.se.administrator.model.impl.OperationsErrorHistoryModelImpl;
import com.alepo.se.administrator.service.persistence.OperationsErrorHistoryPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
 * The persistence implementation for the operations error history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {OperationsErrorHistoryPersistence.class, BasePersistence.class})
public class OperationsErrorHistoryPersistenceImpl extends BasePersistenceImpl<OperationsErrorHistory> implements OperationsErrorHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>OperationsErrorHistoryUtil</code> to access the operations error history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = OperationsErrorHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the operations error histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations error histories where companyId = &#63;.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @return the range of matching operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operations error histories where companyId =
     * &#63;.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<OperationsErrorHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations error histories where companyId =
     * &#63;.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<OperationsErrorHistory> orderByComparator, boolean useFinderCache)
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
        List<OperationsErrorHistory> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsErrorHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationsErrorHistory operationsErrorHistory : list)
                {
                    if (companyId != operationsErrorHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_OPERATIONSERRORHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationsErrorHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<OperationsErrorHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations error history
     * @throws NoSuchOperationsErrorHistoryException if a matching operations error
     *             history could not be found
     */
    @Override
    public OperationsErrorHistory findByCompanyId_First(long companyId, OrderByComparator<OperationsErrorHistory> orderByComparator)
            throws NoSuchOperationsErrorHistoryException
    {
        OperationsErrorHistory operationsErrorHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (operationsErrorHistory != null)
        {
            return operationsErrorHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsErrorHistoryException(sb.toString());
    }


    /**
     * Returns the first operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations error history, or <code>null</code> if a
     *         matching operations error history could not be found
     */
    @Override
    public OperationsErrorHistory fetchByCompanyId_First(long companyId, OrderByComparator<OperationsErrorHistory> orderByComparator)
    {
        List<OperationsErrorHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations error history
     * @throws NoSuchOperationsErrorHistoryException if a matching operations error
     *             history could not be found
     */
    @Override
    public OperationsErrorHistory findByCompanyId_Last(long companyId, OrderByComparator<OperationsErrorHistory> orderByComparator)
            throws NoSuchOperationsErrorHistoryException
    {
        OperationsErrorHistory operationsErrorHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (operationsErrorHistory != null)
        {
            return operationsErrorHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsErrorHistoryException(sb.toString());
    }


    /**
     * Returns the last operations error history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations error history, or <code>null</code> if a
     *         matching operations error history could not be found
     */
    @Override
    public OperationsErrorHistory fetchByCompanyId_Last(long companyId, OrderByComparator<OperationsErrorHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationsErrorHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operations error histories before and after the current operations
     * error history in the ordered set where companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations error history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations error history
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    @Override
    public OperationsErrorHistory[] findByCompanyId_PrevAndNext(long eventLogIndex, long companyId,
            OrderByComparator<OperationsErrorHistory> orderByComparator) throws NoSuchOperationsErrorHistoryException
    {
        OperationsErrorHistory operationsErrorHistory = findByPrimaryKey(eventLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationsErrorHistory[] array = new OperationsErrorHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, operationsErrorHistory, companyId, orderByComparator, true);
            array[1] = operationsErrorHistory;
            array[2] = getByCompanyId_PrevAndNext(session, operationsErrorHistory, companyId, orderByComparator, false);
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


    protected OperationsErrorHistory getByCompanyId_PrevAndNext(Session session, OperationsErrorHistory operationsErrorHistory, long companyId,
            OrderByComparator<OperationsErrorHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_OPERATIONSERRORHISTORY_WHERE);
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
            sb.append(OperationsErrorHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationsErrorHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationsErrorHistory> list = query.list();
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
     * Removes all the operations error histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (OperationsErrorHistory operationsErrorHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(operationsErrorHistory);
        }
    }


    /**
     * Returns the number of operations error histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations error histories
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
            sb.append(_SQL_COUNT_OPERATIONSERRORHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "operationsErrorHistory.companyId = ?";


    public OperationsErrorHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("eventLogIndex", "EventLogIndex");
        dbColumnNames.put("operationsEventIndex", "OperationsEventIndex");
        dbColumnNames.put("eventDate", "EventDate");
        dbColumnNames.put("operationErrorMessage", "OperationErrorMessage");
        dbColumnNames.put("operationErrorCode", "OperationErrorCode");
        dbColumnNames.put("operationComment", "Comments");
        dbColumnNames.put("source", "Source");
        dbColumnNames.put("operatorID", "OperatorID");
        dbColumnNames.put("channelId", "ChannelId");
        setDBColumnNames(dbColumnNames);
        setModelClass(OperationsErrorHistory.class);
        setModelImplClass(OperationsErrorHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(OperationsErrorHistoryTable.INSTANCE);
    }


    /**
     * Caches the operations error history in the entity cache if it is enabled.
     *
     * @param operationsErrorHistory the operations error history
     */
    @Override
    public void cacheResult(OperationsErrorHistory operationsErrorHistory)
    {
        dummyEntityCache.putResult(OperationsErrorHistoryImpl.class, operationsErrorHistory.getPrimaryKey(), operationsErrorHistory);
    }


    /**
     * Caches the operations error histories in the entity cache if it is enabled.
     *
     * @param operationsErrorHistories the operations error histories
     */
    @Override
    public void cacheResult(List<OperationsErrorHistory> operationsErrorHistories)
    {
        for (OperationsErrorHistory operationsErrorHistory : operationsErrorHistories)
        {
            if (dummyEntityCache.getResult(OperationsErrorHistoryImpl.class, operationsErrorHistory.getPrimaryKey()) == null)
            {
                cacheResult(operationsErrorHistory);
            }
        }
    }


    /**
     * Clears the cache for all operations error histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(OperationsErrorHistoryImpl.class);
        dummyFinderCache.clearCache(OperationsErrorHistoryImpl.class);
    }


    /**
     * Clears the cache for the operations error history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(OperationsErrorHistory operationsErrorHistory)
    {
        dummyEntityCache.removeResult(OperationsErrorHistoryImpl.class, operationsErrorHistory);
    }


    @Override
    public void clearCache(List<OperationsErrorHistory> operationsErrorHistories)
    {
        for (OperationsErrorHistory operationsErrorHistory : operationsErrorHistories)
        {
            dummyEntityCache.removeResult(OperationsErrorHistoryImpl.class, operationsErrorHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(OperationsErrorHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(OperationsErrorHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new operations error history with the primary key. Does not add the
     * operations error history to the database.
     *
     * @param eventLogIndex the primary key for the new operations error history
     * @return the new operations error history
     */
    @Override
    public OperationsErrorHistory create(long eventLogIndex)
    {
        OperationsErrorHistory operationsErrorHistory = new OperationsErrorHistoryImpl();
        operationsErrorHistory.setNew(true);
        operationsErrorHistory.setPrimaryKey(eventLogIndex);
        operationsErrorHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsErrorHistory;
    }


    /**
     * Removes the operations error history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history that was removed
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    @Override
    public OperationsErrorHistory remove(long eventLogIndex) throws NoSuchOperationsErrorHistoryException
    {
        return remove((Serializable) eventLogIndex);
    }


    /**
     * Removes the operations error history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the operations error history
     * @return the operations error history that was removed
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    @Override
    public OperationsErrorHistory remove(Serializable primaryKey) throws NoSuchOperationsErrorHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            OperationsErrorHistory operationsErrorHistory = (OperationsErrorHistory) session.get(OperationsErrorHistoryImpl.class, primaryKey);
            if (operationsErrorHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchOperationsErrorHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(operationsErrorHistory);
        }
        catch (NoSuchOperationsErrorHistoryException noSuchEntityException)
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
    protected OperationsErrorHistory removeImpl(OperationsErrorHistory operationsErrorHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(operationsErrorHistory))
            {
                operationsErrorHistory = (OperationsErrorHistory) session.get(OperationsErrorHistoryImpl.class,
                        operationsErrorHistory.getPrimaryKeyObj());
            }
            if (operationsErrorHistory != null)
            {
                session.delete(operationsErrorHistory);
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
        if (operationsErrorHistory != null)
        {
            clearCache(operationsErrorHistory);
        }
        return operationsErrorHistory;
    }


    @Override
    public OperationsErrorHistory updateImpl(OperationsErrorHistory operationsErrorHistory)
    {
        boolean isNew = operationsErrorHistory.isNew();
        if (!(operationsErrorHistory instanceof OperationsErrorHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(operationsErrorHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(operationsErrorHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in operationsErrorHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom OperationsErrorHistory implementation " + operationsErrorHistory.getClass());
        }
        OperationsErrorHistoryModelImpl operationsErrorHistoryModelImpl = (OperationsErrorHistoryModelImpl) operationsErrorHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(operationsErrorHistory);
            }
            else
            {
                operationsErrorHistory = (OperationsErrorHistory) session.merge(operationsErrorHistory);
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
        dummyEntityCache.putResult(OperationsErrorHistoryImpl.class, operationsErrorHistoryModelImpl, false, true);
        if (isNew)
        {
            operationsErrorHistory.setNew(false);
        }
        operationsErrorHistory.resetOriginalValues();
        return operationsErrorHistory;
    }


    /**
     * Returns the operations error history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the operations error history
     * @return the operations error history
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    @Override
    public OperationsErrorHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchOperationsErrorHistoryException
    {
        OperationsErrorHistory operationsErrorHistory = fetchByPrimaryKey(primaryKey);
        if (operationsErrorHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchOperationsErrorHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return operationsErrorHistory;
    }


    /**
     * Returns the operations error history with the primary key or throws a
     * <code>NoSuchOperationsErrorHistoryException</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history
     * @throws NoSuchOperationsErrorHistoryException if a operations error history with
     *             the primary key could not be found
     */
    @Override
    public OperationsErrorHistory findByPrimaryKey(long eventLogIndex) throws NoSuchOperationsErrorHistoryException
    {
        return findByPrimaryKey((Serializable) eventLogIndex);
    }


    /**
     * Returns the operations error history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history, or <code>null</code> if a operations error
     *         history with the primary key could not be found
     */
    @Override
    public OperationsErrorHistory fetchByPrimaryKey(long eventLogIndex)
    {
        return fetchByPrimaryKey((Serializable) eventLogIndex);
    }


    /**
     * Returns all the operations error histories.
     *
     * @return the operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations error histories.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @return the range of operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the operations error histories.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findAll(int start, int end, OrderByComparator<OperationsErrorHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations error histories.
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
     * <code>OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations error histories
     */
    @Override
    public List<OperationsErrorHistory> findAll(int start, int end, OrderByComparator<OperationsErrorHistory> orderByComparator,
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
        List<OperationsErrorHistory> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsErrorHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_OPERATIONSERRORHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_OPERATIONSERRORHISTORY;
                sql = sql.concat(OperationsErrorHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<OperationsErrorHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the operations error histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (OperationsErrorHistory operationsErrorHistory : findAll())
        {
            remove(operationsErrorHistory);
        }
    }


    /**
     * Returns the number of operations error histories.
     *
     * @return the number of operations error histories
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
                Query query = session.createQuery(_SQL_COUNT_OPERATIONSERRORHISTORY);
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
        return "EventLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_OPERATIONSERRORHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return OperationsErrorHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the operations error history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new OperationsErrorHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(OperationsErrorHistoryImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_OPERATIONSERRORHISTORY = "SELECT operationsErrorHistory FROM OperationsErrorHistory operationsErrorHistory";
    private static final String _SQL_SELECT_OPERATIONSERRORHISTORY_WHERE = "SELECT operationsErrorHistory FROM OperationsErrorHistory operationsErrorHistory WHERE ";
    private static final String _SQL_COUNT_OPERATIONSERRORHISTORY = "SELECT COUNT(operationsErrorHistory) FROM OperationsErrorHistory operationsErrorHistory";
    private static final String _SQL_COUNT_OPERATIONSERRORHISTORY_WHERE = "SELECT COUNT(operationsErrorHistory) FROM OperationsErrorHistory operationsErrorHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "operationsErrorHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No OperationsErrorHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No OperationsErrorHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(OperationsErrorHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"eventLogIndex", "operationsEventIndex", "eventDate",
            "operationErrorMessage", "operationErrorCode", "operationComment", "source", "operatorID", "channelId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class OperationsErrorHistoryModelArgumentsResolver implements ArgumentsResolver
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
            OperationsErrorHistoryModelImpl operationsErrorHistoryModelImpl = (OperationsErrorHistoryModelImpl) baseModel;
            long columnBitmask = operationsErrorHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(operationsErrorHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= operationsErrorHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(operationsErrorHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return OperationsErrorHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return OperationsErrorHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(OperationsErrorHistoryModelImpl operationsErrorHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = operationsErrorHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = operationsErrorHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}