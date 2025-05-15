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
package com.alepo.se.crm.tt.service.persistence.impl;

import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.EscalationJobTable;
import com.alepo.se.crm.tt.model.impl.EscalationJobImpl;
import com.alepo.se.crm.tt.model.impl.EscalationJobModelImpl;
import com.alepo.se.crm.tt.service.persistence.EscalationJobPersistence;
import com.alepo.se.crm.tt.service.persistence.impl.constants.troubleticketsPersistenceConstants;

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
 * The persistence implementation for the escalation job service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EscalationJobPersistence.class, BasePersistence.class})
public class EscalationJobPersistenceImpl extends BasePersistenceImpl<EscalationJob> implements EscalationJobPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EscalationJobUtil</code> to access the escalation job persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EscalationJobImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByEscalationJobByTroubleTicket;
    private FinderPath _finderPathCountByEscalationJobByTroubleTicket;


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchEscalationJobException</code> if it could not be found.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    @Override
    public EscalationJob findByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId) throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = fetchByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
        if (escalationJob == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("troubleTicketIndex=");
            sb.append(troubleTicketIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchEscalationJobException(sb.toString());
        }
        return escalationJob;
    }


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching escalation job, or <code>null</code> if a matching escalation
     *         job could not be found
     */
    @Override
    public EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return fetchByEscalationJobByTroubleTicket(troubleTicketIndex, companyId, true);
    }


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching escalation job, or <code>null</code> if a matching escalation
     *         job could not be found
     */
    @Override
    public EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{troubleTicketIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByEscalationJobByTroubleTicket, finderArgs);
        }
        if (result instanceof EscalationJob)
        {
            EscalationJob escalationJob = (EscalationJob) result;
            if ((troubleTicketIndex != escalationJob.getTroubleTicketIndex()) || (companyId != escalationJob.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_ESCALATIONJOB_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_TROUBLETICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(troubleTicketIndex);
                queryPos.add(companyId);
                List<EscalationJob> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByEscalationJobByTroubleTicket, finderArgs, list);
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
                                finderArgs = new Object[]{troubleTicketIndex, companyId};
                            }
                            _log.warn("EscalationJobPersistenceImpl.fetchByEscalationJobByTroubleTicket(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    EscalationJob escalationJob = list.get(0);
                    result = escalationJob;
                    cacheResult(escalationJob);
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
            return (EscalationJob) result;
        }
    }


    /**
     * Removes the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the escalation job that was removed
     */
    @Override
    public EscalationJob removeByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId) throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = findByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
        return remove(escalationJob);
    }


    /**
     * Returns the number of escalation jobs where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the number of matching escalation jobs
     */
    @Override
    public int countByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByEscalationJobByTroubleTicket;
        Object[] finderArgs = new Object[]{troubleTicketIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_ESCALATIONJOB_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_TROUBLETICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(troubleTicketIndex);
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

    private static final String _FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_TROUBLETICKETINDEX_2 = "escalationJob.troubleTicketIndex = ? AND ";
    private static final String _FINDER_COLUMN_ESCALATIONJOBBYTROUBLETICKET_COMPANYID_2 = "escalationJob.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching escalation jobs
     */
    @Override
    public List<EscalationJob> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @return the range of matching escalation jobs
     */
    @Override
    public List<EscalationJob> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching escalation jobs
     */
    @Override
    public List<EscalationJob> findByCompanyId(long companyId, int start, int end, OrderByComparator<EscalationJob> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching escalation jobs
     */
    @Override
    public List<EscalationJob> findByCompanyId(long companyId, int start, int end, OrderByComparator<EscalationJob> orderByComparator,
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
        List<EscalationJob> list = null;
        if (useFinderCache)
        {
            list = (List<EscalationJob>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (EscalationJob escalationJob : list)
                {
                    if (companyId != escalationJob.getCompanyId())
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
            sb.append(_SQL_SELECT_ESCALATIONJOB_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(EscalationJobModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<EscalationJob>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    @Override
    public EscalationJob findByCompanyId_First(long companyId, OrderByComparator<EscalationJob> orderByComparator) throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = fetchByCompanyId_First(companyId, orderByComparator);
        if (escalationJob != null)
        {
            return escalationJob;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEscalationJobException(sb.toString());
    }


    /**
     * Returns the first escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    @Override
    public EscalationJob fetchByCompanyId_First(long companyId, OrderByComparator<EscalationJob> orderByComparator)
    {
        List<EscalationJob> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    @Override
    public EscalationJob findByCompanyId_Last(long companyId, OrderByComparator<EscalationJob> orderByComparator) throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = fetchByCompanyId_Last(companyId, orderByComparator);
        if (escalationJob != null)
        {
            return escalationJob;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEscalationJobException(sb.toString());
    }


    /**
     * Returns the last escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    @Override
    public EscalationJob fetchByCompanyId_Last(long companyId, OrderByComparator<EscalationJob> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<EscalationJob> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the escalation jobs before and after the current escalation job in the
     * ordered set where companyId = &#63;.
     *
     * @param escalationJobIndex the primary key of the current escalation job
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    @Override
    public EscalationJob[] findByCompanyId_PrevAndNext(long escalationJobIndex, long companyId, OrderByComparator<EscalationJob> orderByComparator)
            throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = findByPrimaryKey(escalationJobIndex);
        Session session = null;
        try
        {
            session = openSession();
            EscalationJob[] array = new EscalationJobImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, escalationJob, companyId, orderByComparator, true);
            array[1] = escalationJob;
            array[2] = getByCompanyId_PrevAndNext(session, escalationJob, companyId, orderByComparator, false);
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


    protected EscalationJob getByCompanyId_PrevAndNext(Session session, EscalationJob escalationJob, long companyId,
            OrderByComparator<EscalationJob> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ESCALATIONJOB_WHERE);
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
            sb.append(EscalationJobModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(escalationJob))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<EscalationJob> list = query.list();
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
     * Removes all the escalation jobs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (EscalationJob escalationJob : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(escalationJob);
        }
    }


    /**
     * Returns the number of escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching escalation jobs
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
            sb.append(_SQL_COUNT_ESCALATIONJOB_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "escalationJob.companyId = ?";


    public EscalationJobPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("escalationJobIndex", "EscalationJobIndex");
        dbColumnNames.put("troubleTicketIndex", "TroubleTicketIndex");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("createdBy", "CreatedBy");
        dbColumnNames.put("updateDate", "UpdateDate");
        dbColumnNames.put("escalationDate", "EscalationDate");
        dbColumnNames.put("troubleTicketEscalationRuleIndex", "TroubleTicketEscalationRuleIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(EscalationJob.class);
        setModelImplClass(EscalationJobImpl.class);
        setModelPKClass(long.class);
        setTable(EscalationJobTable.INSTANCE);
    }


    /**
     * Caches the escalation job in the entity cache if it is enabled.
     *
     * @param escalationJob the escalation job
     */
    @Override
    public void cacheResult(EscalationJob escalationJob)
    {
        dummyEntityCache.putResult(EscalationJobImpl.class, escalationJob.getPrimaryKey(), escalationJob);
        dummyFinderCache.putResult(_finderPathFetchByEscalationJobByTroubleTicket,
                new Object[]{escalationJob.getTroubleTicketIndex(), escalationJob.getCompanyId()}, escalationJob);
    }


    /**
     * Caches the escalation jobs in the entity cache if it is enabled.
     *
     * @param escalationJobs the escalation jobs
     */
    @Override
    public void cacheResult(List<EscalationJob> escalationJobs)
    {
        for (EscalationJob escalationJob : escalationJobs)
        {
            if (dummyEntityCache.getResult(EscalationJobImpl.class, escalationJob.getPrimaryKey()) == null)
            {
                cacheResult(escalationJob);
            }
        }
    }


    /**
     * Clears the cache for all escalation jobs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EscalationJobImpl.class);
        dummyFinderCache.clearCache(EscalationJobImpl.class);
    }


    /**
     * Clears the cache for the escalation job.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EscalationJob escalationJob)
    {
        dummyEntityCache.removeResult(EscalationJobImpl.class, escalationJob);
    }


    @Override
    public void clearCache(List<EscalationJob> escalationJobs)
    {
        for (EscalationJob escalationJob : escalationJobs)
        {
            dummyEntityCache.removeResult(EscalationJobImpl.class, escalationJob);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EscalationJobImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EscalationJobImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(EscalationJobModelImpl escalationJobModelImpl)
    {
        Object[] args = new Object[]{escalationJobModelImpl.getTroubleTicketIndex(), escalationJobModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByEscalationJobByTroubleTicket, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByEscalationJobByTroubleTicket, args, escalationJobModelImpl);
    }


    /**
     * Creates a new escalation job with the primary key. Does not add the escalation job
     * to the database.
     *
     * @param escalationJobIndex the primary key for the new escalation job
     * @return the new escalation job
     */
    @Override
    public EscalationJob create(long escalationJobIndex)
    {
        EscalationJob escalationJob = new EscalationJobImpl();
        escalationJob.setNew(true);
        escalationJob.setPrimaryKey(escalationJobIndex);
        escalationJob.setCompanyId(CompanyThreadLocal.getCompanyId());
        return escalationJob;
    }


    /**
     * Removes the escalation job with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job that was removed
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    @Override
    public EscalationJob remove(long escalationJobIndex) throws NoSuchEscalationJobException
    {
        return remove((Serializable) escalationJobIndex);
    }


    /**
     * Removes the escalation job with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the escalation job
     * @return the escalation job that was removed
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    @Override
    public EscalationJob remove(Serializable primaryKey) throws NoSuchEscalationJobException
    {
        Session session = null;
        try
        {
            session = openSession();
            EscalationJob escalationJob = (EscalationJob) session.get(EscalationJobImpl.class, primaryKey);
            if (escalationJob == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEscalationJobException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(escalationJob);
        }
        catch (NoSuchEscalationJobException noSuchEntityException)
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
    protected EscalationJob removeImpl(EscalationJob escalationJob)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(escalationJob))
            {
                escalationJob = (EscalationJob) session.get(EscalationJobImpl.class, escalationJob.getPrimaryKeyObj());
            }
            if (escalationJob != null)
            {
                session.delete(escalationJob);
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
        if (escalationJob != null)
        {
            clearCache(escalationJob);
        }
        return escalationJob;
    }


    @Override
    public EscalationJob updateImpl(EscalationJob escalationJob)
    {
        boolean isNew = escalationJob.isNew();
        if (!(escalationJob instanceof EscalationJobModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(escalationJob.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(escalationJob);
                throw new IllegalArgumentException("Implement ModelWrapper in escalationJob proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom EscalationJob implementation " + escalationJob.getClass());
        }
        EscalationJobModelImpl escalationJobModelImpl = (EscalationJobModelImpl) escalationJob;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(escalationJob);
            }
            else
            {
                escalationJob = (EscalationJob) session.merge(escalationJob);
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
        dummyEntityCache.putResult(EscalationJobImpl.class, escalationJobModelImpl, false, true);
        cacheUniqueFindersCache(escalationJobModelImpl);
        if (isNew)
        {
            escalationJob.setNew(false);
        }
        escalationJob.resetOriginalValues();
        return escalationJob;
    }


    /**
     * Returns the escalation job with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the escalation job
     * @return the escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    @Override
    public EscalationJob findByPrimaryKey(Serializable primaryKey) throws NoSuchEscalationJobException
    {
        EscalationJob escalationJob = fetchByPrimaryKey(primaryKey);
        if (escalationJob == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEscalationJobException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return escalationJob;
    }


    /**
     * Returns the escalation job with the primary key or throws a
     * <code>NoSuchEscalationJobException</code> if it could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    @Override
    public EscalationJob findByPrimaryKey(long escalationJobIndex) throws NoSuchEscalationJobException
    {
        return findByPrimaryKey((Serializable) escalationJobIndex);
    }


    /**
     * Returns the escalation job with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job, or <code>null</code> if a escalation job with the
     *         primary key could not be found
     */
    @Override
    public EscalationJob fetchByPrimaryKey(long escalationJobIndex)
    {
        return fetchByPrimaryKey((Serializable) escalationJobIndex);
    }


    /**
     * Returns all the escalation jobs.
     *
     * @return the escalation jobs
     */
    @Override
    public List<EscalationJob> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @return the range of escalation jobs
     */
    @Override
    public List<EscalationJob> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of escalation jobs
     */
    @Override
    public List<EscalationJob> findAll(int start, int end, OrderByComparator<EscalationJob> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of escalation jobs
     */
    @Override
    public List<EscalationJob> findAll(int start, int end, OrderByComparator<EscalationJob> orderByComparator, boolean useFinderCache)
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
        List<EscalationJob> list = null;
        if (useFinderCache)
        {
            list = (List<EscalationJob>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ESCALATIONJOB);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ESCALATIONJOB;
                sql = sql.concat(EscalationJobModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EscalationJob>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the escalation jobs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EscalationJob escalationJob : findAll())
        {
            remove(escalationJob);
        }
    }


    /**
     * Returns the number of escalation jobs.
     *
     * @return the number of escalation jobs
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
                Query query = session.createQuery(_SQL_COUNT_ESCALATIONJOB);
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
        return "EscalationJobIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ESCALATIONJOB;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EscalationJobModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the escalation job persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EscalationJobModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByEscalationJobByTroubleTicket = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByEscalationJobByTroubleTicket",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"TroubleTicketIndex", "companyId"}, true);
        _finderPathCountByEscalationJobByTroubleTicket = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByEscalationJobByTroubleTicket", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"TroubleTicketIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(EscalationJobImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_ESCALATIONJOB = "SELECT escalationJob FROM EscalationJob escalationJob";
    private static final String _SQL_SELECT_ESCALATIONJOB_WHERE = "SELECT escalationJob FROM EscalationJob escalationJob WHERE ";
    private static final String _SQL_COUNT_ESCALATIONJOB = "SELECT COUNT(escalationJob) FROM EscalationJob escalationJob";
    private static final String _SQL_COUNT_ESCALATIONJOB_WHERE = "SELECT COUNT(escalationJob) FROM EscalationJob escalationJob WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "escalationJob.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EscalationJob exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No EscalationJob exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(EscalationJobPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"escalationJobIndex", "troubleTicketIndex", "createDate",
            "createdBy", "updateDate", "escalationDate", "troubleTicketEscalationRuleIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EscalationJobModelArgumentsResolver implements ArgumentsResolver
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
            EscalationJobModelImpl escalationJobModelImpl = (EscalationJobModelImpl) baseModel;
            long columnBitmask = escalationJobModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(escalationJobModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= escalationJobModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(escalationJobModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EscalationJobImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EscalationJobTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EscalationJobModelImpl escalationJobModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = escalationJobModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = escalationJobModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}