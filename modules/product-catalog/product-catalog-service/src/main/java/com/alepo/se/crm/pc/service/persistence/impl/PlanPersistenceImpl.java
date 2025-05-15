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

import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanTable;
import com.alepo.se.crm.pc.model.impl.PlanImpl;
import com.alepo.se.crm.pc.model.impl.PlanModelImpl;
import com.alepo.se.crm.pc.service.persistence.PlanPersistence;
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
 * The persistence implementation for the plan service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PlanPersistence.class, BasePersistence.class})
public class PlanPersistenceImpl extends BasePersistenceImpl<Plan> implements PlanPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>PlanUtil</code> to
     * access the plan persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PlanImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByplanName;
    private FinderPath _finderPathCountByplanName;


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPlanException</code> if it could not be found.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    @Override
    public Plan findByplanName(String planName, long companyId) throws NoSuchPlanException
    {
        Plan plan = fetchByplanName(planName, companyId);
        if (plan == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("planName=");
            sb.append(planName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPlanException(sb.toString());
        }
        return plan;
    }


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the matching plan, or <code>null</code> if a matching plan could not be
     *         found
     */
    @Override
    public Plan fetchByplanName(String planName, long companyId)
    {
        return fetchByplanName(planName, companyId, true);
    }


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching plan, or <code>null</code> if a matching plan could not be
     *         found
     */
    @Override
    public Plan fetchByplanName(String planName, long companyId, boolean useFinderCache)
    {
        planName = Objects.toString(planName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{planName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByplanName, finderArgs);
        }
        if (result instanceof Plan)
        {
            Plan plan = (Plan) result;
            if (!Objects.equals(planName, plan.getPlanName()) || (companyId != plan.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PLAN_WHERE);
            boolean bindPlanName = false;
            if (planName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PLANNAME_PLANNAME_3);
            }
            else
            {
                bindPlanName = true;
                sb.append(_FINDER_COLUMN_PLANNAME_PLANNAME_2);
            }
            sb.append(_FINDER_COLUMN_PLANNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPlanName)
                {
                    queryPos.add(planName);
                }
                queryPos.add(companyId);
                List<Plan> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByplanName, finderArgs, list);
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
                                finderArgs = new Object[]{planName, companyId};
                            }
                            _log.warn("PlanPersistenceImpl.fetchByplanName(String, long, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Plan plan = list.get(0);
                    result = plan;
                    cacheResult(plan);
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
            return (Plan) result;
        }
    }


    /**
     * Removes the plan where planName = &#63; and companyId = &#63; from the database.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the plan that was removed
     */
    @Override
    public Plan removeByplanName(String planName, long companyId) throws NoSuchPlanException
    {
        Plan plan = findByplanName(planName, companyId);
        return remove(plan);
    }


    /**
     * Returns the number of plans where planName = &#63; and companyId = &#63;.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the number of matching plans
     */
    @Override
    public int countByplanName(String planName, long companyId)
    {
        planName = Objects.toString(planName, "");
        FinderPath finderPath = _finderPathCountByplanName;
        Object[] finderArgs = new Object[]{planName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLAN_WHERE);
            boolean bindPlanName = false;
            if (planName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PLANNAME_PLANNAME_3);
            }
            else
            {
                bindPlanName = true;
                sb.append(_FINDER_COLUMN_PLANNAME_PLANNAME_2);
            }
            sb.append(_FINDER_COLUMN_PLANNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPlanName)
                {
                    queryPos.add(planName);
                }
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

    private static final String _FINDER_COLUMN_PLANNAME_PLANNAME_2 = "plan.planName = ? AND ";
    private static final String _FINDER_COLUMN_PLANNAME_PLANNAME_3 = "(plan.planName IS NULL OR plan.planName = '') AND ";
    private static final String _FINDER_COLUMN_PLANNAME_COMPANYID_2 = "plan.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByBillingIndex;
    private FinderPath _finderPathWithoutPaginationFindByBillingIndex;
    private FinderPath _finderPathCountByBillingIndex;


    /**
     * Returns all the plans where billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @return the matching plans
     */
    @Override
    public List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId)
    {
        return findByBillingIndex(billingPolicyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plans where billingPolicyIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of matching plans
     */
    @Override
    public List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end)
    {
        return findByBillingIndex(billingPolicyIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plans where billingPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plans
     */
    @Override
    public List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return findByBillingIndex(billingPolicyIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plans where billingPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plans
     */
    @Override
    public List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end, OrderByComparator<Plan> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBillingIndex;
                finderArgs = new Object[]{billingPolicyIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBillingIndex;
            finderArgs = new Object[]{billingPolicyIndex, companyId, start, end, orderByComparator};
        }
        List<Plan> list = null;
        if (useFinderCache)
        {
            list = (List<Plan>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Plan plan : list)
                {
                    if ((billingPolicyIndex != plan.getBillingPolicyIndex()) || (companyId != plan.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLAN_WHERE);
            sb.append(_FINDER_COLUMN_BILLINGINDEX_BILLINGPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_BILLINGINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billingPolicyIndex);
                queryPos.add(companyId);
                list = (List<Plan>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    @Override
    public Plan findByBillingIndex_First(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
            throws NoSuchPlanException
    {
        Plan plan = fetchByBillingIndex_First(billingPolicyIndex, companyId, orderByComparator);
        if (plan != null)
        {
            return plan;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("billingPolicyIndex=");
        sb.append(billingPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanException(sb.toString());
    }


    /**
     * Returns the first plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    @Override
    public Plan fetchByBillingIndex_First(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
    {
        List<Plan> list = findByBillingIndex(billingPolicyIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    @Override
    public Plan findByBillingIndex_Last(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator) throws NoSuchPlanException
    {
        Plan plan = fetchByBillingIndex_Last(billingPolicyIndex, companyId, orderByComparator);
        if (plan != null)
        {
            return plan;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("billingPolicyIndex=");
        sb.append(billingPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanException(sb.toString());
    }


    /**
     * Returns the last plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    @Override
    public Plan fetchByBillingIndex_Last(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
    {
        int count = countByBillingIndex(billingPolicyIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Plan> list = findByBillingIndex(billingPolicyIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plans before and after the current plan in the ordered set where
     * billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the primary key of the current plan
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan[] findByBillingIndex_PrevAndNext(long planIndex, long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
            throws NoSuchPlanException
    {
        Plan plan = findByPrimaryKey(planIndex);
        Session session = null;
        try
        {
            session = openSession();
            Plan[] array = new PlanImpl[3];
            array[0] = getByBillingIndex_PrevAndNext(session, plan, billingPolicyIndex, companyId, orderByComparator, true);
            array[1] = plan;
            array[2] = getByBillingIndex_PrevAndNext(session, plan, billingPolicyIndex, companyId, orderByComparator, false);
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


    protected Plan getByBillingIndex_PrevAndNext(Session session, Plan plan, long billingPolicyIndex, long companyId,
            OrderByComparator<Plan> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLAN_WHERE);
        sb.append(_FINDER_COLUMN_BILLINGINDEX_BILLINGPOLICYINDEX_2);
        sb.append(_FINDER_COLUMN_BILLINGINDEX_COMPANYID_2);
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
            sb.append(PlanModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(billingPolicyIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(plan))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Plan> list = query.list();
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
     * Removes all the plans where billingPolicyIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     */
    @Override
    public void removeByBillingIndex(long billingPolicyIndex, long companyId)
    {
        for (Plan plan : findByBillingIndex(billingPolicyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(plan);
        }
    }


    /**
     * Returns the number of plans where billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @return the number of matching plans
     */
    @Override
    public int countByBillingIndex(long billingPolicyIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBillingIndex;
        Object[] finderArgs = new Object[]{billingPolicyIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLAN_WHERE);
            sb.append(_FINDER_COLUMN_BILLINGINDEX_BILLINGPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_BILLINGINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billingPolicyIndex);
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

    private static final String _FINDER_COLUMN_BILLINGINDEX_BILLINGPOLICYINDEX_2 = "plan.billingPolicyIndex = ? AND ";
    private static final String _FINDER_COLUMN_BILLINGINDEX_COMPANYID_2 = "plan.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plans
     */
    @Override
    public List<Plan> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of matching plans
     */
    @Override
    public List<Plan> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plans
     */
    @Override
    public List<Plan> findByCompanyId(long companyId, int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plans
     */
    @Override
    public List<Plan> findByCompanyId(long companyId, int start, int end, OrderByComparator<Plan> orderByComparator, boolean useFinderCache)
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
        List<Plan> list = null;
        if (useFinderCache)
        {
            list = (List<Plan>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Plan plan : list)
                {
                    if (companyId != plan.getCompanyId())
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
            sb.append(_SQL_SELECT_PLAN_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Plan>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    @Override
    public Plan findByCompanyId_First(long companyId, OrderByComparator<Plan> orderByComparator) throws NoSuchPlanException
    {
        Plan plan = fetchByCompanyId_First(companyId, orderByComparator);
        if (plan != null)
        {
            return plan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanException(sb.toString());
    }


    /**
     * Returns the first plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    @Override
    public Plan fetchByCompanyId_First(long companyId, OrderByComparator<Plan> orderByComparator)
    {
        List<Plan> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    @Override
    public Plan findByCompanyId_Last(long companyId, OrderByComparator<Plan> orderByComparator) throws NoSuchPlanException
    {
        Plan plan = fetchByCompanyId_Last(companyId, orderByComparator);
        if (plan != null)
        {
            return plan;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanException(sb.toString());
    }


    /**
     * Returns the last plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    @Override
    public Plan fetchByCompanyId_Last(long companyId, OrderByComparator<Plan> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Plan> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plans before and after the current plan in the ordered set where
     * companyId = &#63;.
     *
     * @param planIndex the primary key of the current plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan[] findByCompanyId_PrevAndNext(long planIndex, long companyId, OrderByComparator<Plan> orderByComparator) throws NoSuchPlanException
    {
        Plan plan = findByPrimaryKey(planIndex);
        Session session = null;
        try
        {
            session = openSession();
            Plan[] array = new PlanImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, plan, companyId, orderByComparator, true);
            array[1] = plan;
            array[2] = getByCompanyId_PrevAndNext(session, plan, companyId, orderByComparator, false);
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


    protected Plan getByCompanyId_PrevAndNext(Session session, Plan plan, long companyId, OrderByComparator<Plan> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLAN_WHERE);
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
            sb.append(PlanModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(plan))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Plan> list = query.list();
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
     * Removes all the plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Plan plan : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(plan);
        }
    }


    /**
     * Returns the number of plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plans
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
            sb.append(_SQL_COUNT_PLAN_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "plan.companyId = ?";


    public PlanPersistenceImpl()
    {
        setModelClass(Plan.class);
        setModelImplClass(PlanImpl.class);
        setModelPKClass(long.class);
        setTable(PlanTable.INSTANCE);
    }


    /**
     * Caches the plan in the entity cache if it is enabled.
     *
     * @param plan the plan
     */
    @Override
    public void cacheResult(Plan plan)
    {
        entityCache.putResult(PlanImpl.class, plan.getPrimaryKey(), plan);
        finderCache.putResult(_finderPathFetchByplanName, new Object[]{plan.getPlanName(), plan.getCompanyId()}, plan);
    }


    /**
     * Caches the plans in the entity cache if it is enabled.
     *
     * @param plans the plans
     */
    @Override
    public void cacheResult(List<Plan> plans)
    {
        for (Plan plan : plans)
        {
            if (entityCache.getResult(PlanImpl.class, plan.getPrimaryKey()) == null)
            {
                cacheResult(plan);
            }
        }
    }


    /**
     * Clears the cache for all plans.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PlanImpl.class);
        finderCache.clearCache(PlanImpl.class);
    }


    /**
     * Clears the cache for the plan.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Plan plan)
    {
        entityCache.removeResult(PlanImpl.class, plan);
    }


    @Override
    public void clearCache(List<Plan> plans)
    {
        for (Plan plan : plans)
        {
            entityCache.removeResult(PlanImpl.class, plan);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PlanImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PlanImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PlanModelImpl planModelImpl)
    {
        Object[] args = new Object[]{planModelImpl.getPlanName(), planModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByplanName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByplanName, args, planModelImpl);
    }


    /**
     * Creates a new plan with the primary key. Does not add the plan to the database.
     *
     * @param planIndex the primary key for the new plan
     * @return the new plan
     */
    @Override
    public Plan create(long planIndex)
    {
        Plan plan = new PlanImpl();
        plan.setNew(true);
        plan.setPrimaryKey(planIndex);
        plan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return plan;
    }


    /**
     * Removes the plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param planIndex the primary key of the plan
     * @return the plan that was removed
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan remove(long planIndex) throws NoSuchPlanException
    {
        return remove((Serializable) planIndex);
    }


    /**
     * Removes the plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the plan
     * @return the plan that was removed
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan remove(Serializable primaryKey) throws NoSuchPlanException
    {
        Session session = null;
        try
        {
            session = openSession();
            Plan plan = (Plan) session.get(PlanImpl.class, primaryKey);
            if (plan == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(plan);
        }
        catch (NoSuchPlanException noSuchEntityException)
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
    protected Plan removeImpl(Plan plan)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(plan))
            {
                plan = (Plan) session.get(PlanImpl.class, plan.getPrimaryKeyObj());
            }
            if (plan != null)
            {
                session.delete(plan);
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
        if (plan != null)
        {
            clearCache(plan);
        }
        return plan;
    }


    @Override
    public Plan updateImpl(Plan plan)
    {
        boolean isNew = plan.isNew();
        if (!(plan instanceof PlanModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(plan.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(plan);
                throw new IllegalArgumentException("Implement ModelWrapper in plan proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Plan implementation " + plan.getClass());
        }
        PlanModelImpl planModelImpl = (PlanModelImpl) plan;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(plan);
            }
            else
            {
                plan = (Plan) session.merge(plan);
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
        entityCache.putResult(PlanImpl.class, planModelImpl, false, true);
        cacheUniqueFindersCache(planModelImpl);
        if (isNew)
        {
            plan.setNew(false);
        }
        plan.resetOriginalValues();
        return plan;
    }


    /**
     * Returns the plan with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the plan
     * @return the plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan findByPrimaryKey(Serializable primaryKey) throws NoSuchPlanException
    {
        Plan plan = fetchByPrimaryKey(primaryKey);
        if (plan == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPlanException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return plan;
    }


    /**
     * Returns the plan with the primary key or throws a <code>NoSuchPlanException</code>
     * if it could not be found.
     *
     * @param planIndex the primary key of the plan
     * @return the plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    @Override
    public Plan findByPrimaryKey(long planIndex) throws NoSuchPlanException
    {
        return findByPrimaryKey((Serializable) planIndex);
    }


    /**
     * Returns the plan with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param planIndex the primary key of the plan
     * @return the plan, or <code>null</code> if a plan with the primary key could not be
     *         found
     */
    @Override
    public Plan fetchByPrimaryKey(long planIndex)
    {
        return fetchByPrimaryKey((Serializable) planIndex);
    }


    /**
     * Returns all the plans.
     *
     * @return the plans
     */
    @Override
    public List<Plan> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of plans
     */
    @Override
    public List<Plan> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plans
     */
    @Override
    public List<Plan> findAll(int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plans
     */
    @Override
    public List<Plan> findAll(int start, int end, OrderByComparator<Plan> orderByComparator, boolean useFinderCache)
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
        List<Plan> list = null;
        if (useFinderCache)
        {
            list = (List<Plan>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PLAN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PLAN;
                sql = sql.concat(PlanModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Plan>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the plans from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Plan plan : findAll())
        {
            remove(plan);
        }
    }


    /**
     * Returns the number of plans.
     *
     * @return the number of plans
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
                Query query = session.createQuery(_SQL_COUNT_PLAN);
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
        return "planIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PLAN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PlanModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the plan persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PlanModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByplanName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByplanName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"planName", "companyId"}, true);
        _finderPathCountByplanName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByplanName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"planName", "companyId"}, false);
        _finderPathWithPaginationFindByBillingIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBillingIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"billingPolicyIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByBillingIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByBillingIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"billingPolicyIndex", "companyId"}, true);
        _finderPathCountByBillingIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBillingIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"billingPolicyIndex", "companyId"}, false);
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
        entityCache.removeCache(PlanImpl.class.getName());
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
    private static final String _SQL_SELECT_PLAN = "SELECT plan FROM Plan plan";
    private static final String _SQL_SELECT_PLAN_WHERE = "SELECT plan FROM Plan plan WHERE ";
    private static final String _SQL_COUNT_PLAN = "SELECT COUNT(plan) FROM Plan plan";
    private static final String _SQL_COUNT_PLAN_WHERE = "SELECT COUNT(plan) FROM Plan plan WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "plan.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Plan exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Plan exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PlanPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PlanModelArgumentsResolver implements ArgumentsResolver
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
            PlanModelImpl planModelImpl = (PlanModelImpl) baseModel;
            long columnBitmask = planModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(planModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= planModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(planModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PlanImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PlanTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PlanModelImpl planModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = planModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = planModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}