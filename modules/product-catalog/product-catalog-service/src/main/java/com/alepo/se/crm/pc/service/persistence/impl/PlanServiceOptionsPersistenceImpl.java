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

import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.PlanServiceOptionsTable;
import com.alepo.se.crm.pc.model.impl.PlanServiceOptionsImpl;
import com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl;
import com.alepo.se.crm.pc.service.persistence.PlanServiceOptionsPersistence;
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
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the plan service options service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PlanServiceOptionsPersistence.class, BasePersistence.class})
public class PlanServiceOptionsPersistenceImpl extends BasePersistenceImpl<PlanServiceOptions> implements PlanServiceOptionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PlanServiceOptionsUtil</code> to access the plan service options persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PlanServiceOptionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByPlanServiceOptionsEntity;
    private FinderPath _finderPathCountByPlanServiceOptionsEntity;


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
        if (planServiceOptions == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("planIndex=");
            sb.append(planIndex);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPlanServiceOptionsException(sb.toString());
        }
        return planServiceOptions;
    }


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
    {
        return fetchByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId, true);
    }


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{planIndex, serviceIndex, serviceOptionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByPlanServiceOptionsEntity, finderArgs);
        }
        if (result instanceof PlanServiceOptions)
        {
            PlanServiceOptions planServiceOptions = (PlanServiceOptions) result;
            if ((planIndex != planServiceOptions.getPlanIndex()) || (serviceIndex != planServiceOptions.getServiceIndex())
                    || (serviceOptionIndex != planServiceOptions.getServiceOptionIndex()) || (companyId != planServiceOptions.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                List<PlanServiceOptions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByPlanServiceOptionsEntity, finderArgs, list);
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
                                finderArgs = new Object[]{planIndex, serviceIndex, serviceOptionIndex, companyId};
                            }
                            _log.warn(
                                    "PlanServiceOptionsPersistenceImpl.fetchByPlanServiceOptionsEntity(long, long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PlanServiceOptions planServiceOptions = list.get(0);
                    result = planServiceOptions;
                    cacheResult(planServiceOptions);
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
            return (PlanServiceOptions) result;
        }
    }


    /**
     * Removes the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the plan service options that was removed
     */
    @Override
    public PlanServiceOptions removeByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = findByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
        return remove(planServiceOptions);
    }


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    @Override
    public int countByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanServiceOptionsEntity;
        Object[] finderArgs = new Object[]{planIndex, serviceIndex, serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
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

    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_PLANINDEX_2 = "planServiceOptions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEINDEX_2 = "planServiceOptions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_SERVICEOPTIONINDEX_2 = "planServiceOptions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSENTITY_COMPANYID_2 = "planServiceOptions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByPlanServiceOptionsByPlan;
    private FinderPath _finderPathWithoutPaginationFindByPlanServiceOptionsByPlan;
    private FinderPath _finderPathCountByPlanServiceOptionsByPlan;


    /**
     * Returns all the plan service optionses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        return findByPlanServiceOptionsByPlan(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan service optionses where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end)
    {
        return findByPlanServiceOptionsByPlan(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return findByPlanServiceOptionsByPlan(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanServiceOptionsByPlan;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanServiceOptionsByPlan;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<PlanServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<PlanServiceOptions>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanServiceOptions planServiceOptions : list)
                {
                    if ((planIndex != planServiceOptions.getPlanIndex()) || (companyId != planServiceOptions.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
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
                list = (List<PlanServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByPlanServiceOptionsByPlan_First(planIndex, companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        List<PlanServiceOptions> list = findByPlanServiceOptionsByPlan(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByPlanServiceOptionsByPlan_Last(planIndex, companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        int count = countByPlanServiceOptionsByPlan(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanServiceOptions> list = findByPlanServiceOptionsByPlan(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions[] findByPlanServiceOptionsByPlan_PrevAndNext(long planServiceOptionIndex, long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = findByPrimaryKey(planServiceOptionIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanServiceOptions[] array = new PlanServiceOptionsImpl[3];
            array[0] = getByPlanServiceOptionsByPlan_PrevAndNext(session, planServiceOptions, planIndex, companyId, orderByComparator, true);
            array[1] = planServiceOptions;
            array[2] = getByPlanServiceOptionsByPlan_PrevAndNext(session, planServiceOptions, planIndex, companyId, orderByComparator, false);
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


    protected PlanServiceOptions getByPlanServiceOptionsByPlan_PrevAndNext(Session session, PlanServiceOptions planServiceOptions, long planIndex,
            long companyId, OrderByComparator<PlanServiceOptions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
        sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_COMPANYID_2);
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
            sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planServiceOptions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanServiceOptions> list = query.list();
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
     * Removes all the plan service optionses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        for (PlanServiceOptions planServiceOptions : findByPlanServiceOptionsByPlan(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planServiceOptions);
        }
    }


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    @Override
    public int countByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanServiceOptionsByPlan;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_PLANINDEX_2 = "planServiceOptions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANSERVICEOPTIONSBYPLAN_COMPANYID_2 = "planServiceOptions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceOption;
    private FinderPath _finderPathWithoutPaginationFindByServiceOption;
    private FinderPath _finderPathCountByServiceOption;


    /**
     * Returns all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId)
    {
        return findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan service optionses where serviceOptionIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOption;
                finderArgs = new Object[]{serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOption;
            finderArgs = new Object[]{serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<PlanServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<PlanServiceOptions>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanServiceOptions planServiceOptions : list)
                {
                    if ((serviceOptionIndex != planServiceOptions.getServiceOptionIndex()) || (companyId != planServiceOptions.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                list = (List<PlanServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        List<PlanServiceOptions> list = findByServiceOption(serviceOptionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        int count = countByServiceOption(serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanServiceOptions> list = findByServiceOption(serviceOptionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions[] findByServiceOption_PrevAndNext(long planServiceOptionIndex, long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = findByPrimaryKey(planServiceOptionIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanServiceOptions[] array = new PlanServiceOptionsImpl[3];
            array[0] = getByServiceOption_PrevAndNext(session, planServiceOptions, serviceOptionIndex, companyId, orderByComparator, true);
            array[1] = planServiceOptions;
            array[2] = getByServiceOption_PrevAndNext(session, planServiceOptions, serviceOptionIndex, companyId, orderByComparator, false);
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


    protected PlanServiceOptions getByServiceOption_PrevAndNext(Session session, PlanServiceOptions planServiceOptions, long serviceOptionIndex,
            long companyId, OrderByComparator<PlanServiceOptions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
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
            sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planServiceOptions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanServiceOptions> list = query.list();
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
     * Removes all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOption(long serviceOptionIndex, long companyId)
    {
        for (PlanServiceOptions planServiceOptions : findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planServiceOptions);
        }
    }


    /**
     * Returns the number of plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    @Override
    public int countByServiceOption(long serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOption;
        Object[] finderArgs = new Object[]{serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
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

    private static final String _FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2 = "planServiceOptions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTION_COMPANYID_2 = "planServiceOptions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator,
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
        List<PlanServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<PlanServiceOptions>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanServiceOptions planServiceOptions : list)
                {
                    if (companyId != planServiceOptions.getCompanyId())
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
            sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PlanServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByCompanyId_First(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
            throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByCompanyId_First(companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByCompanyId_First(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        List<PlanServiceOptions> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    @Override
    public PlanServiceOptions findByCompanyId_Last(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
            throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByCompanyId_Last(companyId, orderByComparator);
        if (planServiceOptions != null)
        {
            return planServiceOptions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanServiceOptionsException(sb.toString());
    }


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    @Override
    public PlanServiceOptions fetchByCompanyId_Last(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanServiceOptions> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions[] findByCompanyId_PrevAndNext(long planServiceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = findByPrimaryKey(planServiceOptionIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanServiceOptions[] array = new PlanServiceOptionsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, planServiceOptions, companyId, orderByComparator, true);
            array[1] = planServiceOptions;
            array[2] = getByCompanyId_PrevAndNext(session, planServiceOptions, companyId, orderByComparator, false);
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


    protected PlanServiceOptions getByCompanyId_PrevAndNext(Session session, PlanServiceOptions planServiceOptions, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANSERVICEOPTIONS_WHERE);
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
            sb.append(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planServiceOptions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanServiceOptions> list = query.list();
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
     * Removes all the plan service optionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PlanServiceOptions planServiceOptions : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planServiceOptions);
        }
    }


    /**
     * Returns the number of plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan service optionses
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
            sb.append(_SQL_COUNT_PLANSERVICEOPTIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "planServiceOptions.companyId = ?";


    public PlanServiceOptionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("planServiceOptionIndex", "planserviceoptionindex");
        dbColumnNames.put("serviceIndex", "serviceindex");
        dbColumnNames.put("serviceOptionIndex", "serviceoptionindex");
        dbColumnNames.put("planIndex", "planindex");
        setDBColumnNames(dbColumnNames);
        setModelClass(PlanServiceOptions.class);
        setModelImplClass(PlanServiceOptionsImpl.class);
        setModelPKClass(long.class);
        setTable(PlanServiceOptionsTable.INSTANCE);
    }


    /**
     * Caches the plan service options in the entity cache if it is enabled.
     *
     * @param planServiceOptions the plan service options
     */
    @Override
    public void cacheResult(PlanServiceOptions planServiceOptions)
    {
        entityCache.putResult(PlanServiceOptionsImpl.class, planServiceOptions.getPrimaryKey(), planServiceOptions);
        finderCache
                .putResult(
                        _finderPathFetchByPlanServiceOptionsEntity, new Object[]{planServiceOptions.getPlanIndex(),
                                planServiceOptions.getServiceIndex(), planServiceOptions.getServiceOptionIndex(), planServiceOptions.getCompanyId()},
                        planServiceOptions);
    }


    /**
     * Caches the plan service optionses in the entity cache if it is enabled.
     *
     * @param planServiceOptionses the plan service optionses
     */
    @Override
    public void cacheResult(List<PlanServiceOptions> planServiceOptionses)
    {
        for (PlanServiceOptions planServiceOptions : planServiceOptionses)
        {
            if (entityCache.getResult(PlanServiceOptionsImpl.class, planServiceOptions.getPrimaryKey()) == null)
            {
                cacheResult(planServiceOptions);
            }
        }
    }


    /**
     * Clears the cache for all plan service optionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PlanServiceOptionsImpl.class);
        finderCache.clearCache(PlanServiceOptionsImpl.class);
    }


    /**
     * Clears the cache for the plan service options.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PlanServiceOptions planServiceOptions)
    {
        entityCache.removeResult(PlanServiceOptionsImpl.class, planServiceOptions);
    }


    @Override
    public void clearCache(List<PlanServiceOptions> planServiceOptionses)
    {
        for (PlanServiceOptions planServiceOptions : planServiceOptionses)
        {
            entityCache.removeResult(PlanServiceOptionsImpl.class, planServiceOptions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PlanServiceOptionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PlanServiceOptionsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PlanServiceOptionsModelImpl planServiceOptionsModelImpl)
    {
        Object[] args = new Object[]{planServiceOptionsModelImpl.getPlanIndex(), planServiceOptionsModelImpl.getServiceIndex(),
                planServiceOptionsModelImpl.getServiceOptionIndex(), planServiceOptionsModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByPlanServiceOptionsEntity, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByPlanServiceOptionsEntity, args, planServiceOptionsModelImpl);
    }


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    @Override
    public PlanServiceOptions create(long planServiceOptionIndex)
    {
        PlanServiceOptions planServiceOptions = new PlanServiceOptionsImpl();
        planServiceOptions.setNew(true);
        planServiceOptions.setPrimaryKey(planServiceOptionIndex);
        planServiceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planServiceOptions;
    }


    /**
     * Removes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions remove(long planServiceOptionIndex) throws NoSuchPlanServiceOptionsException
    {
        return remove((Serializable) planServiceOptionIndex);
    }


    /**
     * Removes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions remove(Serializable primaryKey) throws NoSuchPlanServiceOptionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            PlanServiceOptions planServiceOptions = (PlanServiceOptions) session.get(PlanServiceOptionsImpl.class, primaryKey);
            if (planServiceOptions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPlanServiceOptionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(planServiceOptions);
        }
        catch (NoSuchPlanServiceOptionsException noSuchEntityException)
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
    protected PlanServiceOptions removeImpl(PlanServiceOptions planServiceOptions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(planServiceOptions))
            {
                planServiceOptions = (PlanServiceOptions) session.get(PlanServiceOptionsImpl.class, planServiceOptions.getPrimaryKeyObj());
            }
            if (planServiceOptions != null)
            {
                session.delete(planServiceOptions);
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
        if (planServiceOptions != null)
        {
            clearCache(planServiceOptions);
        }
        return planServiceOptions;
    }


    @Override
    public PlanServiceOptions updateImpl(PlanServiceOptions planServiceOptions)
    {
        boolean isNew = planServiceOptions.isNew();
        if (!(planServiceOptions instanceof PlanServiceOptionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(planServiceOptions.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(planServiceOptions);
                throw new IllegalArgumentException("Implement ModelWrapper in planServiceOptions proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PlanServiceOptions implementation " + planServiceOptions.getClass());
        }
        PlanServiceOptionsModelImpl planServiceOptionsModelImpl = (PlanServiceOptionsModelImpl) planServiceOptions;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(planServiceOptions);
            }
            else
            {
                planServiceOptions = (PlanServiceOptions) session.merge(planServiceOptions);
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
        entityCache.putResult(PlanServiceOptionsImpl.class, planServiceOptionsModelImpl, false, true);
        cacheUniqueFindersCache(planServiceOptionsModelImpl);
        if (isNew)
        {
            planServiceOptions.setNew(false);
        }
        planServiceOptions.resetOriginalValues();
        return planServiceOptions;
    }


    /**
     * Returns the plan service options with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the plan service options
     * @return the plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions findByPrimaryKey(Serializable primaryKey) throws NoSuchPlanServiceOptionsException
    {
        PlanServiceOptions planServiceOptions = fetchByPrimaryKey(primaryKey);
        if (planServiceOptions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPlanServiceOptionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return planServiceOptions;
    }


    /**
     * Returns the plan service options with the primary key or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    @Override
    public PlanServiceOptions findByPrimaryKey(long planServiceOptionIndex) throws NoSuchPlanServiceOptionsException
    {
        return findByPrimaryKey((Serializable) planServiceOptionIndex);
    }


    /**
     * Returns the plan service options with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options, or <code>null</code> if a plan service options
     *         with the primary key could not be found
     */
    @Override
    public PlanServiceOptions fetchByPrimaryKey(long planServiceOptionIndex)
    {
        return fetchByPrimaryKey((Serializable) planServiceOptionIndex);
    }


    /**
     * Returns all the plan service optionses.
     *
     * @return the plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findAll(int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan service optionses
     */
    @Override
    public List<PlanServiceOptions> findAll(int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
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
        List<PlanServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<PlanServiceOptions>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PLANSERVICEOPTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PLANSERVICEOPTIONS;
                sql = sql.concat(PlanServiceOptionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PlanServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the plan service optionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PlanServiceOptions planServiceOptions : findAll())
        {
            remove(planServiceOptions);
        }
    }


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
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
                Query query = session.createQuery(_SQL_COUNT_PLANSERVICEOPTIONS);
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
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "planserviceoptionindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PLANSERVICEOPTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PlanServiceOptionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the plan service options persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PlanServiceOptionsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByPlanServiceOptionsEntity = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByPlanServiceOptionsEntity",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"planindex", "serviceindex", "serviceoptionindex", "companyId"}, true);
        _finderPathCountByPlanServiceOptionsEntity = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanServiceOptionsEntity",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"planindex", "serviceindex", "serviceoptionindex", "companyId"}, false);
        _finderPathWithPaginationFindByPlanServiceOptionsByPlan = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanServiceOptionsByPlan", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"planindex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanServiceOptionsByPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByPlanServiceOptionsByPlan", new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planindex", "companyId"},
                true);
        _finderPathCountByPlanServiceOptionsByPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanServiceOptionsByPlan",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planindex", "companyId"}, false);
        _finderPathWithPaginationFindByServiceOption = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceOption", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceoptionindex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByServiceOption",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"serviceoptionindex", "companyId"}, true);
        _finderPathCountByServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOption",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"serviceoptionindex", "companyId"}, false);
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
        entityCache.removeCache(PlanServiceOptionsImpl.class.getName());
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
    private static final String _SQL_SELECT_PLANSERVICEOPTIONS = "SELECT planServiceOptions FROM PlanServiceOptions planServiceOptions";
    private static final String _SQL_SELECT_PLANSERVICEOPTIONS_WHERE = "SELECT planServiceOptions FROM PlanServiceOptions planServiceOptions WHERE ";
    private static final String _SQL_COUNT_PLANSERVICEOPTIONS = "SELECT COUNT(planServiceOptions) FROM PlanServiceOptions planServiceOptions";
    private static final String _SQL_COUNT_PLANSERVICEOPTIONS_WHERE = "SELECT COUNT(planServiceOptions) FROM PlanServiceOptions planServiceOptions WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "planServiceOptions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PlanServiceOptions exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PlanServiceOptions exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PlanServiceOptionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"planServiceOptionIndex", "serviceIndex", "serviceOptionIndex", "planIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PlanServiceOptionsModelArgumentsResolver implements ArgumentsResolver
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
            PlanServiceOptionsModelImpl planServiceOptionsModelImpl = (PlanServiceOptionsModelImpl) baseModel;
            long columnBitmask = planServiceOptionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(planServiceOptionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= planServiceOptionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(planServiceOptionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PlanServiceOptionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PlanServiceOptionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PlanServiceOptionsModelImpl planServiceOptionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = planServiceOptionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = planServiceOptionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}