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
package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyDetailException;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetailTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPersistence;
import com.alepo.se.crm.inventory.service.persistence.impl.constants.FOOPersistenceConstants;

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
 * The persistence implementation for the stock transfer policy detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferPolicyDetailPersistence.class, BasePersistence.class})
public class StockTransferPolicyDetailPersistenceImpl extends BasePersistenceImpl<StockTransferPolicyDetail>
        implements
            StockTransferPolicyDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferPolicyDetailUtil</code> to access the stock transfer policy
     * detail persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferPolicyDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPolicy;
    private FinderPath _finderPathWithoutPaginationFindByPolicy;
    private FinderPath _finderPathCountByPolicy;


    /**
     * Returns all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId)
    {
        return findByPolicy(policyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policy details where policyIndex = &#63;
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
     * include the default ORDER BY logic from
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end)
    {
        return findByPolicy(policyIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details where policyIndex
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
     * include the default ORDER BY logic from
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return findByPolicy(policyIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details where policyIndex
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
     * include the default ORDER BY logic from
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByPolicy(long policyIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPolicy;
                finderArgs = new Object[]{policyIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPolicy;
            finderArgs = new Object[]{policyIndex, companyId, start, end, orderByComparator};
        }
        List<StockTransferPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicyDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferPolicyDetail stockTransferPolicyDetail : list)
                {
                    if ((policyIndex != stockTransferPolicyDetail.getPolicyIndex()) || (companyId != stockTransferPolicyDetail.getCompanyId()))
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
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_POLICY_POLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(policyIndex);
                queryPos.add(companyId);
                list = (List<StockTransferPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail findByPolicy_First(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator) throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByPolicy_First(policyIndex, companyId, orderByComparator);
        if (stockTransferPolicyDetail != null)
        {
            return stockTransferPolicyDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("policyIndex=");
        sb.append(policyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyDetailException(sb.toString());
    }


    /**
     * Returns the first stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByPolicy_First(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        List<StockTransferPolicyDetail> list = findByPolicy(policyIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail findByPolicy_Last(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator) throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByPolicy_Last(policyIndex, companyId, orderByComparator);
        if (stockTransferPolicyDetail != null)
        {
            return stockTransferPolicyDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("policyIndex=");
        sb.append(policyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyDetailException(sb.toString());
    }


    /**
     * Returns the last stock transfer policy detail in the ordered set where policyIndex
     * = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByPolicy_Last(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        int count = countByPolicy(policyIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferPolicyDetail> list = findByPolicy(policyIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer policy details before and after the current stock
     * transfer policy detail in the ordered set where policyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param stockTransferPolicyDetailPK the primary key of the current stock transfer
     *            policy detail
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail[] findByPolicy_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long policyIndex,
            long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator) throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = findByPrimaryKey(stockTransferPolicyDetailPK);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicyDetail[] array = new StockTransferPolicyDetailImpl[3];
            array[0] = getByPolicy_PrevAndNext(session, stockTransferPolicyDetail, policyIndex, companyId, orderByComparator, true);
            array[1] = stockTransferPolicyDetail;
            array[2] = getByPolicy_PrevAndNext(session, stockTransferPolicyDetail, policyIndex, companyId, orderByComparator, false);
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


    protected StockTransferPolicyDetail getByPolicy_PrevAndNext(Session session, StockTransferPolicyDetail stockTransferPolicyDetail,
            long policyIndex, long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE);
        sb.append(_FINDER_COLUMN_POLICY_POLICYINDEX_2);
        sb.append(_FINDER_COLUMN_POLICY_COMPANYID_2);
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
            sb.append(StockTransferPolicyDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(policyIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferPolicyDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferPolicyDetail> list = query.list();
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
     * Removes all the stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     */
    @Override
    public void removeByPolicy(long policyIndex, long companyId)
    {
        for (StockTransferPolicyDetail stockTransferPolicyDetail : findByPolicy(policyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferPolicyDetail);
        }
    }


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    @Override
    public int countByPolicy(long policyIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPolicy;
        Object[] finderArgs = new Object[]{policyIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_POLICY_POLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(policyIndex);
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

    private static final String _FINDER_COLUMN_POLICY_POLICYINDEX_2 = "stockTransferPolicyDetail.policyIndex = ? AND ";
    private static final String _FINDER_COLUMN_POLICY_COMPANYID_2 = "stockTransferPolicyDetail.companyId = ?";
    private FinderPath _finderPathFetchByPolicyAndInventory;
    private FinderPath _finderPathCountByPolicyAndInventory;


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchStockTransferPolicyDetailException</code> if it could not be found.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail findByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
        if (stockTransferPolicyDetail == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("policyIndex=");
            sb.append(policyIndex);
            sb.append(", inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchStockTransferPolicyDetailException(sb.toString());
        }
        return stockTransferPolicyDetail;
    }


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
    {
        return fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId, true);
    }


    /**
     * Returns the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{policyIndex, inventoryTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByPolicyAndInventory, finderArgs);
        }
        if (result instanceof StockTransferPolicyDetail)
        {
            StockTransferPolicyDetail stockTransferPolicyDetail = (StockTransferPolicyDetail) result;
            if ((policyIndex != stockTransferPolicyDetail.getPolicyIndex())
                    || (inventoryTypeIndex != stockTransferPolicyDetail.getInventoryTypeIndex())
                    || (companyId != stockTransferPolicyDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_POLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(policyIndex);
                queryPos.add(inventoryTypeIndex);
                queryPos.add(companyId);
                List<StockTransferPolicyDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByPolicyAndInventory, finderArgs, list);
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
                                finderArgs = new Object[]{policyIndex, inventoryTypeIndex, companyId};
                            }
                            _log.warn(
                                    "StockTransferPolicyDetailPersistenceImpl.fetchByPolicyAndInventory(long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    StockTransferPolicyDetail stockTransferPolicyDetail = list.get(0);
                    result = stockTransferPolicyDetail;
                    cacheResult(stockTransferPolicyDetail);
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
            return (StockTransferPolicyDetail) result;
        }
    }


    /**
     * Removes the stock transfer policy detail where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the stock transfer policy detail that was removed
     */
    @Override
    public StockTransferPolicyDetail removeByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = findByPolicyAndInventory(policyIndex, inventoryTypeIndex, companyId);
        return remove(stockTransferPolicyDetail);
    }


    /**
     * Returns the number of stock transfer policy details where policyIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param policyIndex the policy index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
     */
    @Override
    public int countByPolicyAndInventory(long policyIndex, long inventoryTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPolicyAndInventory;
        Object[] finderArgs = new Object[]{policyIndex, inventoryTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_POLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYANDINVENTORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(policyIndex);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_POLICYANDINVENTORY_POLICYINDEX_2 = "stockTransferPolicyDetail.policyIndex = ? AND ";
    private static final String _FINDER_COLUMN_POLICYANDINVENTORY_INVENTORYTYPEINDEX_2 = "stockTransferPolicyDetail.id.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_POLICYANDINVENTORY_COMPANYID_2 = "stockTransferPolicyDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policy details where companyId = &#63;.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details where companyId =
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details where companyId =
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean useFinderCache)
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
        List<StockTransferPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicyDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferPolicyDetail stockTransferPolicyDetail : list)
                {
                    if (companyId != stockTransferPolicyDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail findByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferPolicyDetail != null)
        {
            return stockTransferPolicyDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyDetailException(sb.toString());
    }


    /**
     * Returns the first stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        List<StockTransferPolicyDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a matching stock transfer
     *             policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail findByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
            throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferPolicyDetail != null)
        {
            return stockTransferPolicyDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyDetailException(sb.toString());
    }


    /**
     * Returns the last stock transfer policy detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy detail, or <code>null</code> if a
     *         matching stock transfer policy detail could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferPolicyDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer policy details before and after the current stock
     * transfer policy detail in the ordered set where companyId = &#63;.
     *
     * @param stockTransferPolicyDetailPK the primary key of the current stock transfer
     *            policy detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail[] findByCompanyId_PrevAndNext(StockTransferPolicyDetailPK stockTransferPolicyDetailPK, long companyId,
            OrderByComparator<StockTransferPolicyDetail> orderByComparator) throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = findByPrimaryKey(stockTransferPolicyDetailPK);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicyDetail[] array = new StockTransferPolicyDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferPolicyDetail, companyId, orderByComparator, true);
            array[1] = stockTransferPolicyDetail;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferPolicyDetail, companyId, orderByComparator, false);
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


    protected StockTransferPolicyDetail getByCompanyId_PrevAndNext(Session session, StockTransferPolicyDetail stockTransferPolicyDetail,
            long companyId, OrderByComparator<StockTransferPolicyDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE);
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
            sb.append(StockTransferPolicyDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferPolicyDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferPolicyDetail> list = query.list();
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
     * Removes all the stock transfer policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferPolicyDetail stockTransferPolicyDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferPolicyDetail);
        }
    }


    /**
     * Returns the number of stock transfer policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policy details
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
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICYDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferPolicyDetail.companyId = ?";


    public StockTransferPolicyDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(StockTransferPolicyDetail.class);
        setModelImplClass(StockTransferPolicyDetailImpl.class);
        setModelPKClass(StockTransferPolicyDetailPK.class);
        setTable(StockTransferPolicyDetailTable.INSTANCE);
    }


    /**
     * Caches the stock transfer policy detail in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     */
    @Override
    public void cacheResult(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        dummyEntityCache.putResult(StockTransferPolicyDetailImpl.class, stockTransferPolicyDetail.getPrimaryKey(), stockTransferPolicyDetail);
        dummyFinderCache
                .putResult(
                        _finderPathFetchByPolicyAndInventory, new Object[]{stockTransferPolicyDetail.getPolicyIndex(),
                                stockTransferPolicyDetail.getInventoryTypeIndex(), stockTransferPolicyDetail.getCompanyId()},
                        stockTransferPolicyDetail);
    }


    /**
     * Caches the stock transfer policy details in the entity cache if it is enabled.
     *
     * @param stockTransferPolicyDetails the stock transfer policy details
     */
    @Override
    public void cacheResult(List<StockTransferPolicyDetail> stockTransferPolicyDetails)
    {
        for (StockTransferPolicyDetail stockTransferPolicyDetail : stockTransferPolicyDetails)
        {
            if (dummyEntityCache.getResult(StockTransferPolicyDetailImpl.class, stockTransferPolicyDetail.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferPolicyDetail);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer policy details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferPolicyDetailImpl.class);
        dummyFinderCache.clearCache(StockTransferPolicyDetailImpl.class);
    }


    /**
     * Clears the cache for the stock transfer policy detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        dummyEntityCache.removeResult(StockTransferPolicyDetailImpl.class, stockTransferPolicyDetail);
    }


    @Override
    public void clearCache(List<StockTransferPolicyDetail> stockTransferPolicyDetails)
    {
        for (StockTransferPolicyDetail stockTransferPolicyDetail : stockTransferPolicyDetails)
        {
            dummyEntityCache.removeResult(StockTransferPolicyDetailImpl.class, stockTransferPolicyDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferPolicyDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferPolicyDetailImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(StockTransferPolicyDetailModelImpl stockTransferPolicyDetailModelImpl)
    {
        Object[] args = new Object[]{stockTransferPolicyDetailModelImpl.getPolicyIndex(), stockTransferPolicyDetailModelImpl.getInventoryTypeIndex(),
                stockTransferPolicyDetailModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByPolicyAndInventory, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByPolicyAndInventory, args, stockTransferPolicyDetailModelImpl);
    }


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    @Override
    public StockTransferPolicyDetail create(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = new StockTransferPolicyDetailImpl();
        stockTransferPolicyDetail.setNew(true);
        stockTransferPolicyDetail.setPrimaryKey(stockTransferPolicyDetailPK);
        stockTransferPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferPolicyDetail;
    }


    /**
     * Removes the stock transfer policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail that was removed
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail remove(StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws NoSuchStockTransferPolicyDetailException
    {
        return remove((Serializable) stockTransferPolicyDetailPK);
    }


    /**
     * Removes the stock transfer policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer policy detail
     * @return the stock transfer policy detail that was removed
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail remove(Serializable primaryKey) throws NoSuchStockTransferPolicyDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicyDetail stockTransferPolicyDetail = (StockTransferPolicyDetail) session.get(StockTransferPolicyDetailImpl.class,
                    primaryKey);
            if (stockTransferPolicyDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferPolicyDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferPolicyDetail);
        }
        catch (NoSuchStockTransferPolicyDetailException noSuchEntityException)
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
    protected StockTransferPolicyDetail removeImpl(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferPolicyDetail))
            {
                stockTransferPolicyDetail = (StockTransferPolicyDetail) session.get(StockTransferPolicyDetailImpl.class,
                        stockTransferPolicyDetail.getPrimaryKeyObj());
            }
            if (stockTransferPolicyDetail != null)
            {
                session.delete(stockTransferPolicyDetail);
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
        if (stockTransferPolicyDetail != null)
        {
            clearCache(stockTransferPolicyDetail);
        }
        return stockTransferPolicyDetail;
    }


    @Override
    public StockTransferPolicyDetail updateImpl(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        boolean isNew = stockTransferPolicyDetail.isNew();
        if (!(stockTransferPolicyDetail instanceof StockTransferPolicyDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferPolicyDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferPolicyDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferPolicyDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom StockTransferPolicyDetail implementation " + stockTransferPolicyDetail.getClass());
        }
        StockTransferPolicyDetailModelImpl stockTransferPolicyDetailModelImpl = (StockTransferPolicyDetailModelImpl) stockTransferPolicyDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferPolicyDetail);
            }
            else
            {
                stockTransferPolicyDetail = (StockTransferPolicyDetail) session.merge(stockTransferPolicyDetail);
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
        dummyEntityCache.putResult(StockTransferPolicyDetailImpl.class, stockTransferPolicyDetailModelImpl, false, true);
        cacheUniqueFindersCache(stockTransferPolicyDetailModelImpl);
        if (isNew)
        {
            stockTransferPolicyDetail.setNew(false);
        }
        stockTransferPolicyDetail.resetOriginalValues();
        return stockTransferPolicyDetail;
    }


    /**
     * Returns the stock transfer policy detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer policy detail
     * @return the stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferPolicyDetailException
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = fetchByPrimaryKey(primaryKey);
        if (stockTransferPolicyDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferPolicyDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferPolicyDetail;
    }


    /**
     * Returns the stock transfer policy detail with the primary key or throws a
     * <code>NoSuchStockTransferPolicyDetailException</code> if it could not be found.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail
     * @throws NoSuchStockTransferPolicyDetailException if a stock transfer policy detail
     *             with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail findByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws NoSuchStockTransferPolicyDetailException
    {
        return findByPrimaryKey((Serializable) stockTransferPolicyDetailPK);
    }


    /**
     * Returns the stock transfer policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail, or <code>null</code> if a stock transfer
     *         policy detail with the primary key could not be found
     */
    @Override
    public StockTransferPolicyDetail fetchByPrimaryKey(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return fetchByPrimaryKey((Serializable) stockTransferPolicyDetailPK);
    }


    /**
     * Returns all the stock transfer policy details.
     *
     * @return the stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findAll(int start, int end, OrderByComparator<StockTransferPolicyDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policy details.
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
     * <code>StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer policy details
     */
    @Override
    public List<StockTransferPolicyDetail> findAll(int start, int end, OrderByComparator<StockTransferPolicyDetail> orderByComparator,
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
        List<StockTransferPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicyDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERPOLICYDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERPOLICYDETAIL;
                sql = sql.concat(StockTransferPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer policy details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferPolicyDetail stockTransferPolicyDetail : findAll())
        {
            remove(stockTransferPolicyDetail);
        }
    }


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERPOLICYDETAIL);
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
        return "stockTransferPolicyDetailPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERPOLICYDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferPolicyDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer policy detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferPolicyDetailModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPolicy = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPolicy", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"policyIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPolicy = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPolicy",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"policyIndex", "companyId"}, true);
        _finderPathCountByPolicy = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPolicy",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"policyIndex", "companyId"}, false);
        _finderPathFetchByPolicyAndInventory = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByPolicyAndInventory",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"policyIndex", "InventoryTypeIndex", "companyId"}, true);
        _finderPathCountByPolicyAndInventory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPolicyAndInventory",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"policyIndex", "InventoryTypeIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(StockTransferPolicyDetailImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = FOOPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_STOCKTRANSFERPOLICYDETAIL = "SELECT stockTransferPolicyDetail FROM StockTransferPolicyDetail stockTransferPolicyDetail";
    private static final String _SQL_SELECT_STOCKTRANSFERPOLICYDETAIL_WHERE = "SELECT stockTransferPolicyDetail FROM StockTransferPolicyDetail stockTransferPolicyDetail WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERPOLICYDETAIL = "SELECT COUNT(stockTransferPolicyDetail) FROM StockTransferPolicyDetail stockTransferPolicyDetail";
    private static final String _SQL_COUNT_STOCKTRANSFERPOLICYDETAIL_WHERE = "SELECT COUNT(stockTransferPolicyDetail) FROM StockTransferPolicyDetail stockTransferPolicyDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferPolicyDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferPolicyDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferPolicyDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferPolicyDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"inventoryTypeIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"policyDetailIndex", "inventoryTypeIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferPolicyDetailModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferPolicyDetailModelImpl stockTransferPolicyDetailModelImpl = (StockTransferPolicyDetailModelImpl) baseModel;
            long columnBitmask = stockTransferPolicyDetailModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferPolicyDetailModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferPolicyDetailModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferPolicyDetailModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferPolicyDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferPolicyDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferPolicyDetailModelImpl stockTransferPolicyDetailModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferPolicyDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferPolicyDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}