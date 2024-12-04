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

import com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException;
import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.model.RatePlanPeriodTable;
import com.alepo.se.crm.rc.model.impl.RatePlanPeriodImpl;
import com.alepo.se.crm.rc.model.impl.RatePlanPeriodModelImpl;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPersistence;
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
 * The persistence implementation for the rate plan period service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RatePlanPeriodPersistence.class, BasePersistence.class})
public class RatePlanPeriodPersistenceImpl extends BasePersistenceImpl<RatePlanPeriod> implements RatePlanPeriodPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RatePlanPeriodUtil</code> to access the rate plan period persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RatePlanPeriodImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByRatePlanPeriodByRatePlanIndex;
    private FinderPath _finderPathWithoutPaginationFindByRatePlanPeriodByRatePlanIndex;
    private FinderPath _finderPathCountByRatePlanPeriodByRatePlanIndex;


    /**
     * Returns all the rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        return findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate plan periods where ratePlanIndex = &#63; and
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end)
    {
        return findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRatePlanPeriodByRatePlanIndex;
                finderArgs = new Object[]{ratePlanIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRatePlanPeriodByRatePlanIndex;
            finderArgs = new Object[]{ratePlanIndex, companyId, start, end, orderByComparator};
        }
        List<RatePlanPeriod> list = null;
        if (useFinderCache)
        {
            list = (List<RatePlanPeriod>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RatePlanPeriod ratePlanPeriod : list)
                {
                    if ((ratePlanIndex != ratePlanPeriod.getRatePlanIndex()) || (companyId != ratePlanPeriod.getCompanyId()))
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
            sb.append(_SQL_SELECT_RATEPLANPERIOD_WHERE);
            sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_RATEPLANINDEX_2);
            sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RatePlanPeriodModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ratePlanIndex);
                queryPos.add(companyId);
                list = (List<RatePlanPeriod>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    @Override
    public RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = fetchByRatePlanPeriodByRatePlanIndex_First(ratePlanIndex, companyId, orderByComparator);
        if (ratePlanPeriod != null)
        {
            return ratePlanPeriod;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanPeriodException(sb.toString());
    }


    /**
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    @Override
    public RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        List<RatePlanPeriod> list = findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    @Override
    public RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = fetchByRatePlanPeriodByRatePlanIndex_Last(ratePlanIndex, companyId, orderByComparator);
        if (ratePlanPeriod != null)
        {
            return ratePlanPeriod;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanPeriodException(sb.toString());
    }


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    @Override
    public RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        int count = countByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RatePlanPeriod> list = findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where ratePlanIndex = &#63; and companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod[] findByRatePlanPeriodByRatePlanIndex_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = findByPrimaryKey(ratePlanPeriodPK);
        Session session = null;
        try
        {
            session = openSession();
            RatePlanPeriod[] array = new RatePlanPeriodImpl[3];
            array[0] = getByRatePlanPeriodByRatePlanIndex_PrevAndNext(session, ratePlanPeriod, ratePlanIndex, companyId, orderByComparator, true);
            array[1] = ratePlanPeriod;
            array[2] = getByRatePlanPeriodByRatePlanIndex_PrevAndNext(session, ratePlanPeriod, ratePlanIndex, companyId, orderByComparator, false);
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


    protected RatePlanPeriod getByRatePlanPeriodByRatePlanIndex_PrevAndNext(Session session, RatePlanPeriod ratePlanPeriod, int ratePlanIndex,
            long companyId, OrderByComparator<RatePlanPeriod> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RATEPLANPERIOD_WHERE);
        sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_RATEPLANINDEX_2);
        sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_COMPANYID_2);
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
            sb.append(RatePlanPeriodModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(ratePlanIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ratePlanPeriod))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RatePlanPeriod> list = query.list();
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
     * Removes all the rate plan periods where ratePlanIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        for (RatePlanPeriod ratePlanPeriod : findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(ratePlanPeriod);
        }
    }


    /**
     * Returns the number of rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the number of matching rate plan periods
     */
    @Override
    public int countByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRatePlanPeriodByRatePlanIndex;
        Object[] finderArgs = new Object[]{ratePlanIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_RATEPLANPERIOD_WHERE);
            sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_RATEPLANINDEX_2);
            sb.append(_FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ratePlanIndex);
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

    private static final String _FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_RATEPLANINDEX_2 = "ratePlanPeriod.id.ratePlanIndex = ? AND ";
    private static final String _FINDER_COLUMN_RATEPLANPERIODBYRATEPLANINDEX_COMPANYID_2 = "ratePlanPeriod.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator,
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
        List<RatePlanPeriod> list = null;
        if (useFinderCache)
        {
            list = (List<RatePlanPeriod>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RatePlanPeriod ratePlanPeriod : list)
                {
                    if (companyId != ratePlanPeriod.getCompanyId())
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
            sb.append(_SQL_SELECT_RATEPLANPERIOD_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RatePlanPeriodModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RatePlanPeriod>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    @Override
    public RatePlanPeriod findByCompanyId_First(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
            throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = fetchByCompanyId_First(companyId, orderByComparator);
        if (ratePlanPeriod != null)
        {
            return ratePlanPeriod;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanPeriodException(sb.toString());
    }


    /**
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    @Override
    public RatePlanPeriod fetchByCompanyId_First(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        List<RatePlanPeriod> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    @Override
    public RatePlanPeriod findByCompanyId_Last(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
            throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ratePlanPeriod != null)
        {
            return ratePlanPeriod;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRatePlanPeriodException(sb.toString());
    }


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    @Override
    public RatePlanPeriod fetchByCompanyId_Last(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RatePlanPeriod> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod[] findByCompanyId_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = findByPrimaryKey(ratePlanPeriodPK);
        Session session = null;
        try
        {
            session = openSession();
            RatePlanPeriod[] array = new RatePlanPeriodImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ratePlanPeriod, companyId, orderByComparator, true);
            array[1] = ratePlanPeriod;
            array[2] = getByCompanyId_PrevAndNext(session, ratePlanPeriod, companyId, orderByComparator, false);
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


    protected RatePlanPeriod getByCompanyId_PrevAndNext(Session session, RatePlanPeriod ratePlanPeriod, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RATEPLANPERIOD_WHERE);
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
            sb.append(RatePlanPeriodModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ratePlanPeriod))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RatePlanPeriod> list = query.list();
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
     * Removes all the rate plan periods where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RatePlanPeriod ratePlanPeriod : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ratePlanPeriod);
        }
    }


    /**
     * Returns the number of rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plan periods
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
            sb.append(_SQL_COUNT_RATEPLANPERIOD_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ratePlanPeriod.companyId = ?";


    public RatePlanPeriodPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("ratePlanIndex", "RatePlanIndex");
        dbColumnNames.put("daysInWeek", "DaysInWeek");
        dbColumnNames.put("startTime", "StartTime");
        dbColumnNames.put("holidayPolicyIndex", "HolidayPolicyIndex");
        dbColumnNames.put("minuteRatio", "MinuteRatio");
        dbColumnNames.put("timeDeduct", "TimeDeduct");
        dbColumnNames.put("transferRatio", "TransferRatio");
        dbColumnNames.put("transferDeduct", "TransferDeduct");
        dbColumnNames.put("maxSessLength", "MaxSessLength");
        dbColumnNames.put("zoneRateID", "ZoneRateID");
        dbColumnNames.put("usageSectionCode", "UsageSectionCode");
        dbColumnNames.put("checkForCredit", "CheckForCredit");
        dbColumnNames.put("minuteRatioQuery", "MinuteRatioQuery");
        dbColumnNames.put("transferRatioQuery", "TransferRatioQuery");
        dbColumnNames.put("policyIndex", "PolicyIndex");
        dbColumnNames.put("endTime", "EndTime");
        dbColumnNames.put("banksToDeduct", "BankstoDeduct");
        dbColumnNames.put("rateDisplayUnit", "RateDisplayUnit");
        dbColumnNames.put("rate", "Rate");
        dbColumnNames.put("rateQuery", "RateQuery");
        dbColumnNames.put("ratespecifiedas", "RateSpecifiedAS");
        dbColumnNames.put("pulseUnit", "PulseUnit");
        dbColumnNames.put("enablePulseRating", "EnablePulseRating");
        dbColumnNames.put("ratePlanPeriodIndex", "RatePlanPeriodIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(RatePlanPeriod.class);
        setModelImplClass(RatePlanPeriodImpl.class);
        setModelPKClass(RatePlanPeriodPK.class);
        setTable(RatePlanPeriodTable.INSTANCE);
    }


    /**
     * Caches the rate plan period in the entity cache if it is enabled.
     *
     * @param ratePlanPeriod the rate plan period
     */
    @Override
    public void cacheResult(RatePlanPeriod ratePlanPeriod)
    {
        dummyEntityCache.putResult(RatePlanPeriodImpl.class, ratePlanPeriod.getPrimaryKey(), ratePlanPeriod);
    }


    /**
     * Caches the rate plan periods in the entity cache if it is enabled.
     *
     * @param ratePlanPeriods the rate plan periods
     */
    @Override
    public void cacheResult(List<RatePlanPeriod> ratePlanPeriods)
    {
        for (RatePlanPeriod ratePlanPeriod : ratePlanPeriods)
        {
            if (dummyEntityCache.getResult(RatePlanPeriodImpl.class, ratePlanPeriod.getPrimaryKey()) == null)
            {
                cacheResult(ratePlanPeriod);
            }
        }
    }


    /**
     * Clears the cache for all rate plan periods.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RatePlanPeriodImpl.class);
        dummyFinderCache.clearCache(RatePlanPeriodImpl.class);
    }


    /**
     * Clears the cache for the rate plan period.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RatePlanPeriod ratePlanPeriod)
    {
        dummyEntityCache.removeResult(RatePlanPeriodImpl.class, ratePlanPeriod);
    }


    @Override
    public void clearCache(List<RatePlanPeriod> ratePlanPeriods)
    {
        for (RatePlanPeriod ratePlanPeriod : ratePlanPeriods)
        {
            dummyEntityCache.removeResult(RatePlanPeriodImpl.class, ratePlanPeriod);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RatePlanPeriodImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RatePlanPeriodImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new rate plan period with the primary key. Does not add the rate plan
     * period to the database.
     *
     * @param ratePlanPeriodPK the primary key for the new rate plan period
     * @return the new rate plan period
     */
    @Override
    public RatePlanPeriod create(RatePlanPeriodPK ratePlanPeriodPK)
    {
        RatePlanPeriod ratePlanPeriod = new RatePlanPeriodImpl();
        ratePlanPeriod.setNew(true);
        ratePlanPeriod.setPrimaryKey(ratePlanPeriodPK);
        ratePlanPeriod.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ratePlanPeriod;
    }


    /**
     * Removes the rate plan period with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period that was removed
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod remove(RatePlanPeriodPK ratePlanPeriodPK) throws NoSuchRatePlanPeriodException
    {
        return remove((Serializable) ratePlanPeriodPK);
    }


    /**
     * Removes the rate plan period with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the rate plan period
     * @return the rate plan period that was removed
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod remove(Serializable primaryKey) throws NoSuchRatePlanPeriodException
    {
        Session session = null;
        try
        {
            session = openSession();
            RatePlanPeriod ratePlanPeriod = (RatePlanPeriod) session.get(RatePlanPeriodImpl.class, primaryKey);
            if (ratePlanPeriod == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRatePlanPeriodException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ratePlanPeriod);
        }
        catch (NoSuchRatePlanPeriodException noSuchEntityException)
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
    protected RatePlanPeriod removeImpl(RatePlanPeriod ratePlanPeriod)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ratePlanPeriod))
            {
                ratePlanPeriod = (RatePlanPeriod) session.get(RatePlanPeriodImpl.class, ratePlanPeriod.getPrimaryKeyObj());
            }
            if (ratePlanPeriod != null)
            {
                session.delete(ratePlanPeriod);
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
        if (ratePlanPeriod != null)
        {
            clearCache(ratePlanPeriod);
        }
        return ratePlanPeriod;
    }


    @Override
    public RatePlanPeriod updateImpl(RatePlanPeriod ratePlanPeriod)
    {
        boolean isNew = ratePlanPeriod.isNew();
        if (!(ratePlanPeriod instanceof RatePlanPeriodModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ratePlanPeriod.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ratePlanPeriod);
                throw new IllegalArgumentException("Implement ModelWrapper in ratePlanPeriod proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom RatePlanPeriod implementation " + ratePlanPeriod.getClass());
        }
        RatePlanPeriodModelImpl ratePlanPeriodModelImpl = (RatePlanPeriodModelImpl) ratePlanPeriod;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ratePlanPeriod);
            }
            else
            {
                ratePlanPeriod = (RatePlanPeriod) session.merge(ratePlanPeriod);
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
        dummyEntityCache.putResult(RatePlanPeriodImpl.class, ratePlanPeriodModelImpl, false, true);
        if (isNew)
        {
            ratePlanPeriod.setNew(false);
        }
        ratePlanPeriod.resetOriginalValues();
        return ratePlanPeriod;
    }


    /**
     * Returns the rate plan period with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the rate plan period
     * @return the rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod findByPrimaryKey(Serializable primaryKey) throws NoSuchRatePlanPeriodException
    {
        RatePlanPeriod ratePlanPeriod = fetchByPrimaryKey(primaryKey);
        if (ratePlanPeriod == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRatePlanPeriodException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ratePlanPeriod;
    }


    /**
     * Returns the rate plan period with the primary key or throws a
     * <code>NoSuchRatePlanPeriodException</code> if it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    @Override
    public RatePlanPeriod findByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK) throws NoSuchRatePlanPeriodException
    {
        return findByPrimaryKey((Serializable) ratePlanPeriodPK);
    }


    /**
     * Returns the rate plan period with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period, or <code>null</code> if a rate plan period with the
     *         primary key could not be found
     */
    @Override
    public RatePlanPeriod fetchByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK)
    {
        return fetchByPrimaryKey((Serializable) ratePlanPeriodPK);
    }


    /**
     * Returns all the rate plan periods.
     *
     * @return the rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findAll(int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plan periods
     */
    @Override
    public List<RatePlanPeriod> findAll(int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache)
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
        List<RatePlanPeriod> list = null;
        if (useFinderCache)
        {
            list = (List<RatePlanPeriod>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_RATEPLANPERIOD);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_RATEPLANPERIOD;
                sql = sql.concat(RatePlanPeriodModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RatePlanPeriod>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the rate plan periods from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RatePlanPeriod ratePlanPeriod : findAll())
        {
            remove(ratePlanPeriod);
        }
    }


    /**
     * Returns the number of rate plan periods.
     *
     * @return the number of rate plan periods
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
                Query query = session.createQuery(_SQL_COUNT_RATEPLANPERIOD);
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
        return "ratePlanPeriodPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_RATEPLANPERIOD;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RatePlanPeriodModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the rate plan period persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new RatePlanPeriodModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByRatePlanPeriodByRatePlanIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRatePlanPeriodByRatePlanIndex", new String[]{Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"RatePlanIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByRatePlanPeriodByRatePlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByRatePlanPeriodByRatePlanIndex", new String[]{Integer.class.getName(), Long.class.getName()},
                new String[]{"RatePlanIndex", "companyId"}, true);
        _finderPathCountByRatePlanPeriodByRatePlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRatePlanPeriodByRatePlanIndex", new String[]{Integer.class.getName(), Long.class.getName()},
                new String[]{"RatePlanIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(RatePlanPeriodImpl.class.getName());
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
    private static final String _SQL_SELECT_RATEPLANPERIOD = "SELECT ratePlanPeriod FROM RatePlanPeriod ratePlanPeriod";
    private static final String _SQL_SELECT_RATEPLANPERIOD_WHERE = "SELECT ratePlanPeriod FROM RatePlanPeriod ratePlanPeriod WHERE ";
    private static final String _SQL_COUNT_RATEPLANPERIOD = "SELECT COUNT(ratePlanPeriod) FROM RatePlanPeriod ratePlanPeriod";
    private static final String _SQL_COUNT_RATEPLANPERIOD_WHERE = "SELECT COUNT(ratePlanPeriod) FROM RatePlanPeriod ratePlanPeriod WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ratePlanPeriod.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RatePlanPeriod exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RatePlanPeriod exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RatePlanPeriodPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"ratePlanIndex", "daysInWeek", "startTime",
            "holidayPolicyIndex", "minuteRatio", "timeDeduct", "transferRatio", "transferDeduct", "maxSessLength", "zoneRateID", "usageSectionCode",
            "checkForCredit", "minuteRatioQuery", "transferRatioQuery", "policyIndex", "endTime", "banksToDeduct", "rateDisplayUnit", "rate",
            "rateQuery", "ratespecifiedas", "pulseUnit", "enablePulseRating", "ratePlanPeriodIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil
            .fromArray(new String[]{"ratePlanIndex", "daysInWeek", "startTime", "holidayPolicyIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RatePlanPeriodModelArgumentsResolver implements ArgumentsResolver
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
            RatePlanPeriodModelImpl ratePlanPeriodModelImpl = (RatePlanPeriodModelImpl) baseModel;
            long columnBitmask = ratePlanPeriodModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ratePlanPeriodModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ratePlanPeriodModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ratePlanPeriodModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RatePlanPeriodImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RatePlanPeriodTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RatePlanPeriodModelImpl ratePlanPeriodModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ratePlanPeriodModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ratePlanPeriodModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}