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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferPolicyException;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferPolicyImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferPolicyModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyPersistence;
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
 * The persistence implementation for the stock transfer policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferPolicyPersistence.class, BasePersistence.class})
public class StockTransferPolicyPersistenceImpl extends BasePersistenceImpl<StockTransferPolicy> implements StockTransferPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferPolicyUtil</code> to access the stock transfer policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByAffiliate;
    private FinderPath _finderPathWithoutPaginationFindByAffiliate;
    private FinderPath _finderPathCountByAffiliate;


    /**
     * Returns all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId)
    {
        return findByAffiliate(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policies where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end)
    {
        return findByAffiliate(affiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where affiliateIndex =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return findByAffiliate(affiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where affiliateIndex =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByAffiliate(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAffiliate;
                finderArgs = new Object[]{affiliateIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAffiliate;
            finderArgs = new Object[]{affiliateIndex, companyId, start, end, orderByComparator};
        }
        List<StockTransferPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferPolicy stockTransferPolicy : list)
                {
                    if ((affiliateIndex != stockTransferPolicy.getAffiliateIndex()) || (companyId != stockTransferPolicy.getCompanyId()))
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
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATE_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(companyId);
                list = (List<StockTransferPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    @Override
    public StockTransferPolicy findByAffiliate_First(long affiliateIndex, long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchByAffiliate_First(affiliateIndex, companyId, orderByComparator);
        if (stockTransferPolicy != null)
        {
            return stockTransferPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyException(sb.toString());
    }


    /**
     * Returns the first stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy, or <code>null</code> if a
     *         matching stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchByAffiliate_First(long affiliateIndex, long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        List<StockTransferPolicy> list = findByAffiliate(affiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    @Override
    public StockTransferPolicy findByAffiliate_Last(long affiliateIndex, long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchByAffiliate_Last(affiliateIndex, companyId, orderByComparator);
        if (stockTransferPolicy != null)
        {
            return stockTransferPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyException(sb.toString());
    }


    /**
     * Returns the last stock transfer policy in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchByAffiliate_Last(long affiliateIndex, long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        int count = countByAffiliate(affiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferPolicy> list = findByAffiliate(affiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer policies before and after the current stock transfer
     * policy in the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param policyIndex the primary key of the current stock transfer policy
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy[] findByAffiliate_PrevAndNext(long policyIndex, long affiliateIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = findByPrimaryKey(policyIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicy[] array = new StockTransferPolicyImpl[3];
            array[0] = getByAffiliate_PrevAndNext(session, stockTransferPolicy, affiliateIndex, companyId, orderByComparator, true);
            array[1] = stockTransferPolicy;
            array[2] = getByAffiliate_PrevAndNext(session, stockTransferPolicy, affiliateIndex, companyId, orderByComparator, false);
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


    protected StockTransferPolicy getByAffiliate_PrevAndNext(Session session, StockTransferPolicy stockTransferPolicy, long affiliateIndex,
            long companyId, OrderByComparator<StockTransferPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY_WHERE);
        sb.append(_FINDER_COLUMN_AFFILIATE_AFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_AFFILIATE_COMPANYID_2);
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
            sb.append(StockTransferPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(affiliateIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferPolicy> list = query.list();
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
     * Removes all the stock transfer policies where affiliateIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByAffiliate(long affiliateIndex, long companyId)
    {
        for (StockTransferPolicy stockTransferPolicy : findByAffiliate(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferPolicy);
        }
    }


    /**
     * Returns the number of stock transfer policies where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    @Override
    public int countByAffiliate(long affiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliate;
        Object[] finderArgs = new Object[]{affiliateIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATE_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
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

    private static final String _FINDER_COLUMN_AFFILIATE_AFFILIATEINDEX_2 = "stockTransferPolicy.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATE_COMPANYID_2 = "stockTransferPolicy.companyId = ?";
    private FinderPath _finderPathFetchBystockTransferPolicyName;
    private FinderPath _finderPathCountBystockTransferPolicyName;


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or throws a <code>NoSuchStockTransferPolicyException</code> if it
     * could not be found.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    @Override
    public StockTransferPolicy findBystockTransferPolicyName(String stockTransferPolicyName, long companyId) throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchBystockTransferPolicyName(stockTransferPolicyName, companyId);
        if (stockTransferPolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("stockTransferPolicyName=");
            sb.append(stockTransferPolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchStockTransferPolicyException(sb.toString());
        }
        return stockTransferPolicy;
    }


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
    {
        return fetchBystockTransferPolicyName(stockTransferPolicyName, companyId, true);
    }


    /**
     * Returns the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchBystockTransferPolicyName(String stockTransferPolicyName, long companyId, boolean useFinderCache)
    {
        stockTransferPolicyName = Objects.toString(stockTransferPolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{stockTransferPolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBystockTransferPolicyName, finderArgs);
        }
        if (result instanceof StockTransferPolicy)
        {
            StockTransferPolicy stockTransferPolicy = (StockTransferPolicy) result;
            if (!Objects.equals(stockTransferPolicyName, stockTransferPolicy.getStockTransferPolicyName())
                    || (companyId != stockTransferPolicy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY_WHERE);
            boolean bindStockTransferPolicyName = false;
            if (stockTransferPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_3);
            }
            else
            {
                bindStockTransferPolicyName = true;
                sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindStockTransferPolicyName)
                {
                    queryPos.add(stockTransferPolicyName);
                }
                queryPos.add(companyId);
                List<StockTransferPolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBystockTransferPolicyName, finderArgs, list);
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
                                finderArgs = new Object[]{stockTransferPolicyName, companyId};
                            }
                            _log.warn("StockTransferPolicyPersistenceImpl.fetchBystockTransferPolicyName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    StockTransferPolicy stockTransferPolicy = list.get(0);
                    result = stockTransferPolicy;
                    cacheResult(stockTransferPolicy);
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
            return (StockTransferPolicy) result;
        }
    }


    /**
     * Removes the stock transfer policy where stockTransferPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the stock transfer policy that was removed
     */
    @Override
    public StockTransferPolicy removeBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
            throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = findBystockTransferPolicyName(stockTransferPolicyName, companyId);
        return remove(stockTransferPolicy);
    }


    /**
     * Returns the number of stock transfer policies where stockTransferPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param stockTransferPolicyName the stock transfer policy name
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
     */
    @Override
    public int countBystockTransferPolicyName(String stockTransferPolicyName, long companyId)
    {
        stockTransferPolicyName = Objects.toString(stockTransferPolicyName, "");
        FinderPath finderPath = _finderPathCountBystockTransferPolicyName;
        Object[] finderArgs = new Object[]{stockTransferPolicyName, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICY_WHERE);
            boolean bindStockTransferPolicyName = false;
            if (stockTransferPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_3);
            }
            else
            {
                bindStockTransferPolicyName = true;
                sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindStockTransferPolicyName)
                {
                    queryPos.add(stockTransferPolicyName);
                }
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

    private static final String _FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_2 = "stockTransferPolicy.stockTransferPolicyName = ? AND ";
    private static final String _FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_STOCKTRANSFERPOLICYNAME_3 = "(stockTransferPolicy.stockTransferPolicyName IS NULL OR stockTransferPolicy.stockTransferPolicyName = '') AND ";
    private static final String _FINDER_COLUMN_STOCKTRANSFERPOLICYNAME_COMPANYID_2 = "stockTransferPolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator,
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
        List<StockTransferPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferPolicy stockTransferPolicy : list)
                {
                    if (companyId != stockTransferPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    @Override
    public StockTransferPolicy findByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferPolicy != null)
        {
            return stockTransferPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyException(sb.toString());
    }


    /**
     * Returns the first stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer policy, or <code>null</code> if a
     *         matching stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        List<StockTransferPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a matching stock transfer policy
     *             could not be found
     */
    @Override
    public StockTransferPolicy findByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
            throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferPolicy != null)
        {
            return stockTransferPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferPolicyException(sb.toString());
    }


    /**
     * Returns the last stock transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer policy, or <code>null</code> if a matching
     *         stock transfer policy could not be found
     */
    @Override
    public StockTransferPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer policies before and after the current stock transfer
     * policy in the ordered set where companyId = &#63;.
     *
     * @param policyIndex the primary key of the current stock transfer policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy[] findByCompanyId_PrevAndNext(long policyIndex, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator) throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = findByPrimaryKey(policyIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicy[] array = new StockTransferPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferPolicy, companyId, orderByComparator, true);
            array[1] = stockTransferPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferPolicy, companyId, orderByComparator, false);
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


    protected StockTransferPolicy getByCompanyId_PrevAndNext(Session session, StockTransferPolicy stockTransferPolicy, long companyId,
            OrderByComparator<StockTransferPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY_WHERE);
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
            sb.append(StockTransferPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferPolicy> list = query.list();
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
     * Removes all the stock transfer policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferPolicy stockTransferPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferPolicy);
        }
    }


    /**
     * Returns the number of stock transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer policies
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
            sb.append(_SQL_COUNT_STOCKTRANSFERPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferPolicy.companyId = ?";


    public StockTransferPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("stockTransferPolicyName", "stockTransferPolicyname");
        setDBColumnNames(dbColumnNames);
        setModelClass(StockTransferPolicy.class);
        setModelImplClass(StockTransferPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(StockTransferPolicyTable.INSTANCE);
    }


    /**
     * Caches the stock transfer policy in the entity cache if it is enabled.
     *
     * @param stockTransferPolicy the stock transfer policy
     */
    @Override
    public void cacheResult(StockTransferPolicy stockTransferPolicy)
    {
        dummyEntityCache.putResult(StockTransferPolicyImpl.class, stockTransferPolicy.getPrimaryKey(), stockTransferPolicy);
        dummyFinderCache.putResult(_finderPathFetchBystockTransferPolicyName,
                new Object[]{stockTransferPolicy.getStockTransferPolicyName(), stockTransferPolicy.getCompanyId()}, stockTransferPolicy);
    }


    /**
     * Caches the stock transfer policies in the entity cache if it is enabled.
     *
     * @param stockTransferPolicies the stock transfer policies
     */
    @Override
    public void cacheResult(List<StockTransferPolicy> stockTransferPolicies)
    {
        for (StockTransferPolicy stockTransferPolicy : stockTransferPolicies)
        {
            if (dummyEntityCache.getResult(StockTransferPolicyImpl.class, stockTransferPolicy.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferPolicy);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferPolicyImpl.class);
        dummyFinderCache.clearCache(StockTransferPolicyImpl.class);
    }


    /**
     * Clears the cache for the stock transfer policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferPolicy stockTransferPolicy)
    {
        dummyEntityCache.removeResult(StockTransferPolicyImpl.class, stockTransferPolicy);
    }


    @Override
    public void clearCache(List<StockTransferPolicy> stockTransferPolicies)
    {
        for (StockTransferPolicy stockTransferPolicy : stockTransferPolicies)
        {
            dummyEntityCache.removeResult(StockTransferPolicyImpl.class, stockTransferPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferPolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(StockTransferPolicyModelImpl stockTransferPolicyModelImpl)
    {
        Object[] args = new Object[]{stockTransferPolicyModelImpl.getStockTransferPolicyName(), stockTransferPolicyModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBystockTransferPolicyName, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBystockTransferPolicyName, args, stockTransferPolicyModelImpl);
    }


    /**
     * Creates a new stock transfer policy with the primary key. Does not add the stock
     * transfer policy to the database.
     *
     * @param policyIndex the primary key for the new stock transfer policy
     * @return the new stock transfer policy
     */
    @Override
    public StockTransferPolicy create(long policyIndex)
    {
        StockTransferPolicy stockTransferPolicy = new StockTransferPolicyImpl();
        stockTransferPolicy.setNew(true);
        stockTransferPolicy.setPrimaryKey(policyIndex);
        stockTransferPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferPolicy;
    }


    /**
     * Removes the stock transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy that was removed
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy remove(long policyIndex) throws NoSuchStockTransferPolicyException
    {
        return remove((Serializable) policyIndex);
    }


    /**
     * Removes the stock transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer policy
     * @return the stock transfer policy that was removed
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy remove(Serializable primaryKey) throws NoSuchStockTransferPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferPolicy stockTransferPolicy = (StockTransferPolicy) session.get(StockTransferPolicyImpl.class, primaryKey);
            if (stockTransferPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferPolicy);
        }
        catch (NoSuchStockTransferPolicyException noSuchEntityException)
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
    protected StockTransferPolicy removeImpl(StockTransferPolicy stockTransferPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferPolicy))
            {
                stockTransferPolicy = (StockTransferPolicy) session.get(StockTransferPolicyImpl.class, stockTransferPolicy.getPrimaryKeyObj());
            }
            if (stockTransferPolicy != null)
            {
                session.delete(stockTransferPolicy);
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
        if (stockTransferPolicy != null)
        {
            clearCache(stockTransferPolicy);
        }
        return stockTransferPolicy;
    }


    @Override
    public StockTransferPolicy updateImpl(StockTransferPolicy stockTransferPolicy)
    {
        boolean isNew = stockTransferPolicy.isNew();
        if (!(stockTransferPolicy instanceof StockTransferPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom StockTransferPolicy implementation " + stockTransferPolicy.getClass());
        }
        StockTransferPolicyModelImpl stockTransferPolicyModelImpl = (StockTransferPolicyModelImpl) stockTransferPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferPolicy);
            }
            else
            {
                stockTransferPolicy = (StockTransferPolicy) session.merge(stockTransferPolicy);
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
        dummyEntityCache.putResult(StockTransferPolicyImpl.class, stockTransferPolicyModelImpl, false, true);
        cacheUniqueFindersCache(stockTransferPolicyModelImpl);
        if (isNew)
        {
            stockTransferPolicy.setNew(false);
        }
        stockTransferPolicy.resetOriginalValues();
        return stockTransferPolicy;
    }


    /**
     * Returns the stock transfer policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferPolicyException
    {
        StockTransferPolicy stockTransferPolicy = fetchByPrimaryKey(primaryKey);
        if (stockTransferPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferPolicy;
    }


    /**
     * Returns the stock transfer policy with the primary key or throws a
     * <code>NoSuchStockTransferPolicyException</code> if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws NoSuchStockTransferPolicyException if a stock transfer policy with the
     *             primary key could not be found
     */
    @Override
    public StockTransferPolicy findByPrimaryKey(long policyIndex) throws NoSuchStockTransferPolicyException
    {
        return findByPrimaryKey((Serializable) policyIndex);
    }


    /**
     * Returns the stock transfer policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy, or <code>null</code> if a stock transfer policy
     *         with the primary key could not be found
     */
    @Override
    public StockTransferPolicy fetchByPrimaryKey(long policyIndex)
    {
        return fetchByPrimaryKey((Serializable) policyIndex);
    }


    /**
     * Returns all the stock transfer policies.
     *
     * @return the stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findAll(int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer policies
     */
    @Override
    public List<StockTransferPolicy> findAll(int start, int end, OrderByComparator<StockTransferPolicy> orderByComparator, boolean useFinderCache)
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
        List<StockTransferPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERPOLICY;
                sql = sql.concat(StockTransferPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferPolicy stockTransferPolicy : findAll())
        {
            remove(stockTransferPolicy);
        }
    }


    /**
     * Returns the number of stock transfer policies.
     *
     * @return the number of stock transfer policies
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERPOLICY);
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
        return "policyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferPolicyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByAffiliate = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliate", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByAffiliate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAffiliate",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathCountByAffiliate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliate",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"affiliateIndex", "companyId"}, false);
        _finderPathFetchBystockTransferPolicyName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBystockTransferPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"stockTransferPolicyname", "companyId"}, true);
        _finderPathCountBystockTransferPolicyName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBystockTransferPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"stockTransferPolicyname", "companyId"}, false);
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
        dummyEntityCache.removeCache(StockTransferPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_STOCKTRANSFERPOLICY = "SELECT stockTransferPolicy FROM StockTransferPolicy stockTransferPolicy";
    private static final String _SQL_SELECT_STOCKTRANSFERPOLICY_WHERE = "SELECT stockTransferPolicy FROM StockTransferPolicy stockTransferPolicy WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERPOLICY = "SELECT COUNT(stockTransferPolicy) FROM StockTransferPolicy stockTransferPolicy";
    private static final String _SQL_COUNT_STOCKTRANSFERPOLICY_WHERE = "SELECT COUNT(stockTransferPolicy) FROM StockTransferPolicy stockTransferPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"stockTransferPolicyName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferPolicyModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferPolicyModelImpl stockTransferPolicyModelImpl = (StockTransferPolicyModelImpl) baseModel;
            long columnBitmask = stockTransferPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferPolicyModelImpl stockTransferPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}