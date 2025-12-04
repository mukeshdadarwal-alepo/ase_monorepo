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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointException;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberRewardPointPersistence;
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

import java.sql.Timestamp;

import java.util.Date;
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
 * The persistence implementation for the subscriber reward point service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberRewardPointPersistence.class, BasePersistence.class})
public class SubscriberRewardPointPersistenceImpl extends BasePersistenceImpl<SubscriberRewardPoint> implements SubscriberRewardPointPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberRewardPointUtil</code> to access the subscriber reward point
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberRewardPointImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberActiveRewardPoints;
    private FinderPath _finderPathWithPaginationCountBySubscriberActiveRewardPoints;


    /**
     * Returns all the subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId)
    {
        return findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber reward points where subscriberIndex = &#63;
     * and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            int start, int end)
    {
        return findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberActiveRewardPoints;
        finderArgs = new Object[]{subscriberIndex, _getTime(expiryDate), rewardPoint, companyId, start, end, orderByComparator};
        List<SubscriberRewardPoint> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberRewardPoint>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberRewardPoint subscriberRewardPoint : list)
                {
                    if ((subscriberIndex != subscriberRewardPoint.getSubscriberIndex())
                            || (expiryDate.getTime() > subscriberRewardPoint.getExpiryDate().getTime())
                            || (rewardPoint >= subscriberRewardPoint.getRewardPoint()) || (companyId != subscriberRewardPoint.getCompanyId()))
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
                sb = new StringBundler(6 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(6);
            }
            sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_SUBSCRIBERINDEX_2);
            boolean bindExpiryDate = false;
            if (expiryDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_1);
            }
            else
            {
                bindExpiryDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_REWARDPOINT_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindExpiryDate)
                {
                    queryPos.add(new Timestamp(expiryDate.getTime()));
                }
                queryPos.add(rewardPoint);
                queryPos.add(companyId);
                list = (List<SubscriberRewardPoint>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber reward point in the ordered set where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchBySubscriberActiveRewardPoints_First(subscriberIndex, expiryDate, rewardPoint, companyId,
                orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", expiryDate>=");
        sb.append(expiryDate);
        sb.append(", rewardPoint>");
        sb.append(rewardPoint);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the first subscriber reward point in the ordered set where subscriberIndex
     * = &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_First(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        List<SubscriberRewardPoint> list = findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber reward point in the ordered set where subscriberIndex =
     * &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchBySubscriberActiveRewardPoints_Last(subscriberIndex, expiryDate, rewardPoint, companyId,
                orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", expiryDate>=");
        sb.append(expiryDate);
        sb.append(", rewardPoint>");
        sb.append(rewardPoint);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the last subscriber reward point in the ordered set where subscriberIndex =
     * &#63; and expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchBySubscriberActiveRewardPoints_Last(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        int count = countBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberRewardPoint> list = findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where subscriberIndex = &#63; and expiryDate &ge; &#63;
     * and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint[] findBySubscriberActiveRewardPoints_PrevAndNext(long rewardPointIndex, long subscriberIndex, Date expiryDate,
            long rewardPoint, long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = findByPrimaryKey(rewardPointIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberRewardPoint[] array = new SubscriberRewardPointImpl[3];
            array[0] = getBySubscriberActiveRewardPoints_PrevAndNext(session, subscriberRewardPoint, subscriberIndex, expiryDate, rewardPoint,
                    companyId, orderByComparator, true);
            array[1] = subscriberRewardPoint;
            array[2] = getBySubscriberActiveRewardPoints_PrevAndNext(session, subscriberRewardPoint, subscriberIndex, expiryDate, rewardPoint,
                    companyId, orderByComparator, false);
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


    protected SubscriberRewardPoint getBySubscriberActiveRewardPoints_PrevAndNext(Session session, SubscriberRewardPoint subscriberRewardPoint,
            long subscriberIndex, Date expiryDate, long rewardPoint, long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    7 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(6);
        }
        sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_SUBSCRIBERINDEX_2);
        boolean bindExpiryDate = false;
        if (expiryDate == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_1);
        }
        else
        {
            bindExpiryDate = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_REWARDPOINT_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_COMPANYID_2);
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
            sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        if (bindExpiryDate)
        {
            queryPos.add(new Timestamp(expiryDate.getTime()));
        }
        queryPos.add(rewardPoint);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberRewardPoint))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberRewardPoint> list = query.list();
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
     * Removes all the subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId)
    {
        for (SubscriberRewardPoint subscriberRewardPoint : findBySubscriberActiveRewardPoints(subscriberIndex, expiryDate, rewardPoint, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberRewardPoint);
        }
    }


    /**
     * Returns the number of subscriber reward points where subscriberIndex = &#63; and
     * expiryDate &ge; &#63; and rewardPoint &gt; &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param expiryDate the expiry date
     * @param rewardPoint the reward point
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    @Override
    public int countBySubscriberActiveRewardPoints(long subscriberIndex, Date expiryDate, long rewardPoint, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberActiveRewardPoints;
        Object[] finderArgs = new Object[]{subscriberIndex, _getTime(expiryDate), rewardPoint, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SUBSCRIBERREWARDPOINT_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_SUBSCRIBERINDEX_2);
            boolean bindExpiryDate = false;
            if (expiryDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_1);
            }
            else
            {
                bindExpiryDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_REWARDPOINT_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindExpiryDate)
                {
                    queryPos.add(new Timestamp(expiryDate.getTime()));
                }
                queryPos.add(rewardPoint);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_SUBSCRIBERINDEX_2 = "subscriberRewardPoint.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_1 = "subscriberRewardPoint.expiryDate IS NULL AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_EXPIRYDATE_2 = "subscriberRewardPoint.expiryDate >= ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_REWARDPOINT_2 = "subscriberRewardPoint.rewardPoint > ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEREWARDPOINTS_COMPANYID_2 = "subscriberRewardPoint.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberExpireRewardPoint;
    private FinderPath _finderPathWithPaginationCountBySubscriberExpireRewardPoint;


    /**
     * Returns all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        return findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber reward points where expiryDate &lt; &#63; and
     * expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end)
    {
        return findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId, int start, int end,
            OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberExpireRewardPoint;
        finderArgs = new Object[]{_getTime(expiryDate), expired, companyId, start, end, orderByComparator};
        List<SubscriberRewardPoint> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberRewardPoint>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberRewardPoint subscriberRewardPoint : list)
                {
                    if ((expiryDate.getTime() <= subscriberRewardPoint.getExpiryDate().getTime()) || (expired != subscriberRewardPoint.isExpired())
                            || (companyId != subscriberRewardPoint.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
            boolean bindExpiryDate = false;
            if (expiryDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_1);
            }
            else
            {
                bindExpiryDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRED_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindExpiryDate)
                {
                    queryPos.add(new Timestamp(expiryDate.getTime()));
                }
                queryPos.add(expired);
                queryPos.add(companyId);
                list = (List<SubscriberRewardPoint>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchBySubscriberExpireRewardPoint_First(expiryDate, expired, companyId, orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("expiryDate<");
        sb.append(expiryDate);
        sb.append(", expired=");
        sb.append(expired);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the first subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_First(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        List<SubscriberRewardPoint> list = findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchBySubscriberExpireRewardPoint_Last(expiryDate, expired, companyId, orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("expiryDate<");
        sb.append(expiryDate);
        sb.append(", expired=");
        sb.append(expired);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the last subscriber reward point in the ordered set where expiryDate &lt;
     * &#63; and expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchBySubscriberExpireRewardPoint_Last(Date expiryDate, boolean expired, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        int count = countBySubscriberExpireRewardPoint(expiryDate, expired, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberRewardPoint> list = findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where expiryDate &lt; &#63; and expired = &#63; and
     * companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint[] findBySubscriberExpireRewardPoint_PrevAndNext(long rewardPointIndex, Date expiryDate, boolean expired,
            long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = findByPrimaryKey(rewardPointIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberRewardPoint[] array = new SubscriberRewardPointImpl[3];
            array[0] = getBySubscriberExpireRewardPoint_PrevAndNext(session, subscriberRewardPoint, expiryDate, expired, companyId, orderByComparator,
                    true);
            array[1] = subscriberRewardPoint;
            array[2] = getBySubscriberExpireRewardPoint_PrevAndNext(session, subscriberRewardPoint, expiryDate, expired, companyId, orderByComparator,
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


    protected SubscriberRewardPoint getBySubscriberExpireRewardPoint_PrevAndNext(Session session, SubscriberRewardPoint subscriberRewardPoint,
            Date expiryDate, boolean expired, long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
        boolean bindExpiryDate = false;
        if (expiryDate == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_1);
        }
        else
        {
            bindExpiryDate = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRED_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_COMPANYID_2);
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
            sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindExpiryDate)
        {
            queryPos.add(new Timestamp(expiryDate.getTime()));
        }
        queryPos.add(expired);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberRewardPoint))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberRewardPoint> list = query.list();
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
     * Removes all the subscriber reward points where expiryDate &lt; &#63; and expired =
     * &#63; and companyId = &#63; from the database.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        for (SubscriberRewardPoint subscriberRewardPoint : findBySubscriberExpireRewardPoint(expiryDate, expired, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(subscriberRewardPoint);
        }
    }


    /**
     * Returns the number of subscriber reward points where expiryDate &lt; &#63; and
     * expired = &#63; and companyId = &#63;.
     *
     * @param expiryDate the expiry date
     * @param expired the expired
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
     */
    @Override
    public int countBySubscriberExpireRewardPoint(Date expiryDate, boolean expired, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberExpireRewardPoint;
        Object[] finderArgs = new Object[]{_getTime(expiryDate), expired, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SUBSCRIBERREWARDPOINT_WHERE);
            boolean bindExpiryDate = false;
            if (expiryDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_1);
            }
            else
            {
                bindExpiryDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRED_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindExpiryDate)
                {
                    queryPos.add(new Timestamp(expiryDate.getTime()));
                }
                queryPos.add(expired);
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

    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_1 = "subscriberRewardPoint.expiryDate IS NULL AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRYDATE_2 = "subscriberRewardPoint.expiryDate < ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_EXPIRED_2 = "subscriberRewardPoint.expired = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREREWARDPOINT_COMPANYID_2 = "subscriberRewardPoint.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber reward points where companyId = &#63;.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where companyId =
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber reward points where companyId =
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator,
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
        List<SubscriberRewardPoint> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberRewardPoint>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberRewardPoint subscriberRewardPoint : list)
                {
                    if (companyId != subscriberRewardPoint.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberRewardPoint>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findByCompanyId_First(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the first subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        List<SubscriberRewardPoint> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a matching subscriber reward point
     *             could not be found
     */
    @Override
    public SubscriberRewardPoint findByCompanyId_Last(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
            throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberRewardPoint != null)
        {
            return subscriberRewardPoint;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberRewardPointException(sb.toString());
    }


    /**
     * Returns the last subscriber reward point in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point, or <code>null</code> if a
     *         matching subscriber reward point could not be found
     */
    @Override
    public SubscriberRewardPoint fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberRewardPoint> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber reward points before and after the current subscriber reward
     * point in the ordered set where companyId = &#63;.
     *
     * @param rewardPointIndex the primary key of the current subscriber reward point
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint[] findByCompanyId_PrevAndNext(long rewardPointIndex, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = findByPrimaryKey(rewardPointIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberRewardPoint[] array = new SubscriberRewardPointImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberRewardPoint, companyId, orderByComparator, true);
            array[1] = subscriberRewardPoint;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberRewardPoint, companyId, orderByComparator, false);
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


    protected SubscriberRewardPoint getByCompanyId_PrevAndNext(Session session, SubscriberRewardPoint subscriberRewardPoint, long companyId,
            OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE);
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
            sb.append(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberRewardPoint))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberRewardPoint> list = query.list();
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
     * Removes all the subscriber reward points where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberRewardPoint subscriberRewardPoint : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberRewardPoint);
        }
    }


    /**
     * Returns the number of subscriber reward points where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber reward points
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
            sb.append(_SQL_COUNT_SUBSCRIBERREWARDPOINT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberRewardPoint.companyId = ?";


    public SubscriberRewardPointPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "userIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberRewardPoint.class);
        setModelImplClass(SubscriberRewardPointImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberRewardPointTable.INSTANCE);
    }


    /**
     * Caches the subscriber reward point in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoint the subscriber reward point
     */
    @Override
    public void cacheResult(SubscriberRewardPoint subscriberRewardPoint)
    {
        dummyEntityCache.putResult(SubscriberRewardPointImpl.class, subscriberRewardPoint.getPrimaryKey(), subscriberRewardPoint);
    }


    /**
     * Caches the subscriber reward points in the entity cache if it is enabled.
     *
     * @param subscriberRewardPoints the subscriber reward points
     */
    @Override
    public void cacheResult(List<SubscriberRewardPoint> subscriberRewardPoints)
    {
        for (SubscriberRewardPoint subscriberRewardPoint : subscriberRewardPoints)
        {
            if (dummyEntityCache.getResult(SubscriberRewardPointImpl.class, subscriberRewardPoint.getPrimaryKey()) == null)
            {
                cacheResult(subscriberRewardPoint);
            }
        }
    }


    /**
     * Clears the cache for all subscriber reward points.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberRewardPointImpl.class);
        dummyFinderCache.clearCache(SubscriberRewardPointImpl.class);
    }


    /**
     * Clears the cache for the subscriber reward point.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberRewardPoint subscriberRewardPoint)
    {
        dummyEntityCache.removeResult(SubscriberRewardPointImpl.class, subscriberRewardPoint);
    }


    @Override
    public void clearCache(List<SubscriberRewardPoint> subscriberRewardPoints)
    {
        for (SubscriberRewardPoint subscriberRewardPoint : subscriberRewardPoints)
        {
            dummyEntityCache.removeResult(SubscriberRewardPointImpl.class, subscriberRewardPoint);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberRewardPointImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberRewardPointImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new subscriber reward point with the primary key. Does not add the
     * subscriber reward point to the database.
     *
     * @param rewardPointIndex the primary key for the new subscriber reward point
     * @return the new subscriber reward point
     */
    @Override
    public SubscriberRewardPoint create(long rewardPointIndex)
    {
        SubscriberRewardPoint subscriberRewardPoint = new SubscriberRewardPointImpl();
        subscriberRewardPoint.setNew(true);
        subscriberRewardPoint.setPrimaryKey(rewardPointIndex);
        subscriberRewardPoint.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberRewardPoint;
    }


    /**
     * Removes the subscriber reward point with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point that was removed
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint remove(long rewardPointIndex) throws NoSuchSubscriberRewardPointException
    {
        return remove((Serializable) rewardPointIndex);
    }


    /**
     * Removes the subscriber reward point with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber reward point
     * @return the subscriber reward point that was removed
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint remove(Serializable primaryKey) throws NoSuchSubscriberRewardPointException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberRewardPoint subscriberRewardPoint = (SubscriberRewardPoint) session.get(SubscriberRewardPointImpl.class, primaryKey);
            if (subscriberRewardPoint == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberRewardPointException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberRewardPoint);
        }
        catch (NoSuchSubscriberRewardPointException noSuchEntityException)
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
    protected SubscriberRewardPoint removeImpl(SubscriberRewardPoint subscriberRewardPoint)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberRewardPoint))
            {
                subscriberRewardPoint = (SubscriberRewardPoint) session.get(SubscriberRewardPointImpl.class,
                        subscriberRewardPoint.getPrimaryKeyObj());
            }
            if (subscriberRewardPoint != null)
            {
                session.delete(subscriberRewardPoint);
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
        if (subscriberRewardPoint != null)
        {
            clearCache(subscriberRewardPoint);
        }
        return subscriberRewardPoint;
    }


    @Override
    public SubscriberRewardPoint updateImpl(SubscriberRewardPoint subscriberRewardPoint)
    {
        boolean isNew = subscriberRewardPoint.isNew();
        if (!(subscriberRewardPoint instanceof SubscriberRewardPointModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberRewardPoint.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberRewardPoint);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberRewardPoint proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SubscriberRewardPoint implementation " + subscriberRewardPoint.getClass());
        }
        SubscriberRewardPointModelImpl subscriberRewardPointModelImpl = (SubscriberRewardPointModelImpl) subscriberRewardPoint;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberRewardPoint);
            }
            else
            {
                subscriberRewardPoint = (SubscriberRewardPoint) session.merge(subscriberRewardPoint);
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
        dummyEntityCache.putResult(SubscriberRewardPointImpl.class, subscriberRewardPointModelImpl, false, true);
        if (isNew)
        {
            subscriberRewardPoint.setNew(false);
        }
        subscriberRewardPoint.resetOriginalValues();
        return subscriberRewardPoint;
    }


    /**
     * Returns the subscriber reward point with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberRewardPointException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchByPrimaryKey(primaryKey);
        if (subscriberRewardPoint == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberRewardPointException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberRewardPoint;
    }


    /**
     * Returns the subscriber reward point with the primary key or throws a
     * <code>NoSuchSubscriberRewardPointException</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point
     * @throws NoSuchSubscriberRewardPointException if a subscriber reward point with the
     *             primary key could not be found
     */
    @Override
    public SubscriberRewardPoint findByPrimaryKey(long rewardPointIndex) throws NoSuchSubscriberRewardPointException
    {
        return findByPrimaryKey((Serializable) rewardPointIndex);
    }


    /**
     * Returns the subscriber reward point with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param rewardPointIndex the primary key of the subscriber reward point
     * @return the subscriber reward point, or <code>null</code> if a subscriber reward
     *         point with the primary key could not be found
     */
    @Override
    public SubscriberRewardPoint fetchByPrimaryKey(long rewardPointIndex)
    {
        return fetchByPrimaryKey((Serializable) rewardPointIndex);
    }


    /**
     * Returns all the subscriber reward points.
     *
     * @return the subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @return the range of subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findAll(int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber reward points.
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
     * <code>SubscriberRewardPointModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward points
     * @param end the upper bound of the range of subscriber reward points (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber reward points
     */
    @Override
    public List<SubscriberRewardPoint> findAll(int start, int end, OrderByComparator<SubscriberRewardPoint> orderByComparator, boolean useFinderCache)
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
        List<SubscriberRewardPoint> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberRewardPoint>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERREWARDPOINT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERREWARDPOINT;
                sql = sql.concat(SubscriberRewardPointModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberRewardPoint>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber reward points from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberRewardPoint subscriberRewardPoint : findAll())
        {
            remove(subscriberRewardPoint);
        }
    }


    /**
     * Returns the number of subscriber reward points.
     *
     * @return the number of subscriber reward points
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERREWARDPOINT);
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
        return "rewardPointIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERREWARDPOINT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberRewardPointModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber reward point persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SubscriberRewardPointModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberActiveRewardPoints = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriberActiveRewardPoints",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "expiryDate", "rewardPoint", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriberActiveRewardPoints = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriberActiveRewardPoints",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "expiryDate", "rewardPoint", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberExpireRewardPoint = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriberExpireRewardPoint", new String[]{Date.class.getName(), Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"expiryDate", "expired", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriberExpireRewardPoint = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriberExpireRewardPoint", new String[]{Date.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"expiryDate", "expired", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberRewardPointImpl.class.getName());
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


    private static Long _getTime(Date date)
    {
        if (date == null)
        {
            return null;
        }
        return date.getTime();
    }

    private static final String _SQL_SELECT_SUBSCRIBERREWARDPOINT = "SELECT subscriberRewardPoint FROM SubscriberRewardPoint subscriberRewardPoint";
    private static final String _SQL_SELECT_SUBSCRIBERREWARDPOINT_WHERE = "SELECT subscriberRewardPoint FROM SubscriberRewardPoint subscriberRewardPoint WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERREWARDPOINT = "SELECT COUNT(subscriberRewardPoint) FROM SubscriberRewardPoint subscriberRewardPoint";
    private static final String _SQL_COUNT_SUBSCRIBERREWARDPOINT_WHERE = "SELECT COUNT(subscriberRewardPoint) FROM SubscriberRewardPoint subscriberRewardPoint WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberRewardPoint.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberRewardPoint exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberRewardPoint exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberRewardPointPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"subscriberIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberRewardPointModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberRewardPointModelImpl subscriberRewardPointModelImpl = (SubscriberRewardPointModelImpl) baseModel;
            long columnBitmask = subscriberRewardPointModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriberRewardPointModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriberRewardPointModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriberRewardPointModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberRewardPointImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberRewardPointTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberRewardPointModelImpl subscriberRewardPointModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberRewardPointModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberRewardPointModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}