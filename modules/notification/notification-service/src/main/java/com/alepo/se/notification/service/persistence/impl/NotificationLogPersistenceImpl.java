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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchNotificationLogException;
import com.alepo.se.notification.model.NotificationLog;
import com.alepo.se.notification.model.NotificationLogTable;
import com.alepo.se.notification.model.impl.NotificationLogImpl;
import com.alepo.se.notification.model.impl.NotificationLogModelImpl;
import com.alepo.se.notification.service.persistence.NotificationLogPersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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
 * The persistence implementation for the notification log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {NotificationLogPersistence.class, BasePersistence.class})
public class NotificationLogPersistenceImpl extends BasePersistenceImpl<NotificationLog> implements NotificationLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>NotificationLogUtil</code> to access the notification log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = NotificationLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBynotificationId;
    private FinderPath _finderPathWithoutPaginationFindBynotificationId;
    private FinderPath _finderPathCountBynotificationId;


    /**
     * Returns all the notification logs where notificationId = &#63; and companyId =
     * &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the matching notification logs
     */
    @Override
    public List<NotificationLog> findBynotificationId(long notificationId, long companyId)
    {
        return findBynotificationId(notificationId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the notification logs where notificationId = &#63; and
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    @Override
    public List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end)
    {
        return findBynotificationId(notificationId, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    @Override
    public List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            OrderByComparator<NotificationLog> orderByComparator)
    {
        return findBynotificationId(notificationId, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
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
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    @Override
    public List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBynotificationId;
                finderArgs = new Object[]{notificationId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBynotificationId;
            finderArgs = new Object[]{notificationId, companyId, start, end, orderByComparator};
        }
        List<NotificationLog> list = null;
        if (useFinderCache)
        {
            list = (List<NotificationLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (NotificationLog notificationLog : list)
                {
                    if ((notificationId != notificationLog.getNotificationId()) || (companyId != notificationLog.getCompanyId()))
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
            sb.append(_SQL_SELECT_NOTIFICATIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_NOTIFICATIONID_NOTIFICATIONID_2);
            sb.append(_FINDER_COLUMN_NOTIFICATIONID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(NotificationLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(notificationId);
                queryPos.add(companyId);
                list = (List<NotificationLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    @Override
    public NotificationLog findBynotificationId_First(long notificationId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = fetchBynotificationId_First(notificationId, companyId, orderByComparator);
        if (notificationLog != null)
        {
            return notificationLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("notificationId=");
        sb.append(notificationId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchNotificationLogException(sb.toString());
    }


    /**
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    @Override
    public NotificationLog fetchBynotificationId_First(long notificationId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        List<NotificationLog> list = findBynotificationId(notificationId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    @Override
    public NotificationLog findBynotificationId_Last(long notificationId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = fetchBynotificationId_Last(notificationId, companyId, orderByComparator);
        if (notificationLog != null)
        {
            return notificationLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("notificationId=");
        sb.append(notificationId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchNotificationLogException(sb.toString());
    }


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    @Override
    public NotificationLog fetchBynotificationId_Last(long notificationId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        int count = countBynotificationId(notificationId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<NotificationLog> list = findBynotificationId(notificationId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where notificationId = &#63; and companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog[] findBynotificationId_PrevAndNext(long notificationLogId, long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator) throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = findByPrimaryKey(notificationLogId);
        Session session = null;
        try
        {
            session = openSession();
            NotificationLog[] array = new NotificationLogImpl[3];
            array[0] = getBynotificationId_PrevAndNext(session, notificationLog, notificationId, companyId, orderByComparator, true);
            array[1] = notificationLog;
            array[2] = getBynotificationId_PrevAndNext(session, notificationLog, notificationId, companyId, orderByComparator, false);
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


    protected NotificationLog getBynotificationId_PrevAndNext(Session session, NotificationLog notificationLog, long notificationId, long companyId,
            OrderByComparator<NotificationLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_NOTIFICATIONLOG_WHERE);
        sb.append(_FINDER_COLUMN_NOTIFICATIONID_NOTIFICATIONID_2);
        sb.append(_FINDER_COLUMN_NOTIFICATIONID_COMPANYID_2);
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
            sb.append(NotificationLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(notificationId);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(notificationLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<NotificationLog> list = query.list();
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
     * Removes all the notification logs where notificationId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     */
    @Override
    public void removeBynotificationId(long notificationId, long companyId)
    {
        for (NotificationLog notificationLog : findBynotificationId(notificationId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(notificationLog);
        }
    }


    /**
     * Returns the number of notification logs where notificationId = &#63; and companyId
     * = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the number of matching notification logs
     */
    @Override
    public int countBynotificationId(long notificationId, long companyId)
    {
        FinderPath finderPath = _finderPathCountBynotificationId;
        Object[] finderArgs = new Object[]{notificationId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_NOTIFICATIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_NOTIFICATIONID_NOTIFICATIONID_2);
            sb.append(_FINDER_COLUMN_NOTIFICATIONID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(notificationId);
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

    private static final String _FINDER_COLUMN_NOTIFICATIONID_NOTIFICATIONID_2 = "notificationLog.notificationId = ? AND ";
    private static final String _FINDER_COLUMN_NOTIFICATIONID_COMPANYID_2 = "notificationLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching notification logs
     */
    @Override
    public List<NotificationLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    @Override
    public List<NotificationLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    @Override
    public List<NotificationLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    @Override
    public List<NotificationLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<NotificationLog> orderByComparator,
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
        List<NotificationLog> list = null;
        if (useFinderCache)
        {
            list = (List<NotificationLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (NotificationLog notificationLog : list)
                {
                    if (companyId != notificationLog.getCompanyId())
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
            sb.append(_SQL_SELECT_NOTIFICATIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(NotificationLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<NotificationLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    @Override
    public NotificationLog findByCompanyId_First(long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (notificationLog != null)
        {
            return notificationLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchNotificationLogException(sb.toString());
    }


    /**
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    @Override
    public NotificationLog fetchByCompanyId_First(long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        List<NotificationLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    @Override
    public NotificationLog findByCompanyId_Last(long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (notificationLog != null)
        {
            return notificationLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchNotificationLogException(sb.toString());
    }


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    @Override
    public NotificationLog fetchByCompanyId_Last(long companyId, OrderByComparator<NotificationLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<NotificationLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog[] findByCompanyId_PrevAndNext(long notificationLogId, long companyId, OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = findByPrimaryKey(notificationLogId);
        Session session = null;
        try
        {
            session = openSession();
            NotificationLog[] array = new NotificationLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, notificationLog, companyId, orderByComparator, true);
            array[1] = notificationLog;
            array[2] = getByCompanyId_PrevAndNext(session, notificationLog, companyId, orderByComparator, false);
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


    protected NotificationLog getByCompanyId_PrevAndNext(Session session, NotificationLog notificationLog, long companyId,
            OrderByComparator<NotificationLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_NOTIFICATIONLOG_WHERE);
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
            sb.append(NotificationLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(notificationLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<NotificationLog> list = query.list();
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
     * Removes all the notification logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (NotificationLog notificationLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(notificationLog);
        }
    }


    /**
     * Returns the number of notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching notification logs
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
            sb.append(_SQL_COUNT_NOTIFICATIONLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "notificationLog.companyId = ?";


    public NotificationLogPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("contents", "Contents");
        dbColumnNames.put("eventName", "EventName");
        dbColumnNames.put("eventTypeIndex", "EventTypeIndex");
        dbColumnNames.put("timeToLive", "TimeToLive");
        dbColumnNames.put("sync", "Sync");
        dbColumnNames.put("serializedObj", "SerializedObj");
        setDBColumnNames(dbColumnNames);
        setModelClass(NotificationLog.class);
        setModelImplClass(NotificationLogImpl.class);
        setModelPKClass(long.class);
        setTable(NotificationLogTable.INSTANCE);
    }


    /**
     * Caches the notification log in the entity cache if it is enabled.
     *
     * @param notificationLog the notification log
     */
    @Override
    public void cacheResult(NotificationLog notificationLog)
    {
        dummyEntityCache.putResult(NotificationLogImpl.class, notificationLog.getPrimaryKey(), notificationLog);
    }


    /**
     * Caches the notification logs in the entity cache if it is enabled.
     *
     * @param notificationLogs the notification logs
     */
    @Override
    public void cacheResult(List<NotificationLog> notificationLogs)
    {
        for (NotificationLog notificationLog : notificationLogs)
        {
            if (dummyEntityCache.getResult(NotificationLogImpl.class, notificationLog.getPrimaryKey()) == null)
            {
                cacheResult(notificationLog);
            }
        }
    }


    /**
     * Clears the cache for all notification logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(NotificationLogImpl.class);
        dummyFinderCache.clearCache(NotificationLogImpl.class);
    }


    /**
     * Clears the cache for the notification log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(NotificationLog notificationLog)
    {
        dummyEntityCache.removeResult(NotificationLogImpl.class, notificationLog);
    }


    @Override
    public void clearCache(List<NotificationLog> notificationLogs)
    {
        for (NotificationLog notificationLog : notificationLogs)
        {
            dummyEntityCache.removeResult(NotificationLogImpl.class, notificationLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(NotificationLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(NotificationLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new notification log with the primary key. Does not add the notification
     * log to the database.
     *
     * @param notificationLogId the primary key for the new notification log
     * @return the new notification log
     */
    @Override
    public NotificationLog create(long notificationLogId)
    {
        NotificationLog notificationLog = new NotificationLogImpl();
        notificationLog.setNew(true);
        notificationLog.setPrimaryKey(notificationLogId);
        notificationLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return notificationLog;
    }


    /**
     * Removes the notification log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log that was removed
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog remove(long notificationLogId) throws NoSuchNotificationLogException
    {
        return remove((Serializable) notificationLogId);
    }


    /**
     * Removes the notification log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the notification log
     * @return the notification log that was removed
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog remove(Serializable primaryKey) throws NoSuchNotificationLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            NotificationLog notificationLog = (NotificationLog) session.get(NotificationLogImpl.class, primaryKey);
            if (notificationLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchNotificationLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(notificationLog);
        }
        catch (NoSuchNotificationLogException noSuchEntityException)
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
    protected NotificationLog removeImpl(NotificationLog notificationLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(notificationLog))
            {
                notificationLog = (NotificationLog) session.get(NotificationLogImpl.class, notificationLog.getPrimaryKeyObj());
            }
            if (notificationLog != null)
            {
                session.delete(notificationLog);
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
        if (notificationLog != null)
        {
            clearCache(notificationLog);
        }
        return notificationLog;
    }


    @Override
    public NotificationLog updateImpl(NotificationLog notificationLog)
    {
        boolean isNew = notificationLog.isNew();
        if (!(notificationLog instanceof NotificationLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(notificationLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(notificationLog);
                throw new IllegalArgumentException("Implement ModelWrapper in notificationLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom NotificationLog implementation " + notificationLog.getClass());
        }
        NotificationLogModelImpl notificationLogModelImpl = (NotificationLogModelImpl) notificationLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(notificationLog);
            }
            else
            {
                notificationLog = (NotificationLog) session.merge(notificationLog);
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
        dummyEntityCache.putResult(NotificationLogImpl.class, notificationLogModelImpl, false, true);
        if (isNew)
        {
            notificationLog.setNew(false);
        }
        notificationLog.resetOriginalValues();
        return notificationLog;
    }


    /**
     * Returns the notification log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the notification log
     * @return the notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog findByPrimaryKey(Serializable primaryKey) throws NoSuchNotificationLogException
    {
        NotificationLog notificationLog = fetchByPrimaryKey(primaryKey);
        if (notificationLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchNotificationLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return notificationLog;
    }


    /**
     * Returns the notification log with the primary key or throws a
     * <code>NoSuchNotificationLogException</code> if it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    @Override
    public NotificationLog findByPrimaryKey(long notificationLogId) throws NoSuchNotificationLogException
    {
        return findByPrimaryKey((Serializable) notificationLogId);
    }


    /**
     * Returns the notification log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log, or <code>null</code> if a notification log with the
     *         primary key could not be found
     */
    @Override
    public NotificationLog fetchByPrimaryKey(long notificationLogId)
    {
        return fetchByPrimaryKey((Serializable) notificationLogId);
    }


    /**
     * Returns all the notification logs.
     *
     * @return the notification logs
     */
    @Override
    public List<NotificationLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of notification logs
     */
    @Override
    public List<NotificationLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification logs
     */
    @Override
    public List<NotificationLog> findAll(int start, int end, OrderByComparator<NotificationLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification logs
     */
    @Override
    public List<NotificationLog> findAll(int start, int end, OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache)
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
        List<NotificationLog> list = null;
        if (useFinderCache)
        {
            list = (List<NotificationLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_NOTIFICATIONLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_NOTIFICATIONLOG;
                sql = sql.concat(NotificationLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<NotificationLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the notification logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (NotificationLog notificationLog : findAll())
        {
            remove(notificationLog);
        }
    }


    /**
     * Returns the number of notification logs.
     *
     * @return the number of notification logs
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
                Query query = session.createQuery(_SQL_COUNT_NOTIFICATIONLOG);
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
        return "notificationLogId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_NOTIFICATIONLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return NotificationLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the notification log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new NotificationLogModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBynotificationId = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBynotificationId", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"notificationId", "companyId"}, true);
        _finderPathWithoutPaginationFindBynotificationId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBynotificationId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"notificationId", "companyId"}, true);
        _finderPathCountBynotificationId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBynotificationId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"notificationId", "companyId"}, false);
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
        dummyEntityCache.removeCache(NotificationLogImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_NOTIFICATIONLOG = "SELECT notificationLog FROM NotificationLog notificationLog";
    private static final String _SQL_SELECT_NOTIFICATIONLOG_WHERE = "SELECT notificationLog FROM NotificationLog notificationLog WHERE ";
    private static final String _SQL_COUNT_NOTIFICATIONLOG = "SELECT COUNT(notificationLog) FROM NotificationLog notificationLog";
    private static final String _SQL_COUNT_NOTIFICATIONLOG_WHERE = "SELECT COUNT(notificationLog) FROM NotificationLog notificationLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "notificationLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No NotificationLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No NotificationLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(NotificationLogPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"contents", "eventName", "eventTypeIndex", "timeToLive", "sync", "serializedObj"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class NotificationLogModelArgumentsResolver implements ArgumentsResolver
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
            NotificationLogModelImpl notificationLogModelImpl = (NotificationLogModelImpl) baseModel;
            long columnBitmask = notificationLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(notificationLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= notificationLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(notificationLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return NotificationLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return NotificationLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(NotificationLogModelImpl notificationLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = notificationLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = notificationLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}