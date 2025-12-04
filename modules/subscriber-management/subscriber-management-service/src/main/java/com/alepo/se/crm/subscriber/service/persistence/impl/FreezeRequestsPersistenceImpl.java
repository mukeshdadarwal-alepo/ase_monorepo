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

import com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.FreezeRequestsTable;
import com.alepo.se.crm.subscriber.model.impl.FreezeRequestsImpl;
import com.alepo.se.crm.subscriber.model.impl.FreezeRequestsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.FreezeRequestsPersistence;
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
 * The persistence implementation for the freeze requests service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FreezeRequestsPersistence.class, BasePersistence.class})
public class FreezeRequestsPersistenceImpl extends BasePersistenceImpl<FreezeRequests> implements FreezeRequestsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>FreezeRequestsUtil</code> to access the freeze requests persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FreezeRequestsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberRequests;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberRequests;
    private FinderPath _finderPathCountBySubscriberRequests;


    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId)
    {
        return findBySubscriberRequests(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze requestses where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberRequests(subscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return findBySubscriberRequests(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberRequests;
                finderArgs = new Object[]{subscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberRequests;
            finderArgs = new Object[]{subscriberIndex, companyId, start, end, orderByComparator};
        }
        List<FreezeRequests> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeRequests>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FreezeRequests freezeRequests : list)
                {
                    if ((subscriberIndex != freezeRequests.getSubscriberIndex()) || (companyId != freezeRequests.getCompanyId()))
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
            sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                list = (List<FreezeRequests>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findBySubscriberRequests_First(long subscriberIndex, long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchBySubscriberRequests_First(subscriberIndex, companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchBySubscriberRequests_First(long subscriberIndex, long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        List<FreezeRequests> list = findBySubscriberRequests(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findBySubscriberRequests_Last(long subscriberIndex, long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchBySubscriberRequests_Last(subscriberIndex, companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchBySubscriberRequests_Last(long subscriberIndex, long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        int count = countBySubscriberRequests(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<FreezeRequests> list = findBySubscriberRequests(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests[] findBySubscriberRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = findByPrimaryKey(freezeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            FreezeRequests[] array = new FreezeRequestsImpl[3];
            array[0] = getBySubscriberRequests_PrevAndNext(session, freezeRequests, subscriberIndex, companyId, orderByComparator, true);
            array[1] = freezeRequests;
            array[2] = getBySubscriberRequests_PrevAndNext(session, freezeRequests, subscriberIndex, companyId, orderByComparator, false);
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


    protected FreezeRequests getBySubscriberRequests_PrevAndNext(Session session, FreezeRequests freezeRequests, long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_SUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_COMPANYID_2);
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
            sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(freezeRequests))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FreezeRequests> list = query.list();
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
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberRequests(long subscriberIndex, long companyId)
    {
        for (FreezeRequests freezeRequests : findBySubscriberRequests(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(freezeRequests);
        }
    }


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    @Override
    public int countBySubscriberRequests(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberRequests;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_FREEZEREQUESTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERREQUESTS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERREQUESTS_SUBSCRIBERINDEX_2 = "freezeRequests.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERREQUESTS_COMPANYID_2 = "freezeRequests.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberActiveRequests;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberActiveRequests;
    private FinderPath _finderPathCountBySubscriberActiveRequests;


    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        return findBySubscriberActiveRequests(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze requestses where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberActiveRequests(subscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return findBySubscriberActiveRequests(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberActiveRequests;
                finderArgs = new Object[]{subscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberActiveRequests;
            finderArgs = new Object[]{subscriberIndex, companyId, start, end, orderByComparator};
        }
        List<FreezeRequests> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeRequests>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FreezeRequests freezeRequests : list)
                {
                    if ((subscriberIndex != freezeRequests.getSubscriberIndex()) || (companyId != freezeRequests.getCompanyId()))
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
            sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                list = (List<FreezeRequests>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchBySubscriberActiveRequests_First(subscriberIndex, companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        List<FreezeRequests> list = findBySubscriberActiveRequests(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchBySubscriberActiveRequests_Last(subscriberIndex, companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        int count = countBySubscriberActiveRequests(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<FreezeRequests> list = findBySubscriberActiveRequests(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests[] findBySubscriberActiveRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = findByPrimaryKey(freezeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            FreezeRequests[] array = new FreezeRequestsImpl[3];
            array[0] = getBySubscriberActiveRequests_PrevAndNext(session, freezeRequests, subscriberIndex, companyId, orderByComparator, true);
            array[1] = freezeRequests;
            array[2] = getBySubscriberActiveRequests_PrevAndNext(session, freezeRequests, subscriberIndex, companyId, orderByComparator, false);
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


    protected FreezeRequests getBySubscriberActiveRequests_PrevAndNext(Session session, FreezeRequests freezeRequests, long subscriberIndex,
            long companyId, OrderByComparator<FreezeRequests> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_SUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_COMPANYID_2);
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
            sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(freezeRequests))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FreezeRequests> list = query.list();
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
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        for (FreezeRequests freezeRequests : findBySubscriberActiveRequests(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(freezeRequests);
        }
    }


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    @Override
    public int countBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberActiveRequests;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_FREEZEREQUESTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_SUBSCRIBERINDEX_2 = "freezeRequests.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREQUESTS_COMPANYID_2 = "freezeRequests.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    @Override
    public List<FreezeRequests> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeRequests> orderByComparator,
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
        List<FreezeRequests> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeRequests>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FreezeRequests freezeRequests : list)
                {
                    if (companyId != freezeRequests.getCompanyId())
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
            sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<FreezeRequests>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findByCompanyId_First(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchByCompanyId_First(companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the first freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchByCompanyId_First(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        List<FreezeRequests> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    @Override
    public FreezeRequests findByCompanyId_Last(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchByCompanyId_Last(companyId, orderByComparator);
        if (freezeRequests != null)
        {
            return freezeRequests;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeRequestsException(sb.toString());
    }


    /**
     * Returns the last freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    @Override
    public FreezeRequests fetchByCompanyId_Last(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<FreezeRequests> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests[] findByCompanyId_PrevAndNext(long freezeRequestIndex, long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = findByPrimaryKey(freezeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            FreezeRequests[] array = new FreezeRequestsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, freezeRequests, companyId, orderByComparator, true);
            array[1] = freezeRequests;
            array[2] = getByCompanyId_PrevAndNext(session, freezeRequests, companyId, orderByComparator, false);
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


    protected FreezeRequests getByCompanyId_PrevAndNext(Session session, FreezeRequests freezeRequests, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FREEZEREQUESTS_WHERE);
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
            sb.append(FreezeRequestsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(freezeRequests))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FreezeRequests> list = query.list();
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
     * Removes all the freeze requestses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (FreezeRequests freezeRequests : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(freezeRequests);
        }
    }


    /**
     * Returns the number of freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze requestses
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
            sb.append(_SQL_COUNT_FREEZEREQUESTS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "freezeRequests.companyId = ?";


    public FreezeRequestsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("freezeRequestIndex", "FreezeRequestIndex");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        dbColumnNames.put("freezeRequestDate", "FreezeRequestDate");
        dbColumnNames.put("startFreezeDate", "StartFreezeDate");
        dbColumnNames.put("endFreezeDate", "EndFreezeDate");
        dbColumnNames.put("unFreezeRequestDate", "UnFreezeRequestDate");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("processingFee", "ProcessingFee");
        dbColumnNames.put("responseCode", "ResponseCode");
        dbColumnNames.put("responseMessage", "ResponseMessage");
        setDBColumnNames(dbColumnNames);
        setModelClass(FreezeRequests.class);
        setModelImplClass(FreezeRequestsImpl.class);
        setModelPKClass(long.class);
        setTable(FreezeRequestsTable.INSTANCE);
    }


    /**
     * Caches the freeze requests in the entity cache if it is enabled.
     *
     * @param freezeRequests the freeze requests
     */
    @Override
    public void cacheResult(FreezeRequests freezeRequests)
    {
        dummyEntityCache.putResult(FreezeRequestsImpl.class, freezeRequests.getPrimaryKey(), freezeRequests);
    }


    /**
     * Caches the freeze requestses in the entity cache if it is enabled.
     *
     * @param freezeRequestses the freeze requestses
     */
    @Override
    public void cacheResult(List<FreezeRequests> freezeRequestses)
    {
        for (FreezeRequests freezeRequests : freezeRequestses)
        {
            if (dummyEntityCache.getResult(FreezeRequestsImpl.class, freezeRequests.getPrimaryKey()) == null)
            {
                cacheResult(freezeRequests);
            }
        }
    }


    /**
     * Clears the cache for all freeze requestses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(FreezeRequestsImpl.class);
        dummyFinderCache.clearCache(FreezeRequestsImpl.class);
    }


    /**
     * Clears the cache for the freeze requests.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FreezeRequests freezeRequests)
    {
        dummyEntityCache.removeResult(FreezeRequestsImpl.class, freezeRequests);
    }


    @Override
    public void clearCache(List<FreezeRequests> freezeRequestses)
    {
        for (FreezeRequests freezeRequests : freezeRequestses)
        {
            dummyEntityCache.removeResult(FreezeRequestsImpl.class, freezeRequests);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(FreezeRequestsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(FreezeRequestsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    @Override
    public FreezeRequests create(long freezeRequestIndex)
    {
        FreezeRequests freezeRequests = new FreezeRequestsImpl();
        freezeRequests.setNew(true);
        freezeRequests.setPrimaryKey(freezeRequestIndex);
        freezeRequests.setCompanyId(CompanyThreadLocal.getCompanyId());
        return freezeRequests;
    }


    /**
     * Removes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests remove(long freezeRequestIndex) throws NoSuchFreezeRequestsException
    {
        return remove((Serializable) freezeRequestIndex);
    }


    /**
     * Removes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests remove(Serializable primaryKey) throws NoSuchFreezeRequestsException
    {
        Session session = null;
        try
        {
            session = openSession();
            FreezeRequests freezeRequests = (FreezeRequests) session.get(FreezeRequestsImpl.class, primaryKey);
            if (freezeRequests == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFreezeRequestsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(freezeRequests);
        }
        catch (NoSuchFreezeRequestsException noSuchEntityException)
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
    protected FreezeRequests removeImpl(FreezeRequests freezeRequests)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(freezeRequests))
            {
                freezeRequests = (FreezeRequests) session.get(FreezeRequestsImpl.class, freezeRequests.getPrimaryKeyObj());
            }
            if (freezeRequests != null)
            {
                session.delete(freezeRequests);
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
        if (freezeRequests != null)
        {
            clearCache(freezeRequests);
        }
        return freezeRequests;
    }


    @Override
    public FreezeRequests updateImpl(FreezeRequests freezeRequests)
    {
        boolean isNew = freezeRequests.isNew();
        if (!(freezeRequests instanceof FreezeRequestsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(freezeRequests.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(freezeRequests);
                throw new IllegalArgumentException("Implement ModelWrapper in freezeRequests proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom FreezeRequests implementation " + freezeRequests.getClass());
        }
        FreezeRequestsModelImpl freezeRequestsModelImpl = (FreezeRequestsModelImpl) freezeRequests;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(freezeRequests);
            }
            else
            {
                freezeRequests = (FreezeRequests) session.merge(freezeRequests);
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
        dummyEntityCache.putResult(FreezeRequestsImpl.class, freezeRequestsModelImpl, false, true);
        if (isNew)
        {
            freezeRequests.setNew(false);
        }
        freezeRequests.resetOriginalValues();
        return freezeRequests;
    }


    /**
     * Returns the freeze requests with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the freeze requests
     * @return the freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests findByPrimaryKey(Serializable primaryKey) throws NoSuchFreezeRequestsException
    {
        FreezeRequests freezeRequests = fetchByPrimaryKey(primaryKey);
        if (freezeRequests == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFreezeRequestsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return freezeRequests;
    }


    /**
     * Returns the freeze requests with the primary key or throws a
     * <code>NoSuchFreezeRequestsException</code> if it could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    @Override
    public FreezeRequests findByPrimaryKey(long freezeRequestIndex) throws NoSuchFreezeRequestsException
    {
        return findByPrimaryKey((Serializable) freezeRequestIndex);
    }


    /**
     * Returns the freeze requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests, or <code>null</code> if a freeze requests with the
     *         primary key could not be found
     */
    @Override
    public FreezeRequests fetchByPrimaryKey(long freezeRequestIndex)
    {
        return fetchByPrimaryKey((Serializable) freezeRequestIndex);
    }


    /**
     * Returns all the freeze requestses.
     *
     * @return the freeze requestses
     */
    @Override
    public List<FreezeRequests> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of freeze requestses
     */
    @Override
    public List<FreezeRequests> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of freeze requestses
     */
    @Override
    public List<FreezeRequests> findAll(int start, int end, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of freeze requestses
     */
    @Override
    public List<FreezeRequests> findAll(int start, int end, OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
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
        List<FreezeRequests> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeRequests>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FREEZEREQUESTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FREEZEREQUESTS;
                sql = sql.concat(FreezeRequestsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FreezeRequests>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the freeze requestses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FreezeRequests freezeRequests : findAll())
        {
            remove(freezeRequests);
        }
    }


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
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
                Query query = session.createQuery(_SQL_COUNT_FREEZEREQUESTS);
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
        return "FreezeRequestIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FREEZEREQUESTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FreezeRequestsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the freeze requests persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new FreezeRequestsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberRequests = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberRequests", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberRequests = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberRequests",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathCountBySubscriberRequests = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberRequests",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SubscriberIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberActiveRequests = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberActiveRequests", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberActiveRequests = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriberActiveRequests", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathCountBySubscriberActiveRequests = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberActiveRequests",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SubscriberIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(FreezeRequestsImpl.class.getName());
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
    private static final String _SQL_SELECT_FREEZEREQUESTS = "SELECT freezeRequests FROM FreezeRequests freezeRequests";
    private static final String _SQL_SELECT_FREEZEREQUESTS_WHERE = "SELECT freezeRequests FROM FreezeRequests freezeRequests WHERE ";
    private static final String _SQL_COUNT_FREEZEREQUESTS = "SELECT COUNT(freezeRequests) FROM FreezeRequests freezeRequests";
    private static final String _SQL_COUNT_FREEZEREQUESTS_WHERE = "SELECT COUNT(freezeRequests) FROM FreezeRequests freezeRequests WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "freezeRequests.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FreezeRequests exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No FreezeRequests exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(FreezeRequestsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"freezeRequestIndex", "subscriberIndex", "freezeRequestDate",
            "startFreezeDate", "endFreezeDate", "unFreezeRequestDate", "status", "processingFee", "responseCode", "responseMessage"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FreezeRequestsModelArgumentsResolver implements ArgumentsResolver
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
            FreezeRequestsModelImpl freezeRequestsModelImpl = (FreezeRequestsModelImpl) baseModel;
            long columnBitmask = freezeRequestsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(freezeRequestsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= freezeRequestsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(freezeRequestsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FreezeRequestsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FreezeRequestsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FreezeRequestsModelImpl freezeRequestsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = freezeRequestsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = freezeRequestsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}