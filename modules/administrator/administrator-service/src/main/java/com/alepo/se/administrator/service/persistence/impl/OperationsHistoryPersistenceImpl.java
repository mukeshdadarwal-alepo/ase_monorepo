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

import com.alepo.se.administrator.exception.NoSuchOperationsHistoryException;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.model.OperationsHistoryTable;
import com.alepo.se.administrator.model.impl.OperationsHistoryImpl;
import com.alepo.se.administrator.model.impl.OperationsHistoryModelImpl;
import com.alepo.se.administrator.service.persistence.OperationsHistoryPersistence;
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
 * The persistence implementation for the operations history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {OperationsHistoryPersistence.class, BasePersistence.class})
public class OperationsHistoryPersistenceImpl extends BasePersistenceImpl<OperationsHistory> implements OperationsHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>OperationsHistoryUtil</code> to access the operations history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = OperationsHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByUserAndEventIndex;
    private FinderPath _finderPathWithoutPaginationFindByUserAndEventIndex;
    private FinderPath _finderPathCountByUserAndEventIndex;


    /**
     * Returns all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operations histories
     */
    @Override
    public List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        return findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end)
    {
        return findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operations histories where userIndex = &#63;
     * and operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        return findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations histories where userIndex = &#63;
     * and operationsEventIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserAndEventIndex;
                finderArgs = new Object[]{userIndex, operationsEventIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserAndEventIndex;
            finderArgs = new Object[]{userIndex, operationsEventIndex, companyId, start, end, orderByComparator};
        }
        List<OperationsHistory> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationsHistory operationsHistory : list)
                {
                    if ((userIndex != operationsHistory.getUserIndex()) || (operationsEventIndex != operationsHistory.getOperationsEventIndex())
                            || (companyId != operationsHistory.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_OPERATIONSHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_OPERATIONSEVENTINDEX_2);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationsHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(operationsEventIndex);
                queryPos.add(companyId);
                list = (List<OperationsHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    @Override
    public OperationsHistory findByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = fetchByUserAndEventIndex_First(userIndex, operationsEventIndex, companyId, orderByComparator);
        if (operationsHistory != null)
        {
            return operationsHistory;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsHistoryException(sb.toString());
    }


    /**
     * Returns the first operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    @Override
    public OperationsHistory fetchByUserAndEventIndex_First(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        List<OperationsHistory> list = findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    @Override
    public OperationsHistory findByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = fetchByUserAndEventIndex_Last(userIndex, operationsEventIndex, companyId, orderByComparator);
        if (operationsHistory != null)
        {
            return operationsHistory;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsHistoryException(sb.toString());
    }


    /**
     * Returns the last operations history in the ordered set where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    @Override
    public OperationsHistory fetchByUserAndEventIndex_Last(long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator)
    {
        int count = countByUserAndEventIndex(userIndex, operationsEventIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationsHistory> list = findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operations histories before and after the current operations history in
     * the ordered set where userIndex = &#63; and operationsEventIndex = &#63; and
     * companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations history
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory[] findByUserAndEventIndex_PrevAndNext(long eventLogIndex, long userIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator) throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = findByPrimaryKey(eventLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationsHistory[] array = new OperationsHistoryImpl[3];
            array[0] = getByUserAndEventIndex_PrevAndNext(session, operationsHistory, userIndex, operationsEventIndex, companyId, orderByComparator,
                    true);
            array[1] = operationsHistory;
            array[2] = getByUserAndEventIndex_PrevAndNext(session, operationsHistory, userIndex, operationsEventIndex, companyId, orderByComparator,
                    false);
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


    protected OperationsHistory getByUserAndEventIndex_PrevAndNext(Session session, OperationsHistory operationsHistory, long userIndex,
            long operationsEventIndex, long companyId, OrderByComparator<OperationsHistory> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_OPERATIONSHISTORY_WHERE);
        sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_OPERATIONSEVENTINDEX_2);
        sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_COMPANYID_2);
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
            sb.append(OperationsHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(operationsEventIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationsHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationsHistory> list = query.list();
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
     * Removes all the operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    @Override
    public void removeByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        for (OperationsHistory operationsHistory : findByUserAndEventIndex(userIndex, operationsEventIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(operationsHistory);
        }
    }


    /**
     * Returns the number of operations histories where userIndex = &#63; and
     * operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operations histories
     */
    @Override
    public int countByUserAndEventIndex(long userIndex, long operationsEventIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserAndEventIndex;
        Object[] finderArgs = new Object[]{userIndex, operationsEventIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_OPERATIONSHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_OPERATIONSEVENTINDEX_2);
            sb.append(_FINDER_COLUMN_USERANDEVENTINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(operationsEventIndex);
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

    private static final String _FINDER_COLUMN_USERANDEVENTINDEX_USERINDEX_2 = "operationsHistory.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERANDEVENTINDEX_OPERATIONSEVENTINDEX_2 = "operationsHistory.operationsEventIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERANDEVENTINDEX_COMPANYID_2 = "operationsHistory.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations histories
     */
    @Override
    public List<OperationsHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations histories
     */
    @Override
    public List<OperationsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsHistory> orderByComparator,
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
        List<OperationsHistory> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationsHistory operationsHistory : list)
                {
                    if (companyId != operationsHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_OPERATIONSHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationsHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<OperationsHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    @Override
    public OperationsHistory findByCompanyId_First(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (operationsHistory != null)
        {
            return operationsHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsHistoryException(sb.toString());
    }


    /**
     * Returns the first operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    @Override
    public OperationsHistory fetchByCompanyId_First(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
    {
        List<OperationsHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history
     * @throws NoSuchOperationsHistoryException if a matching operations history could not
     *             be found
     */
    @Override
    public OperationsHistory findByCompanyId_Last(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (operationsHistory != null)
        {
            return operationsHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsHistoryException(sb.toString());
    }


    /**
     * Returns the last operations history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations history, or <code>null</code> if a matching
     *         operations history could not be found
     */
    @Override
    public OperationsHistory fetchByCompanyId_Last(long companyId, OrderByComparator<OperationsHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationsHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operations histories before and after the current operations history in
     * the ordered set where companyId = &#63;.
     *
     * @param eventLogIndex the primary key of the current operations history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory[] findByCompanyId_PrevAndNext(long eventLogIndex, long companyId, OrderByComparator<OperationsHistory> orderByComparator)
            throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = findByPrimaryKey(eventLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationsHistory[] array = new OperationsHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, operationsHistory, companyId, orderByComparator, true);
            array[1] = operationsHistory;
            array[2] = getByCompanyId_PrevAndNext(session, operationsHistory, companyId, orderByComparator, false);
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


    protected OperationsHistory getByCompanyId_PrevAndNext(Session session, OperationsHistory operationsHistory, long companyId,
            OrderByComparator<OperationsHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_OPERATIONSHISTORY_WHERE);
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
            sb.append(OperationsHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationsHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationsHistory> list = query.list();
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
     * Removes all the operations histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (OperationsHistory operationsHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(operationsHistory);
        }
    }


    /**
     * Returns the number of operations histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations histories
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
            sb.append(_SQL_COUNT_OPERATIONSHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "operationsHistory.companyId = ?";


    public OperationsHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("eventLogIndex", "EventLogIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("operationsEventIndex", "OperationsEventIndex");
        dbColumnNames.put("sourceIp", "SourceIp");
        dbColumnNames.put("eventDate", "EventDate");
        dbColumnNames.put("updateSummary", "UpdateSummary");
        dbColumnNames.put("operationComment", "Comments");
        dbColumnNames.put("source", "Source");
        dbColumnNames.put("operatorID", "OperatorID");
        dbColumnNames.put("channelId", "ChannelId");
        setDBColumnNames(dbColumnNames);
        setModelClass(OperationsHistory.class);
        setModelImplClass(OperationsHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(OperationsHistoryTable.INSTANCE);
    }


    /**
     * Caches the operations history in the entity cache if it is enabled.
     *
     * @param operationsHistory the operations history
     */
    @Override
    public void cacheResult(OperationsHistory operationsHistory)
    {
        dummyEntityCache.putResult(OperationsHistoryImpl.class, operationsHistory.getPrimaryKey(), operationsHistory);
    }


    /**
     * Caches the operations histories in the entity cache if it is enabled.
     *
     * @param operationsHistories the operations histories
     */
    @Override
    public void cacheResult(List<OperationsHistory> operationsHistories)
    {
        for (OperationsHistory operationsHistory : operationsHistories)
        {
            if (dummyEntityCache.getResult(OperationsHistoryImpl.class, operationsHistory.getPrimaryKey()) == null)
            {
                cacheResult(operationsHistory);
            }
        }
    }


    /**
     * Clears the cache for all operations histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(OperationsHistoryImpl.class);
        dummyFinderCache.clearCache(OperationsHistoryImpl.class);
    }


    /**
     * Clears the cache for the operations history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(OperationsHistory operationsHistory)
    {
        dummyEntityCache.removeResult(OperationsHistoryImpl.class, operationsHistory);
    }


    @Override
    public void clearCache(List<OperationsHistory> operationsHistories)
    {
        for (OperationsHistory operationsHistory : operationsHistories)
        {
            dummyEntityCache.removeResult(OperationsHistoryImpl.class, operationsHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(OperationsHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(OperationsHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new operations history with the primary key. Does not add the operations
     * history to the database.
     *
     * @param eventLogIndex the primary key for the new operations history
     * @return the new operations history
     */
    @Override
    public OperationsHistory create(long eventLogIndex)
    {
        OperationsHistory operationsHistory = new OperationsHistoryImpl();
        operationsHistory.setNew(true);
        operationsHistory.setPrimaryKey(eventLogIndex);
        operationsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsHistory;
    }


    /**
     * Removes the operations history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history that was removed
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory remove(long eventLogIndex) throws NoSuchOperationsHistoryException
    {
        return remove((Serializable) eventLogIndex);
    }


    /**
     * Removes the operations history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the operations history
     * @return the operations history that was removed
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory remove(Serializable primaryKey) throws NoSuchOperationsHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            OperationsHistory operationsHistory = (OperationsHistory) session.get(OperationsHistoryImpl.class, primaryKey);
            if (operationsHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchOperationsHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(operationsHistory);
        }
        catch (NoSuchOperationsHistoryException noSuchEntityException)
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
    protected OperationsHistory removeImpl(OperationsHistory operationsHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(operationsHistory))
            {
                operationsHistory = (OperationsHistory) session.get(OperationsHistoryImpl.class, operationsHistory.getPrimaryKeyObj());
            }
            if (operationsHistory != null)
            {
                session.delete(operationsHistory);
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
        if (operationsHistory != null)
        {
            clearCache(operationsHistory);
        }
        return operationsHistory;
    }


    @Override
    public OperationsHistory updateImpl(OperationsHistory operationsHistory)
    {
        boolean isNew = operationsHistory.isNew();
        if (!(operationsHistory instanceof OperationsHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(operationsHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(operationsHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in operationsHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom OperationsHistory implementation " + operationsHistory.getClass());
        }
        OperationsHistoryModelImpl operationsHistoryModelImpl = (OperationsHistoryModelImpl) operationsHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(operationsHistory);
            }
            else
            {
                operationsHistory = (OperationsHistory) session.merge(operationsHistory);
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
        dummyEntityCache.putResult(OperationsHistoryImpl.class, operationsHistoryModelImpl, false, true);
        if (isNew)
        {
            operationsHistory.setNew(false);
        }
        operationsHistory.resetOriginalValues();
        return operationsHistory;
    }


    /**
     * Returns the operations history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the operations history
     * @return the operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchOperationsHistoryException
    {
        OperationsHistory operationsHistory = fetchByPrimaryKey(primaryKey);
        if (operationsHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchOperationsHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return operationsHistory;
    }


    /**
     * Returns the operations history with the primary key or throws a
     * <code>NoSuchOperationsHistoryException</code> if it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history
     * @throws NoSuchOperationsHistoryException if a operations history with the primary
     *             key could not be found
     */
    @Override
    public OperationsHistory findByPrimaryKey(long eventLogIndex) throws NoSuchOperationsHistoryException
    {
        return findByPrimaryKey((Serializable) eventLogIndex);
    }


    /**
     * Returns the operations history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history, or <code>null</code> if a operations history with
     *         the primary key could not be found
     */
    @Override
    public OperationsHistory fetchByPrimaryKey(long eventLogIndex)
    {
        return fetchByPrimaryKey((Serializable) eventLogIndex);
    }


    /**
     * Returns all the operations histories.
     *
     * @return the operations histories
     */
    @Override
    public List<OperationsHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of operations histories
     */
    @Override
    public List<OperationsHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations histories
     */
    @Override
    public List<OperationsHistory> findAll(int start, int end, OrderByComparator<OperationsHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations histories
     */
    @Override
    public List<OperationsHistory> findAll(int start, int end, OrderByComparator<OperationsHistory> orderByComparator, boolean useFinderCache)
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
        List<OperationsHistory> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_OPERATIONSHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_OPERATIONSHISTORY;
                sql = sql.concat(OperationsHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<OperationsHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the operations histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (OperationsHistory operationsHistory : findAll())
        {
            remove(operationsHistory);
        }
    }


    /**
     * Returns the number of operations histories.
     *
     * @return the number of operations histories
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
                Query query = session.createQuery(_SQL_COUNT_OPERATIONSHISTORY);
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
        return _SQL_SELECT_OPERATIONSHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return OperationsHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the operations history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new OperationsHistoryModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByUserAndEventIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserAndEventIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "OperationsEventIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserAndEventIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserAndEventIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "OperationsEventIndex", "companyId"}, true);
        _finderPathCountByUserAndEventIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserAndEventIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "OperationsEventIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(OperationsHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_OPERATIONSHISTORY = "SELECT operationsHistory FROM OperationsHistory operationsHistory";
    private static final String _SQL_SELECT_OPERATIONSHISTORY_WHERE = "SELECT operationsHistory FROM OperationsHistory operationsHistory WHERE ";
    private static final String _SQL_COUNT_OPERATIONSHISTORY = "SELECT COUNT(operationsHistory) FROM OperationsHistory operationsHistory";
    private static final String _SQL_COUNT_OPERATIONSHISTORY_WHERE = "SELECT COUNT(operationsHistory) FROM OperationsHistory operationsHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "operationsHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No OperationsHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No OperationsHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(OperationsHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"eventLogIndex", "userIndex", "operationsEventIndex",
            "sourceIp", "eventDate", "updateSummary", "operationComment", "source", "operatorID", "channelId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class OperationsHistoryModelArgumentsResolver implements ArgumentsResolver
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
            OperationsHistoryModelImpl operationsHistoryModelImpl = (OperationsHistoryModelImpl) baseModel;
            long columnBitmask = operationsHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(operationsHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= operationsHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(operationsHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return OperationsHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return OperationsHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(OperationsHistoryModelImpl operationsHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = operationsHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = operationsHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}