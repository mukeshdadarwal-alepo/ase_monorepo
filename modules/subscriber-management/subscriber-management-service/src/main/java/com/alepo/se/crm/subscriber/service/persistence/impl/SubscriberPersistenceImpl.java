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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Arrays;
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
 * The persistence implementation for the subscriber service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberPersistence.class, BasePersistence.class})
public class SubscriberPersistenceImpl extends BasePersistenceImpl<Subscriber> implements SubscriberPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberUtil</code> to access the subscriber persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBysubscriberId;
    private FinderPath _finderPathCountBysubscriberId;


    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findBysubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchBysubscriberId(subscriberId, companyId);
        if (subscriber == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberId=");
            sb.append(subscriberId);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberException(sb.toString());
        }
        return subscriber;
    }


    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchBysubscriberId(String subscriberId, long companyId)
    {
        return fetchBysubscriberId(subscriberId, companyId, true);
    }


    /**
     * Returns the subscriber where subscriberId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchBysubscriberId(String subscriberId, long companyId, boolean useFinderCache)
    {
        subscriberId = Objects.toString(subscriberId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberId, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBysubscriberId, finderArgs);
        }
        if (result instanceof Subscriber)
        {
            Subscriber subscriber = (Subscriber) result;
            if (!Objects.equals(subscriberId, subscriber.getSubscriberId()) || (companyId != subscriber.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
                queryPos.add(companyId);
                List<Subscriber> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBysubscriberId, finderArgs, list);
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
                                finderArgs = new Object[]{subscriberId, companyId};
                            }
                            _log.warn("SubscriberPersistenceImpl.fetchBysubscriberId(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Subscriber subscriber = list.get(0);
                    result = subscriber;
                    cacheResult(subscriber);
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
            return (Subscriber) result;
        }
    }


    /**
     * Removes the subscriber where subscriberId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the subscriber that was removed
     */
    @Override
    public Subscriber removeBysubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberException
    {
        Subscriber subscriber = findBysubscriberId(subscriberId, companyId);
        return remove(subscriber);
    }


    /**
     * Returns the number of subscribers where subscriberId = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    @Override
    public int countBysubscriberId(String subscriberId, long companyId)
    {
        subscriberId = Objects.toString(subscriberId, "");
        FinderPath finderPath = _finderPathCountBysubscriberId;
        Object[] finderArgs = new Object[]{subscriberId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBER_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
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

    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2 = "subscriber.subscriberId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3 = "(subscriber.subscriberId IS NULL OR subscriber.subscriberId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2 = "subscriber.companyId = ?";
    private FinderPath _finderPathFetchBySubscriberAssociatedWithToken;
    private FinderPath _finderPathCountBySubscriberAssociatedWithToken;


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findBySubscriberAssociatedWithToken(String deviceToken, long companyId) throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchBySubscriberAssociatedWithToken(deviceToken, companyId);
        if (subscriber == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("deviceToken=");
            sb.append(deviceToken);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberException(sb.toString());
        }
        return subscriber;
    }


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, long companyId)
    {
        return fetchBySubscriberAssociatedWithToken(deviceToken, companyId, true);
    }


    /**
     * Returns the subscriber where deviceToken = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchBySubscriberAssociatedWithToken(String deviceToken, long companyId, boolean useFinderCache)
    {
        deviceToken = Objects.toString(deviceToken, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{deviceToken, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberAssociatedWithToken, finderArgs);
        }
        if (result instanceof Subscriber)
        {
            Subscriber subscriber = (Subscriber) result;
            if (!Objects.equals(deviceToken, subscriber.getDeviceToken()) || (companyId != subscriber.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
            boolean bindDeviceToken = false;
            if (deviceToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_3);
            }
            else
            {
                bindDeviceToken = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDeviceToken)
                {
                    queryPos.add(deviceToken);
                }
                queryPos.add(companyId);
                List<Subscriber> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberAssociatedWithToken, finderArgs, list);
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
                                finderArgs = new Object[]{deviceToken, companyId};
                            }
                            _log.warn("SubscriberPersistenceImpl.fetchBySubscriberAssociatedWithToken(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Subscriber subscriber = list.get(0);
                    result = subscriber;
                    cacheResult(subscriber);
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
            return (Subscriber) result;
        }
    }


    /**
     * Removes the subscriber where deviceToken = &#63; and companyId = &#63; from the
     * database.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the subscriber that was removed
     */
    @Override
    public Subscriber removeBySubscriberAssociatedWithToken(String deviceToken, long companyId) throws NoSuchSubscriberException
    {
        Subscriber subscriber = findBySubscriberAssociatedWithToken(deviceToken, companyId);
        return remove(subscriber);
    }


    /**
     * Returns the number of subscribers where deviceToken = &#63; and companyId = &#63;.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    @Override
    public int countBySubscriberAssociatedWithToken(String deviceToken, long companyId)
    {
        deviceToken = Objects.toString(deviceToken, "");
        FinderPath finderPath = _finderPathCountBySubscriberAssociatedWithToken;
        Object[] finderArgs = new Object[]{deviceToken, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBER_WHERE);
            boolean bindDeviceToken = false;
            if (deviceToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_3);
            }
            else
            {
                bindDeviceToken = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDeviceToken)
                {
                    queryPos.add(deviceToken);
                }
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

    private static final String _FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_2 = "subscriber.deviceToken = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_DEVICETOKEN_3 = "(subscriber.deviceToken IS NULL OR subscriber.deviceToken = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHTOKEN_COMPANYID_2 = "subscriber.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberAssociatedWithPlan;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberAssociatedWithPlan;
    private FinderPath _finderPathCountBySubscriberAssociatedWithPlan;


    /**
     * Returns all the subscribers where PIndex = &#63; and companyId = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @return the matching subscribers
     */
    @Override
    public List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId)
    {
        return findBySubscriberAssociatedWithPlan(PIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscribers where PIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    @Override
    public List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end)
    {
        return findBySubscriberAssociatedWithPlan(PIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return findBySubscriberAssociatedWithPlan(PIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscribers where PIndex = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findBySubscriberAssociatedWithPlan(long PIndex, long companyId, int start, int end,
            OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberAssociatedWithPlan;
                finderArgs = new Object[]{PIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberAssociatedWithPlan;
            finderArgs = new Object[]{PIndex, companyId, start, end, orderByComparator};
        }
        List<Subscriber> list = null;
        if (useFinderCache)
        {
            list = (List<Subscriber>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Subscriber subscriber : list)
                {
                    if ((PIndex != subscriber.getPIndex()) || (companyId != subscriber.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_PINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(PIndex);
                queryPos.add(companyId);
                list = (List<Subscriber>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber in the ordered set where PIndex = &#63; and companyId
     * = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findBySubscriberAssociatedWithPlan_First(long PIndex, long companyId, OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchBySubscriberAssociatedWithPlan_First(PIndex, companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("PIndex=");
        sb.append(PIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the first subscriber in the ordered set where PIndex = &#63; and companyId
     * = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    @Override
    public Subscriber fetchBySubscriberAssociatedWithPlan_First(long PIndex, long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        List<Subscriber> list = findBySubscriberAssociatedWithPlan(PIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63; and companyId =
     * &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findBySubscriberAssociatedWithPlan_Last(long PIndex, long companyId, OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchBySubscriberAssociatedWithPlan_Last(PIndex, companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("PIndex=");
        sb.append(PIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the last subscriber in the ordered set where PIndex = &#63; and companyId =
     * &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchBySubscriberAssociatedWithPlan_Last(long PIndex, long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        int count = countBySubscriberAssociatedWithPlan(PIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Subscriber> list = findBySubscriberAssociatedWithPlan(PIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where PIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param PIndex the p index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber[] findBySubscriberAssociatedWithPlan_PrevAndNext(long subscriberIndex, long PIndex, long companyId,
            OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException
    {
        Subscriber subscriber = findByPrimaryKey(subscriberIndex);
        Session session = null;
        try
        {
            session = openSession();
            Subscriber[] array = new SubscriberImpl[3];
            array[0] = getBySubscriberAssociatedWithPlan_PrevAndNext(session, subscriber, PIndex, companyId, orderByComparator, true);
            array[1] = subscriber;
            array[2] = getBySubscriberAssociatedWithPlan_PrevAndNext(session, subscriber, PIndex, companyId, orderByComparator, false);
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


    protected Subscriber getBySubscriberAssociatedWithPlan_PrevAndNext(Session session, Subscriber subscriber, long PIndex, long companyId,
            OrderByComparator<Subscriber> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_PINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_COMPANYID_2);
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
            sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(PIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriber))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Subscriber> list = query.list();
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
     * Removes all the subscribers where PIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberAssociatedWithPlan(long PIndex, long companyId)
    {
        for (Subscriber subscriber : findBySubscriberAssociatedWithPlan(PIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriber);
        }
    }


    /**
     * Returns the number of subscribers where PIndex = &#63; and companyId = &#63;.
     *
     * @param PIndex the p index
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    @Override
    public int countBySubscriberAssociatedWithPlan(long PIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberAssociatedWithPlan;
        Object[] finderArgs = new Object[]{PIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_PINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(PIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_PINDEX_2 = "subscriber.PIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERASSOCIATEDWITHPLAN_COMPANYID_2 = "subscriber.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByActiveSubscriber;
    private FinderPath _finderPathWithoutPaginationFindByActiveSubscriber;
    private FinderPath _finderPathCountByActiveSubscriber;


    /**
     * Returns all the subscribers where userActive = &#63; and companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @return the matching subscribers
     */
    @Override
    public List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId)
    {
        return findByActiveSubscriber(userActive, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscribers where userActive = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    @Override
    public List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end)
    {
        return findByActiveSubscriber(userActive, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end,
            OrderByComparator<Subscriber> orderByComparator)
    {
        return findByActiveSubscriber(userActive, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscribers where userActive = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findByActiveSubscriber(boolean userActive, long companyId, int start, int end,
            OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByActiveSubscriber;
                finderArgs = new Object[]{userActive, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByActiveSubscriber;
            finderArgs = new Object[]{userActive, companyId, start, end, orderByComparator};
        }
        List<Subscriber> list = null;
        if (useFinderCache)
        {
            list = (List<Subscriber>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Subscriber subscriber : list)
                {
                    if ((userActive != subscriber.isUserActive()) || (companyId != subscriber.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_USERACTIVE_2);
            sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userActive);
                queryPos.add(companyId);
                list = (List<Subscriber>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findByActiveSubscriber_First(boolean userActive, long companyId, OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchByActiveSubscriber_First(userActive, companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userActive=");
        sb.append(userActive);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the first subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    @Override
    public Subscriber fetchByActiveSubscriber_First(boolean userActive, long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        List<Subscriber> list = findByActiveSubscriber(userActive, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findByActiveSubscriber_Last(boolean userActive, long companyId, OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchByActiveSubscriber_Last(userActive, companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userActive=");
        sb.append(userActive);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the last subscriber in the ordered set where userActive = &#63; and
     * companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchByActiveSubscriber_Last(boolean userActive, long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        int count = countByActiveSubscriber(userActive, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Subscriber> list = findByActiveSubscriber(userActive, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where userActive = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param userActive the user active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber[] findByActiveSubscriber_PrevAndNext(long subscriberIndex, boolean userActive, long companyId,
            OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException
    {
        Subscriber subscriber = findByPrimaryKey(subscriberIndex);
        Session session = null;
        try
        {
            session = openSession();
            Subscriber[] array = new SubscriberImpl[3];
            array[0] = getByActiveSubscriber_PrevAndNext(session, subscriber, userActive, companyId, orderByComparator, true);
            array[1] = subscriber;
            array[2] = getByActiveSubscriber_PrevAndNext(session, subscriber, userActive, companyId, orderByComparator, false);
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


    protected Subscriber getByActiveSubscriber_PrevAndNext(Session session, Subscriber subscriber, boolean userActive, long companyId,
            OrderByComparator<Subscriber> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
        sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_USERACTIVE_2);
        sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_COMPANYID_2);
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
            sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userActive);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriber))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Subscriber> list = query.list();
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
     * Removes all the subscribers where userActive = &#63; and companyId = &#63; from the
     * database.
     *
     * @param userActive the user active
     * @param companyId the company ID
     */
    @Override
    public void removeByActiveSubscriber(boolean userActive, long companyId)
    {
        for (Subscriber subscriber : findByActiveSubscriber(userActive, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriber);
        }
    }


    /**
     * Returns the number of subscribers where userActive = &#63; and companyId = &#63;.
     *
     * @param userActive the user active
     * @param companyId the company ID
     * @return the number of matching subscribers
     */
    @Override
    public int countByActiveSubscriber(boolean userActive, long companyId)
    {
        FinderPath finderPath = _finderPathCountByActiveSubscriber;
        Object[] finderArgs = new Object[]{userActive, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBER_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_USERACTIVE_2);
            sb.append(_FINDER_COLUMN_ACTIVESUBSCRIBER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userActive);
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

    private static final String _FINDER_COLUMN_ACTIVESUBSCRIBER_USERACTIVE_2 = "subscriber.userActive = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVESUBSCRIBER_COMPANYID_2 = "subscriber.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscribers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscribers
     */
    @Override
    public List<Subscriber> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscribers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of matching subscribers
     */
    @Override
    public List<Subscriber> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscribers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findByCompanyId(long companyId, int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscribers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscribers
     */
    @Override
    public List<Subscriber> findByCompanyId(long companyId, int start, int end, OrderByComparator<Subscriber> orderByComparator,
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
        List<Subscriber> list = null;
        if (useFinderCache)
        {
            list = (List<Subscriber>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Subscriber subscriber : list)
                {
                    if (companyId != subscriber.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Subscriber>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findByCompanyId_First(long companyId, OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the first subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber, or <code>null</code> if a matching
     *         subscriber could not be found
     */
    @Override
    public Subscriber fetchByCompanyId_First(long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        List<Subscriber> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber
     * @throws NoSuchSubscriberException if a matching subscriber could not be found
     */
    @Override
    public Subscriber findByCompanyId_Last(long companyId, OrderByComparator<Subscriber> orderByComparator) throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriber != null)
        {
            return subscriber;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberException(sb.toString());
    }


    /**
     * Returns the last subscriber in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber, or <code>null</code> if a matching subscriber
     *         could not be found
     */
    @Override
    public Subscriber fetchByCompanyId_Last(long companyId, OrderByComparator<Subscriber> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Subscriber> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscribers before and after the current subscriber in the ordered set
     * where companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber[] findByCompanyId_PrevAndNext(long subscriberIndex, long companyId, OrderByComparator<Subscriber> orderByComparator)
            throws NoSuchSubscriberException
    {
        Subscriber subscriber = findByPrimaryKey(subscriberIndex);
        Session session = null;
        try
        {
            session = openSession();
            Subscriber[] array = new SubscriberImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriber, companyId, orderByComparator, true);
            array[1] = subscriber;
            array[2] = getByCompanyId_PrevAndNext(session, subscriber, companyId, orderByComparator, false);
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


    protected Subscriber getByCompanyId_PrevAndNext(Session session, Subscriber subscriber, long companyId,
            OrderByComparator<Subscriber> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBER_WHERE);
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
            sb.append(SubscriberModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriber))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Subscriber> list = query.list();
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
     * Removes all the subscribers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Subscriber subscriber : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriber);
        }
    }


    /**
     * Returns the number of subscribers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscribers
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
            sb.append(_SQL_COUNT_SUBSCRIBER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriber.companyId = ?";


    public SubscriberPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "UserIndex");
        dbColumnNames.put("subscriberId", "UserId");
        dbColumnNames.put("location", "Location");
        dbColumnNames.put("encryptedPassword", "Password");
        dbColumnNames.put("expiryDate", "ExpiryDate");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("suspendDate", "SuspendDate");
        dbColumnNames.put("userActive", "UserActive");
        dbColumnNames.put("billingPolicyIndex", "BillingPolicyIndex");
        dbColumnNames.put("userPaymentBalance", "UserPaymentBalance");
        dbColumnNames.put("lockout", "Lockout");
        dbColumnNames.put("lockoutTime", "LockoutTime");
        dbColumnNames.put("lockoutCount", "LockoutCount");
        dbColumnNames.put("gracePeriodExpiration", "GracePeriodExpiration");
        dbColumnNames.put("gracePeriodDays", "GracePeriodDays");
        dbColumnNames.put("referralCount", "ReferralCount");
        dbColumnNames.put("referredByUserIndex", "ReferredByUserIndex");
        dbColumnNames.put("billingCycle", "BillingCycle");
        dbColumnNames.put("PIndex", "PlanIndex");
        dbColumnNames.put("depositPaid", "DepositPaid");
        dbColumnNames.put("oldPlanIndex", "OldPlanIndex");
        dbColumnNames.put("passwordEncryptionMethod", "PasswordEncryptionMethod");
        dbColumnNames.put("barringStatus", "BarringStatus");
        dbColumnNames.put("suspensionEnd", "SuspensionEndDate");
        dbColumnNames.put("usertokens", "Usertokens");
        dbColumnNames.put("hotLineStatus", "HotLineStatus");
        dbColumnNames.put("dunningActionStatus", "DunningActionStatus");
        dbColumnNames.put("balanceTriggerThresholdsDn", "BalanceTriggerThresholdsDn");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customField6", "CustomField6");
        dbColumnNames.put("customField7", "CustomField7");
        dbColumnNames.put("customField8", "CustomField8");
        dbColumnNames.put("customField9", "CustomField9");
        dbColumnNames.put("customField10", "CustomField10");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("firstLogon", "FirstLogon");
        dbColumnNames.put("lastLoginTime", "LastLoginTime");
        dbColumnNames.put("ratingTokens", "RatingTokens");
        dbColumnNames.put("discountPolicyIndex", "DiscountPolicyIndex");
        dbColumnNames.put("accountStatus", "AccountStatus");
        dbColumnNames.put("accountStatusDate", "AccountStatusDate");
        dbColumnNames.put("firstActivationDate", "FirstActivationDate");
        dbColumnNames.put("prorateCoefficient", "ProrateCoefficient");
        dbColumnNames.put("maxDebt", "MaxDebt");
        dbColumnNames.put("paymentType", "PaymentType");
        dbColumnNames.put("lockOutReason", "LockOutReason");
        dbColumnNames.put("contractIndex", "ContractIndex");
        dbColumnNames.put("purchaseContractDate", "PurchaseContractDate");
        dbColumnNames.put("pushNotificationToken", "PushNotificationToken");
        dbColumnNames.put("mauticId", "MauticId");
        dbColumnNames.put("referralBonusNotification", "ReferralBonusNotification");
        dbColumnNames.put("frequencyPeriod", "FrequencyPeriod");
        dbColumnNames.put("frequency", "Frequency");
        dbColumnNames.put("nextUpcomingTopupDate", "NextUpcomingTopupDate");
        dbColumnNames.put("referralDiscountProcessed", "ReferralDiscountProcessed");
        setDBColumnNames(dbColumnNames);
        setModelClass(Subscriber.class);
        setModelImplClass(SubscriberImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberTable.INSTANCE);
    }


    /**
     * Caches the subscriber in the entity cache if it is enabled.
     *
     * @param subscriber the subscriber
     */
    @Override
    public void cacheResult(Subscriber subscriber)
    {
        dummyEntityCache.putResult(SubscriberImpl.class, subscriber.getPrimaryKey(), subscriber);
        dummyFinderCache.putResult(_finderPathFetchBysubscriberId, new Object[]{subscriber.getSubscriberId(), subscriber.getCompanyId()}, subscriber);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAssociatedWithToken,
                new Object[]{subscriber.getDeviceToken(), subscriber.getCompanyId()}, subscriber);
    }


    /**
     * Caches the subscribers in the entity cache if it is enabled.
     *
     * @param subscribers the subscribers
     */
    @Override
    public void cacheResult(List<Subscriber> subscribers)
    {
        for (Subscriber subscriber : subscribers)
        {
            if (dummyEntityCache.getResult(SubscriberImpl.class, subscriber.getPrimaryKey()) == null)
            {
                cacheResult(subscriber);
            }
        }
    }


    /**
     * Clears the cache for all subscribers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberImpl.class);
        dummyFinderCache.clearCache(SubscriberImpl.class);
    }


    /**
     * Clears the cache for the subscriber.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Subscriber subscriber)
    {
        dummyEntityCache.removeResult(SubscriberImpl.class, subscriber);
    }


    @Override
    public void clearCache(List<Subscriber> subscribers)
    {
        for (Subscriber subscriber : subscribers)
        {
            dummyEntityCache.removeResult(SubscriberImpl.class, subscriber);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberModelImpl subscriberModelImpl)
    {
        Object[] args = new Object[]{subscriberModelImpl.getSubscriberId(), subscriberModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBysubscriberId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBysubscriberId, args, subscriberModelImpl);
        args = new Object[]{subscriberModelImpl.getDeviceToken(), subscriberModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberAssociatedWithToken, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAssociatedWithToken, args, subscriberModelImpl);
    }


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    @Override
    public Subscriber create(long subscriberIndex)
    {
        Subscriber subscriber = new SubscriberImpl();
        subscriber.setNew(true);
        subscriber.setPrimaryKey(subscriberIndex);
        subscriber.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriber;
    }


    /**
     * Removes the subscriber with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber that was removed
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber remove(long subscriberIndex) throws NoSuchSubscriberException
    {
        return remove((Serializable) subscriberIndex);
    }


    /**
     * Removes the subscriber with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber
     * @return the subscriber that was removed
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber remove(Serializable primaryKey) throws NoSuchSubscriberException
    {
        Session session = null;
        try
        {
            session = openSession();
            Subscriber subscriber = (Subscriber) session.get(SubscriberImpl.class, primaryKey);
            if (subscriber == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriber);
        }
        catch (NoSuchSubscriberException noSuchEntityException)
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
    protected Subscriber removeImpl(Subscriber subscriber)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriber))
            {
                subscriber = (Subscriber) session.get(SubscriberImpl.class, subscriber.getPrimaryKeyObj());
            }
            if (subscriber != null)
            {
                session.delete(subscriber);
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
        if (subscriber != null)
        {
            clearCache(subscriber);
        }
        return subscriber;
    }


    @Override
    public Subscriber updateImpl(Subscriber subscriber)
    {
        boolean isNew = subscriber.isNew();
        if (!(subscriber instanceof SubscriberModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriber.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriber);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriber proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Subscriber implementation " + subscriber.getClass());
        }
        SubscriberModelImpl subscriberModelImpl = (SubscriberModelImpl) subscriber;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriber);
            }
            else
            {
                subscriber = (Subscriber) session.merge(subscriber);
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
        dummyEntityCache.putResult(SubscriberImpl.class, subscriberModelImpl, false, true);
        cacheUniqueFindersCache(subscriberModelImpl);
        if (isNew)
        {
            subscriber.setNew(false);
        }
        subscriber.resetOriginalValues();
        return subscriber;
    }


    /**
     * Returns the subscriber with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber
     * @return the subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberException
    {
        Subscriber subscriber = fetchByPrimaryKey(primaryKey);
        if (subscriber == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriber;
    }


    /**
     * Returns the subscriber with the primary key or throws a
     * <code>NoSuchSubscriberException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws NoSuchSubscriberException if a subscriber with the primary key could not be
     *             found
     */
    @Override
    public Subscriber findByPrimaryKey(long subscriberIndex) throws NoSuchSubscriberException
    {
        return findByPrimaryKey((Serializable) subscriberIndex);
    }


    /**
     * Returns the subscriber with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber, or <code>null</code> if a subscriber with the primary key
     *         could not be found
     */
    @Override
    public Subscriber fetchByPrimaryKey(long subscriberIndex)
    {
        return fetchByPrimaryKey((Serializable) subscriberIndex);
    }


    /**
     * Returns all the subscribers.
     *
     * @return the subscribers
     */
    @Override
    public List<Subscriber> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of subscribers
     */
    @Override
    public List<Subscriber> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscribers
     */
    @Override
    public List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscribers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscribers
     */
    @Override
    public List<Subscriber> findAll(int start, int end, OrderByComparator<Subscriber> orderByComparator, boolean useFinderCache)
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
        List<Subscriber> list = null;
        if (useFinderCache)
        {
            list = (List<Subscriber>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBER;
                sql = sql.concat(SubscriberModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Subscriber>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscribers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Subscriber subscriber : findAll())
        {
            remove(subscriber);
        }
    }


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBER);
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
        return "UserIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubscriberModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBysubscriberId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBysubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"UserId", "companyId"}, true);
        _finderPathCountBysubscriberId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBysubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"UserId", "companyId"}, false);
        _finderPathFetchBySubscriberAssociatedWithToken = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberAssociatedWithToken",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"deviceToken", "companyId"}, true);
        _finderPathCountBySubscriberAssociatedWithToken = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberAssociatedWithToken", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"deviceToken", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberAssociatedWithPlan = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberAssociatedWithPlan", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PlanIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberAssociatedWithPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriberAssociatedWithPlan", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"PlanIndex", "companyId"}, true);
        _finderPathCountBySubscriberAssociatedWithPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberAssociatedWithPlan", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"PlanIndex", "companyId"}, false);
        _finderPathWithPaginationFindByActiveSubscriber = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByActiveSubscriber", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserActive", "companyId"}, true);
        _finderPathWithoutPaginationFindByActiveSubscriber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByActiveSubscriber",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"UserActive", "companyId"}, true);
        _finderPathCountByActiveSubscriber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByActiveSubscriber",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"UserActive", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIBER = "SELECT subscriber FROM Subscriber subscriber";
    private static final String _SQL_SELECT_SUBSCRIBER_WHERE = "SELECT subscriber FROM Subscriber subscriber WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBER = "SELECT COUNT(subscriber) FROM Subscriber subscriber";
    private static final String _SQL_COUNT_SUBSCRIBER_WHERE = "SELECT COUNT(subscriber) FROM Subscriber subscriber WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriber.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Subscriber exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Subscriber exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"subscriberIndex", "subscriberId", "location",
            "encryptedPassword", "expiryDate", "startDate", "suspendDate", "userActive", "billingPolicyIndex", "userPaymentBalance", "lockout",
            "lockoutTime", "lockoutCount", "gracePeriodExpiration", "gracePeriodDays", "referralCount", "referredByUserIndex", "billingCycle",
            "PIndex", "depositPaid", "oldPlanIndex", "passwordEncryptionMethod", "barringStatus", "suspensionEnd", "usertokens", "hotLineStatus",
            "dunningActionStatus", "balanceTriggerThresholdsDn", "customField1", "customField2", "customField3", "customField4", "customField5",
            "customField6", "customField7", "customField8", "customField9", "customField10", "customNumField1", "customNumField2", "customNumField3",
            "customNumField4", "customNumField5", "lastModify", "firstLogon", "lastLoginTime", "ratingTokens", "discountPolicyIndex", "accountStatus",
            "accountStatusDate", "firstActivationDate", "prorateCoefficient", "maxDebt", "paymentType", "lockOutReason", "contractIndex",
            "purchaseContractDate", "pushNotificationToken", "mauticId", "referralBonusNotification", "frequencyPeriod", "frequency",
            "nextUpcomingTopupDate", "referralDiscountProcessed"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberModelImpl subscriberModelImpl = (SubscriberModelImpl) baseModel;
            Object[] values = _getValue(subscriberModelImpl, columnNames, original);
            if (!checkColumn || !Arrays.equals(values, _getValue(subscriberModelImpl, columnNames, !original)))
            {
                return values;
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberModelImpl subscriberModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}