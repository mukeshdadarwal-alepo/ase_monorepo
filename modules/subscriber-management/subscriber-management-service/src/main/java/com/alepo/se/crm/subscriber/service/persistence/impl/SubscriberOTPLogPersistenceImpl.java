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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLogTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberOTPLogPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the subscriber otp log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberOTPLogPersistence.class, BasePersistence.class})
public class SubscriberOTPLogPersistenceImpl extends BasePersistenceImpl<SubscriberOTPLog> implements SubscriberOTPLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberOTPLogUtil</code> to access the subscriber otp log persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberOTPLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByEmailOrMobile;
    private FinderPath _finderPathCountByEmailOrMobile;


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSubscriberOTPLogException</code> if it could not be found.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    @Override
    public SubscriberOTPLog findByEmailOrMobile(String emailOrMobile, long companyId) throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = fetchByEmailOrMobile(emailOrMobile, companyId);
        if (subscriberOTPLog == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("emailOrMobile=");
            sb.append(emailOrMobile);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberOTPLogException(sb.toString());
        }
        return subscriberOTPLog;
    }


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    @Override
    public SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId)
    {
        return fetchByEmailOrMobile(emailOrMobile, companyId, true);
    }


    /**
     * Returns the subscriber otp log where emailOrMobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    @Override
    public SubscriberOTPLog fetchByEmailOrMobile(String emailOrMobile, long companyId, boolean useFinderCache)
    {
        emailOrMobile = Objects.toString(emailOrMobile, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{emailOrMobile, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByEmailOrMobile, finderArgs);
        }
        if (result instanceof SubscriberOTPLog)
        {
            SubscriberOTPLog subscriberOTPLog = (SubscriberOTPLog) result;
            if (!Objects.equals(emailOrMobile, subscriberOTPLog.getEmailOrMobile()) || (companyId != subscriberOTPLog.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBEROTPLOG_WHERE);
            boolean bindEmailOrMobile = false;
            if (emailOrMobile.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_3);
            }
            else
            {
                bindEmailOrMobile = true;
                sb.append(_FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_2);
            }
            sb.append(_FINDER_COLUMN_EMAILORMOBILE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEmailOrMobile)
                {
                    queryPos.add(emailOrMobile);
                }
                queryPos.add(companyId);
                List<SubscriberOTPLog> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByEmailOrMobile, finderArgs, list);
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
                                finderArgs = new Object[]{emailOrMobile, companyId};
                            }
                            _log.warn("SubscriberOTPLogPersistenceImpl.fetchByEmailOrMobile(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberOTPLog subscriberOTPLog = list.get(0);
                    result = subscriberOTPLog;
                    cacheResult(subscriberOTPLog);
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
            return (SubscriberOTPLog) result;
        }
    }


    /**
     * Removes the subscriber otp log where emailOrMobile = &#63; and companyId = &#63;
     * from the database.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the subscriber otp log that was removed
     */
    @Override
    public SubscriberOTPLog removeByEmailOrMobile(String emailOrMobile, long companyId) throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = findByEmailOrMobile(emailOrMobile, companyId);
        return remove(subscriberOTPLog);
    }


    /**
     * Returns the number of subscriber otp logs where emailOrMobile = &#63; and companyId
     * = &#63;.
     *
     * @param emailOrMobile the email or mobile
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
     */
    @Override
    public int countByEmailOrMobile(String emailOrMobile, long companyId)
    {
        emailOrMobile = Objects.toString(emailOrMobile, "");
        FinderPath finderPath = _finderPathCountByEmailOrMobile;
        Object[] finderArgs = new Object[]{emailOrMobile, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBEROTPLOG_WHERE);
            boolean bindEmailOrMobile = false;
            if (emailOrMobile.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_3);
            }
            else
            {
                bindEmailOrMobile = true;
                sb.append(_FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_2);
            }
            sb.append(_FINDER_COLUMN_EMAILORMOBILE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEmailOrMobile)
                {
                    queryPos.add(emailOrMobile);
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

    private static final String _FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_2 = "subscriberOTPLog.emailOrMobile = ? AND ";
    private static final String _FINDER_COLUMN_EMAILORMOBILE_EMAILORMOBILE_3 = "(subscriberOTPLog.emailOrMobile IS NULL OR subscriberOTPLog.emailOrMobile = '') AND ";
    private static final String _FINDER_COLUMN_EMAILORMOBILE_COMPANYID_2 = "subscriberOTPLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of matching subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator,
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
        List<SubscriberOTPLog> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberOTPLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberOTPLog subscriberOTPLog : list)
                {
                    if (companyId != subscriberOTPLog.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBEROTPLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberOTPLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberOTPLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    @Override
    public SubscriberOTPLog findByCompanyId_First(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberOTPLog != null)
        {
            return subscriberOTPLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberOTPLogException(sb.toString());
    }


    /**
     * Returns the first subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    @Override
    public SubscriberOTPLog fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        List<SubscriberOTPLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a matching subscriber otp log could not
     *             be found
     */
    @Override
    public SubscriberOTPLog findByCompanyId_Last(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberOTPLog != null)
        {
            return subscriberOTPLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberOTPLogException(sb.toString());
    }


    /**
     * Returns the last subscriber otp log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber otp log, or <code>null</code> if a matching
     *         subscriber otp log could not be found
     */
    @Override
    public SubscriberOTPLog fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberOTPLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber otp logs before and after the current subscriber otp log in
     * the ordered set where companyId = &#63;.
     *
     * @param logIndex the primary key of the current subscriber otp log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    @Override
    public SubscriberOTPLog[] findByCompanyId_PrevAndNext(long logIndex, long companyId, OrderByComparator<SubscriberOTPLog> orderByComparator)
            throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = findByPrimaryKey(logIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberOTPLog[] array = new SubscriberOTPLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberOTPLog, companyId, orderByComparator, true);
            array[1] = subscriberOTPLog;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberOTPLog, companyId, orderByComparator, false);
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


    protected SubscriberOTPLog getByCompanyId_PrevAndNext(Session session, SubscriberOTPLog subscriberOTPLog, long companyId,
            OrderByComparator<SubscriberOTPLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBEROTPLOG_WHERE);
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
            sb.append(SubscriberOTPLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberOTPLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberOTPLog> list = query.list();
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
     * Removes all the subscriber otp logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberOTPLog subscriberOTPLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberOTPLog);
        }
    }


    /**
     * Returns the number of subscriber otp logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber otp logs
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
            sb.append(_SQL_COUNT_SUBSCRIBEROTPLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberOTPLog.companyId = ?";


    public SubscriberOTPLogPersistenceImpl()
    {
        setModelClass(SubscriberOTPLog.class);
        setModelImplClass(SubscriberOTPLogImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberOTPLogTable.INSTANCE);
    }


    /**
     * Caches the subscriber otp log in the entity cache if it is enabled.
     *
     * @param subscriberOTPLog the subscriber otp log
     */
    @Override
    public void cacheResult(SubscriberOTPLog subscriberOTPLog)
    {
        dummyEntityCache.putResult(SubscriberOTPLogImpl.class, subscriberOTPLog.getPrimaryKey(), subscriberOTPLog);
        dummyFinderCache.putResult(_finderPathFetchByEmailOrMobile,
                new Object[]{subscriberOTPLog.getEmailOrMobile(), subscriberOTPLog.getCompanyId()}, subscriberOTPLog);
    }


    /**
     * Caches the subscriber otp logs in the entity cache if it is enabled.
     *
     * @param subscriberOTPLogs the subscriber otp logs
     */
    @Override
    public void cacheResult(List<SubscriberOTPLog> subscriberOTPLogs)
    {
        for (SubscriberOTPLog subscriberOTPLog : subscriberOTPLogs)
        {
            if (dummyEntityCache.getResult(SubscriberOTPLogImpl.class, subscriberOTPLog.getPrimaryKey()) == null)
            {
                cacheResult(subscriberOTPLog);
            }
        }
    }


    /**
     * Clears the cache for all subscriber otp logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberOTPLogImpl.class);
        dummyFinderCache.clearCache(SubscriberOTPLogImpl.class);
    }


    /**
     * Clears the cache for the subscriber otp log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberOTPLog subscriberOTPLog)
    {
        dummyEntityCache.removeResult(SubscriberOTPLogImpl.class, subscriberOTPLog);
    }


    @Override
    public void clearCache(List<SubscriberOTPLog> subscriberOTPLogs)
    {
        for (SubscriberOTPLog subscriberOTPLog : subscriberOTPLogs)
        {
            dummyEntityCache.removeResult(SubscriberOTPLogImpl.class, subscriberOTPLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberOTPLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberOTPLogImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberOTPLogModelImpl subscriberOTPLogModelImpl)
    {
        Object[] args = new Object[]{subscriberOTPLogModelImpl.getEmailOrMobile(), subscriberOTPLogModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByEmailOrMobile, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByEmailOrMobile, args, subscriberOTPLogModelImpl);
    }


    /**
     * Creates a new subscriber otp log with the primary key. Does not add the subscriber
     * otp log to the database.
     *
     * @param logIndex the primary key for the new subscriber otp log
     * @return the new subscriber otp log
     */
    @Override
    public SubscriberOTPLog create(long logIndex)
    {
        SubscriberOTPLog subscriberOTPLog = new SubscriberOTPLogImpl();
        subscriberOTPLog.setNew(true);
        subscriberOTPLog.setPrimaryKey(logIndex);
        subscriberOTPLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberOTPLog;
    }


    /**
     * Removes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    @Override
    public SubscriberOTPLog remove(long logIndex) throws NoSuchSubscriberOTPLogException
    {
        return remove((Serializable) logIndex);
    }


    /**
     * Removes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    @Override
    public SubscriberOTPLog remove(Serializable primaryKey) throws NoSuchSubscriberOTPLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberOTPLog subscriberOTPLog = (SubscriberOTPLog) session.get(SubscriberOTPLogImpl.class, primaryKey);
            if (subscriberOTPLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberOTPLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberOTPLog);
        }
        catch (NoSuchSubscriberOTPLogException noSuchEntityException)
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
    protected SubscriberOTPLog removeImpl(SubscriberOTPLog subscriberOTPLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberOTPLog))
            {
                subscriberOTPLog = (SubscriberOTPLog) session.get(SubscriberOTPLogImpl.class, subscriberOTPLog.getPrimaryKeyObj());
            }
            if (subscriberOTPLog != null)
            {
                session.delete(subscriberOTPLog);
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
        if (subscriberOTPLog != null)
        {
            clearCache(subscriberOTPLog);
        }
        return subscriberOTPLog;
    }


    @Override
    public SubscriberOTPLog updateImpl(SubscriberOTPLog subscriberOTPLog)
    {
        boolean isNew = subscriberOTPLog.isNew();
        if (!(subscriberOTPLog instanceof SubscriberOTPLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberOTPLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberOTPLog);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberOTPLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubscriberOTPLog implementation " + subscriberOTPLog.getClass());
        }
        SubscriberOTPLogModelImpl subscriberOTPLogModelImpl = (SubscriberOTPLogModelImpl) subscriberOTPLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberOTPLog);
            }
            else
            {
                subscriberOTPLog = (SubscriberOTPLog) session.merge(subscriberOTPLog);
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
        dummyEntityCache.putResult(SubscriberOTPLogImpl.class, subscriberOTPLogModelImpl, false, true);
        cacheUniqueFindersCache(subscriberOTPLogModelImpl);
        if (isNew)
        {
            subscriberOTPLog.setNew(false);
        }
        subscriberOTPLog.resetOriginalValues();
        return subscriberOTPLog;
    }


    /**
     * Returns the subscriber otp log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    @Override
    public SubscriberOTPLog findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberOTPLogException
    {
        SubscriberOTPLog subscriberOTPLog = fetchByPrimaryKey(primaryKey);
        if (subscriberOTPLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberOTPLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberOTPLog;
    }


    /**
     * Returns the subscriber otp log with the primary key or throws a
     * <code>NoSuchSubscriberOTPLogException</code> if it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws NoSuchSubscriberOTPLogException if a subscriber otp log with the primary
     *             key could not be found
     */
    @Override
    public SubscriberOTPLog findByPrimaryKey(long logIndex) throws NoSuchSubscriberOTPLogException
    {
        return findByPrimaryKey((Serializable) logIndex);
    }


    /**
     * Returns the subscriber otp log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log, or <code>null</code> if a subscriber otp log with
     *         the primary key could not be found
     */
    @Override
    public SubscriberOTPLog fetchByPrimaryKey(long logIndex)
    {
        return fetchByPrimaryKey((Serializable) logIndex);
    }


    /**
     * Returns all the subscriber otp logs.
     *
     * @return the subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findAll(int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber otp logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber otp logs
     */
    @Override
    public List<SubscriberOTPLog> findAll(int start, int end, OrderByComparator<SubscriberOTPLog> orderByComparator, boolean useFinderCache)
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
        List<SubscriberOTPLog> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberOTPLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBEROTPLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBEROTPLOG;
                sql = sql.concat(SubscriberOTPLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberOTPLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber otp logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberOTPLog subscriberOTPLog : findAll())
        {
            remove(subscriberOTPLog);
        }
    }


    /**
     * Returns the number of subscriber otp logs.
     *
     * @return the number of subscriber otp logs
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBEROTPLOG);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "logIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBEROTPLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberOTPLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber otp log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubscriberOTPLogModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByEmailOrMobile = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByEmailOrMobile",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"emailOrMobile", "companyId"}, true);
        _finderPathCountByEmailOrMobile = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEmailOrMobile",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"emailOrMobile", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberOTPLogImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIBEROTPLOG = "SELECT subscriberOTPLog FROM SubscriberOTPLog subscriberOTPLog";
    private static final String _SQL_SELECT_SUBSCRIBEROTPLOG_WHERE = "SELECT subscriberOTPLog FROM SubscriberOTPLog subscriberOTPLog WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBEROTPLOG = "SELECT COUNT(subscriberOTPLog) FROM SubscriberOTPLog subscriberOTPLog";
    private static final String _SQL_COUNT_SUBSCRIBEROTPLOG_WHERE = "SELECT COUNT(subscriberOTPLog) FROM SubscriberOTPLog subscriberOTPLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberOTPLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberOTPLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberOTPLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberOTPLogPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberOTPLogModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberOTPLogModelImpl subscriberOTPLogModelImpl = (SubscriberOTPLogModelImpl) baseModel;
            long columnBitmask = subscriberOTPLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriberOTPLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriberOTPLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriberOTPLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberOTPLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberOTPLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberOTPLogModelImpl subscriberOTPLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberOTPLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberOTPLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}