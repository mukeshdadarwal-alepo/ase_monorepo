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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchRatePlanException;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.RatePlanTable;
import com.alepo.se.crm.rc.model.impl.RatePlanImpl;
import com.alepo.se.crm.rc.model.impl.RatePlanModelImpl;
import com.alepo.se.crm.rc.service.persistence.RatePlanPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the rate plan service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RatePlanPersistence.class, BasePersistence.class})
public class RatePlanPersistenceImpl extends BasePersistenceImpl<RatePlan> implements RatePlanPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>RatePlanUtil</code>
     * to access the rate plan persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RatePlanImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByRatePlanByNameAndIdentifiers;
    private FinderPath _finderPathCountByRatePlanByNameAndIdentifiers;


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or throws a <code>NoSuchRatePlanException</code> if it
     * could not be found.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    @Override
    public RatePlan findByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws NoSuchRatePlanException
    {
        RatePlan ratePlan = fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
        if (ratePlan == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("ratingGroupIdentifier=");
            sb.append(ratingGroupIdentifier);
            sb.append(", serviceIdentifier=");
            sb.append(serviceIdentifier);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchRatePlanException(sb.toString());
        }
        return ratePlan;
    }


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    @Override
    public RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
    {
        return fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId, true);
    }


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    @Override
    public RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{ratingGroupIdentifier, serviceIdentifier, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByRatePlanByNameAndIdentifiers, finderArgs);
        }
        if (result instanceof RatePlan)
        {
            RatePlan ratePlan = (RatePlan) result;
            if (!Objects.equals(ratingGroupIdentifier, ratePlan.getRatingGroupIdentifier())
                    || !Objects.equals(serviceIdentifier, ratePlan.getServiceIdentifier()) || (companyId != ratePlan.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_RATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_RATINGGROUPIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ratingGroupIdentifier.intValue());
                queryPos.add(serviceIdentifier.intValue());
                queryPos.add(companyId);
                List<RatePlan> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByRatePlanByNameAndIdentifiers, finderArgs, list);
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
                                finderArgs = new Object[]{ratingGroupIdentifier, serviceIdentifier, companyId};
                            }
                            _log.warn("RatePlanPersistenceImpl.fetchByRatePlanByNameAndIdentifiers(Integer, Integer, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    RatePlan ratePlan = list.get(0);
                    result = ratePlan;
                    cacheResult(ratePlan);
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
            return (RatePlan) result;
        }
    }


    /**
     * Removes the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; from the database.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the rate plan that was removed
     */
    @Override
    public RatePlan removeByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws NoSuchRatePlanException
    {
        RatePlan ratePlan = findByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
        return remove(ratePlan);
    }


    /**
     * Returns the number of rate plans where ratingGroupIdentifier = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching rate plans
     */
    @Override
    public int countByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRatePlanByNameAndIdentifiers;
        Object[] finderArgs = new Object[]{ratingGroupIdentifier, serviceIdentifier, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_RATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_RATINGGROUPIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ratingGroupIdentifier.intValue());
                queryPos.add(serviceIdentifier.intValue());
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

    private static final String _FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_RATINGGROUPIDENTIFIER_2 = "ratePlan.ratingGroupIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_SERVICEIDENTIFIER_2 = "ratePlan.serviceIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_RATEPLANBYNAMEANDIDENTIFIERS_COMPANYID_2 = "ratePlan.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plans
     */
    @Override
    public List<RatePlan> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of matching rate plans
     */
    @Override
    public List<RatePlan> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plans
     */
    @Override
    public List<RatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlan> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plans
     */
    @Override
    public List<RatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlan> orderByComparator, boolean useFinderCache)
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
        List<RatePlan> list = null;
        if (useFinderCache)
        {
            list = (List<RatePlan>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RatePlan ratePlan : list)
                {
                    if (companyId != ratePlan.getCompanyId())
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
            sb.append(_SQL_SELECT_RATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RatePlanModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RatePlan>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    @Override
    public RatePlan findByCompanyId_First(long companyId, OrderByComparator<RatePlan> orderByComparator) throws NoSuchRatePlanException
    {
        RatePlan ratePlan = fetchByCompanyId_First(companyId, orderByComparator);
        if (ratePlan != null)
        {
            return ratePlan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanException(sb.toString());
    }


    /**
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    @Override
    public RatePlan fetchByCompanyId_First(long companyId, OrderByComparator<RatePlan> orderByComparator)
    {
        List<RatePlan> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    @Override
    public RatePlan findByCompanyId_Last(long companyId, OrderByComparator<RatePlan> orderByComparator) throws NoSuchRatePlanException
    {
        RatePlan ratePlan = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ratePlan != null)
        {
            return ratePlan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanException(sb.toString());
    }


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    @Override
    public RatePlan fetchByCompanyId_Last(long companyId, OrderByComparator<RatePlan> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RatePlan> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the rate plans before and after the current rate plan in the ordered set
     * where companyId = &#63;.
     *
     * @param ratePlanIndex the primary key of the current rate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    @Override
    public RatePlan[] findByCompanyId_PrevAndNext(long ratePlanIndex, long companyId, OrderByComparator<RatePlan> orderByComparator)
            throws NoSuchRatePlanException
    {
        RatePlan ratePlan = findByPrimaryKey(ratePlanIndex);
        Session session = null;
        try
        {
            session = openSession();
            RatePlan[] array = new RatePlanImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ratePlan, companyId, orderByComparator, true);
            array[1] = ratePlan;
            array[2] = getByCompanyId_PrevAndNext(session, ratePlan, companyId, orderByComparator, false);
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


    protected RatePlan getByCompanyId_PrevAndNext(Session session, RatePlan ratePlan, long companyId, OrderByComparator<RatePlan> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_RATEPLAN_WHERE);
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
            sb.append(RatePlanModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ratePlan))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RatePlan> list = query.list();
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
     * Removes all the rate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RatePlan ratePlan : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ratePlan);
        }
    }


    /**
     * Returns the number of rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plans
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
            sb.append(_SQL_COUNT_RATEPLAN_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ratePlan.companyId = ?";


    public RatePlanPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("ratePlanIndex", "RatePlanIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("ratingGroupIdentifier", "RatingGroupIdentifier");
        dbColumnNames.put("serviceIdentifier", "ServiceIdentifier");
        dbColumnNames.put("serviceUnitType", "ServiceUnitType");
        dbColumnNames.put("quota", "Quota");
        dbColumnNames.put("quotaUnit", "QuotaUnit");
        dbColumnNames.put("quotaThreshold", "QuotaThreshold");
        dbColumnNames.put("quotaThresholdUnit", "QuotaThresholdUnit");
        dbColumnNames.put("ratingMethod", "RatingMethod");
        dbColumnNames.put("isActive", "IsActive");
        dbColumnNames.put("balanceexpiryaction", "Balanceexpiryaction");
        dbColumnNames.put("redirectAddressType", "RedirectAddressType");
        dbColumnNames.put("redirectAddress", "RedirectAddress");
        dbColumnNames.put("restrictionFilterRule", "RestrictionFilterRule");
        dbColumnNames.put("restrictionFilterID", "RestrictionFilterID");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("chargeChild", "ChargeChild");
        dbColumnNames.put("chargeParent", "ChargeParent");
        dbColumnNames.put("timeQuota", "TimeQuota");
        dbColumnNames.put("timeQuotaThreshold", "TimeQuotaThreshold");
        dbColumnNames.put("volumeQuotaThreshold", "VolumeQuotaThreshold");
        dbColumnNames.put("volumeQuota", "VolumeQuota");
        dbColumnNames.put("isPcrf", "IsPcrf");
        setDBColumnNames(dbColumnNames);
        setModelClass(RatePlan.class);
        setModelImplClass(RatePlanImpl.class);
        setModelPKClass(long.class);
        setTable(RatePlanTable.INSTANCE);
    }


    /**
     * Caches the rate plan in the entity cache if it is enabled.
     *
     * @param ratePlan the rate plan
     */
    @Override
    public void cacheResult(RatePlan ratePlan)
    {
        dummyEntityCache.putResult(RatePlanImpl.class, ratePlan.getPrimaryKey(), ratePlan);
        dummyFinderCache.putResult(_finderPathFetchByRatePlanByNameAndIdentifiers,
                new Object[]{ratePlan.getRatingGroupIdentifier(), ratePlan.getServiceIdentifier(), ratePlan.getCompanyId()}, ratePlan);
    }


    /**
     * Caches the rate plans in the entity cache if it is enabled.
     *
     * @param ratePlans the rate plans
     */
    @Override
    public void cacheResult(List<RatePlan> ratePlans)
    {
        for (RatePlan ratePlan : ratePlans)
        {
            if (dummyEntityCache.getResult(RatePlanImpl.class, ratePlan.getPrimaryKey()) == null)
            {
                cacheResult(ratePlan);
            }
        }
    }


    /**
     * Clears the cache for all rate plans.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RatePlanImpl.class);
        dummyFinderCache.clearCache(RatePlanImpl.class);
    }


    /**
     * Clears the cache for the rate plan.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RatePlan ratePlan)
    {
        dummyEntityCache.removeResult(RatePlanImpl.class, ratePlan);
    }


    @Override
    public void clearCache(List<RatePlan> ratePlans)
    {
        for (RatePlan ratePlan : ratePlans)
        {
            dummyEntityCache.removeResult(RatePlanImpl.class, ratePlan);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RatePlanImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RatePlanImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(RatePlanModelImpl ratePlanModelImpl)
    {
        Object[] args = new Object[]{ratePlanModelImpl.getRatingGroupIdentifier(), ratePlanModelImpl.getServiceIdentifier(),
                ratePlanModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByRatePlanByNameAndIdentifiers, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByRatePlanByNameAndIdentifiers, args, ratePlanModelImpl);
    }


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    @Override
    public RatePlan create(long ratePlanIndex)
    {
        RatePlan ratePlan = new RatePlanImpl();
        ratePlan.setNew(true);
        ratePlan.setPrimaryKey(ratePlanIndex);
        ratePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ratePlan;
    }


    /**
     * Removes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    @Override
    public RatePlan remove(long ratePlanIndex) throws NoSuchRatePlanException
    {
        return remove((Serializable) ratePlanIndex);
    }


    /**
     * Removes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    @Override
    public RatePlan remove(Serializable primaryKey) throws NoSuchRatePlanException
    {
        Session session = null;
        try
        {
            session = openSession();
            RatePlan ratePlan = (RatePlan) session.get(RatePlanImpl.class, primaryKey);
            if (ratePlan == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRatePlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ratePlan);
        }
        catch (NoSuchRatePlanException noSuchEntityException)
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
    protected RatePlan removeImpl(RatePlan ratePlan)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ratePlan))
            {
                ratePlan = (RatePlan) session.get(RatePlanImpl.class, ratePlan.getPrimaryKeyObj());
            }
            if (ratePlan != null)
            {
                session.delete(ratePlan);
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
        if (ratePlan != null)
        {
            clearCache(ratePlan);
        }
        return ratePlan;
    }


    @Override
    public RatePlan updateImpl(RatePlan ratePlan)
    {
        boolean isNew = ratePlan.isNew();
        if (!(ratePlan instanceof RatePlanModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ratePlan.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ratePlan);
                throw new IllegalArgumentException("Implement ModelWrapper in ratePlan proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom RatePlan implementation " + ratePlan.getClass());
        }
        RatePlanModelImpl ratePlanModelImpl = (RatePlanModelImpl) ratePlan;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ratePlan);
            }
            else
            {
                ratePlan = (RatePlan) session.merge(ratePlan);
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
        dummyEntityCache.putResult(RatePlanImpl.class, ratePlanModelImpl, false, true);
        cacheUniqueFindersCache(ratePlanModelImpl);
        if (isNew)
        {
            ratePlan.setNew(false);
        }
        ratePlan.resetOriginalValues();
        return ratePlan;
    }


    /**
     * Returns the rate plan with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the rate plan
     * @return the rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    @Override
    public RatePlan findByPrimaryKey(Serializable primaryKey) throws NoSuchRatePlanException
    {
        RatePlan ratePlan = fetchByPrimaryKey(primaryKey);
        if (ratePlan == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRatePlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ratePlan;
    }


    /**
     * Returns the rate plan with the primary key or throws a
     * <code>NoSuchRatePlanException</code> if it could not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    @Override
    public RatePlan findByPrimaryKey(long ratePlanIndex) throws NoSuchRatePlanException
    {
        return findByPrimaryKey((Serializable) ratePlanIndex);
    }


    /**
     * Returns the rate plan with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan, or <code>null</code> if a rate plan with the primary key
     *         could not be found
     */
    @Override
    public RatePlan fetchByPrimaryKey(long ratePlanIndex)
    {
        return fetchByPrimaryKey((Serializable) ratePlanIndex);
    }


    /**
     * Returns all the rate plans.
     *
     * @return the rate plans
     */
    @Override
    public List<RatePlan> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    @Override
    public List<RatePlan> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plans
     */
    @Override
    public List<RatePlan> findAll(int start, int end, OrderByComparator<RatePlan> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plans
     */
    @Override
    public List<RatePlan> findAll(int start, int end, OrderByComparator<RatePlan> orderByComparator, boolean useFinderCache)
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
        List<RatePlan> list = null;
        if (useFinderCache)
        {
            list = (List<RatePlan>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_RATEPLAN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_RATEPLAN;
                sql = sql.concat(RatePlanModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RatePlan>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the rate plans from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RatePlan ratePlan : findAll())
        {
            remove(ratePlan);
        }
    }


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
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
                Query query = session.createQuery(_SQL_COUNT_RATEPLAN);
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
        return "RatePlanIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_RATEPLAN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RatePlanModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the rate plan persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new RatePlanModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByRatePlanByNameAndIdentifiers = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByRatePlanByNameAndIdentifiers",
                new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"RatingGroupIdentifier", "ServiceIdentifier", "companyId"}, true);
        _finderPathCountByRatePlanByNameAndIdentifiers = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRatePlanByNameAndIdentifiers", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"RatingGroupIdentifier", "ServiceIdentifier", "companyId"}, false);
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
        dummyEntityCache.removeCache(RatePlanImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_RATEPLAN = "SELECT ratePlan FROM RatePlan ratePlan";
    private static final String _SQL_SELECT_RATEPLAN_WHERE = "SELECT ratePlan FROM RatePlan ratePlan WHERE ";
    private static final String _SQL_COUNT_RATEPLAN = "SELECT COUNT(ratePlan) FROM RatePlan ratePlan";
    private static final String _SQL_COUNT_RATEPLAN_WHERE = "SELECT COUNT(ratePlan) FROM RatePlan ratePlan WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ratePlan.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RatePlan exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RatePlan exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RatePlanPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"ratePlanIndex", "name", "ratingGroupIdentifier",
            "serviceIdentifier", "serviceUnitType", "quota", "quotaUnit", "quotaThreshold", "quotaThresholdUnit", "ratingMethod", "isActive",
            "balanceexpiryaction", "redirectAddressType", "redirectAddress", "restrictionFilterRule", "restrictionFilterID", "description",
            "affiliateIndex", "chargeChild", "chargeParent", "timeQuota", "timeQuotaThreshold", "volumeQuotaThreshold", "volumeQuota", "isPcrf"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RatePlanModelArgumentsResolver implements ArgumentsResolver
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
            RatePlanModelImpl ratePlanModelImpl = (RatePlanModelImpl) baseModel;
            long columnBitmask = ratePlanModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ratePlanModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ratePlanModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ratePlanModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RatePlanImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RatePlanTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RatePlanModelImpl ratePlanModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ratePlanModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ratePlanModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}