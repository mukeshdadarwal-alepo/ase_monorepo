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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException;
import com.alepo.se.crm.pc.model.AffiliatePlan;
import com.alepo.se.crm.pc.model.AffiliatePlanTable;
import com.alepo.se.crm.pc.model.impl.AffiliatePlanImpl;
import com.alepo.se.crm.pc.model.impl.AffiliatePlanModelImpl;
import com.alepo.se.crm.pc.service.persistence.AffiliatePlanPersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the affiliate plan service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AffiliatePlanPersistence.class, BasePersistence.class})
public class AffiliatePlanPersistenceImpl extends BasePersistenceImpl<AffiliatePlan> implements AffiliatePlanPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AffiliatePlanUtil</code> to access the affiliate plan persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AffiliatePlanImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByAffiliatePlans;
    private FinderPath _finderPathWithoutPaginationFindByAffiliatePlans;
    private FinderPath _finderPathCountByAffiliatePlans;


    /**
     * Returns all the affiliate plans where planIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId)
    {
        return findByAffiliatePlans(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate plans where planIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end)
    {
        return findByAffiliatePlans(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return findByAffiliatePlans(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAffiliatePlans;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAffiliatePlans;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<AffiliatePlan> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliatePlan>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliatePlan affiliatePlan : list)
                {
                    if ((planIndex != affiliatePlan.getPlanIndex()) || (companyId != affiliatePlan.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEPLANS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEPLANS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliatePlanModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(companyId);
                list = (List<AffiliatePlan>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    @Override
    public AffiliatePlan findByAffiliatePlans_First(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = fetchByAffiliatePlans_First(planIndex, companyId, orderByComparator);
        if (affiliatePlan != null)
        {
            return affiliatePlan;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatePlanException(sb.toString());
    }


    /**
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    @Override
    public AffiliatePlan fetchByAffiliatePlans_First(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        List<AffiliatePlan> list = findByAffiliatePlans(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    @Override
    public AffiliatePlan findByAffiliatePlans_Last(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = fetchByAffiliatePlans_Last(planIndex, companyId, orderByComparator);
        if (affiliatePlan != null)
        {
            return affiliatePlan;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatePlanException(sb.toString());
    }


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    @Override
    public AffiliatePlan fetchByAffiliatePlans_Last(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        int count = countByAffiliatePlans(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliatePlan> list = findByAffiliatePlans(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan[] findByAffiliatePlans_PrevAndNext(long affiliatePlanIndex, long planIndex, long companyId,
            OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = findByPrimaryKey(affiliatePlanIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliatePlan[] array = new AffiliatePlanImpl[3];
            array[0] = getByAffiliatePlans_PrevAndNext(session, affiliatePlan, planIndex, companyId, orderByComparator, true);
            array[1] = affiliatePlan;
            array[2] = getByAffiliatePlans_PrevAndNext(session, affiliatePlan, planIndex, companyId, orderByComparator, false);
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


    protected AffiliatePlan getByAffiliatePlans_PrevAndNext(Session session, AffiliatePlan affiliatePlan, long planIndex, long companyId,
            OrderByComparator<AffiliatePlan> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEPLAN_WHERE);
        sb.append(_FINDER_COLUMN_AFFILIATEPLANS_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_AFFILIATEPLANS_COMPANYID_2);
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
            sb.append(AffiliatePlanModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(planIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliatePlan))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliatePlan> list = query.list();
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
     * Removes all the affiliate plans where planIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByAffiliatePlans(long planIndex, long companyId)
    {
        for (AffiliatePlan affiliatePlan : findByAffiliatePlans(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliatePlan);
        }
    }


    /**
     * Returns the number of affiliate plans where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    @Override
    public int countByAffiliatePlans(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliatePlans;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEPLANS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEPLANS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_AFFILIATEPLANS_PLANINDEX_2 = "affiliatePlan.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEPLANS_COMPANYID_2 = "affiliatePlan.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    @Override
    public List<AffiliatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliatePlan> orderByComparator,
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
        List<AffiliatePlan> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliatePlan>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliatePlan affiliatePlan : list)
                {
                    if (companyId != affiliatePlan.getCompanyId())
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
            sb.append(_SQL_SELECT_AFFILIATEPLAN_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliatePlanModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AffiliatePlan>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    @Override
    public AffiliatePlan findByCompanyId_First(long companyId, OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = fetchByCompanyId_First(companyId, orderByComparator);
        if (affiliatePlan != null)
        {
            return affiliatePlan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatePlanException(sb.toString());
    }


    /**
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    @Override
    public AffiliatePlan fetchByCompanyId_First(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        List<AffiliatePlan> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    @Override
    public AffiliatePlan findByCompanyId_Last(long companyId, OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = fetchByCompanyId_Last(companyId, orderByComparator);
        if (affiliatePlan != null)
        {
            return affiliatePlan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatePlanException(sb.toString());
    }


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    @Override
    public AffiliatePlan fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliatePlan> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan[] findByCompanyId_PrevAndNext(long affiliatePlanIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = findByPrimaryKey(affiliatePlanIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliatePlan[] array = new AffiliatePlanImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, affiliatePlan, companyId, orderByComparator, true);
            array[1] = affiliatePlan;
            array[2] = getByCompanyId_PrevAndNext(session, affiliatePlan, companyId, orderByComparator, false);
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


    protected AffiliatePlan getByCompanyId_PrevAndNext(Session session, AffiliatePlan affiliatePlan, long companyId,
            OrderByComparator<AffiliatePlan> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEPLAN_WHERE);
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
            sb.append(AffiliatePlanModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliatePlan))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliatePlan> list = query.list();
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
     * Removes all the affiliate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AffiliatePlan affiliatePlan : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliatePlan);
        }
    }


    /**
     * Returns the number of affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_AFFILIATEPLAN_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "affiliatePlan.companyId = ?";


    public AffiliatePlanPersistenceImpl()
    {
        setModelClass(AffiliatePlan.class);
        setModelImplClass(AffiliatePlanImpl.class);
        setModelPKClass(long.class);
        setTable(AffiliatePlanTable.INSTANCE);
    }


    /**
     * Caches the affiliate plan in the entity cache if it is enabled.
     *
     * @param affiliatePlan the affiliate plan
     */
    @Override
    public void cacheResult(AffiliatePlan affiliatePlan)
    {
        entityCache.putResult(AffiliatePlanImpl.class, affiliatePlan.getPrimaryKey(), affiliatePlan);
    }


    /**
     * Caches the affiliate plans in the entity cache if it is enabled.
     *
     * @param affiliatePlans the affiliate plans
     */
    @Override
    public void cacheResult(List<AffiliatePlan> affiliatePlans)
    {
        for (AffiliatePlan affiliatePlan : affiliatePlans)
        {
            if (entityCache.getResult(AffiliatePlanImpl.class, affiliatePlan.getPrimaryKey()) == null)
            {
                cacheResult(affiliatePlan);
            }
        }
    }


    /**
     * Clears the cache for all affiliate plans.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AffiliatePlanImpl.class);
        finderCache.clearCache(AffiliatePlanImpl.class);
    }


    /**
     * Clears the cache for the affiliate plan.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AffiliatePlan affiliatePlan)
    {
        entityCache.removeResult(AffiliatePlanImpl.class, affiliatePlan);
    }


    @Override
    public void clearCache(List<AffiliatePlan> affiliatePlans)
    {
        for (AffiliatePlan affiliatePlan : affiliatePlans)
        {
            entityCache.removeResult(AffiliatePlanImpl.class, affiliatePlan);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AffiliatePlanImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AffiliatePlanImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new affiliate plan with the primary key. Does not add the affiliate plan
     * to the database.
     *
     * @param affiliatePlanIndex the primary key for the new affiliate plan
     * @return the new affiliate plan
     */
    @Override
    public AffiliatePlan create(long affiliatePlanIndex)
    {
        AffiliatePlan affiliatePlan = new AffiliatePlanImpl();
        affiliatePlan.setNew(true);
        affiliatePlan.setPrimaryKey(affiliatePlanIndex);
        affiliatePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliatePlan;
    }


    /**
     * Removes the affiliate plan with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan that was removed
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan remove(long affiliatePlanIndex) throws NoSuchAffiliatePlanException
    {
        return remove((Serializable) affiliatePlanIndex);
    }


    /**
     * Removes the affiliate plan with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the affiliate plan
     * @return the affiliate plan that was removed
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan remove(Serializable primaryKey) throws NoSuchAffiliatePlanException
    {
        Session session = null;
        try
        {
            session = openSession();
            AffiliatePlan affiliatePlan = (AffiliatePlan) session.get(AffiliatePlanImpl.class, primaryKey);
            if (affiliatePlan == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAffiliatePlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(affiliatePlan);
        }
        catch (NoSuchAffiliatePlanException noSuchEntityException)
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
    protected AffiliatePlan removeImpl(AffiliatePlan affiliatePlan)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(affiliatePlan))
            {
                affiliatePlan = (AffiliatePlan) session.get(AffiliatePlanImpl.class, affiliatePlan.getPrimaryKeyObj());
            }
            if (affiliatePlan != null)
            {
                session.delete(affiliatePlan);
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
        if (affiliatePlan != null)
        {
            clearCache(affiliatePlan);
        }
        return affiliatePlan;
    }


    @Override
    public AffiliatePlan updateImpl(AffiliatePlan affiliatePlan)
    {
        boolean isNew = affiliatePlan.isNew();
        if (!(affiliatePlan instanceof AffiliatePlanModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(affiliatePlan.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(affiliatePlan);
                throw new IllegalArgumentException("Implement ModelWrapper in affiliatePlan proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom AffiliatePlan implementation " + affiliatePlan.getClass());
        }
        AffiliatePlanModelImpl affiliatePlanModelImpl = (AffiliatePlanModelImpl) affiliatePlan;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(affiliatePlan);
            }
            else
            {
                affiliatePlan = (AffiliatePlan) session.merge(affiliatePlan);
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
        entityCache.putResult(AffiliatePlanImpl.class, affiliatePlanModelImpl, false, true);
        if (isNew)
        {
            affiliatePlan.setNew(false);
        }
        affiliatePlan.resetOriginalValues();
        return affiliatePlan;
    }


    /**
     * Returns the affiliate plan with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the affiliate plan
     * @return the affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan findByPrimaryKey(Serializable primaryKey) throws NoSuchAffiliatePlanException
    {
        AffiliatePlan affiliatePlan = fetchByPrimaryKey(primaryKey);
        if (affiliatePlan == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAffiliatePlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return affiliatePlan;
    }


    /**
     * Returns the affiliate plan with the primary key or throws a
     * <code>NoSuchAffiliatePlanException</code> if it could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    @Override
    public AffiliatePlan findByPrimaryKey(long affiliatePlanIndex) throws NoSuchAffiliatePlanException
    {
        return findByPrimaryKey((Serializable) affiliatePlanIndex);
    }


    /**
     * Returns the affiliate plan with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan, or <code>null</code> if a affiliate plan with the
     *         primary key could not be found
     */
    @Override
    public AffiliatePlan fetchByPrimaryKey(long affiliatePlanIndex)
    {
        return fetchByPrimaryKey((Serializable) affiliatePlanIndex);
    }


    /**
     * Returns all the affiliate plans.
     *
     * @return the affiliate plans
     */
    @Override
    public List<AffiliatePlan> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of affiliate plans
     */
    @Override
    public List<AffiliatePlan> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate plans
     */
    @Override
    public List<AffiliatePlan> findAll(int start, int end, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate plans
     */
    @Override
    public List<AffiliatePlan> findAll(int start, int end, OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache)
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
        List<AffiliatePlan> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliatePlan>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AFFILIATEPLAN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AFFILIATEPLAN;
                sql = sql.concat(AffiliatePlanModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AffiliatePlan>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the affiliate plans from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AffiliatePlan affiliatePlan : findAll())
        {
            remove(affiliatePlan);
        }
    }


    /**
     * Returns the number of affiliate plans.
     *
     * @return the number of affiliate plans
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_AFFILIATEPLAN);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "affiliatePlanIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AFFILIATEPLAN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AffiliatePlanModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the affiliate plan persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new AffiliatePlanModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByAffiliatePlans = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliatePlans", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"planIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByAffiliatePlans = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAffiliatePlans",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planIndex", "companyId"}, true);
        _finderPathCountByAffiliatePlans = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliatePlans",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planIndex", "companyId"}, false);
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
        entityCache.removeCache(AffiliatePlanImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_AFFILIATEPLAN = "SELECT affiliatePlan FROM AffiliatePlan affiliatePlan";
    private static final String _SQL_SELECT_AFFILIATEPLAN_WHERE = "SELECT affiliatePlan FROM AffiliatePlan affiliatePlan WHERE ";
    private static final String _SQL_COUNT_AFFILIATEPLAN = "SELECT COUNT(affiliatePlan) FROM AffiliatePlan affiliatePlan";
    private static final String _SQL_COUNT_AFFILIATEPLAN_WHERE = "SELECT COUNT(affiliatePlan) FROM AffiliatePlan affiliatePlan WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "affiliatePlan.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AffiliatePlan exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AffiliatePlan exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AffiliatePlanPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AffiliatePlanModelArgumentsResolver implements ArgumentsResolver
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
            AffiliatePlanModelImpl affiliatePlanModelImpl = (AffiliatePlanModelImpl) baseModel;
            long columnBitmask = affiliatePlanModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(affiliatePlanModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= affiliatePlanModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(affiliatePlanModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AffiliatePlanImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AffiliatePlanTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AffiliatePlanModelImpl affiliatePlanModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = affiliatePlanModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = affiliatePlanModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}