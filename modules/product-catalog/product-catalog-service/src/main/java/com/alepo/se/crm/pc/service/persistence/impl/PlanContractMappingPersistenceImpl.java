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

import com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.model.PlanContractMappingTable;
import com.alepo.se.crm.pc.model.impl.PlanContractMappingImpl;
import com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl;
import com.alepo.se.crm.pc.service.persistence.PlanContractMappingPersistence;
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
 * The persistence implementation for the plan contract mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PlanContractMappingPersistence.class, BasePersistence.class})
public class PlanContractMappingPersistenceImpl extends BasePersistenceImpl<PlanContractMapping> implements PlanContractMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PlanContractMappingUtil</code> to access the plan contract mapping
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PlanContractMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPlanContracts;
    private FinderPath _finderPathWithoutPaginationFindByPlanContracts;
    private FinderPath _finderPathCountByPlanContracts;


    /**
     * Returns all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId)
    {
        return findByPlanContracts(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan contract mappings where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end)
    {
        return findByPlanContracts(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return findByPlanContracts(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanContracts;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanContracts;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<PlanContractMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanContractMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanContractMapping planContractMapping : list)
                {
                    if ((planIndex != planContractMapping.getPlanIndex()) || (companyId != planContractMapping.getCompanyId()))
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
            sb.append(_SQL_SELECT_PLANCONTRACTMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANCONTRACTS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCONTRACTS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanContractMappingModelImpl.ORDER_BY_JPQL);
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
                list = (List<PlanContractMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    @Override
    public PlanContractMapping findByPlanContracts_First(long planIndex, long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = fetchByPlanContracts_First(planIndex, companyId, orderByComparator);
        if (planContractMapping != null)
        {
            return planContractMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanContractMappingException(sb.toString());
    }


    /**
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    @Override
    public PlanContractMapping fetchByPlanContracts_First(long planIndex, long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        List<PlanContractMapping> list = findByPlanContracts(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    @Override
    public PlanContractMapping findByPlanContracts_Last(long planIndex, long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = fetchByPlanContracts_Last(planIndex, companyId, orderByComparator);
        if (planContractMapping != null)
        {
            return planContractMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanContractMappingException(sb.toString());
    }


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    @Override
    public PlanContractMapping fetchByPlanContracts_Last(long planIndex, long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        int count = countByPlanContracts(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanContractMapping> list = findByPlanContracts(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping[] findByPlanContracts_PrevAndNext(long planContractMappingIndex, long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = findByPrimaryKey(planContractMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanContractMapping[] array = new PlanContractMappingImpl[3];
            array[0] = getByPlanContracts_PrevAndNext(session, planContractMapping, planIndex, companyId, orderByComparator, true);
            array[1] = planContractMapping;
            array[2] = getByPlanContracts_PrevAndNext(session, planContractMapping, planIndex, companyId, orderByComparator, false);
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


    protected PlanContractMapping getByPlanContracts_PrevAndNext(Session session, PlanContractMapping planContractMapping, long planIndex,
            long companyId, OrderByComparator<PlanContractMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANCONTRACTMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_PLANCONTRACTS_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_PLANCONTRACTS_COMPANYID_2);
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
            sb.append(PlanContractMappingModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planContractMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanContractMapping> list = query.list();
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
     * Removes all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanContracts(long planIndex, long companyId)
    {
        for (PlanContractMapping planContractMapping : findByPlanContracts(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planContractMapping);
        }
    }


    /**
     * Returns the number of plan contract mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
     */
    @Override
    public int countByPlanContracts(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanContracts;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PLANCONTRACTMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANCONTRACTS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCONTRACTS_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_PLANCONTRACTS_PLANINDEX_2 = "planContractMapping.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANCONTRACTS_COMPANYID_2 = "planContractMapping.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<PlanContractMapping> orderByComparator,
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
        List<PlanContractMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanContractMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PlanContractMapping planContractMapping : list)
                {
                    if (companyId != planContractMapping.getCompanyId())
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
            sb.append(_SQL_SELECT_PLANCONTRACTMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PlanContractMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PlanContractMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    @Override
    public PlanContractMapping findByCompanyId_First(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = fetchByCompanyId_First(companyId, orderByComparator);
        if (planContractMapping != null)
        {
            return planContractMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanContractMappingException(sb.toString());
    }


    /**
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    @Override
    public PlanContractMapping fetchByCompanyId_First(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        List<PlanContractMapping> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    @Override
    public PlanContractMapping findByCompanyId_Last(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = fetchByCompanyId_Last(companyId, orderByComparator);
        if (planContractMapping != null)
        {
            return planContractMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPlanContractMappingException(sb.toString());
    }


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    @Override
    public PlanContractMapping fetchByCompanyId_Last(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PlanContractMapping> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping[] findByCompanyId_PrevAndNext(long planContractMappingIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = findByPrimaryKey(planContractMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            PlanContractMapping[] array = new PlanContractMappingImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, planContractMapping, companyId, orderByComparator, true);
            array[1] = planContractMapping;
            array[2] = getByCompanyId_PrevAndNext(session, planContractMapping, companyId, orderByComparator, false);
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


    protected PlanContractMapping getByCompanyId_PrevAndNext(Session session, PlanContractMapping planContractMapping, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLANCONTRACTMAPPING_WHERE);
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
            sb.append(PlanContractMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(planContractMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PlanContractMapping> list = query.list();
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
     * Removes all the plan contract mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PlanContractMapping planContractMapping : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(planContractMapping);
        }
    }


    /**
     * Returns the number of plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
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
            sb.append(_SQL_COUNT_PLANCONTRACTMAPPING_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "planContractMapping.companyId = ?";


    public PlanContractMappingPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("planContractMappingIndex", "PlanContractMappingIndex");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("contractIndex", "ContractIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(PlanContractMapping.class);
        setModelImplClass(PlanContractMappingImpl.class);
        setModelPKClass(long.class);
        setTable(PlanContractMappingTable.INSTANCE);
    }


    /**
     * Caches the plan contract mapping in the entity cache if it is enabled.
     *
     * @param planContractMapping the plan contract mapping
     */
    @Override
    public void cacheResult(PlanContractMapping planContractMapping)
    {
        entityCache.putResult(PlanContractMappingImpl.class, planContractMapping.getPrimaryKey(), planContractMapping);
    }


    /**
     * Caches the plan contract mappings in the entity cache if it is enabled.
     *
     * @param planContractMappings the plan contract mappings
     */
    @Override
    public void cacheResult(List<PlanContractMapping> planContractMappings)
    {
        for (PlanContractMapping planContractMapping : planContractMappings)
        {
            if (entityCache.getResult(PlanContractMappingImpl.class, planContractMapping.getPrimaryKey()) == null)
            {
                cacheResult(planContractMapping);
            }
        }
    }


    /**
     * Clears the cache for all plan contract mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PlanContractMappingImpl.class);
        finderCache.clearCache(PlanContractMappingImpl.class);
    }


    /**
     * Clears the cache for the plan contract mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PlanContractMapping planContractMapping)
    {
        entityCache.removeResult(PlanContractMappingImpl.class, planContractMapping);
    }


    @Override
    public void clearCache(List<PlanContractMapping> planContractMappings)
    {
        for (PlanContractMapping planContractMapping : planContractMappings)
        {
            entityCache.removeResult(PlanContractMappingImpl.class, planContractMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PlanContractMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PlanContractMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new plan contract mapping with the primary key. Does not add the plan
     * contract mapping to the database.
     *
     * @param planContractMappingIndex the primary key for the new plan contract mapping
     * @return the new plan contract mapping
     */
    @Override
    public PlanContractMapping create(long planContractMappingIndex)
    {
        PlanContractMapping planContractMapping = new PlanContractMappingImpl();
        planContractMapping.setNew(true);
        planContractMapping.setPrimaryKey(planContractMappingIndex);
        planContractMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planContractMapping;
    }


    /**
     * Removes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping remove(long planContractMappingIndex) throws NoSuchPlanContractMappingException
    {
        return remove((Serializable) planContractMappingIndex);
    }


    /**
     * Removes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping remove(Serializable primaryKey) throws NoSuchPlanContractMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            PlanContractMapping planContractMapping = (PlanContractMapping) session.get(PlanContractMappingImpl.class, primaryKey);
            if (planContractMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPlanContractMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(planContractMapping);
        }
        catch (NoSuchPlanContractMappingException noSuchEntityException)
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
    protected PlanContractMapping removeImpl(PlanContractMapping planContractMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(planContractMapping))
            {
                planContractMapping = (PlanContractMapping) session.get(PlanContractMappingImpl.class, planContractMapping.getPrimaryKeyObj());
            }
            if (planContractMapping != null)
            {
                session.delete(planContractMapping);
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
        if (planContractMapping != null)
        {
            clearCache(planContractMapping);
        }
        return planContractMapping;
    }


    @Override
    public PlanContractMapping updateImpl(PlanContractMapping planContractMapping)
    {
        boolean isNew = planContractMapping.isNew();
        if (!(planContractMapping instanceof PlanContractMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(planContractMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(planContractMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in planContractMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PlanContractMapping implementation " + planContractMapping.getClass());
        }
        PlanContractMappingModelImpl planContractMappingModelImpl = (PlanContractMappingModelImpl) planContractMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(planContractMapping);
            }
            else
            {
                planContractMapping = (PlanContractMapping) session.merge(planContractMapping);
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
        entityCache.putResult(PlanContractMappingImpl.class, planContractMappingModelImpl, false, true);
        if (isNew)
        {
            planContractMapping.setNew(false);
        }
        planContractMapping.resetOriginalValues();
        return planContractMapping;
    }


    /**
     * Returns the plan contract mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchPlanContractMappingException
    {
        PlanContractMapping planContractMapping = fetchByPrimaryKey(primaryKey);
        if (planContractMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPlanContractMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return planContractMapping;
    }


    /**
     * Returns the plan contract mapping with the primary key or throws a
     * <code>NoSuchPlanContractMappingException</code> if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    @Override
    public PlanContractMapping findByPrimaryKey(long planContractMappingIndex) throws NoSuchPlanContractMappingException
    {
        return findByPrimaryKey((Serializable) planContractMappingIndex);
    }


    /**
     * Returns the plan contract mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping, or <code>null</code> if a plan contract mapping
     *         with the primary key could not be found
     */
    @Override
    public PlanContractMapping fetchByPrimaryKey(long planContractMappingIndex)
    {
        return fetchByPrimaryKey((Serializable) planContractMappingIndex);
    }


    /**
     * Returns all the plan contract mappings.
     *
     * @return the plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findAll(int start, int end, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan contract mappings
     */
    @Override
    public List<PlanContractMapping> findAll(int start, int end, OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache)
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
        List<PlanContractMapping> list = null;
        if (useFinderCache)
        {
            list = (List<PlanContractMapping>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PLANCONTRACTMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PLANCONTRACTMAPPING;
                sql = sql.concat(PlanContractMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PlanContractMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the plan contract mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PlanContractMapping planContractMapping : findAll())
        {
            remove(planContractMapping);
        }
    }


    /**
     * Returns the number of plan contract mappings.
     *
     * @return the number of plan contract mappings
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
                Query query = session.createQuery(_SQL_COUNT_PLANCONTRACTMAPPING);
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
        return "PlanContractMappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PLANCONTRACTMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PlanContractMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the plan contract mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PlanContractMappingModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPlanContracts = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanContracts", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PlanIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanContracts = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPlanContracts",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanIndex", "companyId"}, true);
        _finderPathCountByPlanContracts = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanContracts",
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
        entityCache.removeCache(PlanContractMappingImpl.class.getName());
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
    private static final String _SQL_SELECT_PLANCONTRACTMAPPING = "SELECT planContractMapping FROM PlanContractMapping planContractMapping";
    private static final String _SQL_SELECT_PLANCONTRACTMAPPING_WHERE = "SELECT planContractMapping FROM PlanContractMapping planContractMapping WHERE ";
    private static final String _SQL_COUNT_PLANCONTRACTMAPPING = "SELECT COUNT(planContractMapping) FROM PlanContractMapping planContractMapping";
    private static final String _SQL_COUNT_PLANCONTRACTMAPPING_WHERE = "SELECT COUNT(planContractMapping) FROM PlanContractMapping planContractMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "planContractMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PlanContractMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PlanContractMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PlanContractMappingPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"planContractMappingIndex", "planIndex", "contractIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PlanContractMappingModelArgumentsResolver implements ArgumentsResolver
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
            PlanContractMappingModelImpl planContractMappingModelImpl = (PlanContractMappingModelImpl) baseModel;
            long columnBitmask = planContractMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(planContractMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= planContractMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(planContractMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PlanContractMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PlanContractMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PlanContractMappingModelImpl planContractMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = planContractMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = planContractMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}