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

import com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException;
import com.alepo.se.crm.pc.model.RewardPointPolicies;
import com.alepo.se.crm.pc.model.RewardPointPoliciesTable;
import com.alepo.se.crm.pc.model.impl.RewardPointPoliciesImpl;
import com.alepo.se.crm.pc.model.impl.RewardPointPoliciesModelImpl;
import com.alepo.se.crm.pc.service.persistence.RewardPointPoliciesPersistence;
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
 * The persistence implementation for the reward point policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RewardPointPoliciesPersistence.class, BasePersistence.class})
public class RewardPointPoliciesPersistenceImpl extends BasePersistenceImpl<RewardPointPolicies> implements RewardPointPoliciesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RewardPointPoliciesUtil</code> to access the reward point policies
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RewardPointPoliciesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPlanIndex;
    private FinderPath _finderPathWithoutPaginationFindByPlanIndex;
    private FinderPath _finderPathCountByPlanIndex;


    /**
     * Returns all the reward point policieses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId)
    {
        return findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the reward point policieses where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return findByPlanIndex(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the reward point policieses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return findByPlanIndex(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the reward point policieses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache)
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
        List<RewardPointPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<RewardPointPolicies>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RewardPointPolicies rewardPointPolicies : list)
                {
                    if ((planIndex != rewardPointPolicies.getPlanIndex()) || (companyId != rewardPointPolicies.getCompanyId()))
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
            sb.append(_SQL_SELECT_REWARDPOINTPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RewardPointPoliciesModelImpl.ORDER_BY_JPQL);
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
                list = (List<RewardPointPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    @Override
    public RewardPointPolicies findByPlanIndex_First(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
        if (rewardPointPolicies != null)
        {
            return rewardPointPolicies;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRewardPointPoliciesException(sb.toString());
    }


    /**
     * Returns the first reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies, or <code>null</code> if a
     *         matching reward point policies could not be found
     */
    @Override
    public RewardPointPolicies fetchByPlanIndex_First(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        List<RewardPointPolicies> list = findByPlanIndex(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    @Override
    public RewardPointPolicies findByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
        if (rewardPointPolicies != null)
        {
            return rewardPointPolicies;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRewardPointPoliciesException(sb.toString());
    }


    /**
     * Returns the last reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies, or <code>null</code> if a matching
     *         reward point policies could not be found
     */
    @Override
    public RewardPointPolicies fetchByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        int count = countByPlanIndex(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RewardPointPolicies> list = findByPlanIndex(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the reward point policieses before and after the current reward point
     * policies in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param rewardPointPolicyIndex the primary key of the current reward point policies
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies[] findByPlanIndex_PrevAndNext(long rewardPointPolicyIndex, long planIndex, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = findByPrimaryKey(rewardPointPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            RewardPointPolicies[] array = new RewardPointPoliciesImpl[3];
            array[0] = getByPlanIndex_PrevAndNext(session, rewardPointPolicies, planIndex, companyId, orderByComparator, true);
            array[1] = rewardPointPolicies;
            array[2] = getByPlanIndex_PrevAndNext(session, rewardPointPolicies, planIndex, companyId, orderByComparator, false);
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


    protected RewardPointPolicies getByPlanIndex_PrevAndNext(Session session, RewardPointPolicies rewardPointPolicies, long planIndex, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_REWARDPOINTPOLICIES_WHERE);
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
            sb.append(RewardPointPoliciesModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(rewardPointPolicies))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RewardPointPolicies> list = query.list();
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
     * Removes all the reward point policieses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanIndex(long planIndex, long companyId)
    {
        for (RewardPointPolicies rewardPointPolicies : findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(rewardPointPolicies);
        }
    }


    /**
     * Returns the number of reward point policieses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching reward point policieses
     */
    @Override
    public int countByPlanIndex(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanIndex;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_REWARDPOINTPOLICIES_WHERE);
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

    private static final String _FINDER_COLUMN_PLANINDEX_PLANINDEX_2 = "rewardPointPolicies.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANINDEX_COMPANYID_2 = "rewardPointPolicies.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the reward point policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the reward point policieses where companyId =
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the reward point policieses where companyId =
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator,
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
        List<RewardPointPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<RewardPointPolicies>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RewardPointPolicies rewardPointPolicies : list)
                {
                    if (companyId != rewardPointPolicies.getCompanyId())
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
            sb.append(_SQL_SELECT_REWARDPOINTPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RewardPointPoliciesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RewardPointPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    @Override
    public RewardPointPolicies findByCompanyId_First(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = fetchByCompanyId_First(companyId, orderByComparator);
        if (rewardPointPolicies != null)
        {
            return rewardPointPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRewardPointPoliciesException(sb.toString());
    }


    /**
     * Returns the first reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies, or <code>null</code> if a
     *         matching reward point policies could not be found
     */
    @Override
    public RewardPointPolicies fetchByCompanyId_First(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        List<RewardPointPolicies> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    @Override
    public RewardPointPolicies findByCompanyId_Last(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = fetchByCompanyId_Last(companyId, orderByComparator);
        if (rewardPointPolicies != null)
        {
            return rewardPointPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRewardPointPoliciesException(sb.toString());
    }


    /**
     * Returns the last reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies, or <code>null</code> if a matching
     *         reward point policies could not be found
     */
    @Override
    public RewardPointPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RewardPointPolicies> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the reward point policieses before and after the current reward point
     * policies in the ordered set where companyId = &#63;.
     *
     * @param rewardPointPolicyIndex the primary key of the current reward point policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies[] findByCompanyId_PrevAndNext(long rewardPointPolicyIndex, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = findByPrimaryKey(rewardPointPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            RewardPointPolicies[] array = new RewardPointPoliciesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, rewardPointPolicies, companyId, orderByComparator, true);
            array[1] = rewardPointPolicies;
            array[2] = getByCompanyId_PrevAndNext(session, rewardPointPolicies, companyId, orderByComparator, false);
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


    protected RewardPointPolicies getByCompanyId_PrevAndNext(Session session, RewardPointPolicies rewardPointPolicies, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_REWARDPOINTPOLICIES_WHERE);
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
            sb.append(RewardPointPoliciesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(rewardPointPolicies))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RewardPointPolicies> list = query.list();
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
     * Removes all the reward point policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RewardPointPolicies rewardPointPolicies : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(rewardPointPolicies);
        }
    }


    /**
     * Returns the number of reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reward point policieses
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
            sb.append(_SQL_COUNT_REWARDPOINTPOLICIES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "rewardPointPolicies.companyId = ?";


    public RewardPointPoliciesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("rewardPointPolicyIndex", "RewardPointPolicyIndex");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("rewardPoints", "RewardPoints");
        dbColumnNames.put("amount", "Amount");
        setDBColumnNames(dbColumnNames);
        setModelClass(RewardPointPolicies.class);
        setModelImplClass(RewardPointPoliciesImpl.class);
        setModelPKClass(long.class);
        setTable(RewardPointPoliciesTable.INSTANCE);
    }


    /**
     * Caches the reward point policies in the entity cache if it is enabled.
     *
     * @param rewardPointPolicies the reward point policies
     */
    @Override
    public void cacheResult(RewardPointPolicies rewardPointPolicies)
    {
        entityCache.putResult(RewardPointPoliciesImpl.class, rewardPointPolicies.getPrimaryKey(), rewardPointPolicies);
    }


    /**
     * Caches the reward point policieses in the entity cache if it is enabled.
     *
     * @param rewardPointPolicieses the reward point policieses
     */
    @Override
    public void cacheResult(List<RewardPointPolicies> rewardPointPolicieses)
    {
        for (RewardPointPolicies rewardPointPolicies : rewardPointPolicieses)
        {
            if (entityCache.getResult(RewardPointPoliciesImpl.class, rewardPointPolicies.getPrimaryKey()) == null)
            {
                cacheResult(rewardPointPolicies);
            }
        }
    }


    /**
     * Clears the cache for all reward point policieses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(RewardPointPoliciesImpl.class);
        finderCache.clearCache(RewardPointPoliciesImpl.class);
    }


    /**
     * Clears the cache for the reward point policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RewardPointPolicies rewardPointPolicies)
    {
        entityCache.removeResult(RewardPointPoliciesImpl.class, rewardPointPolicies);
    }


    @Override
    public void clearCache(List<RewardPointPolicies> rewardPointPolicieses)
    {
        for (RewardPointPolicies rewardPointPolicies : rewardPointPolicieses)
        {
            entityCache.removeResult(RewardPointPoliciesImpl.class, rewardPointPolicies);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(RewardPointPoliciesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(RewardPointPoliciesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new reward point policies with the primary key. Does not add the reward
     * point policies to the database.
     *
     * @param rewardPointPolicyIndex the primary key for the new reward point policies
     * @return the new reward point policies
     */
    @Override
    public RewardPointPolicies create(long rewardPointPolicyIndex)
    {
        RewardPointPolicies rewardPointPolicies = new RewardPointPoliciesImpl();
        rewardPointPolicies.setNew(true);
        rewardPointPolicies.setPrimaryKey(rewardPointPolicyIndex);
        rewardPointPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return rewardPointPolicies;
    }


    /**
     * Removes the reward point policies with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies that was removed
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies remove(long rewardPointPolicyIndex) throws NoSuchRewardPointPoliciesException
    {
        return remove((Serializable) rewardPointPolicyIndex);
    }


    /**
     * Removes the reward point policies with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the reward point policies
     * @return the reward point policies that was removed
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies remove(Serializable primaryKey) throws NoSuchRewardPointPoliciesException
    {
        Session session = null;
        try
        {
            session = openSession();
            RewardPointPolicies rewardPointPolicies = (RewardPointPolicies) session.get(RewardPointPoliciesImpl.class, primaryKey);
            if (rewardPointPolicies == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRewardPointPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(rewardPointPolicies);
        }
        catch (NoSuchRewardPointPoliciesException noSuchEntityException)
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
    protected RewardPointPolicies removeImpl(RewardPointPolicies rewardPointPolicies)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(rewardPointPolicies))
            {
                rewardPointPolicies = (RewardPointPolicies) session.get(RewardPointPoliciesImpl.class, rewardPointPolicies.getPrimaryKeyObj());
            }
            if (rewardPointPolicies != null)
            {
                session.delete(rewardPointPolicies);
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
        if (rewardPointPolicies != null)
        {
            clearCache(rewardPointPolicies);
        }
        return rewardPointPolicies;
    }


    @Override
    public RewardPointPolicies updateImpl(RewardPointPolicies rewardPointPolicies)
    {
        boolean isNew = rewardPointPolicies.isNew();
        if (!(rewardPointPolicies instanceof RewardPointPoliciesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(rewardPointPolicies.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(rewardPointPolicies);
                throw new IllegalArgumentException("Implement ModelWrapper in rewardPointPolicies proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom RewardPointPolicies implementation " + rewardPointPolicies.getClass());
        }
        RewardPointPoliciesModelImpl rewardPointPoliciesModelImpl = (RewardPointPoliciesModelImpl) rewardPointPolicies;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(rewardPointPolicies);
            }
            else
            {
                rewardPointPolicies = (RewardPointPolicies) session.merge(rewardPointPolicies);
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
        entityCache.putResult(RewardPointPoliciesImpl.class, rewardPointPoliciesModelImpl, false, true);
        if (isNew)
        {
            rewardPointPolicies.setNew(false);
        }
        rewardPointPolicies.resetOriginalValues();
        return rewardPointPolicies;
    }


    /**
     * Returns the reward point policies with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the reward point policies
     * @return the reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies findByPrimaryKey(Serializable primaryKey) throws NoSuchRewardPointPoliciesException
    {
        RewardPointPolicies rewardPointPolicies = fetchByPrimaryKey(primaryKey);
        if (rewardPointPolicies == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRewardPointPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return rewardPointPolicies;
    }


    /**
     * Returns the reward point policies with the primary key or throws a
     * <code>NoSuchRewardPointPoliciesException</code> if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    @Override
    public RewardPointPolicies findByPrimaryKey(long rewardPointPolicyIndex) throws NoSuchRewardPointPoliciesException
    {
        return findByPrimaryKey((Serializable) rewardPointPolicyIndex);
    }


    /**
     * Returns the reward point policies with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies, or <code>null</code> if a reward point policies
     *         with the primary key could not be found
     */
    @Override
    public RewardPointPolicies fetchByPrimaryKey(long rewardPointPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) rewardPointPolicyIndex);
    }


    /**
     * Returns all the reward point policieses.
     *
     * @return the reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findAll(int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of reward point policieses
     */
    @Override
    public List<RewardPointPolicies> findAll(int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache)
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
        List<RewardPointPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<RewardPointPolicies>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_REWARDPOINTPOLICIES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_REWARDPOINTPOLICIES;
                sql = sql.concat(RewardPointPoliciesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RewardPointPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the reward point policieses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RewardPointPolicies rewardPointPolicies : findAll())
        {
            remove(rewardPointPolicies);
        }
    }


    /**
     * Returns the number of reward point policieses.
     *
     * @return the number of reward point policieses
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
                Query query = session.createQuery(_SQL_COUNT_REWARDPOINTPOLICIES);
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
        return "RewardPointPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_REWARDPOINTPOLICIES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RewardPointPoliciesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the reward point policies persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new RewardPointPoliciesModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(RewardPointPoliciesImpl.class.getName());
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
    private static final String _SQL_SELECT_REWARDPOINTPOLICIES = "SELECT rewardPointPolicies FROM RewardPointPolicies rewardPointPolicies";
    private static final String _SQL_SELECT_REWARDPOINTPOLICIES_WHERE = "SELECT rewardPointPolicies FROM RewardPointPolicies rewardPointPolicies WHERE ";
    private static final String _SQL_COUNT_REWARDPOINTPOLICIES = "SELECT COUNT(rewardPointPolicies) FROM RewardPointPolicies rewardPointPolicies";
    private static final String _SQL_COUNT_REWARDPOINTPOLICIES_WHERE = "SELECT COUNT(rewardPointPolicies) FROM RewardPointPolicies rewardPointPolicies WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "rewardPointPolicies.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RewardPointPolicies exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RewardPointPolicies exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RewardPointPoliciesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"rewardPointPolicyIndex", "planIndex", "rewardPoints", "amount"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RewardPointPoliciesModelArgumentsResolver implements ArgumentsResolver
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
            RewardPointPoliciesModelImpl rewardPointPoliciesModelImpl = (RewardPointPoliciesModelImpl) baseModel;
            long columnBitmask = rewardPointPoliciesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(rewardPointPoliciesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= rewardPointPoliciesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(rewardPointPoliciesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RewardPointPoliciesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RewardPointPoliciesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RewardPointPoliciesModelImpl rewardPointPoliciesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = rewardPointPoliciesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = rewardPointPoliciesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}