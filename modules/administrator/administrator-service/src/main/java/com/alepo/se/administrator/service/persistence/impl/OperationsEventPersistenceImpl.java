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

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.OperationsEventTable;
import com.alepo.se.administrator.model.impl.OperationsEventImpl;
import com.alepo.se.administrator.model.impl.OperationsEventModelImpl;
import com.alepo.se.administrator.service.persistence.OperationsEventPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
 * The persistence implementation for the operations event service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {OperationsEventPersistence.class, BasePersistence.class})
public class OperationsEventPersistenceImpl extends BasePersistenceImpl<OperationsEvent> implements OperationsEventPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>OperationsEventUtil</code> to access the operations event persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = OperationsEventImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByCommandName;
    private FinderPath _finderPathCountByCommandName;


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchOperationsEventException</code> if it could not be found.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    @Override
    public OperationsEvent findByCommandName(String commandName, long companyId) throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = fetchByCommandName(commandName, companyId);
        if (operationsEvent == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("commandName=");
            sb.append(commandName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchOperationsEventException(sb.toString());
        }
        return operationsEvent;
    }


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    @Override
    public OperationsEvent fetchByCommandName(String commandName, long companyId)
    {
        return fetchByCommandName(commandName, companyId, true);
    }


    /**
     * Returns the operations event where commandName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    @Override
    public OperationsEvent fetchByCommandName(String commandName, long companyId, boolean useFinderCache)
    {
        commandName = Objects.toString(commandName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{commandName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByCommandName, finderArgs);
        }
        if (result instanceof OperationsEvent)
        {
            OperationsEvent operationsEvent = (OperationsEvent) result;
            if (!Objects.equals(commandName, operationsEvent.getCommandName()) || (companyId != operationsEvent.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_OPERATIONSEVENT_WHERE);
            boolean bindCommandName = false;
            if (commandName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_COMMANDNAME_COMMANDNAME_3);
            }
            else
            {
                bindCommandName = true;
                sb.append(_FINDER_COLUMN_COMMANDNAME_COMMANDNAME_2);
            }
            sb.append(_FINDER_COLUMN_COMMANDNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCommandName)
                {
                    queryPos.add(commandName);
                }
                queryPos.add(companyId);
                List<OperationsEvent> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByCommandName, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{commandName, companyId};
                            }
                            _log.warn("OperationsEventPersistenceImpl.fetchByCommandName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    OperationsEvent operationsEvent = list.get(0);
                    result = operationsEvent;
                    cacheResult(operationsEvent);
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
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (OperationsEvent) result;
        }
    }


    /**
     * Removes the operations event where commandName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the operations event that was removed
     */
    @Override
    public OperationsEvent removeByCommandName(String commandName, long companyId) throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = findByCommandName(commandName, companyId);
        return remove(operationsEvent);
    }


    /**
     * Returns the number of operations events where commandName = &#63; and companyId =
     * &#63;.
     *
     * @param commandName the command name
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    @Override
    public int countByCommandName(String commandName, long companyId)
    {
        commandName = Objects.toString(commandName, "");
        FinderPath finderPath = _finderPathCountByCommandName;
        Object[] finderArgs = new Object[]{commandName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_OPERATIONSEVENT_WHERE);
            boolean bindCommandName = false;
            if (commandName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_COMMANDNAME_COMMANDNAME_3);
            }
            else
            {
                bindCommandName = true;
                sb.append(_FINDER_COLUMN_COMMANDNAME_COMMANDNAME_2);
            }
            sb.append(_FINDER_COLUMN_COMMANDNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCommandName)
                {
                    queryPos.add(commandName);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMMANDNAME_COMMANDNAME_2 = "operationsEvent.commandName = ? AND ";
    private static final String _FINDER_COLUMN_COMMANDNAME_COMMANDNAME_3 = "(operationsEvent.commandName IS NULL OR operationsEvent.commandName = '') AND ";
    private static final String _FINDER_COLUMN_COMMANDNAME_COMPANYID_2 = "operationsEvent.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operations events
     */
    @Override
    public List<OperationsEvent> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @return the range of matching operations events
     */
    @Override
    public List<OperationsEvent> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operations events
     */
    @Override
    public List<OperationsEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operations events
     */
    @Override
    public List<OperationsEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationsEvent> orderByComparator,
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
        List<OperationsEvent> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsEvent>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationsEvent operationsEvent : list)
                {
                    if (companyId != operationsEvent.getCompanyId())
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
            sb.append(_SQL_SELECT_OPERATIONSEVENT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationsEventModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<OperationsEvent>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    @Override
    public OperationsEvent findByCompanyId_First(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
            throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = fetchByCompanyId_First(companyId, orderByComparator);
        if (operationsEvent != null)
        {
            return operationsEvent;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsEventException(sb.toString());
    }


    /**
     * Returns the first operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    @Override
    public OperationsEvent fetchByCompanyId_First(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
    {
        List<OperationsEvent> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations event
     * @throws NoSuchOperationsEventException if a matching operations event could not be
     *             found
     */
    @Override
    public OperationsEvent findByCompanyId_Last(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
            throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = fetchByCompanyId_Last(companyId, orderByComparator);
        if (operationsEvent != null)
        {
            return operationsEvent;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationsEventException(sb.toString());
    }


    /**
     * Returns the last operations event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operations event, or <code>null</code> if a matching
     *         operations event could not be found
     */
    @Override
    public OperationsEvent fetchByCompanyId_Last(long companyId, OrderByComparator<OperationsEvent> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationsEvent> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operations events before and after the current operations event in the
     * ordered set where companyId = &#63;.
     *
     * @param operationsEventIndex the primary key of the current operations event
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    @Override
    public OperationsEvent[] findByCompanyId_PrevAndNext(long operationsEventIndex, long companyId,
            OrderByComparator<OperationsEvent> orderByComparator) throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = findByPrimaryKey(operationsEventIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationsEvent[] array = new OperationsEventImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, operationsEvent, companyId, orderByComparator, true);
            array[1] = operationsEvent;
            array[2] = getByCompanyId_PrevAndNext(session, operationsEvent, companyId, orderByComparator, false);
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


    protected OperationsEvent getByCompanyId_PrevAndNext(Session session, OperationsEvent operationsEvent, long companyId,
            OrderByComparator<OperationsEvent> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_OPERATIONSEVENT_WHERE);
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
            sb.append(OperationsEventModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationsEvent))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationsEvent> list = query.list();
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
     * Removes all the operations events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (OperationsEvent operationsEvent : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(operationsEvent);
        }
    }


    /**
     * Returns the number of operations events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operations events
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_OPERATIONSEVENT_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "operationsEvent.companyId = ?";


    public OperationsEventPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("operationsEventIndex", "OperationsEventIndex");
        dbColumnNames.put("commandName", "CommandName");
        dbColumnNames.put("displayEventName", "DisplayEventName");
        dbColumnNames.put("fieldsUpdated", "FieldsUpdated");
        dbColumnNames.put("entityClass", "EntityClass");
        dbColumnNames.put("isCommentable", "AllowInsert");
        setDBColumnNames(dbColumnNames);
        setModelClass(OperationsEvent.class);
        setModelImplClass(OperationsEventImpl.class);
        setModelPKClass(long.class);
        setTable(OperationsEventTable.INSTANCE);
    }


    /**
     * Caches the operations event in the entity cache if it is enabled.
     *
     * @param operationsEvent the operations event
     */
    @Override
    public void cacheResult(OperationsEvent operationsEvent)
    {
        entityCache.putResult(OperationsEventImpl.class, operationsEvent.getPrimaryKey(), operationsEvent);
        finderCache.putResult(_finderPathFetchByCommandName, new Object[]{operationsEvent.getCommandName(), operationsEvent.getCompanyId()},
                operationsEvent);
    }


    /**
     * Caches the operations events in the entity cache if it is enabled.
     *
     * @param operationsEvents the operations events
     */
    @Override
    public void cacheResult(List<OperationsEvent> operationsEvents)
    {
        for (OperationsEvent operationsEvent : operationsEvents)
        {
            if (entityCache.getResult(OperationsEventImpl.class, operationsEvent.getPrimaryKey()) == null)
            {
                cacheResult(operationsEvent);
            }
        }
    }


    /**
     * Clears the cache for all operations events.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(OperationsEventImpl.class);
        finderCache.clearCache(OperationsEventImpl.class);
    }


    /**
     * Clears the cache for the operations event.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(OperationsEvent operationsEvent)
    {
        entityCache.removeResult(OperationsEventImpl.class, operationsEvent);
    }


    @Override
    public void clearCache(List<OperationsEvent> operationsEvents)
    {
        for (OperationsEvent operationsEvent : operationsEvents)
        {
            entityCache.removeResult(OperationsEventImpl.class, operationsEvent);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(OperationsEventImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(OperationsEventImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(OperationsEventModelImpl operationsEventModelImpl)
    {
        Object[] args = new Object[]{operationsEventModelImpl.getCommandName(), operationsEventModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByCommandName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByCommandName, args, operationsEventModelImpl);
    }


    /**
     * Creates a new operations event with the primary key. Does not add the operations
     * event to the database.
     *
     * @param operationsEventIndex the primary key for the new operations event
     * @return the new operations event
     */
    @Override
    public OperationsEvent create(long operationsEventIndex)
    {
        OperationsEvent operationsEvent = new OperationsEventImpl();
        operationsEvent.setNew(true);
        operationsEvent.setPrimaryKey(operationsEventIndex);
        operationsEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsEvent;
    }


    /**
     * Removes the operations event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event that was removed
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    @Override
    public OperationsEvent remove(long operationsEventIndex) throws NoSuchOperationsEventException
    {
        return remove((Serializable) operationsEventIndex);
    }


    /**
     * Removes the operations event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the operations event
     * @return the operations event that was removed
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    @Override
    public OperationsEvent remove(Serializable primaryKey) throws NoSuchOperationsEventException
    {
        Session session = null;
        try
        {
            session = openSession();
            OperationsEvent operationsEvent = (OperationsEvent) session.get(OperationsEventImpl.class, primaryKey);
            if (operationsEvent == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchOperationsEventException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(operationsEvent);
        }
        catch (NoSuchOperationsEventException noSuchEntityException)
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
    protected OperationsEvent removeImpl(OperationsEvent operationsEvent)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(operationsEvent))
            {
                operationsEvent = (OperationsEvent) session.get(OperationsEventImpl.class, operationsEvent.getPrimaryKeyObj());
            }
            if (operationsEvent != null)
            {
                session.delete(operationsEvent);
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
        if (operationsEvent != null)
        {
            clearCache(operationsEvent);
        }
        return operationsEvent;
    }


    @Override
    public OperationsEvent updateImpl(OperationsEvent operationsEvent)
    {
        boolean isNew = operationsEvent.isNew();
        if (!(operationsEvent instanceof OperationsEventModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(operationsEvent.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(operationsEvent);
                throw new IllegalArgumentException("Implement ModelWrapper in operationsEvent proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom OperationsEvent implementation " + operationsEvent.getClass());
        }
        OperationsEventModelImpl operationsEventModelImpl = (OperationsEventModelImpl) operationsEvent;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(operationsEvent);
            }
            else
            {
                operationsEvent = (OperationsEvent) session.merge(operationsEvent);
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
        entityCache.putResult(OperationsEventImpl.class, operationsEventModelImpl, false, true);
        cacheUniqueFindersCache(operationsEventModelImpl);
        if (isNew)
        {
            operationsEvent.setNew(false);
        }
        operationsEvent.resetOriginalValues();
        return operationsEvent;
    }


    /**
     * Returns the operations event with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the operations event
     * @return the operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    @Override
    public OperationsEvent findByPrimaryKey(Serializable primaryKey) throws NoSuchOperationsEventException
    {
        OperationsEvent operationsEvent = fetchByPrimaryKey(primaryKey);
        if (operationsEvent == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchOperationsEventException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return operationsEvent;
    }


    /**
     * Returns the operations event with the primary key or throws a
     * <code>NoSuchOperationsEventException</code> if it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event
     * @throws NoSuchOperationsEventException if a operations event with the primary key
     *             could not be found
     */
    @Override
    public OperationsEvent findByPrimaryKey(long operationsEventIndex) throws NoSuchOperationsEventException
    {
        return findByPrimaryKey((Serializable) operationsEventIndex);
    }


    /**
     * Returns the operations event with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event, or <code>null</code> if a operations event with the
     *         primary key could not be found
     */
    @Override
    public OperationsEvent fetchByPrimaryKey(long operationsEventIndex)
    {
        return fetchByPrimaryKey((Serializable) operationsEventIndex);
    }


    /**
     * Returns all the operations events.
     *
     * @return the operations events
     */
    @Override
    public List<OperationsEvent> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @return the range of operations events
     */
    @Override
    public List<OperationsEvent> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operations events
     */
    @Override
    public List<OperationsEvent> findAll(int start, int end, OrderByComparator<OperationsEvent> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operations events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operations events
     */
    @Override
    public List<OperationsEvent> findAll(int start, int end, OrderByComparator<OperationsEvent> orderByComparator, boolean useFinderCache)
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
        List<OperationsEvent> list = null;
        if (useFinderCache)
        {
            list = (List<OperationsEvent>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_OPERATIONSEVENT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_OPERATIONSEVENT;
                sql = sql.concat(OperationsEventModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<OperationsEvent>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the operations events from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (OperationsEvent operationsEvent : findAll())
        {
            remove(operationsEvent);
        }
    }


    /**
     * Returns the number of operations events.
     *
     * @return the number of operations events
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
                Query query = session.createQuery(_SQL_COUNT_OPERATIONSEVENT);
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
        return "OperationsEventIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_OPERATIONSEVENT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return OperationsEventModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the operations event persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new OperationsEventModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByCommandName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByCommandName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"CommandName", "companyId"}, true);
        _finderPathCountByCommandName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCommandName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"CommandName", "companyId"}, false);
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
        entityCache.removeCache(OperationsEventImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_OPERATIONSEVENT = "SELECT operationsEvent FROM OperationsEvent operationsEvent";
    private static final String _SQL_SELECT_OPERATIONSEVENT_WHERE = "SELECT operationsEvent FROM OperationsEvent operationsEvent WHERE ";
    private static final String _SQL_COUNT_OPERATIONSEVENT = "SELECT COUNT(operationsEvent) FROM OperationsEvent operationsEvent";
    private static final String _SQL_COUNT_OPERATIONSEVENT_WHERE = "SELECT COUNT(operationsEvent) FROM OperationsEvent operationsEvent WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "operationsEvent.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No OperationsEvent exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No OperationsEvent exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(OperationsEventPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"operationsEventIndex", "commandName", "displayEventName", "fieldsUpdated", "entityClass", "isCommentable"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class OperationsEventModelArgumentsResolver implements ArgumentsResolver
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
            OperationsEventModelImpl operationsEventModelImpl = (OperationsEventModelImpl) baseModel;
            long columnBitmask = operationsEventModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(operationsEventModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= operationsEventModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(operationsEventModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return OperationsEventImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return OperationsEventTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(OperationsEventModelImpl operationsEventModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = operationsEventModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = operationsEventModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}