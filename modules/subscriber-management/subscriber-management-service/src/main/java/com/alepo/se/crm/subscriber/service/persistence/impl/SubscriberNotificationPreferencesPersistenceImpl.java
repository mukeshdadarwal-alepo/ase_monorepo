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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberNotificationPreferencesException;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferences;
import com.alepo.se.crm.subscriber.model.SubscriberNotificationPreferencesTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberNotificationPreferencesModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPK;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberNotificationPreferencesPersistence;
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
 * The persistence implementation for the subscriber notification preferences service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberNotificationPreferencesPersistence.class, BasePersistence.class})
public class SubscriberNotificationPreferencesPersistenceImpl extends BasePersistenceImpl<SubscriberNotificationPreferences>
        implements
            SubscriberNotificationPreferencesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberNotificationPreferencesUtil</code> to access the subscriber
     * notification preferences persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberNotificationPreferencesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByEventNameAndSubscriberIndex;
    private FinderPath _finderPathCountByEventNameAndSubscriberIndex;


    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberNotificationPreferencesException</code> if it could not be
     * found.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByEventNameAndSubscriberIndex(eventName, subscriberIndex,
                companyId);
        if (subscriberNotificationPreferences == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("eventName=");
            sb.append(eventName);
            sb.append(", subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
        }
        return subscriberNotificationPreferences;
    }


    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferences, or <code>null</code> if a
     *         matching subscriber notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
    {
        return fetchByEventNameAndSubscriberIndex(eventName, subscriberIndex, companyId, true);
    }


    /**
     * Returns the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber notification preferences, or <code>null</code> if a
     *         matching subscriber notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId,
            boolean useFinderCache)
    {
        eventName = Objects.toString(eventName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{eventName, subscriberIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByEventNameAndSubscriberIndex, finderArgs);
        }
        if (result instanceof SubscriberNotificationPreferences)
        {
            SubscriberNotificationPreferences subscriberNotificationPreferences = (SubscriberNotificationPreferences) result;
            if (!Objects.equals(eventName, subscriberNotificationPreferences.getEventName())
                    || (subscriberIndex != subscriberNotificationPreferences.getSubscriberIndex())
                    || (companyId != subscriberNotificationPreferences.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            boolean bindEventName = false;
            if (eventName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_3);
            }
            else
            {
                bindEventName = true;
                sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_2);
            }
            sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventName)
                {
                    queryPos.add(eventName);
                }
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                List<SubscriberNotificationPreferences> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByEventNameAndSubscriberIndex, finderArgs, list);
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
                                finderArgs = new Object[]{eventName, subscriberIndex, companyId};
                            }
                            _log.warn(
                                    "SubscriberNotificationPreferencesPersistenceImpl.fetchByEventNameAndSubscriberIndex(String, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberNotificationPreferences subscriberNotificationPreferences = list.get(0);
                    result = subscriberNotificationPreferences;
                    cacheResult(subscriberNotificationPreferences);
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
            return (SubscriberNotificationPreferences) result;
        }
    }


    /**
     * Removes the subscriber notification preferences where eventName = &#63; and
     * subscriberIndex = &#63; and companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber notification preferences that was removed
     */
    @Override
    public SubscriberNotificationPreferences removeByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = findByEventNameAndSubscriberIndex(eventName, subscriberIndex,
                companyId);
        return remove(subscriberNotificationPreferences);
    }


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    @Override
    public int countByEventNameAndSubscriberIndex(String eventName, long subscriberIndex, long companyId)
    {
        eventName = Objects.toString(eventName, "");
        FinderPath finderPath = _finderPathCountByEventNameAndSubscriberIndex;
        Object[] finderArgs = new Object[]{eventName, subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            boolean bindEventName = false;
            if (eventName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_3);
            }
            else
            {
                bindEventName = true;
                sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_2);
            }
            sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventName)
                {
                    queryPos.add(eventName);
                }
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

    private static final String _FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_2 = "subscriberNotificationPreferences.id.eventName = ? AND ";
    private static final String _FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_EVENTNAME_3 = "(subscriberNotificationPreferences.id.eventName IS NULL OR subscriberNotificationPreferences.id.eventName = '') AND ";
    private static final String _FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "subscriberNotificationPreferences.id.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_EVENTNAMEANDSUBSCRIBERINDEX_COMPANYID_2 = "subscriberNotificationPreferences.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByEventName;
    private FinderPath _finderPathWithoutPaginationFindByEventName;
    private FinderPath _finderPathCountByEventName;


    /**
     * Returns all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId)
    {
        return findByEventName(eventName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber notification preferenceses where eventName =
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
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end)
    {
        return findByEventName(eventName, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * eventName = &#63; and companyId = &#63;.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return findByEventName(eventName, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * eventName = &#63; and companyId = &#63;.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByEventName(String eventName, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        eventName = Objects.toString(eventName, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEventName;
                finderArgs = new Object[]{eventName, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEventName;
            finderArgs = new Object[]{eventName, companyId, start, end, orderByComparator};
        }
        List<SubscriberNotificationPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberNotificationPreferences>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberNotificationPreferences subscriberNotificationPreferences : list)
                {
                    if (!eventName.equals(subscriberNotificationPreferences.getEventName())
                            || (companyId != subscriberNotificationPreferences.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            boolean bindEventName = false;
            if (eventName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_3);
            }
            else
            {
                bindEventName = true;
                sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_2);
            }
            sb.append(_FINDER_COLUMN_EVENTNAME_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventName)
                {
                    queryPos.add(eventName);
                }
                queryPos.add(companyId);
                list = (List<SubscriberNotificationPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByEventName_First(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByEventName_First(eventName, companyId, orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("eventName=");
        sb.append(eventName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByEventName_First(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        List<SubscriberNotificationPreferences> list = findByEventName(eventName, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByEventName_Last(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByEventName_Last(eventName, companyId, orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("eventName=");
        sb.append(eventName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * eventName = &#63; and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByEventName_Last(String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        int count = countByEventName(eventName, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberNotificationPreferences> list = findByEventName(eventName, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where eventName = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param eventName the event name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences[] findByEventName_PrevAndNext(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK,
            String eventName, long companyId, OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        eventName = Objects.toString(eventName, "");
        SubscriberNotificationPreferences subscriberNotificationPreferences = findByPrimaryKey(subscriberNotificationPreferencesPK);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberNotificationPreferences[] array = new SubscriberNotificationPreferencesImpl[3];
            array[0] = getByEventName_PrevAndNext(session, subscriberNotificationPreferences, eventName, companyId, orderByComparator, true);
            array[1] = subscriberNotificationPreferences;
            array[2] = getByEventName_PrevAndNext(session, subscriberNotificationPreferences, eventName, companyId, orderByComparator, false);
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


    protected SubscriberNotificationPreferences getByEventName_PrevAndNext(Session session,
            SubscriberNotificationPreferences subscriberNotificationPreferences, String eventName, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
        boolean bindEventName = false;
        if (eventName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_3);
        }
        else
        {
            bindEventName = true;
            sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_2);
        }
        sb.append(_FINDER_COLUMN_EVENTNAME_COMPANYID_2);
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
            sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindEventName)
        {
            queryPos.add(eventName);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberNotificationPreferences))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberNotificationPreferences> list = query.list();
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
     * Removes all the subscriber notification preferenceses where eventName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param eventName the event name
     * @param companyId the company ID
     */
    @Override
    public void removeByEventName(String eventName, long companyId)
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : findByEventName(eventName, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(subscriberNotificationPreferences);
        }
    }


    /**
     * Returns the number of subscriber notification preferenceses where eventName = &#63;
     * and companyId = &#63;.
     *
     * @param eventName the event name
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    @Override
    public int countByEventName(String eventName, long companyId)
    {
        eventName = Objects.toString(eventName, "");
        FinderPath finderPath = _finderPathCountByEventName;
        Object[] finderArgs = new Object[]{eventName, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            boolean bindEventName = false;
            if (eventName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_3);
            }
            else
            {
                bindEventName = true;
                sb.append(_FINDER_COLUMN_EVENTNAME_EVENTNAME_2);
            }
            sb.append(_FINDER_COLUMN_EVENTNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventName)
                {
                    queryPos.add(eventName);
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

    private static final String _FINDER_COLUMN_EVENTNAME_EVENTNAME_2 = "subscriberNotificationPreferences.id.eventName = ? AND ";
    private static final String _FINDER_COLUMN_EVENTNAME_EVENTNAME_3 = "(subscriberNotificationPreferences.id.eventName IS NULL OR subscriberNotificationPreferences.id.eventName = '') AND ";
    private static final String _FINDER_COLUMN_EVENTNAME_COMPANYID_2 = "subscriberNotificationPreferences.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
     * subscriberIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndex;
                finderArgs = new Object[]{subscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndex;
            finderArgs = new Object[]{subscriberIndex, companyId, start, end, orderByComparator};
        }
        List<SubscriberNotificationPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberNotificationPreferences>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberNotificationPreferences subscriberNotificationPreferences : list)
                {
                    if ((subscriberIndex != subscriberNotificationPreferences.getSubscriberIndex())
                            || (companyId != subscriberNotificationPreferences.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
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
                list = (List<SubscriberNotificationPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchBySubscriberIndex_First(subscriberIndex, companyId,
                orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        List<SubscriberNotificationPreferences> list = findBySubscriberIndex(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchBySubscriberIndex_Last(subscriberIndex, companyId,
                orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        int count = countBySubscriberIndex(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberNotificationPreferences> list = findBySubscriberIndex(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences[] findBySubscriberIndex_PrevAndNext(
            SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK, long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = findByPrimaryKey(subscriberNotificationPreferencesPK);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberNotificationPreferences[] array = new SubscriberNotificationPreferencesImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, subscriberNotificationPreferences, subscriberIndex, companyId, orderByComparator,
                    true);
            array[1] = subscriberNotificationPreferences;
            array[2] = getBySubscriberIndex_PrevAndNext(session, subscriberNotificationPreferences, subscriberIndex, companyId, orderByComparator,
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


    protected SubscriberNotificationPreferences getBySubscriberIndex_PrevAndNext(Session session,
            SubscriberNotificationPreferences subscriberNotificationPreferences, long subscriberIndex, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberNotificationPreferences))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberNotificationPreferences> list = query.list();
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
     * Removes all the subscriber notification preferenceses where subscriberIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : findBySubscriberIndex(subscriberIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberNotificationPreferences);
        }
    }


    /**
     * Returns the number of subscriber notification preferenceses where subscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
     */
    @Override
    public int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "subscriberNotificationPreferences.id.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "subscriberNotificationPreferences.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber notification preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber notification preferenceses where companyId =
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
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
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses where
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
     * include the default ORDER BY logic from
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean useFinderCache)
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
        List<SubscriberNotificationPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberNotificationPreferences>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberNotificationPreferences subscriberNotificationPreferences : list)
                {
                    if (companyId != subscriberNotificationPreferences.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberNotificationPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByCompanyId_First(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the first subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber notification preferences, or
     *         <code>null</code> if a matching subscriber notification preferences could
     *         not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByCompanyId_First(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        List<SubscriberNotificationPreferences> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a matching subscriber
     *             notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByCompanyId_Last(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberNotificationPreferences != null)
        {
            return subscriberNotificationPreferences;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberNotificationPreferencesException(sb.toString());
    }


    /**
     * Returns the last subscriber notification preferences in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber notification preferences, or <code>null</code>
     *         if a matching subscriber notification preferences could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByCompanyId_Last(long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberNotificationPreferences> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber notification preferenceses before and after the current
     * subscriber notification preferences in the ordered set where companyId = &#63;.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the current
     *            subscriber notification preferences
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences[] findByCompanyId_PrevAndNext(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK,
            long companyId, OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = findByPrimaryKey(subscriberNotificationPreferencesPK);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberNotificationPreferences[] array = new SubscriberNotificationPreferencesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberNotificationPreferences, companyId, orderByComparator, true);
            array[1] = subscriberNotificationPreferences;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberNotificationPreferences, companyId, orderByComparator, false);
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


    protected SubscriberNotificationPreferences getByCompanyId_PrevAndNext(Session session,
            SubscriberNotificationPreferences subscriberNotificationPreferences, long companyId,
            OrderByComparator<SubscriberNotificationPreferences> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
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
            sb.append(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberNotificationPreferences))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberNotificationPreferences> list = query.list();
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
     * Removes all the subscriber notification preferenceses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(subscriberNotificationPreferences);
        }
    }


    /**
     * Returns the number of subscriber notification preferenceses where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber notification preferenceses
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
            sb.append(_SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberNotificationPreferences.companyId = ?";


    public SubscriberNotificationPreferencesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "USERINDEX");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberNotificationPreferences.class);
        setModelImplClass(SubscriberNotificationPreferencesImpl.class);
        setModelPKClass(SubscriberNotificationPreferencesPK.class);
        setTable(SubscriberNotificationPreferencesTable.INSTANCE);
    }


    /**
     * Caches the subscriber notification preferences in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferences the subscriber notification preferences
     */
    @Override
    public void cacheResult(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        dummyEntityCache.putResult(SubscriberNotificationPreferencesImpl.class, subscriberNotificationPreferences.getPrimaryKey(),
                subscriberNotificationPreferences);
        dummyFinderCache.putResult(
                _finderPathFetchByEventNameAndSubscriberIndex, new Object[]{subscriberNotificationPreferences.getEventName(),
                        subscriberNotificationPreferences.getSubscriberIndex(), subscriberNotificationPreferences.getCompanyId()},
                subscriberNotificationPreferences);
    }


    /**
     * Caches the subscriber notification preferenceses in the entity cache if it is
     * enabled.
     *
     * @param subscriberNotificationPreferenceses the subscriber notification
     *            preferenceses
     */
    @Override
    public void cacheResult(List<SubscriberNotificationPreferences> subscriberNotificationPreferenceses)
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : subscriberNotificationPreferenceses)
        {
            if (dummyEntityCache.getResult(SubscriberNotificationPreferencesImpl.class, subscriberNotificationPreferences.getPrimaryKey()) == null)
            {
                cacheResult(subscriberNotificationPreferences);
            }
        }
    }


    /**
     * Clears the cache for all subscriber notification preferenceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberNotificationPreferencesImpl.class);
        dummyFinderCache.clearCache(SubscriberNotificationPreferencesImpl.class);
    }


    /**
     * Clears the cache for the subscriber notification preferences.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        dummyEntityCache.removeResult(SubscriberNotificationPreferencesImpl.class, subscriberNotificationPreferences);
    }


    @Override
    public void clearCache(List<SubscriberNotificationPreferences> subscriberNotificationPreferenceses)
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : subscriberNotificationPreferenceses)
        {
            dummyEntityCache.removeResult(SubscriberNotificationPreferencesImpl.class, subscriberNotificationPreferences);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberNotificationPreferencesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberNotificationPreferencesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberNotificationPreferencesModelImpl subscriberNotificationPreferencesModelImpl)
    {
        Object[] args = new Object[]{subscriberNotificationPreferencesModelImpl.getEventName(),
                subscriberNotificationPreferencesModelImpl.getSubscriberIndex(), subscriberNotificationPreferencesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByEventNameAndSubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByEventNameAndSubscriberIndex, args, subscriberNotificationPreferencesModelImpl);
    }


    /**
     * Creates a new subscriber notification preferences with the primary key. Does not
     * add the subscriber notification preferences to the database.
     *
     * @param subscriberNotificationPreferencesPK the primary key for the new subscriber
     *            notification preferences
     * @return the new subscriber notification preferences
     */
    @Override
    public SubscriberNotificationPreferences create(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = new SubscriberNotificationPreferencesImpl();
        subscriberNotificationPreferences.setNew(true);
        subscriberNotificationPreferences.setPrimaryKey(subscriberNotificationPreferencesPK);
        subscriberNotificationPreferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberNotificationPreferences;
    }


    /**
     * Removes the subscriber notification preferences with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences that was removed
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences remove(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        return remove((Serializable) subscriberNotificationPreferencesPK);
    }


    /**
     * Removes the subscriber notification preferences with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber notification preferences
     * @return the subscriber notification preferences that was removed
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences remove(Serializable primaryKey) throws NoSuchSubscriberNotificationPreferencesException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberNotificationPreferences subscriberNotificationPreferences = (SubscriberNotificationPreferences) session
                    .get(SubscriberNotificationPreferencesImpl.class, primaryKey);
            if (subscriberNotificationPreferences == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberNotificationPreferencesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberNotificationPreferences);
        }
        catch (NoSuchSubscriberNotificationPreferencesException noSuchEntityException)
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
    protected SubscriberNotificationPreferences removeImpl(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberNotificationPreferences))
            {
                subscriberNotificationPreferences = (SubscriberNotificationPreferences) session.get(SubscriberNotificationPreferencesImpl.class,
                        subscriberNotificationPreferences.getPrimaryKeyObj());
            }
            if (subscriberNotificationPreferences != null)
            {
                session.delete(subscriberNotificationPreferences);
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
        if (subscriberNotificationPreferences != null)
        {
            clearCache(subscriberNotificationPreferences);
        }
        return subscriberNotificationPreferences;
    }


    @Override
    public SubscriberNotificationPreferences updateImpl(SubscriberNotificationPreferences subscriberNotificationPreferences)
    {
        boolean isNew = subscriberNotificationPreferences.isNew();
        if (!(subscriberNotificationPreferences instanceof SubscriberNotificationPreferencesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberNotificationPreferences.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberNotificationPreferences);
                throw new IllegalArgumentException(
                        "Implement ModelWrapper in subscriberNotificationPreferences proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubscriberNotificationPreferences implementation "
                    + subscriberNotificationPreferences.getClass());
        }
        SubscriberNotificationPreferencesModelImpl subscriberNotificationPreferencesModelImpl = (SubscriberNotificationPreferencesModelImpl) subscriberNotificationPreferences;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberNotificationPreferences);
            }
            else
            {
                subscriberNotificationPreferences = (SubscriberNotificationPreferences) session.merge(subscriberNotificationPreferences);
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
        dummyEntityCache.putResult(SubscriberNotificationPreferencesImpl.class, subscriberNotificationPreferencesModelImpl, false, true);
        cacheUniqueFindersCache(subscriberNotificationPreferencesModelImpl);
        if (isNew)
        {
            subscriberNotificationPreferences.setNew(false);
        }
        subscriberNotificationPreferences.resetOriginalValues();
        return subscriberNotificationPreferences;
    }


    /**
     * Returns the subscriber notification preferences with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber notification preferences
     * @return the subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberNotificationPreferencesException
    {
        SubscriberNotificationPreferences subscriberNotificationPreferences = fetchByPrimaryKey(primaryKey);
        if (subscriberNotificationPreferences == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberNotificationPreferencesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberNotificationPreferences;
    }


    /**
     * Returns the subscriber notification preferences with the primary key or throws a
     * <code>NoSuchSubscriberNotificationPreferencesException</code> if it could not be
     * found.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences
     * @throws NoSuchSubscriberNotificationPreferencesException if a subscriber
     *             notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences findByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
            throws NoSuchSubscriberNotificationPreferencesException
    {
        return findByPrimaryKey((Serializable) subscriberNotificationPreferencesPK);
    }


    /**
     * Returns the subscriber notification preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriberNotificationPreferencesPK the primary key of the subscriber
     *            notification preferences
     * @return the subscriber notification preferences, or <code>null</code> if a
     *         subscriber notification preferences with the primary key could not be found
     */
    @Override
    public SubscriberNotificationPreferences fetchByPrimaryKey(SubscriberNotificationPreferencesPK subscriberNotificationPreferencesPK)
    {
        return fetchByPrimaryKey((Serializable) subscriberNotificationPreferencesPK);
    }


    /**
     * Returns all the subscriber notification preferenceses.
     *
     * @return the subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber notification preferenceses.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @return the range of subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findAll(int start, int end, OrderByComparator<SubscriberNotificationPreferences> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber notification preferenceses.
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
     * <code>SubscriberNotificationPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber notification preferenceses
     * @param end the upper bound of the range of subscriber notification preferenceses
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber notification preferenceses
     */
    @Override
    public List<SubscriberNotificationPreferences> findAll(int start, int end, OrderByComparator<SubscriberNotificationPreferences> orderByComparator,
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
        List<SubscriberNotificationPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberNotificationPreferences>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES;
                sql = sql.concat(SubscriberNotificationPreferencesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberNotificationPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber notification preferenceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberNotificationPreferences subscriberNotificationPreferences : findAll())
        {
            remove(subscriberNotificationPreferences);
        }
    }


    /**
     * Returns the number of subscriber notification preferenceses.
     *
     * @return the number of subscriber notification preferenceses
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "subscriberNotificationPreferencesPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberNotificationPreferencesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber notification preferences persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SubscriberNotificationPreferencesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByEventNameAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByEventNameAndSubscriberIndex",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()}, new String[]{"eventName", "USERINDEX", "companyId"},
                true);
        _finderPathCountByEventNameAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByEventNameAndSubscriberIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"eventName", "USERINDEX", "companyId"}, false);
        _finderPathWithPaginationFindByEventName = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEventName", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"eventName", "companyId"}, true);
        _finderPathWithoutPaginationFindByEventName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByEventName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"eventName", "companyId"}, true);
        _finderPathCountByEventName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEventName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"eventName", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"USERINDEX", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"USERINDEX", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"USERINDEX", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberNotificationPreferencesImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES = "SELECT subscriberNotificationPreferences FROM SubscriberNotificationPreferences subscriberNotificationPreferences";
    private static final String _SQL_SELECT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE = "SELECT subscriberNotificationPreferences FROM SubscriberNotificationPreferences subscriberNotificationPreferences WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES = "SELECT COUNT(subscriberNotificationPreferences) FROM SubscriberNotificationPreferences subscriberNotificationPreferences";
    private static final String _SQL_COUNT_SUBSCRIBERNOTIFICATIONPREFERENCES_WHERE = "SELECT COUNT(subscriberNotificationPreferences) FROM SubscriberNotificationPreferences subscriberNotificationPreferences WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberNotificationPreferences.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberNotificationPreferences exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberNotificationPreferences exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberNotificationPreferencesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"subscriberIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"eventName", "subscriberIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberNotificationPreferencesModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberNotificationPreferencesModelImpl subscriberNotificationPreferencesModelImpl = (SubscriberNotificationPreferencesModelImpl) baseModel;
            long columnBitmask = subscriberNotificationPreferencesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriberNotificationPreferencesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriberNotificationPreferencesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriberNotificationPreferencesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberNotificationPreferencesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberNotificationPreferencesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberNotificationPreferencesModelImpl subscriberNotificationPreferencesModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberNotificationPreferencesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberNotificationPreferencesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}