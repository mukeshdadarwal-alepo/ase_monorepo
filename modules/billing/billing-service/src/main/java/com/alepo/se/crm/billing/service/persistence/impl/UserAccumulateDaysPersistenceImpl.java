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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.model.UserAccumulateDays;
import com.alepo.se.crm.billing.model.UserAccumulateDaysTable;
import com.alepo.se.crm.billing.model.impl.UserAccumulateDaysImpl;
import com.alepo.se.crm.billing.model.impl.UserAccumulateDaysModelImpl;
import com.alepo.se.crm.billing.service.persistence.UserAccumulateDaysPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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

import java.sql.Timestamp;

import java.util.Collections;
import java.util.Date;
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
 * The persistence implementation for the user accumulate days service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {UserAccumulateDaysPersistence.class, BasePersistence.class})
public class UserAccumulateDaysPersistenceImpl extends BasePersistenceImpl<UserAccumulateDays> implements UserAccumulateDaysPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>UserAccumulateDaysUtil</code> to access the user accumulate days persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = UserAccumulateDaysImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByUserAccumulateDays;
    private FinderPath _finderPathCountByUserAccumulateDays;


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or throws a <code>NoSuchUserAccumulateDaysException</code> if
     * it could not be found.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    @Override
    public UserAccumulateDays findByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId) throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = fetchByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
        if (userAccumulateDays == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("userIndex=");
            sb.append(userIndex);
            sb.append(", adjustedOnDate=");
            sb.append(adjustedOnDate);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchUserAccumulateDaysException(sb.toString());
        }
        return userAccumulateDays;
    }


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    @Override
    public UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
    {
        return fetchByUserAccumulateDays(userIndex, adjustedOnDate, companyId, true);
    }


    /**
     * Returns the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching user accumulate days, or <code>null</code> if a matching user
     *         accumulate days could not be found
     */
    @Override
    public UserAccumulateDays fetchByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{userIndex, _getTime(adjustedOnDate), companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByUserAccumulateDays, finderArgs);
        }
        if (result instanceof UserAccumulateDays)
        {
            UserAccumulateDays userAccumulateDays = (UserAccumulateDays) result;
            if ((userIndex != userAccumulateDays.getUserIndex()) || !Objects.equals(adjustedOnDate, userAccumulateDays.getAdjustedOnDate())
                    || (companyId != userAccumulateDays.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_USERACCUMULATEDAYS_WHERE);
            sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_USERINDEX_2);
            boolean bindAdjustedOnDate = false;
            if (adjustedOnDate == null)
            {
                sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_1);
            }
            else
            {
                bindAdjustedOnDate = true;
                sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_2);
            }
            sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindAdjustedOnDate)
                {
                    queryPos.add(new Timestamp(adjustedOnDate.getTime()));
                }
                queryPos.add(companyId);
                List<UserAccumulateDays> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByUserAccumulateDays, finderArgs, list);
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
                                finderArgs = new Object[]{userIndex, _getTime(adjustedOnDate), companyId};
                            }
                            _log.warn("UserAccumulateDaysPersistenceImpl.fetchByUserAccumulateDays(long, Date, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    UserAccumulateDays userAccumulateDays = list.get(0);
                    result = userAccumulateDays;
                    cacheResult(userAccumulateDays);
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
            return (UserAccumulateDays) result;
        }
    }


    /**
     * Removes the user accumulate days where userIndex = &#63; and adjustedOnDate = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the user accumulate days that was removed
     */
    @Override
    public UserAccumulateDays removeByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId) throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = findByUserAccumulateDays(userIndex, adjustedOnDate, companyId);
        return remove(userAccumulateDays);
    }


    /**
     * Returns the number of user accumulate dayses where userIndex = &#63; and
     * adjustedOnDate = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param adjustedOnDate the adjusted on date
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
     */
    @Override
    public int countByUserAccumulateDays(long userIndex, Date adjustedOnDate, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserAccumulateDays;
        Object[] finderArgs = new Object[]{userIndex, _getTime(adjustedOnDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_USERACCUMULATEDAYS_WHERE);
            sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_USERINDEX_2);
            boolean bindAdjustedOnDate = false;
            if (adjustedOnDate == null)
            {
                sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_1);
            }
            else
            {
                bindAdjustedOnDate = true;
                sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_2);
            }
            sb.append(_FINDER_COLUMN_USERACCUMULATEDAYS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindAdjustedOnDate)
                {
                    queryPos.add(new Timestamp(adjustedOnDate.getTime()));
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

    private static final String _FINDER_COLUMN_USERACCUMULATEDAYS_USERINDEX_2 = "userAccumulateDays.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_1 = "userAccumulateDays.adjustedOnDate IS NULL AND ";
    private static final String _FINDER_COLUMN_USERACCUMULATEDAYS_ADJUSTEDONDATE_2 = "userAccumulateDays.adjustedOnDate = ? AND ";
    private static final String _FINDER_COLUMN_USERACCUMULATEDAYS_COMPANYID_2 = "userAccumulateDays.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of matching user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator,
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
        List<UserAccumulateDays> list = null;
        if (useFinderCache)
        {
            list = (List<UserAccumulateDays>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (UserAccumulateDays userAccumulateDays : list)
                {
                    if (companyId != userAccumulateDays.getCompanyId())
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
            sb.append(_SQL_SELECT_USERACCUMULATEDAYS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(UserAccumulateDaysModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<UserAccumulateDays>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    @Override
    public UserAccumulateDays findByCompanyId_First(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
            throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = fetchByCompanyId_First(companyId, orderByComparator);
        if (userAccumulateDays != null)
        {
            return userAccumulateDays;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserAccumulateDaysException(sb.toString());
    }


    /**
     * Returns the first user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    @Override
    public UserAccumulateDays fetchByCompanyId_First(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        List<UserAccumulateDays> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a matching user accumulate days could
     *             not be found
     */
    @Override
    public UserAccumulateDays findByCompanyId_Last(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
            throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = fetchByCompanyId_Last(companyId, orderByComparator);
        if (userAccumulateDays != null)
        {
            return userAccumulateDays;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserAccumulateDaysException(sb.toString());
    }


    /**
     * Returns the last user accumulate days in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user accumulate days, or <code>null</code> if a matching
     *         user accumulate days could not be found
     */
    @Override
    public UserAccumulateDays fetchByCompanyId_Last(long companyId, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<UserAccumulateDays> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the user accumulate dayses before and after the current user accumulate
     * days in the ordered set where companyId = &#63;.
     *
     * @param accumulateDaysIndex the primary key of the current user accumulate days
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    @Override
    public UserAccumulateDays[] findByCompanyId_PrevAndNext(long accumulateDaysIndex, long companyId,
            OrderByComparator<UserAccumulateDays> orderByComparator) throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = findByPrimaryKey(accumulateDaysIndex);
        Session session = null;
        try
        {
            session = openSession();
            UserAccumulateDays[] array = new UserAccumulateDaysImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, userAccumulateDays, companyId, orderByComparator, true);
            array[1] = userAccumulateDays;
            array[2] = getByCompanyId_PrevAndNext(session, userAccumulateDays, companyId, orderByComparator, false);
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


    protected UserAccumulateDays getByCompanyId_PrevAndNext(Session session, UserAccumulateDays userAccumulateDays, long companyId,
            OrderByComparator<UserAccumulateDays> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_USERACCUMULATEDAYS_WHERE);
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
            sb.append(UserAccumulateDaysModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(userAccumulateDays))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<UserAccumulateDays> list = query.list();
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
     * Removes all the user accumulate dayses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (UserAccumulateDays userAccumulateDays : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(userAccumulateDays);
        }
    }


    /**
     * Returns the number of user accumulate dayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user accumulate dayses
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
            sb.append(_SQL_COUNT_USERACCUMULATEDAYS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "userAccumulateDays.companyId = ?";


    public UserAccumulateDaysPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("accumulateDaysIndex", "AccumulateDaysIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("adjustedOnDate", "AdjustedOnDate");
        dbColumnNames.put("days", "Days");
        dbColumnNames.put("months", "Months");
        dbColumnNames.put("minutes", "Minutes");
        dbColumnNames.put("transactionType", "TransactionType");
        dbColumnNames.put("comments", "Comments");
        dbColumnNames.put("adminUser", "AdminUser");
        dbColumnNames.put("operationEventIndex", "OperationEventIndex");
        dbColumnNames.put("bankName", "BankName");
        dbColumnNames.put("bankCategory", "BankCategory");
        dbColumnNames.put("serviceIndices", "ServiceIndices");
        dbColumnNames.put("serviceIdentifier", "ServiceIdentifier");
        setDBColumnNames(dbColumnNames);
        setModelClass(UserAccumulateDays.class);
        setModelImplClass(UserAccumulateDaysImpl.class);
        setModelPKClass(long.class);
        setTable(UserAccumulateDaysTable.INSTANCE);
    }


    /**
     * Caches the user accumulate days in the entity cache if it is enabled.
     *
     * @param userAccumulateDays the user accumulate days
     */
    @Override
    public void cacheResult(UserAccumulateDays userAccumulateDays)
    {
        dummyEntityCache.putResult(UserAccumulateDaysImpl.class, userAccumulateDays.getPrimaryKey(), userAccumulateDays);
        dummyFinderCache.putResult(_finderPathFetchByUserAccumulateDays,
                new Object[]{userAccumulateDays.getUserIndex(), userAccumulateDays.getAdjustedOnDate(), userAccumulateDays.getCompanyId()},
                userAccumulateDays);
    }


    /**
     * Caches the user accumulate dayses in the entity cache if it is enabled.
     *
     * @param userAccumulateDayses the user accumulate dayses
     */
    @Override
    public void cacheResult(List<UserAccumulateDays> userAccumulateDayses)
    {
        for (UserAccumulateDays userAccumulateDays : userAccumulateDayses)
        {
            if (dummyEntityCache.getResult(UserAccumulateDaysImpl.class, userAccumulateDays.getPrimaryKey()) == null)
            {
                cacheResult(userAccumulateDays);
            }
        }
    }


    /**
     * Clears the cache for all user accumulate dayses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(UserAccumulateDaysImpl.class);
        dummyFinderCache.clearCache(UserAccumulateDaysImpl.class);
    }


    /**
     * Clears the cache for the user accumulate days.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(UserAccumulateDays userAccumulateDays)
    {
        dummyEntityCache.removeResult(UserAccumulateDaysImpl.class, userAccumulateDays);
    }


    @Override
    public void clearCache(List<UserAccumulateDays> userAccumulateDayses)
    {
        for (UserAccumulateDays userAccumulateDays : userAccumulateDayses)
        {
            dummyEntityCache.removeResult(UserAccumulateDaysImpl.class, userAccumulateDays);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(UserAccumulateDaysImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(UserAccumulateDaysImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(UserAccumulateDaysModelImpl userAccumulateDaysModelImpl)
    {
        Object[] args = new Object[]{userAccumulateDaysModelImpl.getUserIndex(), _getTime(userAccumulateDaysModelImpl.getAdjustedOnDate()),
                userAccumulateDaysModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByUserAccumulateDays, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByUserAccumulateDays, args, userAccumulateDaysModelImpl);
    }


    /**
     * Creates a new user accumulate days with the primary key. Does not add the user
     * accumulate days to the database.
     *
     * @param accumulateDaysIndex the primary key for the new user accumulate days
     * @return the new user accumulate days
     */
    @Override
    public UserAccumulateDays create(long accumulateDaysIndex)
    {
        UserAccumulateDays userAccumulateDays = new UserAccumulateDaysImpl();
        userAccumulateDays.setNew(true);
        userAccumulateDays.setPrimaryKey(accumulateDaysIndex);
        userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userAccumulateDays;
    }


    /**
     * Removes the user accumulate days with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days that was removed
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    @Override
    public UserAccumulateDays remove(long accumulateDaysIndex) throws NoSuchUserAccumulateDaysException
    {
        return remove((Serializable) accumulateDaysIndex);
    }


    /**
     * Removes the user accumulate days with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the user accumulate days
     * @return the user accumulate days that was removed
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    @Override
    public UserAccumulateDays remove(Serializable primaryKey) throws NoSuchUserAccumulateDaysException
    {
        Session session = null;
        try
        {
            session = openSession();
            UserAccumulateDays userAccumulateDays = (UserAccumulateDays) session.get(UserAccumulateDaysImpl.class, primaryKey);
            if (userAccumulateDays == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchUserAccumulateDaysException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(userAccumulateDays);
        }
        catch (NoSuchUserAccumulateDaysException noSuchEntityException)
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
    protected UserAccumulateDays removeImpl(UserAccumulateDays userAccumulateDays)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(userAccumulateDays))
            {
                userAccumulateDays = (UserAccumulateDays) session.get(UserAccumulateDaysImpl.class, userAccumulateDays.getPrimaryKeyObj());
            }
            if (userAccumulateDays != null)
            {
                session.delete(userAccumulateDays);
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
        if (userAccumulateDays != null)
        {
            clearCache(userAccumulateDays);
        }
        return userAccumulateDays;
    }


    @Override
    public UserAccumulateDays updateImpl(UserAccumulateDays userAccumulateDays)
    {
        boolean isNew = userAccumulateDays.isNew();
        if (!(userAccumulateDays instanceof UserAccumulateDaysModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(userAccumulateDays.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(userAccumulateDays);
                throw new IllegalArgumentException("Implement ModelWrapper in userAccumulateDays proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom UserAccumulateDays implementation " + userAccumulateDays.getClass());
        }
        UserAccumulateDaysModelImpl userAccumulateDaysModelImpl = (UserAccumulateDaysModelImpl) userAccumulateDays;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(userAccumulateDays);
            }
            else
            {
                userAccumulateDays = (UserAccumulateDays) session.merge(userAccumulateDays);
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
        dummyEntityCache.putResult(UserAccumulateDaysImpl.class, userAccumulateDaysModelImpl, false, true);
        cacheUniqueFindersCache(userAccumulateDaysModelImpl);
        if (isNew)
        {
            userAccumulateDays.setNew(false);
        }
        userAccumulateDays.resetOriginalValues();
        return userAccumulateDays;
    }


    /**
     * Returns the user accumulate days with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    @Override
    public UserAccumulateDays findByPrimaryKey(Serializable primaryKey) throws NoSuchUserAccumulateDaysException
    {
        UserAccumulateDays userAccumulateDays = fetchByPrimaryKey(primaryKey);
        if (userAccumulateDays == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchUserAccumulateDaysException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return userAccumulateDays;
    }


    /**
     * Returns the user accumulate days with the primary key or throws a
     * <code>NoSuchUserAccumulateDaysException</code> if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws NoSuchUserAccumulateDaysException if a user accumulate days with the
     *             primary key could not be found
     */
    @Override
    public UserAccumulateDays findByPrimaryKey(long accumulateDaysIndex) throws NoSuchUserAccumulateDaysException
    {
        return findByPrimaryKey((Serializable) accumulateDaysIndex);
    }


    /**
     * Returns the user accumulate days with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days, or <code>null</code> if a user accumulate days
     *         with the primary key could not be found
     */
    @Override
    public UserAccumulateDays fetchByPrimaryKey(long accumulateDaysIndex)
    {
        return fetchByPrimaryKey((Serializable) accumulateDaysIndex);
    }


    /**
     * Returns all the user accumulate dayses.
     *
     * @return the user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findAll(int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user accumulate dayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user accumulate dayses
     */
    @Override
    public List<UserAccumulateDays> findAll(int start, int end, OrderByComparator<UserAccumulateDays> orderByComparator, boolean useFinderCache)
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
        List<UserAccumulateDays> list = null;
        if (useFinderCache)
        {
            list = (List<UserAccumulateDays>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_USERACCUMULATEDAYS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_USERACCUMULATEDAYS;
                sql = sql.concat(UserAccumulateDaysModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<UserAccumulateDays>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the user accumulate dayses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (UserAccumulateDays userAccumulateDays : findAll())
        {
            remove(userAccumulateDays);
        }
    }


    /**
     * Returns the number of user accumulate dayses.
     *
     * @return the number of user accumulate dayses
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
                Query query = session.createQuery(_SQL_COUNT_USERACCUMULATEDAYS);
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
        return "AccumulateDaysIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_USERACCUMULATEDAYS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return UserAccumulateDaysModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the user accumulate days persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new UserAccumulateDaysModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByUserAccumulateDays = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByUserAccumulateDays",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "AdjustedOnDate", "companyId"}, true);
        _finderPathCountByUserAccumulateDays = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserAccumulateDays",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "AdjustedOnDate", "companyId"}, false);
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
        dummyEntityCache.removeCache(UserAccumulateDaysImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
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

    private static final String _SQL_SELECT_USERACCUMULATEDAYS = "SELECT userAccumulateDays FROM UserAccumulateDays userAccumulateDays";
    private static final String _SQL_SELECT_USERACCUMULATEDAYS_WHERE = "SELECT userAccumulateDays FROM UserAccumulateDays userAccumulateDays WHERE ";
    private static final String _SQL_COUNT_USERACCUMULATEDAYS = "SELECT COUNT(userAccumulateDays) FROM UserAccumulateDays userAccumulateDays";
    private static final String _SQL_COUNT_USERACCUMULATEDAYS_WHERE = "SELECT COUNT(userAccumulateDays) FROM UserAccumulateDays userAccumulateDays WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "userAccumulateDays.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No UserAccumulateDays exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No UserAccumulateDays exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(UserAccumulateDaysPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"accumulateDaysIndex", "userIndex", "adjustedOnDate", "days", "months", "minutes", "transactionType", "comments",
                    "adminUser", "operationEventIndex", "bankName", "bankCategory", "serviceIndices", "serviceIdentifier"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class UserAccumulateDaysModelArgumentsResolver implements ArgumentsResolver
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
            UserAccumulateDaysModelImpl userAccumulateDaysModelImpl = (UserAccumulateDaysModelImpl) baseModel;
            long columnBitmask = userAccumulateDaysModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(userAccumulateDaysModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= userAccumulateDaysModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(userAccumulateDaysModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return UserAccumulateDaysImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return UserAccumulateDaysTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(UserAccumulateDaysModelImpl userAccumulateDaysModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = userAccumulateDaysModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = userAccumulateDaysModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}