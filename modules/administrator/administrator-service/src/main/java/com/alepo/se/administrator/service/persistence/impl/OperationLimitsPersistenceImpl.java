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

import com.alepo.se.administrator.exception.NoSuchOperationLimitsException;
import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.model.OperationLimitsTable;
import com.alepo.se.administrator.model.impl.OperationLimitsImpl;
import com.alepo.se.administrator.model.impl.OperationLimitsModelImpl;
import com.alepo.se.administrator.service.persistence.OperationLimitsPersistence;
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
 * The persistence implementation for the operation limits service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {OperationLimitsPersistence.class, BasePersistence.class})
public class OperationLimitsPersistenceImpl extends BasePersistenceImpl<OperationLimits> implements OperationLimitsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>OperationLimitsUtil</code> to access the operation limits persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = OperationLimitsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByOperationsEvent;
    private FinderPath _finderPathWithoutPaginationFindByOperationsEvent;
    private FinderPath _finderPathCountByOperationsEvent;


    /**
     * Returns all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    @Override
    public List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId)
    {
        return findByOperationsEvent(operationsEventIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operation limitses where operationsEventIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end)
    {
        return findByOperationsEvent(operationsEventIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operation limitses where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        return findByOperationsEvent(operationsEventIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operation limitses where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByOperationsEvent(long operationsEventIndex, long companyId, int start, int end,
            OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByOperationsEvent;
                finderArgs = new Object[]{operationsEventIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByOperationsEvent;
            finderArgs = new Object[]{operationsEventIndex, companyId, start, end, orderByComparator};
        }
        List<OperationLimits> list = null;
        if (useFinderCache)
        {
            list = (List<OperationLimits>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationLimits operationLimits : list)
                {
                    if ((operationsEventIndex != operationLimits.getOperationsEventIndex()) || (companyId != operationLimits.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_OPERATIONLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_OPERATIONSEVENT_OPERATIONSEVENTINDEX_2);
            sb.append(_FINDER_COLUMN_OPERATIONSEVENT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationLimitsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(operationsEventIndex);
                queryPos.add(companyId);
                list = (List<OperationLimits>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    @Override
    public OperationLimits findByOperationsEvent_First(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = fetchByOperationsEvent_First(operationsEventIndex, companyId, orderByComparator);
        if (operationLimits != null)
        {
            return operationLimits;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationLimitsException(sb.toString());
    }


    /**
     * Returns the first operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    @Override
    public OperationLimits fetchByOperationsEvent_First(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        List<OperationLimits> list = findByOperationsEvent(operationsEventIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    @Override
    public OperationLimits findByOperationsEvent_Last(long operationsEventIndex, long companyId, OrderByComparator<OperationLimits> orderByComparator)
            throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = fetchByOperationsEvent_Last(operationsEventIndex, companyId, orderByComparator);
        if (operationLimits != null)
        {
            return operationLimits;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationLimitsException(sb.toString());
    }


    /**
     * Returns the last operation limits in the ordered set where operationsEventIndex =
     * &#63; and companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    @Override
    public OperationLimits fetchByOperationsEvent_Last(long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator)
    {
        int count = countByOperationsEvent(operationsEventIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationLimits> list = findByOperationsEvent(operationsEventIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operation limitses before and after the current operation limits in the
     * ordered set where operationsEventIndex = &#63; and companyId = &#63;.
     *
     * @param operationLimitIndex the primary key of the current operation limits
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits[] findByOperationsEvent_PrevAndNext(long operationLimitIndex, long operationsEventIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = findByPrimaryKey(operationLimitIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationLimits[] array = new OperationLimitsImpl[3];
            array[0] = getByOperationsEvent_PrevAndNext(session, operationLimits, operationsEventIndex, companyId, orderByComparator, true);
            array[1] = operationLimits;
            array[2] = getByOperationsEvent_PrevAndNext(session, operationLimits, operationsEventIndex, companyId, orderByComparator, false);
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


    protected OperationLimits getByOperationsEvent_PrevAndNext(Session session, OperationLimits operationLimits, long operationsEventIndex,
            long companyId, OrderByComparator<OperationLimits> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_OPERATIONLIMITS_WHERE);
        sb.append(_FINDER_COLUMN_OPERATIONSEVENT_OPERATIONSEVENTINDEX_2);
        sb.append(_FINDER_COLUMN_OPERATIONSEVENT_COMPANYID_2);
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
            sb.append(OperationLimitsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(operationsEventIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationLimits))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationLimits> list = query.list();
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
     * Removes all the operation limitses where operationsEventIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     */
    @Override
    public void removeByOperationsEvent(long operationsEventIndex, long companyId)
    {
        for (OperationLimits operationLimits : findByOperationsEvent(operationsEventIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(operationLimits);
        }
    }


    /**
     * Returns the number of operation limitses where operationsEventIndex = &#63; and
     * companyId = &#63;.
     *
     * @param operationsEventIndex the operations event index
     * @param companyId the company ID
     * @return the number of matching operation limitses
     */
    @Override
    public int countByOperationsEvent(long operationsEventIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByOperationsEvent;
        Object[] finderArgs = new Object[]{operationsEventIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_OPERATIONLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_OPERATIONSEVENT_OPERATIONSEVENTINDEX_2);
            sb.append(_FINDER_COLUMN_OPERATIONSEVENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(operationsEventIndex);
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

    private static final String _FINDER_COLUMN_OPERATIONSEVENT_OPERATIONSEVENTINDEX_2 = "operationLimits.operationsEventIndex = ? AND ";
    private static final String _FINDER_COLUMN_OPERATIONSEVENT_COMPANYID_2 = "operationLimits.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching operation limitses
     */
    @Override
    public List<OperationLimits> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationLimits> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operation limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching operation limitses
     */
    @Override
    public List<OperationLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<OperationLimits> orderByComparator,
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
        List<OperationLimits> list = null;
        if (useFinderCache)
        {
            list = (List<OperationLimits>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (OperationLimits operationLimits : list)
                {
                    if (companyId != operationLimits.getCompanyId())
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
            sb.append(_SQL_SELECT_OPERATIONLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(OperationLimitsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<OperationLimits>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    @Override
    public OperationLimits findByCompanyId_First(long companyId, OrderByComparator<OperationLimits> orderByComparator)
            throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = fetchByCompanyId_First(companyId, orderByComparator);
        if (operationLimits != null)
        {
            return operationLimits;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationLimitsException(sb.toString());
    }


    /**
     * Returns the first operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    @Override
    public OperationLimits fetchByCompanyId_First(long companyId, OrderByComparator<OperationLimits> orderByComparator)
    {
        List<OperationLimits> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits
     * @throws NoSuchOperationLimitsException if a matching operation limits could not be
     *             found
     */
    @Override
    public OperationLimits findByCompanyId_Last(long companyId, OrderByComparator<OperationLimits> orderByComparator)
            throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = fetchByCompanyId_Last(companyId, orderByComparator);
        if (operationLimits != null)
        {
            return operationLimits;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchOperationLimitsException(sb.toString());
    }


    /**
     * Returns the last operation limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching operation limits, or <code>null</code> if a matching
     *         operation limits could not be found
     */
    @Override
    public OperationLimits fetchByCompanyId_Last(long companyId, OrderByComparator<OperationLimits> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<OperationLimits> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the operation limitses before and after the current operation limits in the
     * ordered set where companyId = &#63;.
     *
     * @param operationLimitIndex the primary key of the current operation limits
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits[] findByCompanyId_PrevAndNext(long operationLimitIndex, long companyId,
            OrderByComparator<OperationLimits> orderByComparator) throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = findByPrimaryKey(operationLimitIndex);
        Session session = null;
        try
        {
            session = openSession();
            OperationLimits[] array = new OperationLimitsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, operationLimits, companyId, orderByComparator, true);
            array[1] = operationLimits;
            array[2] = getByCompanyId_PrevAndNext(session, operationLimits, companyId, orderByComparator, false);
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


    protected OperationLimits getByCompanyId_PrevAndNext(Session session, OperationLimits operationLimits, long companyId,
            OrderByComparator<OperationLimits> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_OPERATIONLIMITS_WHERE);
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
            sb.append(OperationLimitsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(operationLimits))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<OperationLimits> list = query.list();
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
     * Removes all the operation limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (OperationLimits operationLimits : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(operationLimits);
        }
    }


    /**
     * Returns the number of operation limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching operation limitses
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
            sb.append(_SQL_COUNT_OPERATIONLIMITS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "operationLimits.companyId = ?";


    public OperationLimitsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("operationLimitIndex", "OperationLimitIndex");
        dbColumnNames.put("operationsEventIndex", "OperationsEventIndex");
        dbColumnNames.put("applyLimitFor", "ApplyLimitFor");
        dbColumnNames.put("roleId", "RoleId");
        dbColumnNames.put("limitType", "LimitType");
        dbColumnNames.put("limitConfiguration", "LimitConfiguration");
        dbColumnNames.put("description", "Description");
        setDBColumnNames(dbColumnNames);
        setModelClass(OperationLimits.class);
        setModelImplClass(OperationLimitsImpl.class);
        setModelPKClass(long.class);
        setTable(OperationLimitsTable.INSTANCE);
    }


    /**
     * Caches the operation limits in the entity cache if it is enabled.
     *
     * @param operationLimits the operation limits
     */
    @Override
    public void cacheResult(OperationLimits operationLimits)
    {
        entityCache.putResult(OperationLimitsImpl.class, operationLimits.getPrimaryKey(), operationLimits);
    }


    /**
     * Caches the operation limitses in the entity cache if it is enabled.
     *
     * @param operationLimitses the operation limitses
     */
    @Override
    public void cacheResult(List<OperationLimits> operationLimitses)
    {
        for (OperationLimits operationLimits : operationLimitses)
        {
            if (entityCache.getResult(OperationLimitsImpl.class, operationLimits.getPrimaryKey()) == null)
            {
                cacheResult(operationLimits);
            }
        }
    }


    /**
     * Clears the cache for all operation limitses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(OperationLimitsImpl.class);
        finderCache.clearCache(OperationLimitsImpl.class);
    }


    /**
     * Clears the cache for the operation limits.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(OperationLimits operationLimits)
    {
        entityCache.removeResult(OperationLimitsImpl.class, operationLimits);
    }


    @Override
    public void clearCache(List<OperationLimits> operationLimitses)
    {
        for (OperationLimits operationLimits : operationLimitses)
        {
            entityCache.removeResult(OperationLimitsImpl.class, operationLimits);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(OperationLimitsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(OperationLimitsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new operation limits with the primary key. Does not add the operation
     * limits to the database.
     *
     * @param operationLimitIndex the primary key for the new operation limits
     * @return the new operation limits
     */
    @Override
    public OperationLimits create(long operationLimitIndex)
    {
        OperationLimits operationLimits = new OperationLimitsImpl();
        operationLimits.setNew(true);
        operationLimits.setPrimaryKey(operationLimitIndex);
        operationLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationLimits;
    }


    /**
     * Removes the operation limits with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits that was removed
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits remove(long operationLimitIndex) throws NoSuchOperationLimitsException
    {
        return remove((Serializable) operationLimitIndex);
    }


    /**
     * Removes the operation limits with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the operation limits
     * @return the operation limits that was removed
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits remove(Serializable primaryKey) throws NoSuchOperationLimitsException
    {
        Session session = null;
        try
        {
            session = openSession();
            OperationLimits operationLimits = (OperationLimits) session.get(OperationLimitsImpl.class, primaryKey);
            if (operationLimits == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchOperationLimitsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(operationLimits);
        }
        catch (NoSuchOperationLimitsException noSuchEntityException)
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
    protected OperationLimits removeImpl(OperationLimits operationLimits)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(operationLimits))
            {
                operationLimits = (OperationLimits) session.get(OperationLimitsImpl.class, operationLimits.getPrimaryKeyObj());
            }
            if (operationLimits != null)
            {
                session.delete(operationLimits);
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
        if (operationLimits != null)
        {
            clearCache(operationLimits);
        }
        return operationLimits;
    }


    @Override
    public OperationLimits updateImpl(OperationLimits operationLimits)
    {
        boolean isNew = operationLimits.isNew();
        if (!(operationLimits instanceof OperationLimitsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(operationLimits.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(operationLimits);
                throw new IllegalArgumentException("Implement ModelWrapper in operationLimits proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom OperationLimits implementation " + operationLimits.getClass());
        }
        OperationLimitsModelImpl operationLimitsModelImpl = (OperationLimitsModelImpl) operationLimits;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(operationLimits);
            }
            else
            {
                operationLimits = (OperationLimits) session.merge(operationLimits);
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
        entityCache.putResult(OperationLimitsImpl.class, operationLimitsModelImpl, false, true);
        if (isNew)
        {
            operationLimits.setNew(false);
        }
        operationLimits.resetOriginalValues();
        return operationLimits;
    }


    /**
     * Returns the operation limits with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the operation limits
     * @return the operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits findByPrimaryKey(Serializable primaryKey) throws NoSuchOperationLimitsException
    {
        OperationLimits operationLimits = fetchByPrimaryKey(primaryKey);
        if (operationLimits == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchOperationLimitsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return operationLimits;
    }


    /**
     * Returns the operation limits with the primary key or throws a
     * <code>NoSuchOperationLimitsException</code> if it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits
     * @throws NoSuchOperationLimitsException if a operation limits with the primary key
     *             could not be found
     */
    @Override
    public OperationLimits findByPrimaryKey(long operationLimitIndex) throws NoSuchOperationLimitsException
    {
        return findByPrimaryKey((Serializable) operationLimitIndex);
    }


    /**
     * Returns the operation limits with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits, or <code>null</code> if a operation limits with the
     *         primary key could not be found
     */
    @Override
    public OperationLimits fetchByPrimaryKey(long operationLimitIndex)
    {
        return fetchByPrimaryKey((Serializable) operationLimitIndex);
    }


    /**
     * Returns all the operation limitses.
     *
     * @return the operation limitses
     */
    @Override
    public List<OperationLimits> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of operation limitses
     */
    @Override
    public List<OperationLimits> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of operation limitses
     */
    @Override
    public List<OperationLimits> findAll(int start, int end, OrderByComparator<OperationLimits> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the operation limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of operation limitses
     */
    @Override
    public List<OperationLimits> findAll(int start, int end, OrderByComparator<OperationLimits> orderByComparator, boolean useFinderCache)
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
        List<OperationLimits> list = null;
        if (useFinderCache)
        {
            list = (List<OperationLimits>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_OPERATIONLIMITS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_OPERATIONLIMITS;
                sql = sql.concat(OperationLimitsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<OperationLimits>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the operation limitses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (OperationLimits operationLimits : findAll())
        {
            remove(operationLimits);
        }
    }


    /**
     * Returns the number of operation limitses.
     *
     * @return the number of operation limitses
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
                Query query = session.createQuery(_SQL_COUNT_OPERATIONLIMITS);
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
        return "OperationLimitIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_OPERATIONLIMITS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return OperationLimitsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the operation limits persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new OperationLimitsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByOperationsEvent = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByOperationsEvent", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"OperationsEventIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByOperationsEvent = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByOperationsEvent",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"OperationsEventIndex", "companyId"}, true);
        _finderPathCountByOperationsEvent = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByOperationsEvent",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"OperationsEventIndex", "companyId"}, false);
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
        entityCache.removeCache(OperationLimitsImpl.class.getName());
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
    private static final String _SQL_SELECT_OPERATIONLIMITS = "SELECT operationLimits FROM OperationLimits operationLimits";
    private static final String _SQL_SELECT_OPERATIONLIMITS_WHERE = "SELECT operationLimits FROM OperationLimits operationLimits WHERE ";
    private static final String _SQL_COUNT_OPERATIONLIMITS = "SELECT COUNT(operationLimits) FROM OperationLimits operationLimits";
    private static final String _SQL_COUNT_OPERATIONLIMITS_WHERE = "SELECT COUNT(operationLimits) FROM OperationLimits operationLimits WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "operationLimits.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No OperationLimits exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No OperationLimits exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(OperationLimitsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"operationLimitIndex", "operationsEventIndex", "applyLimitFor", "roleId", "limitType", "limitConfiguration", "description"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class OperationLimitsModelArgumentsResolver implements ArgumentsResolver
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
            OperationLimitsModelImpl operationLimitsModelImpl = (OperationLimitsModelImpl) baseModel;
            long columnBitmask = operationLimitsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(operationLimitsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= operationLimitsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(operationLimitsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return OperationLimitsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return OperationLimitsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(OperationLimitsModelImpl operationLimitsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = operationLimitsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = operationLimitsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}