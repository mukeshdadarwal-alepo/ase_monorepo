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

import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetailsTable;
import com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsImpl;
import com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SwitchProductConfigEOPDetailsPersistence;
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
 * The persistence implementation for the switch product config eop details service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SwitchProductConfigEOPDetailsPersistence.class, BasePersistence.class})
public class SwitchProductConfigEOPDetailsPersistenceImpl extends BasePersistenceImpl<SwitchProductConfigEOPDetails>
        implements
            SwitchProductConfigEOPDetailsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SwitchProductConfigEOPDetailsUtil</code> to access the switch product config
     * eop details persistence. Modify <code>service.xml</code> and rerun ServiceBuilder
     * to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SwitchProductConfigEOPDetailsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPlanChangeRequest;
    private FinderPath _finderPathWithoutPaginationFindByPlanChangeRequest;
    private FinderPath _finderPathCountByPlanChangeRequest;


    /**
     * Returns all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        return findByPlanChangeRequest(planChangeRequestIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end)
    {
        return findByPlanChangeRequest(planChangeRequestIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findByPlanChangeRequest(planChangeRequestIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanChangeRequest;
                finderArgs = new Object[]{planChangeRequestIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanChangeRequest;
            finderArgs = new Object[]{planChangeRequestIndex, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if ((planChangeRequestIndex != switchProductConfigEOPDetails.getPlanChangeRequestIndex())
                            || (companyId != switchProductConfigEOPDetails.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_PLANCHANGEREQUESTINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planChangeRequestIndex);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByPlanChangeRequest_First(planChangeRequestIndex, companyId,
                orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planChangeRequestIndex=");
        sb.append(planChangeRequestIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findByPlanChangeRequest(planChangeRequestIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByPlanChangeRequest_Last(planChangeRequestIndex, companyId,
                orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planChangeRequestIndex=");
        sb.append(planChangeRequestIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countByPlanChangeRequest(planChangeRequestIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findByPlanChangeRequest(planChangeRequestIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where planChangeRequestIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findByPlanChangeRequest_PrevAndNext(long planChangeDetailsIndex, long planChangeRequestIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getByPlanChangeRequest_PrevAndNext(session, switchProductConfigEOPDetails, planChangeRequestIndex, companyId,
                    orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getByPlanChangeRequest_PrevAndNext(session, switchProductConfigEOPDetails, planChangeRequestIndex, companyId,
                    orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getByPlanChangeRequest_PrevAndNext(Session session,
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails, long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
        sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_PLANCHANGEREQUESTINDEX_2);
        sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(planChangeRequestIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findByPlanChangeRequest(planChangeRequestIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanChangeRequest;
        Object[] finderArgs = new Object[]{planChangeRequestIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_PLANCHANGEREQUESTINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUEST_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planChangeRequestIndex);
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

    private static final String _FINDER_COLUMN_PLANCHANGEREQUEST_PLANCHANGEREQUESTINDEX_2 = "switchProductConfigEOPDetails.planChangeRequestIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANCHANGEREQUEST_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex;
    private FinderPath _finderPathCountByPlanChangeRequestIndexAndServiceTransactionIndex;


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex,
                serviceTransactionIndex, companyId);
        if (switchProductConfigEOPDetails == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("planChangeRequestIndex=");
            sb.append(planChangeRequestIndex);
            sb.append(", serviceTransactionIndex=");
            sb.append(serviceTransactionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
        }
        return switchProductConfigEOPDetails;
    }


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId)
    {
        return fetchByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId, true);
    }


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{planChangeRequestIndex, serviceTransactionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex, finderArgs);
        }
        if (result instanceof SwitchProductConfigEOPDetails)
        {
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails = (SwitchProductConfigEOPDetails) result;
            if ((planChangeRequestIndex != switchProductConfigEOPDetails.getPlanChangeRequestIndex())
                    || (serviceTransactionIndex != switchProductConfigEOPDetails.getServiceTransactionIndex())
                    || (companyId != switchProductConfigEOPDetails.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_PLANCHANGEREQUESTINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planChangeRequestIndex);
                queryPos.add(serviceTransactionIndex);
                queryPos.add(companyId);
                List<SwitchProductConfigEOPDetails> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex, finderArgs, list);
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
                                finderArgs = new Object[]{planChangeRequestIndex, serviceTransactionIndex, companyId};
                            }
                            _log.warn(
                                    "SwitchProductConfigEOPDetailsPersistenceImpl.fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SwitchProductConfigEOPDetails switchProductConfigEOPDetails = list.get(0);
                    result = switchProductConfigEOPDetails;
                    cacheResult(switchProductConfigEOPDetails);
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
            return (SwitchProductConfigEOPDetails) result;
        }
    }


    /**
     * Removes the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    @Override
    public SwitchProductConfigEOPDetails removeByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex,
                serviceTransactionIndex, companyId);
        return remove(switchProductConfigEOPDetails);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and serviceTransactionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex, long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanChangeRequestIndexAndServiceTransactionIndex;
        Object[] finderArgs = new Object[]{planChangeRequestIndex, serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_PLANCHANGEREQUESTINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planChangeRequestIndex);
                queryPos.add(serviceTransactionIndex);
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

    private static final String _FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_PLANCHANGEREQUESTINDEX_2 = "switchProductConfigEOPDetails.planChangeRequestIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2 = "switchProductConfigEOPDetails.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANCHANGEREQUESTINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathFetchByServiceTransactionIndex;
    private FinderPath _finderPathCountByServiceTransactionIndex;


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByServiceTransactionIndex(serviceTransactionIndex, companyId);
        if (switchProductConfigEOPDetails == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceTransactionIndex=");
            sb.append(serviceTransactionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
        }
        return switchProductConfigEOPDetails;
    }


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
    {
        return fetchByServiceTransactionIndex(serviceTransactionIndex, companyId, true);
    }


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceTransactionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByServiceTransactionIndex, finderArgs);
        }
        if (result instanceof SwitchProductConfigEOPDetails)
        {
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails = (SwitchProductConfigEOPDetails) result;
            if ((serviceTransactionIndex != switchProductConfigEOPDetails.getServiceTransactionIndex())
                    || (companyId != switchProductConfigEOPDetails.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceTransactionIndex);
                queryPos.add(companyId);
                List<SwitchProductConfigEOPDetails> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByServiceTransactionIndex, finderArgs, list);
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
                                finderArgs = new Object[]{serviceTransactionIndex, companyId};
                            }
                            _log.warn(
                                    "SwitchProductConfigEOPDetailsPersistenceImpl.fetchByServiceTransactionIndex(long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SwitchProductConfigEOPDetails switchProductConfigEOPDetails = list.get(0);
                    result = switchProductConfigEOPDetails;
                    cacheResult(switchProductConfigEOPDetails);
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
            return (SwitchProductConfigEOPDetails) result;
        }
    }


    /**
     * Removes the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    @Override
    public SwitchProductConfigEOPDetails removeByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByServiceTransactionIndex(serviceTransactionIndex, companyId);
        return remove(switchProductConfigEOPDetails);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceTransactionIndex;
        Object[] finderArgs = new Object[]{serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceTransactionIndex);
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

    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2 = "switchProductConfigEOPDetails.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUserIndex;
    private FinderPath _finderPathWithoutPaginationFindByUserIndex;
    private FinderPath _finderPathCountByUserIndex;


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId)
    {
        return findByUserIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end)
    {
        return findByUserIndex(userIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findByUserIndex(userIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndex;
                finderArgs = new Object[]{userIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndex;
            finderArgs = new Object[]{userIndex, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if ((userIndex != switchProductConfigEOPDetails.getUserIndex()) || (companyId != switchProductConfigEOPDetails.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndex_First(userIndex, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findByUserIndex(userIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndex_Last(userIndex, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countByUserIndex(userIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findByUserIndex(userIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findByUserIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getByUserIndex_PrevAndNext(session, switchProductConfigEOPDetails, userIndex, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getByUserIndex_PrevAndNext(session, switchProductConfigEOPDetails, userIndex, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getByUserIndex_PrevAndNext(Session session, SwitchProductConfigEOPDetails switchProductConfigEOPDetails,
            long userIndex, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndex(long userIndex, long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findByUserIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByUserIndex(long userIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserIndex;
        Object[] finderArgs = new Object[]{userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_USERINDEX_USERINDEX_2 = "switchProductConfigEOPDetails.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEX_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUserIndexAndCommandState;
    private FinderPath _finderPathWithoutPaginationFindByUserIndexAndCommandState;
    private FinderPath _finderPathCountByUserIndexAndCommandState;


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        return findByUserIndexAndCommandState(userIndex, commandState, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start, int end)
    {
        return findByUserIndexAndCommandState(userIndex, commandState, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findByUserIndexAndCommandState(userIndex, commandState, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndexAndCommandState;
                finderArgs = new Object[]{userIndex, commandState, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndexAndCommandState;
            finderArgs = new Object[]{userIndex, commandState, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if ((userIndex != switchProductConfigEOPDetails.getUserIndex())
                            || (commandState != switchProductConfigEOPDetails.getCommandState())
                            || (companyId != switchProductConfigEOPDetails.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMMANDSTATE_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(commandState);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndexAndCommandState_First(userIndex, commandState, companyId,
                orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", commandState=");
        sb.append(commandState);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findByUserIndexAndCommandState(userIndex, commandState, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndexAndCommandState_Last(userIndex, commandState, companyId,
                orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", commandState=");
        sb.append(commandState);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countByUserIndexAndCommandState(userIndex, commandState, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findByUserIndexAndCommandState(userIndex, commandState, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findByUserIndexAndCommandState_PrevAndNext(long planChangeDetailsIndex, long userIndex, int commandState,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getByUserIndexAndCommandState_PrevAndNext(session, switchProductConfigEOPDetails, userIndex, commandState, companyId,
                    orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getByUserIndexAndCommandState_PrevAndNext(session, switchProductConfigEOPDetails, userIndex, commandState, companyId,
                    orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getByUserIndexAndCommandState_PrevAndNext(Session session,
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails, long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMMANDSTATE_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(commandState);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findByUserIndexAndCommandState(userIndex, commandState, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserIndexAndCommandState;
        Object[] finderArgs = new Object[]{userIndex, commandState, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMMANDSTATE_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(commandState);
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

    private static final String _FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_USERINDEX_2 = "switchProductConfigEOPDetails.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMMANDSTATE_2 = "switchProductConfigEOPDetails.commandState = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDCOMMANDSTATE_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUserIndexAndServiceTransactionIndex;
    private FinderPath _finderPathWithoutPaginationFindByUserIndexAndServiceTransactionIndex;
    private FinderPath _finderPathCountByUserIndexAndServiceTransactionIndex;


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        return findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end)
    {
        return findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndexAndServiceTransactionIndex;
                finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndexAndServiceTransactionIndex;
            finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if ((userIndex != switchProductConfigEOPDetails.getUserIndex())
                            || (serviceTransactionIndex != switchProductConfigEOPDetails.getServiceTransactionIndex())
                            || (companyId != switchProductConfigEOPDetails.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceTransactionIndex);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndexAndServiceTransactionIndex_First(userIndex,
                serviceTransactionIndex, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByUserIndexAndServiceTransactionIndex_Last(userIndex,
                serviceTransactionIndex, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findByUserIndexAndServiceTransactionIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            long serviceTransactionIndex, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getByUserIndexAndServiceTransactionIndex_PrevAndNext(session, switchProductConfigEOPDetails, userIndex,
                    serviceTransactionIndex, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getByUserIndexAndServiceTransactionIndex_PrevAndNext(session, switchProductConfigEOPDetails, userIndex,
                    serviceTransactionIndex, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getByUserIndexAndServiceTransactionIndex_PrevAndNext(Session session,
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails, long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(serviceTransactionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findByUserIndexAndServiceTransactionIndex(userIndex,
                serviceTransactionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserIndexAndServiceTransactionIndex;
        Object[] finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceTransactionIndex);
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

    private static final String _FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_USERINDEX_2 = "switchProductConfigEOPDetails.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2 = "switchProductConfigEOPDetails.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDSERVICETRANSACTIONINDEX_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState;
    private FinderPath _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndState;


    /**
     * Returns all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState;
        finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator};
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if ((subscriptionIdentifierIndex != switchProductConfigEOPDetails.getSubscriptionIdentifierIndex())
                            || (state == switchProductConfigEOPDetails.getState()) || (companyId != switchProductConfigEOPDetails.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex,
                state, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex,
                state, companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long planChangeDetailsIndex,
            long subscriptionIdentifierIndex, int state, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getBySubscriptionIdentifierIndexAndState_PrevAndNext(session, switchProductConfigEOPDetails, subscriptionIdentifierIndex,
                    state, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getBySubscriptionIdentifierIndexAndState_PrevAndNext(session, switchProductConfigEOPDetails, subscriptionIdentifierIndex,
                    state, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getBySubscriptionIdentifierIndexAndState_PrevAndNext(Session session,
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails, long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriptionIdentifierIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63; from
     * the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex,
                state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    @Override
    public int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndState;
        Object[] finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2 = "switchProductConfigEOPDetails.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2 = "switchProductConfigEOPDetails.state != ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses where companyId =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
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
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : list)
                {
                    if (companyId != switchProductConfigEOPDetails.getCompanyId())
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByCompanyId_First(companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        List<SwitchProductConfigEOPDetails> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByCompanyId_Last(companyId, orderByComparator);
        if (switchProductConfigEOPDetails != null)
        {
            return switchProductConfigEOPDetails;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPDetailsException(sb.toString());
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOPDetails> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails[] findByCompanyId_PrevAndNext(long planChangeDetailsIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = findByPrimaryKey(planChangeDetailsIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails[] array = new SwitchProductConfigEOPDetailsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, switchProductConfigEOPDetails, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOPDetails;
            array[2] = getByCompanyId_PrevAndNext(session, switchProductConfigEOPDetails, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOPDetails getByCompanyId_PrevAndNext(Session session, SwitchProductConfigEOPDetails switchProductConfigEOPDetails,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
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
            sb.append(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOPDetails))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOPDetails> list = query.list();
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
     * Removes all the switch product config eop detailses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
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
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "switchProductConfigEOPDetails.companyId = ?";


    public SwitchProductConfigEOPDetailsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("planChangeDetailsIndex", "PlanChangeDetailsIndex");
        dbColumnNames.put("planChangeRequestIndex", "PlanChangeRequestIndex");
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        dbColumnNames.put("subscriptionIndex", "SubscriptionIndex");
        dbColumnNames.put("serviceIndex", "ServiceIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("endDate", "EndDate");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("inputData1", "InputData1");
        dbColumnNames.put("inputData2", "InputData2");
        dbColumnNames.put("inputData3", "InputData3");
        dbColumnNames.put("inputData4", "InputData4");
        dbColumnNames.put("inputData5", "InputData5");
        dbColumnNames.put("inputData6", "InputData6");
        dbColumnNames.put("inputData7", "InputData7");
        dbColumnNames.put("inputData8", "InputData8");
        dbColumnNames.put("inputData9", "InputData9");
        dbColumnNames.put("inputData10", "InputData10");
        dbColumnNames.put("provisioningStatus", "ProvisioningStatus");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("serviceBillState", "ServiceBillState");
        dbColumnNames.put("serviceCycleCount", "ServiceCycleCount");
        dbColumnNames.put("alertsCount", "AlertsCount");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("inputData11", "InputData11");
        dbColumnNames.put("inputData12", "InputData12");
        dbColumnNames.put("inputData13", "InputData13");
        dbColumnNames.put("inputData14", "InputData14");
        dbColumnNames.put("inputData15", "InputData15");
        dbColumnNames.put("inputData16", "InputData16");
        dbColumnNames.put("inputData17", "InputData17");
        dbColumnNames.put("inputData18", "InputData18");
        dbColumnNames.put("inputData19", "InputData19");
        dbColumnNames.put("inputData20", "InputData20");
        dbColumnNames.put("inputData21", "InputData21");
        dbColumnNames.put("inputData22", "InputData22");
        dbColumnNames.put("inputData23", "InputData23");
        dbColumnNames.put("inputData24", "InputData24");
        dbColumnNames.put("inputData25", "InputData25");
        dbColumnNames.put("inputData26", "InputData26");
        dbColumnNames.put("inputData27", "InputData27");
        dbColumnNames.put("inputData28", "InputData28");
        dbColumnNames.put("inputData29", "InputData29");
        dbColumnNames.put("inputData30", "InputData30");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("serviceTokens", "ServiceTokens");
        dbColumnNames.put("ratingTokens", "RatingTokens");
        dbColumnNames.put("priorityTokens", "PriorityTokens");
        dbColumnNames.put("suspendDate", "SuspendDate");
        dbColumnNames.put("barringStatus", "BarringStatus");
        dbColumnNames.put("lastHistoryIndex", "LastHistoryIndex");
        dbColumnNames.put("deposit", "Deposit");
        dbColumnNames.put("depositWaiverAmount", "DepositWaiverAmount");
        dbColumnNames.put("prorateCoefficient", "ProrateCoefficient");
        dbColumnNames.put("subscriptionIdentifierIndex", "SubscriptionIdentifierIndex");
        dbColumnNames.put("setupFeeWaiverAmount", "SetupFeeWaiverAmount");
        dbColumnNames.put("item", "Item");
        dbColumnNames.put("renewalOptions", "RenewalOptions");
        dbColumnNames.put("billingActionCode", "BillingActionPerformed");
        dbColumnNames.put("commandState", "CommandState");
        setDBColumnNames(dbColumnNames);
        setModelClass(SwitchProductConfigEOPDetails.class);
        setModelImplClass(SwitchProductConfigEOPDetailsImpl.class);
        setModelPKClass(long.class);
        setTable(SwitchProductConfigEOPDetailsTable.INSTANCE);
    }


    /**
     * Caches the switch product config eop details in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     */
    @Override
    public void cacheResult(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        dummyEntityCache.putResult(SwitchProductConfigEOPDetailsImpl.class, switchProductConfigEOPDetails.getPrimaryKey(),
                switchProductConfigEOPDetails);
        dummyFinderCache
                .putResult(_finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex,
                        new Object[]{switchProductConfigEOPDetails.getPlanChangeRequestIndex(),
                                switchProductConfigEOPDetails.getServiceTransactionIndex(), switchProductConfigEOPDetails.getCompanyId()},
                        switchProductConfigEOPDetails);
        dummyFinderCache.putResult(_finderPathFetchByServiceTransactionIndex,
                new Object[]{switchProductConfigEOPDetails.getServiceTransactionIndex(), switchProductConfigEOPDetails.getCompanyId()},
                switchProductConfigEOPDetails);
    }


    /**
     * Caches the switch product config eop detailses in the entity cache if it is
     * enabled.
     *
     * @param switchProductConfigEOPDetailses the switch product config eop detailses
     */
    @Override
    public void cacheResult(List<SwitchProductConfigEOPDetails> switchProductConfigEOPDetailses)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : switchProductConfigEOPDetailses)
        {
            if (dummyEntityCache.getResult(SwitchProductConfigEOPDetailsImpl.class, switchProductConfigEOPDetails.getPrimaryKey()) == null)
            {
                cacheResult(switchProductConfigEOPDetails);
            }
        }
    }


    /**
     * Clears the cache for all switch product config eop detailses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SwitchProductConfigEOPDetailsImpl.class);
        dummyFinderCache.clearCache(SwitchProductConfigEOPDetailsImpl.class);
    }


    /**
     * Clears the cache for the switch product config eop details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        dummyEntityCache.removeResult(SwitchProductConfigEOPDetailsImpl.class, switchProductConfigEOPDetails);
    }


    @Override
    public void clearCache(List<SwitchProductConfigEOPDetails> switchProductConfigEOPDetailses)
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : switchProductConfigEOPDetailses)
        {
            dummyEntityCache.removeResult(SwitchProductConfigEOPDetailsImpl.class, switchProductConfigEOPDetails);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SwitchProductConfigEOPDetailsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SwitchProductConfigEOPDetailsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SwitchProductConfigEOPDetailsModelImpl switchProductConfigEOPDetailsModelImpl)
    {
        Object[] args = new Object[]{switchProductConfigEOPDetailsModelImpl.getPlanChangeRequestIndex(),
                switchProductConfigEOPDetailsModelImpl.getServiceTransactionIndex(), switchProductConfigEOPDetailsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByPlanChangeRequestIndexAndServiceTransactionIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex, args, switchProductConfigEOPDetailsModelImpl);
        args = new Object[]{switchProductConfigEOPDetailsModelImpl.getServiceTransactionIndex(),
                switchProductConfigEOPDetailsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByServiceTransactionIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByServiceTransactionIndex, args, switchProductConfigEOPDetailsModelImpl);
    }


    /**
     * Creates a new switch product config eop details with the primary key. Does not add
     * the switch product config eop details to the database.
     *
     * @param planChangeDetailsIndex the primary key for the new switch product config eop
     *            details
     * @return the new switch product config eop details
     */
    @Override
    public SwitchProductConfigEOPDetails create(long planChangeDetailsIndex)
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = new SwitchProductConfigEOPDetailsImpl();
        switchProductConfigEOPDetails.setNew(true);
        switchProductConfigEOPDetails.setPrimaryKey(planChangeDetailsIndex);
        switchProductConfigEOPDetails.setCompanyId(CompanyThreadLocal.getCompanyId());
        return switchProductConfigEOPDetails;
    }


    /**
     * Removes the switch product config eop details with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details that was removed
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails remove(long planChangeDetailsIndex) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        return remove((Serializable) planChangeDetailsIndex);
    }


    /**
     * Removes the switch product config eop details with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the switch product config eop details
     * @return the switch product config eop details that was removed
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails remove(Serializable primaryKey) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOPDetails switchProductConfigEOPDetails = (SwitchProductConfigEOPDetails) session
                    .get(SwitchProductConfigEOPDetailsImpl.class, primaryKey);
            if (switchProductConfigEOPDetails == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSwitchProductConfigEOPDetailsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(switchProductConfigEOPDetails);
        }
        catch (NoSuchSwitchProductConfigEOPDetailsException noSuchEntityException)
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
    protected SwitchProductConfigEOPDetails removeImpl(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(switchProductConfigEOPDetails))
            {
                switchProductConfigEOPDetails = (SwitchProductConfigEOPDetails) session.get(SwitchProductConfigEOPDetailsImpl.class,
                        switchProductConfigEOPDetails.getPrimaryKeyObj());
            }
            if (switchProductConfigEOPDetails != null)
            {
                session.delete(switchProductConfigEOPDetails);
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
        if (switchProductConfigEOPDetails != null)
        {
            clearCache(switchProductConfigEOPDetails);
        }
        return switchProductConfigEOPDetails;
    }


    @Override
    public SwitchProductConfigEOPDetails updateImpl(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        boolean isNew = switchProductConfigEOPDetails.isNew();
        if (!(switchProductConfigEOPDetails instanceof SwitchProductConfigEOPDetailsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(switchProductConfigEOPDetails.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(switchProductConfigEOPDetails);
                throw new IllegalArgumentException("Implement ModelWrapper in switchProductConfigEOPDetails proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SwitchProductConfigEOPDetails implementation " + switchProductConfigEOPDetails.getClass());
        }
        SwitchProductConfigEOPDetailsModelImpl switchProductConfigEOPDetailsModelImpl = (SwitchProductConfigEOPDetailsModelImpl) switchProductConfigEOPDetails;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(switchProductConfigEOPDetails);
            }
            else
            {
                switchProductConfigEOPDetails = (SwitchProductConfigEOPDetails) session.merge(switchProductConfigEOPDetails);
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
        dummyEntityCache.putResult(SwitchProductConfigEOPDetailsImpl.class, switchProductConfigEOPDetailsModelImpl, false, true);
        cacheUniqueFindersCache(switchProductConfigEOPDetailsModelImpl);
        if (isNew)
        {
            switchProductConfigEOPDetails.setNew(false);
        }
        switchProductConfigEOPDetails.resetOriginalValues();
        return switchProductConfigEOPDetails;
    }


    /**
     * Returns the switch product config eop details with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the switch product config eop details
     * @return the switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByPrimaryKey(Serializable primaryKey) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        SwitchProductConfigEOPDetails switchProductConfigEOPDetails = fetchByPrimaryKey(primaryKey);
        if (switchProductConfigEOPDetails == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSwitchProductConfigEOPDetailsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return switchProductConfigEOPDetails;
    }


    /**
     * Returns the switch product config eop details with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails findByPrimaryKey(long planChangeDetailsIndex) throws NoSuchSwitchProductConfigEOPDetailsException
    {
        return findByPrimaryKey((Serializable) planChangeDetailsIndex);
    }


    /**
     * Returns the switch product config eop details with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details, or <code>null</code> if a switch
     *         product config eop details with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOPDetails fetchByPrimaryKey(long planChangeDetailsIndex)
    {
        return fetchByPrimaryKey((Serializable) planChangeDetailsIndex);
    }


    /**
     * Returns all the switch product config eop detailses.
     *
     * @return the switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eop detailses
     */
    @Override
    public List<SwitchProductConfigEOPDetails> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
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
        List<SwitchProductConfigEOPDetails> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOPDetails>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS;
                sql = sql.concat(SwitchProductConfigEOPDetailsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SwitchProductConfigEOPDetails>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the switch product config eop detailses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SwitchProductConfigEOPDetails switchProductConfigEOPDetails : findAll())
        {
            remove(switchProductConfigEOPDetails);
        }
    }


    /**
     * Returns the number of switch product config eop detailses.
     *
     * @return the number of switch product config eop detailses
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
                Query query = session.createQuery(_SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS);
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
        return "PlanChangeDetailsIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SwitchProductConfigEOPDetailsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the switch product config eop details persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SwitchProductConfigEOPDetailsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPlanChangeRequest = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanChangeRequest", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PlanChangeRequestIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanChangeRequest = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPlanChangeRequest",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanChangeRequestIndex", "companyId"}, true);
        _finderPathCountByPlanChangeRequest = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanChangeRequest",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanChangeRequestIndex", "companyId"}, false);
        _finderPathFetchByPlanChangeRequestIndexAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByPlanChangeRequestIndexAndServiceTransactionIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"PlanChangeRequestIndex", "ServiceTransactionIndex", "companyId"}, true);
        _finderPathCountByPlanChangeRequestIndexAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByPlanChangeRequestIndexAndServiceTransactionIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"PlanChangeRequestIndex", "ServiceTransactionIndex", "companyId"}, false);
        _finderPathFetchByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceTransactionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ServiceTransactionIndex", "companyId"}, true);
        _finderPathCountByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceTransactionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ServiceTransactionIndex", "companyId"}, false);
        _finderPathWithPaginationFindByUserIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"}, true);
        _finderPathCountByUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"}, false);
        _finderPathWithPaginationFindByUserIndexAndCommandState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByUserIndexAndCommandState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "CommandState", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndexAndCommandState = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByUserIndexAndCommandState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "CommandState", "companyId"}, true);
        _finderPathCountByUserIndexAndCommandState = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserIndexAndCommandState",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "CommandState", "companyId"}, false);
        _finderPathWithPaginationFindByUserIndexAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByUserIndexAndServiceTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "ServiceTransactionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndexAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByUserIndexAndServiceTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "ServiceTransactionIndex", "companyId"}, true);
        _finderPathCountByUserIndexAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByUserIndexAndServiceTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "ServiceTransactionIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriptionIdentifierIndexAndState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SubscriptionIdentifierIndex", "State", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriptionIdentifierIndexAndState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"SubscriptionIdentifierIndex", "State", "companyId"}, false);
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
        dummyEntityCache.removeCache(SwitchProductConfigEOPDetailsImpl.class.getName());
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
    private static final String _SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS = "SELECT switchProductConfigEOPDetails FROM SwitchProductConfigEOPDetails switchProductConfigEOPDetails";
    private static final String _SQL_SELECT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE = "SELECT switchProductConfigEOPDetails FROM SwitchProductConfigEOPDetails switchProductConfigEOPDetails WHERE ";
    private static final String _SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS = "SELECT COUNT(switchProductConfigEOPDetails) FROM SwitchProductConfigEOPDetails switchProductConfigEOPDetails";
    private static final String _SQL_COUNT_SWITCHPRODUCTCONFIGEOPDETAILS_WHERE = "SELECT COUNT(switchProductConfigEOPDetails) FROM SwitchProductConfigEOPDetails switchProductConfigEOPDetails WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "switchProductConfigEOPDetails.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SwitchProductConfigEOPDetails exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SwitchProductConfigEOPDetails exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SwitchProductConfigEOPDetailsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"planChangeDetailsIndex", "planChangeRequestIndex",
            "serviceTransactionIndex", "subscriptionIndex", "serviceIndex", "userIndex", "startDate", "endDate", "lastModify", "inputData1",
            "inputData2", "inputData3", "inputData4", "inputData5", "inputData6", "inputData7", "inputData8", "inputData9", "inputData10",
            "provisioningStatus", "state", "serviceBillState", "serviceCycleCount", "alertsCount", "serviceOptionIndex", "inputData11", "inputData12",
            "inputData13", "inputData14", "inputData15", "inputData16", "inputData17", "inputData18", "inputData19", "inputData20", "inputData21",
            "inputData22", "inputData23", "inputData24", "inputData25", "inputData26", "inputData27", "inputData28", "inputData29", "inputData30",
            "planIndex", "serviceTokens", "ratingTokens", "priorityTokens", "suspendDate", "barringStatus", "lastHistoryIndex", "deposit",
            "depositWaiverAmount", "prorateCoefficient", "subscriptionIdentifierIndex", "setupFeeWaiverAmount", "item", "renewalOptions",
            "billingActionCode", "commandState"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SwitchProductConfigEOPDetailsModelArgumentsResolver implements ArgumentsResolver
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
            SwitchProductConfigEOPDetailsModelImpl switchProductConfigEOPDetailsModelImpl = (SwitchProductConfigEOPDetailsModelImpl) baseModel;
            long columnBitmask = switchProductConfigEOPDetailsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(switchProductConfigEOPDetailsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= switchProductConfigEOPDetailsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(switchProductConfigEOPDetailsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SwitchProductConfigEOPDetailsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SwitchProductConfigEOPDetailsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SwitchProductConfigEOPDetailsModelImpl switchProductConfigEOPDetailsModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = switchProductConfigEOPDetailsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = switchProductConfigEOPDetailsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}