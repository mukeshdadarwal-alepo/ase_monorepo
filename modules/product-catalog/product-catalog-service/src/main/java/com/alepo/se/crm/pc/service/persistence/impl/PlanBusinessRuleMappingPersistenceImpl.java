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

import com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMappingTable;
import com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingImpl;
import com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl;
import com.alepo.se.crm.pc.service.persistence.PlanBusinessRuleMappingPersistence;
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
 * The persistence implementation for the plan business rule mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PlanBusinessRuleMappingPersistence.class, BasePersistence.class})
public class PlanBusinessRuleMappingPersistenceImpl extends BasePersistenceImpl<PlanBusinessRuleMapping> implements PlanBusinessRuleMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PlanBusinessRuleMappingUtil</code> to access the plan business rule mapping
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PlanBusinessRuleMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPlanIndex;
    private FinderPath _finderPathWithoutPaginationFindByPlanIndex;
    private FinderPath _finderPathCountByPlanIndex;

    /**
     * Returns all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId)
    {
        return findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan business rule mappings where planIndex = &#63; and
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return findByPlanIndex(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return findByPlanIndex(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanIndex;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanIndex;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<PlanBusinessRuleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanBusinessRuleMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanBusinessRuleMapping planBusinessRuleMapping : list)
                {
                    if ((planIndex != planBusinessRuleMapping.getPlanIndex()) || (companyId != planBusinessRuleMapping.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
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
                list = (List<PlanBusinessRuleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByPlanIndex_First(long planIndex, long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByPlanIndex_First(long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        List<PlanBusinessRuleMapping> list = findByPlanIndex(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        int count = countByPlanIndex(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanBusinessRuleMapping> list = findByPlanIndex(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping[] findByPlanIndex_PrevAndNext(long planRuleMappingIndex, long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = findByPrimaryKey(planRuleMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanBusinessRuleMapping[] array = new PlanBusinessRuleMappingImpl[3];
            array[0] = getByPlanIndex_PrevAndNext(session, planBusinessRuleMapping, planIndex, companyId, orderByComparator, true);
            array[1] = planBusinessRuleMapping;
            array[2] = getByPlanIndex_PrevAndNext(session, planBusinessRuleMapping, planIndex, companyId, orderByComparator, false);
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


    protected PlanBusinessRuleMapping getByPlanIndex_PrevAndNext(Session session, PlanBusinessRuleMapping planBusinessRuleMapping, long planIndex,
            long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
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
            sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planBusinessRuleMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanBusinessRuleMapping> list = query.list();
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
     * Removes all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanIndex(long planIndex, long companyId)
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planBusinessRuleMapping);
        }
    }


    /**
     * Returns the number of plan business rule mappings where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    @Override
    public int countByPlanIndex(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanIndex;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLANBUSINESSRULEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_PLANINDEX_PLANINDEX_2 = "planBusinessRuleMapping.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANINDEX_COMPANYID_2 = "planBusinessRuleMapping.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByBusinessRuleIndex;
    private FinderPath _finderPathWithoutPaginationFindByBusinessRuleIndex;
    private FinderPath _finderPathCountByBusinessRuleIndex;

    /**
     * Returns all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        return findByBusinessRuleIndex(businessRuleIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan business rule mappings where businessRuleIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end)
    {
        return findByBusinessRuleIndex(businessRuleIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return findByBusinessRuleIndex(businessRuleIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBusinessRuleIndex;
                finderArgs = new Object[]{businessRuleIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBusinessRuleIndex;
            finderArgs = new Object[]{businessRuleIndex, companyId, start, end, orderByComparator};
        }
        List<PlanBusinessRuleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanBusinessRuleMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanBusinessRuleMapping planBusinessRuleMapping : list)
                {
                    if ((businessRuleIndex != planBusinessRuleMapping.getBusinessRuleIndex())
                            || (companyId != planBusinessRuleMapping.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_BUSINESSRULEINDEX_2);
            sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(businessRuleIndex);
                queryPos.add(companyId);
                list = (List<PlanBusinessRuleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByBusinessRuleIndex_First(businessRuleIndex, companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("businessRuleIndex=");
        sb.append(businessRuleIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        List<PlanBusinessRuleMapping> list = findByBusinessRuleIndex(businessRuleIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByBusinessRuleIndex_Last(businessRuleIndex, companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("businessRuleIndex=");
        sb.append(businessRuleIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        int count = countByBusinessRuleIndex(businessRuleIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanBusinessRuleMapping> list = findByBusinessRuleIndex(businessRuleIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where businessRuleIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping[] findByBusinessRuleIndex_PrevAndNext(long planRuleMappingIndex, long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = findByPrimaryKey(planRuleMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanBusinessRuleMapping[] array = new PlanBusinessRuleMappingImpl[3];
            array[0] = getByBusinessRuleIndex_PrevAndNext(session, planBusinessRuleMapping, businessRuleIndex, companyId, orderByComparator, true);
            array[1] = planBusinessRuleMapping;
            array[2] = getByBusinessRuleIndex_PrevAndNext(session, planBusinessRuleMapping, businessRuleIndex, companyId, orderByComparator, false);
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


    protected PlanBusinessRuleMapping getByBusinessRuleIndex_PrevAndNext(Session session, PlanBusinessRuleMapping planBusinessRuleMapping,
            long businessRuleIndex, long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_BUSINESSRULEINDEX_2);
        sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_COMPANYID_2);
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
            sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(businessRuleIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planBusinessRuleMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanBusinessRuleMapping> list = query.list();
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
     * Removes all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     */
    @Override
    public void removeByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : findByBusinessRuleIndex(businessRuleIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(planBusinessRuleMapping);
        }
    }


    /**
     * Returns the number of plan business rule mappings where businessRuleIndex = &#63;
     * and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    @Override
    public int countByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBusinessRuleIndex;
        Object[] finderArgs = new Object[]{businessRuleIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLANBUSINESSRULEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_BUSINESSRULEINDEX_2);
            sb.append(_FINDER_COLUMN_BUSINESSRULEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(businessRuleIndex);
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

    private static final String _FINDER_COLUMN_BUSINESSRULEINDEX_BUSINESSRULEINDEX_2 = "planBusinessRuleMapping.businessRuleIndex = ? AND ";
    private static final String _FINDER_COLUMN_BUSINESSRULEINDEX_COMPANYID_2 = "planBusinessRuleMapping.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;

    /**
     * Returns all the plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan business rule mappings where companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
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
        List<PlanBusinessRuleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanBusinessRuleMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanBusinessRuleMapping planBusinessRuleMapping : list)
                {
                    if (companyId != planBusinessRuleMapping.getCompanyId())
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
            sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PlanBusinessRuleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByCompanyId_First(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByCompanyId_First(companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByCompanyId_First(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        List<PlanBusinessRuleMapping> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByCompanyId_Last(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByCompanyId_Last(companyId, orderByComparator);
        if (planBusinessRuleMapping != null)
        {
            return planBusinessRuleMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanBusinessRuleMappingException(sb.toString());
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByCompanyId_Last(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanBusinessRuleMapping> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping[] findByCompanyId_PrevAndNext(long planRuleMappingIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = findByPrimaryKey(planRuleMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanBusinessRuleMapping[] array = new PlanBusinessRuleMappingImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, planBusinessRuleMapping, companyId, orderByComparator, true);
            array[1] = planBusinessRuleMapping;
            array[2] = getByCompanyId_PrevAndNext(session, planBusinessRuleMapping, companyId, orderByComparator, false);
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


    protected PlanBusinessRuleMapping getByCompanyId_PrevAndNext(Session session, PlanBusinessRuleMapping planBusinessRuleMapping, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE);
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
            sb.append(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planBusinessRuleMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanBusinessRuleMapping> list = query.list();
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
     * Removes all the plan business rule mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planBusinessRuleMapping);
        }
    }


    /**
     * Returns the number of plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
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
            sb.append(_SQL_COUNT_PLANBUSINESSRULEMAPPING_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "planBusinessRuleMapping.companyId = ?";

    public PlanBusinessRuleMappingPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("planRuleMappingIndex", "PlanRuleMappingIndex");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("businessRuleIndex", "BusinessRuleIndex");
        dbColumnNames.put("ruleCombinationLogic", "RuleCombinationLogic");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("createDate", "CreateDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(PlanBusinessRuleMapping.class);
        setModelImplClass(PlanBusinessRuleMappingImpl.class);
        setModelPKClass(long.class);
        setTable(PlanBusinessRuleMappingTable.INSTANCE);
    }


    /**
     * Caches the plan business rule mapping in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     */
    @Override
    public void cacheResult(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        dummyEntityCache.putResult(PlanBusinessRuleMappingImpl.class, planBusinessRuleMapping.getPrimaryKey(), planBusinessRuleMapping);
    }


    /**
     * Caches the plan business rule mappings in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMappings the plan business rule mappings
     */
    @Override
    public void cacheResult(List<PlanBusinessRuleMapping> planBusinessRuleMappings)
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : planBusinessRuleMappings)
        {
            if (dummyEntityCache.getResult(PlanBusinessRuleMappingImpl.class, planBusinessRuleMapping.getPrimaryKey()) == null)
            {
                cacheResult(planBusinessRuleMapping);
            }
        }
    }


    /**
     * Clears the cache for all plan business rule mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PlanBusinessRuleMappingImpl.class);
        dummyFinderCache.clearCache(PlanBusinessRuleMappingImpl.class);
    }


    /**
     * Clears the cache for the plan business rule mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        dummyEntityCache.removeResult(PlanBusinessRuleMappingImpl.class, planBusinessRuleMapping);
    }


    @Override
    public void clearCache(List<PlanBusinessRuleMapping> planBusinessRuleMappings)
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : planBusinessRuleMappings)
        {
            dummyEntityCache.removeResult(PlanBusinessRuleMappingImpl.class, planBusinessRuleMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PlanBusinessRuleMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PlanBusinessRuleMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    @Override
    public PlanBusinessRuleMapping create(long planRuleMappingIndex)
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = new PlanBusinessRuleMappingImpl();
        planBusinessRuleMapping.setNew(true);
        planBusinessRuleMapping.setPrimaryKey(planRuleMappingIndex);
        planBusinessRuleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planBusinessRuleMapping;
    }


    /**
     * Removes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping remove(long planRuleMappingIndex) throws NoSuchPlanBusinessRuleMappingException
    {
        return remove((Serializable) planRuleMappingIndex);
    }


    /**
     * Removes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping remove(Serializable primaryKey) throws NoSuchPlanBusinessRuleMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            PlanBusinessRuleMapping planBusinessRuleMapping = (PlanBusinessRuleMapping) session.get(PlanBusinessRuleMappingImpl.class, primaryKey);
            if (planBusinessRuleMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPlanBusinessRuleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(planBusinessRuleMapping);
        }
        catch (NoSuchPlanBusinessRuleMappingException noSuchEntityException)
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
    protected PlanBusinessRuleMapping removeImpl(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(planBusinessRuleMapping))
            {
                planBusinessRuleMapping = (PlanBusinessRuleMapping) session.get(PlanBusinessRuleMappingImpl.class,
                        planBusinessRuleMapping.getPrimaryKeyObj());
            }
            if (planBusinessRuleMapping != null)
            {
                session.delete(planBusinessRuleMapping);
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
        if (planBusinessRuleMapping != null)
        {
            clearCache(planBusinessRuleMapping);
        }
        return planBusinessRuleMapping;
    }


    @Override
    public PlanBusinessRuleMapping updateImpl(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        boolean isNew = planBusinessRuleMapping.isNew();
        if (!(planBusinessRuleMapping instanceof PlanBusinessRuleMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(planBusinessRuleMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(planBusinessRuleMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in planBusinessRuleMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PlanBusinessRuleMapping implementation " + planBusinessRuleMapping.getClass());
        }
        PlanBusinessRuleMappingModelImpl planBusinessRuleMappingModelImpl = (PlanBusinessRuleMappingModelImpl) planBusinessRuleMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(planBusinessRuleMapping);
            }
            else
            {
                planBusinessRuleMapping = (PlanBusinessRuleMapping) session.merge(planBusinessRuleMapping);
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
        dummyEntityCache.putResult(PlanBusinessRuleMappingImpl.class, planBusinessRuleMappingModelImpl, false, true);
        if (isNew)
        {
            planBusinessRuleMapping.setNew(false);
        }
        planBusinessRuleMapping.resetOriginalValues();
        return planBusinessRuleMapping;
    }


    /**
     * Returns the plan business rule mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchPlanBusinessRuleMappingException
    {
        PlanBusinessRuleMapping planBusinessRuleMapping = fetchByPrimaryKey(primaryKey);
        if (planBusinessRuleMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPlanBusinessRuleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return planBusinessRuleMapping;
    }


    /**
     * Returns the plan business rule mapping with the primary key or throws a
     * <code>NoSuchPlanBusinessRuleMappingException</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping findByPrimaryKey(long planRuleMappingIndex) throws NoSuchPlanBusinessRuleMappingException
    {
        return findByPrimaryKey((Serializable) planRuleMappingIndex);
    }


    /**
     * Returns the plan business rule mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping, or <code>null</code> if a plan business
     *         rule mapping with the primary key could not be found
     */
    @Override
    public PlanBusinessRuleMapping fetchByPrimaryKey(long planRuleMappingIndex)
    {
        return fetchByPrimaryKey((Serializable) planRuleMappingIndex);
    }


    /**
     * Returns all the plan business rule mappings.
     *
     * @return the plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findAll(int start, int end, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan business rule mappings
     */
    @Override
    public List<PlanBusinessRuleMapping> findAll(int start, int end, OrderByComparator<PlanBusinessRuleMapping> orderByComparator,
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
        List<PlanBusinessRuleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanBusinessRuleMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PLANBUSINESSRULEMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PLANBUSINESSRULEMAPPING;
                sql = sql.concat(PlanBusinessRuleMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PlanBusinessRuleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the plan business rule mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PlanBusinessRuleMapping planBusinessRuleMapping : findAll())
        {
            remove(planBusinessRuleMapping);
        }
    }


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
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
                Query query = session.createQuery(_SQL_COUNT_PLANBUSINESSRULEMAPPING);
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
        return "PlanRuleMappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PLANBUSINESSRULEMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PlanBusinessRuleMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the plan business rule mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PlanBusinessRuleMappingModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPlanIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PlanIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPlanIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanIndex", "companyId"}, true);
        _finderPathCountByPlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanIndex", "companyId"}, false);
        _finderPathWithPaginationFindByBusinessRuleIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBusinessRuleIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"BusinessRuleIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByBusinessRuleIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByBusinessRuleIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"BusinessRuleIndex", "companyId"}, true);
        _finderPathCountByBusinessRuleIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBusinessRuleIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"BusinessRuleIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(PlanBusinessRuleMappingImpl.class.getName());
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
    private static final String _SQL_SELECT_PLANBUSINESSRULEMAPPING = "SELECT planBusinessRuleMapping FROM PlanBusinessRuleMapping planBusinessRuleMapping";
    private static final String _SQL_SELECT_PLANBUSINESSRULEMAPPING_WHERE = "SELECT planBusinessRuleMapping FROM PlanBusinessRuleMapping planBusinessRuleMapping WHERE ";
    private static final String _SQL_COUNT_PLANBUSINESSRULEMAPPING = "SELECT COUNT(planBusinessRuleMapping) FROM PlanBusinessRuleMapping planBusinessRuleMapping";
    private static final String _SQL_COUNT_PLANBUSINESSRULEMAPPING_WHERE = "SELECT COUNT(planBusinessRuleMapping) FROM PlanBusinessRuleMapping planBusinessRuleMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "planBusinessRuleMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PlanBusinessRuleMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PlanBusinessRuleMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PlanBusinessRuleMappingPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"planRuleMappingIndex", "planIndex", "businessRuleIndex", "ruleCombinationLogic", "priority", "createDate"});

    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PlanBusinessRuleMappingModelArgumentsResolver implements ArgumentsResolver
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
            PlanBusinessRuleMappingModelImpl planBusinessRuleMappingModelImpl = (PlanBusinessRuleMappingModelImpl) baseModel;
            long columnBitmask = planBusinessRuleMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(planBusinessRuleMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= planBusinessRuleMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(planBusinessRuleMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PlanBusinessRuleMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PlanBusinessRuleMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PlanBusinessRuleMappingModelImpl planBusinessRuleMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = planBusinessRuleMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = planBusinessRuleMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}