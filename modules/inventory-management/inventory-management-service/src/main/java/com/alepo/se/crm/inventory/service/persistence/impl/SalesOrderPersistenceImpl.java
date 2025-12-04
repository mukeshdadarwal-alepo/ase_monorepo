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

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderTable;
import com.alepo.se.crm.inventory.model.impl.SalesOrderImpl;
import com.alepo.se.crm.inventory.model.impl.SalesOrderModelImpl;
import com.alepo.se.crm.inventory.service.persistence.SalesOrderPersistence;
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
 * The persistence implementation for the sales order service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SalesOrderPersistence.class, BasePersistence.class})
public class SalesOrderPersistenceImpl extends BasePersistenceImpl<SalesOrder> implements SalesOrderPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SalesOrderUtil</code> to access the sales order persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SalesOrderImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySystemUserIndex;
    private FinderPath _finderPathWithoutPaginationFindBySystemUserIndex;
    private FinderPath _finderPathCountBySystemUserIndex;


    /**
     * Returns all the sales orders where systemUserIndex = &#63; and companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the matching sales orders
     */
    @Override
    public List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId)
    {
        return findBySystemUserIndex(systemUserIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales orders where systemUserIndex = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of matching sales orders
     */
    @Override
    public List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end)
    {
        return findBySystemUserIndex(systemUserIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales orders where systemUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales orders
     */
    @Override
    public List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrder> orderByComparator)
    {
        return findBySystemUserIndex(systemUserIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales orders where systemUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales orders
     */
    @Override
    public List<SalesOrder> findBySystemUserIndex(long systemUserIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySystemUserIndex;
                finderArgs = new Object[]{systemUserIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySystemUserIndex;
            finderArgs = new Object[]{systemUserIndex, companyId, start, end, orderByComparator};
        }
        List<SalesOrder> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrder>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesOrder salesOrder : list)
                {
                    if ((systemUserIndex != salesOrder.getSystemUserIndex()) || (companyId != salesOrder.getCompanyId()))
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
            sb.append(_SQL_SELECT_SALESORDER_WHERE);
            sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_SYSTEMUSERINDEX_2);
            sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesOrderModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(systemUserIndex);
                queryPos.add(companyId);
                list = (List<SalesOrder>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    @Override
    public SalesOrder findBySystemUserIndex_First(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchBySystemUserIndex_First(systemUserIndex, companyId, orderByComparator);
        if (salesOrder != null)
        {
            return salesOrder;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("systemUserIndex=");
        sb.append(systemUserIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderException(sb.toString());
    }


    /**
     * Returns the first sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    @Override
    public SalesOrder fetchBySystemUserIndex_First(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        List<SalesOrder> list = findBySystemUserIndex(systemUserIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    @Override
    public SalesOrder findBySystemUserIndex_Last(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchBySystemUserIndex_Last(systemUserIndex, companyId, orderByComparator);
        if (salesOrder != null)
        {
            return salesOrder;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("systemUserIndex=");
        sb.append(systemUserIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderException(sb.toString());
    }


    /**
     * Returns the last sales order in the ordered set where systemUserIndex = &#63; and
     * companyId = &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    @Override
    public SalesOrder fetchBySystemUserIndex_Last(long systemUserIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        int count = countBySystemUserIndex(systemUserIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesOrder> list = findBySystemUserIndex(systemUserIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales orders before and after the current sales order in the ordered
     * set where systemUserIndex = &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the primary key of the current sales order
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder[] findBySystemUserIndex_PrevAndNext(long salesOrderIndex, long systemUserIndex, long companyId,
            OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = findByPrimaryKey(salesOrderIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesOrder[] array = new SalesOrderImpl[3];
            array[0] = getBySystemUserIndex_PrevAndNext(session, salesOrder, systemUserIndex, companyId, orderByComparator, true);
            array[1] = salesOrder;
            array[2] = getBySystemUserIndex_PrevAndNext(session, salesOrder, systemUserIndex, companyId, orderByComparator, false);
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


    protected SalesOrder getBySystemUserIndex_PrevAndNext(Session session, SalesOrder salesOrder, long systemUserIndex, long companyId,
            OrderByComparator<SalesOrder> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESORDER_WHERE);
        sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_SYSTEMUSERINDEX_2);
        sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_COMPANYID_2);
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
            sb.append(SalesOrderModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(systemUserIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesOrder))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesOrder> list = query.list();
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
     * Removes all the sales orders where systemUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     */
    @Override
    public void removeBySystemUserIndex(long systemUserIndex, long companyId)
    {
        for (SalesOrder salesOrder : findBySystemUserIndex(systemUserIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesOrder);
        }
    }


    /**
     * Returns the number of sales orders where systemUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param systemUserIndex the system user index
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    @Override
    public int countBySystemUserIndex(long systemUserIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySystemUserIndex;
        Object[] finderArgs = new Object[]{systemUserIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SALESORDER_WHERE);
            sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_SYSTEMUSERINDEX_2);
            sb.append(_FINDER_COLUMN_SYSTEMUSERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(systemUserIndex);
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

    private static final String _FINDER_COLUMN_SYSTEMUSERINDEX_SYSTEMUSERINDEX_2 = "salesOrder.systemUserIndex = ? AND ";
    private static final String _FINDER_COLUMN_SYSTEMUSERINDEX_COMPANYID_2 = "salesOrder.companyId = ?";
    private FinderPath _finderPathFetchByAffiliateIndexSystemUserIndex;
    private FinderPath _finderPathCountByAffiliateIndexSystemUserIndex;


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSalesOrderException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    @Override
    public SalesOrder findByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
        if (salesOrder == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("affiliateIndex=");
            sb.append(affiliateIndex);
            sb.append(", systemUserIndex=");
            sb.append(systemUserIndex);
            sb.append(", dispatched=");
            sb.append(dispatched);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSalesOrderException(sb.toString());
        }
        return salesOrder;
    }


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the matching sales order, or <code>null</code> if a matching sales order
     *         could not be found
     */
    @Override
    public SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
    {
        return fetchByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId, true);
    }


    /**
     * Returns the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales order, or <code>null</code> if a matching sales order
     *         could not be found
     */
    @Override
    public SalesOrder fetchByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{affiliateIndex, systemUserIndex, dispatched, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByAffiliateIndexSystemUserIndex, finderArgs);
        }
        if (result instanceof SalesOrder)
        {
            SalesOrder salesOrder = (SalesOrder) result;
            if ((affiliateIndex != salesOrder.getAffiliateIndex()) || (systemUserIndex != salesOrder.getSystemUserIndex())
                    || (dispatched != salesOrder.isDispatched()) || (companyId != salesOrder.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_SALESORDER_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_SYSTEMUSERINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_DISPATCHED_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(systemUserIndex);
                queryPos.add(dispatched);
                queryPos.add(companyId);
                List<SalesOrder> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexSystemUserIndex, finderArgs, list);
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
                                finderArgs = new Object[]{affiliateIndex, systemUserIndex, dispatched, companyId};
                            }
                            _log.warn(
                                    "SalesOrderPersistenceImpl.fetchByAffiliateIndexSystemUserIndex(long, long, boolean, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SalesOrder salesOrder = list.get(0);
                    result = salesOrder;
                    cacheResult(salesOrder);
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
            return (SalesOrder) result;
        }
    }


    /**
     * Removes the sales order where affiliateIndex = &#63; and systemUserIndex = &#63;
     * and dispatched = &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the sales order that was removed
     */
    @Override
    public SalesOrder removeByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
            throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = findByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, dispatched, companyId);
        return remove(salesOrder);
    }


    /**
     * Returns the number of sales orders where affiliateIndex = &#63; and systemUserIndex
     * = &#63; and dispatched = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param systemUserIndex the system user index
     * @param dispatched the dispatched
     * @param companyId the company ID
     * @return the number of matching sales orders
     */
    @Override
    public int countByAffiliateIndexSystemUserIndex(long affiliateIndex, long systemUserIndex, boolean dispatched, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliateIndexSystemUserIndex;
        Object[] finderArgs = new Object[]{affiliateIndex, systemUserIndex, dispatched, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SALESORDER_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_SYSTEMUSERINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_DISPATCHED_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(systemUserIndex);
                queryPos.add(dispatched);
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

    private static final String _FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_AFFILIATEINDEX_2 = "salesOrder.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_SYSTEMUSERINDEX_2 = "salesOrder.systemUserIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_DISPATCHED_2 = "salesOrder.dispatched = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEXSYSTEMUSERINDEX_COMPANYID_2 = "salesOrder.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales orders
     */
    @Override
    public List<SalesOrder> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of matching sales orders
     */
    @Override
    public List<SalesOrder> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales orders
     */
    @Override
    public List<SalesOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrder> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales orders
     */
    @Override
    public List<SalesOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrder> orderByComparator,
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
        List<SalesOrder> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrder>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesOrder salesOrder : list)
                {
                    if (companyId != salesOrder.getCompanyId())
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
            sb.append(_SQL_SELECT_SALESORDER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesOrderModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SalesOrder>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    @Override
    public SalesOrder findByCompanyId_First(long companyId, OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchByCompanyId_First(companyId, orderByComparator);
        if (salesOrder != null)
        {
            return salesOrder;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderException(sb.toString());
    }


    /**
     * Returns the first sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    @Override
    public SalesOrder fetchByCompanyId_First(long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        List<SalesOrder> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order
     * @throws NoSuchSalesOrderException if a matching sales order could not be found
     */
    @Override
    public SalesOrder findByCompanyId_Last(long companyId, OrderByComparator<SalesOrder> orderByComparator) throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchByCompanyId_Last(companyId, orderByComparator);
        if (salesOrder != null)
        {
            return salesOrder;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderException(sb.toString());
    }


    /**
     * Returns the last sales order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order, or <code>null</code> if a matching sales
     *         order could not be found
     */
    @Override
    public SalesOrder fetchByCompanyId_Last(long companyId, OrderByComparator<SalesOrder> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesOrder> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales orders before and after the current sales order in the ordered
     * set where companyId = &#63;.
     *
     * @param salesOrderIndex the primary key of the current sales order
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder[] findByCompanyId_PrevAndNext(long salesOrderIndex, long companyId, OrderByComparator<SalesOrder> orderByComparator)
            throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = findByPrimaryKey(salesOrderIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesOrder[] array = new SalesOrderImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, salesOrder, companyId, orderByComparator, true);
            array[1] = salesOrder;
            array[2] = getByCompanyId_PrevAndNext(session, salesOrder, companyId, orderByComparator, false);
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


    protected SalesOrder getByCompanyId_PrevAndNext(Session session, SalesOrder salesOrder, long companyId,
            OrderByComparator<SalesOrder> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESORDER_WHERE);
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
            sb.append(SalesOrderModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesOrder))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesOrder> list = query.list();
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
     * Removes all the sales orders where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SalesOrder salesOrder : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesOrder);
        }
    }


    /**
     * Returns the number of sales orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales orders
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
            sb.append(_SQL_COUNT_SALESORDER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "salesOrder.companyId = ?";


    public SalesOrderPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("salesOrderIndex", "SalesOrderIndex");
        dbColumnNames.put("salesOrderDate", "SalesOrderDate");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("systemUserIndex", "SystemUserIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(SalesOrder.class);
        setModelImplClass(SalesOrderImpl.class);
        setModelPKClass(long.class);
        setTable(SalesOrderTable.INSTANCE);
    }


    /**
     * Caches the sales order in the entity cache if it is enabled.
     *
     * @param salesOrder the sales order
     */
    @Override
    public void cacheResult(SalesOrder salesOrder)
    {
        dummyEntityCache.putResult(SalesOrderImpl.class, salesOrder.getPrimaryKey(), salesOrder);
        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexSystemUserIndex,
                new Object[]{salesOrder.getAffiliateIndex(), salesOrder.getSystemUserIndex(), salesOrder.isDispatched(), salesOrder.getCompanyId()},
                salesOrder);
    }


    /**
     * Caches the sales orders in the entity cache if it is enabled.
     *
     * @param salesOrders the sales orders
     */
    @Override
    public void cacheResult(List<SalesOrder> salesOrders)
    {
        for (SalesOrder salesOrder : salesOrders)
        {
            if (dummyEntityCache.getResult(SalesOrderImpl.class, salesOrder.getPrimaryKey()) == null)
            {
                cacheResult(salesOrder);
            }
        }
    }


    /**
     * Clears the cache for all sales orders.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SalesOrderImpl.class);
        dummyFinderCache.clearCache(SalesOrderImpl.class);
    }


    /**
     * Clears the cache for the sales order.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SalesOrder salesOrder)
    {
        dummyEntityCache.removeResult(SalesOrderImpl.class, salesOrder);
    }


    @Override
    public void clearCache(List<SalesOrder> salesOrders)
    {
        for (SalesOrder salesOrder : salesOrders)
        {
            dummyEntityCache.removeResult(SalesOrderImpl.class, salesOrder);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SalesOrderImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SalesOrderImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SalesOrderModelImpl salesOrderModelImpl)
    {
        Object[] args = new Object[]{salesOrderModelImpl.getAffiliateIndex(), salesOrderModelImpl.getSystemUserIndex(),
                salesOrderModelImpl.isDispatched(), salesOrderModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByAffiliateIndexSystemUserIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexSystemUserIndex, args, salesOrderModelImpl);
    }


    /**
     * Creates a new sales order with the primary key. Does not add the sales order to the
     * database.
     *
     * @param salesOrderIndex the primary key for the new sales order
     * @return the new sales order
     */
    @Override
    public SalesOrder create(long salesOrderIndex)
    {
        SalesOrder salesOrder = new SalesOrderImpl();
        salesOrder.setNew(true);
        salesOrder.setPrimaryKey(salesOrderIndex);
        salesOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesOrder;
    }


    /**
     * Removes the sales order with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order that was removed
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder remove(long salesOrderIndex) throws NoSuchSalesOrderException
    {
        return remove((Serializable) salesOrderIndex);
    }


    /**
     * Removes the sales order with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the sales order
     * @return the sales order that was removed
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder remove(Serializable primaryKey) throws NoSuchSalesOrderException
    {
        Session session = null;
        try
        {
            session = openSession();
            SalesOrder salesOrder = (SalesOrder) session.get(SalesOrderImpl.class, primaryKey);
            if (salesOrder == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSalesOrderException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(salesOrder);
        }
        catch (NoSuchSalesOrderException noSuchEntityException)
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
    protected SalesOrder removeImpl(SalesOrder salesOrder)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(salesOrder))
            {
                salesOrder = (SalesOrder) session.get(SalesOrderImpl.class, salesOrder.getPrimaryKeyObj());
            }
            if (salesOrder != null)
            {
                session.delete(salesOrder);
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
        if (salesOrder != null)
        {
            clearCache(salesOrder);
        }
        return salesOrder;
    }


    @Override
    public SalesOrder updateImpl(SalesOrder salesOrder)
    {
        boolean isNew = salesOrder.isNew();
        if (!(salesOrder instanceof SalesOrderModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(salesOrder.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(salesOrder);
                throw new IllegalArgumentException("Implement ModelWrapper in salesOrder proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SalesOrder implementation " + salesOrder.getClass());
        }
        SalesOrderModelImpl salesOrderModelImpl = (SalesOrderModelImpl) salesOrder;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(salesOrder);
            }
            else
            {
                salesOrder = (SalesOrder) session.merge(salesOrder);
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
        dummyEntityCache.putResult(SalesOrderImpl.class, salesOrderModelImpl, false, true);
        cacheUniqueFindersCache(salesOrderModelImpl);
        if (isNew)
        {
            salesOrder.setNew(false);
        }
        salesOrder.resetOriginalValues();
        return salesOrder;
    }


    /**
     * Returns the sales order with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sales order
     * @return the sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder findByPrimaryKey(Serializable primaryKey) throws NoSuchSalesOrderException
    {
        SalesOrder salesOrder = fetchByPrimaryKey(primaryKey);
        if (salesOrder == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSalesOrderException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return salesOrder;
    }


    /**
     * Returns the sales order with the primary key or throws a
     * <code>NoSuchSalesOrderException</code> if it could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order
     * @throws NoSuchSalesOrderException if a sales order with the primary key could not
     *             be found
     */
    @Override
    public SalesOrder findByPrimaryKey(long salesOrderIndex) throws NoSuchSalesOrderException
    {
        return findByPrimaryKey((Serializable) salesOrderIndex);
    }


    /**
     * Returns the sales order with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order, or <code>null</code> if a sales order with the primary key
     *         could not be found
     */
    @Override
    public SalesOrder fetchByPrimaryKey(long salesOrderIndex)
    {
        return fetchByPrimaryKey((Serializable) salesOrderIndex);
    }


    /**
     * Returns all the sales orders.
     *
     * @return the sales orders
     */
    @Override
    public List<SalesOrder> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of sales orders
     */
    @Override
    public List<SalesOrder> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales orders
     */
    @Override
    public List<SalesOrder> findAll(int start, int end, OrderByComparator<SalesOrder> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales orders
     */
    @Override
    public List<SalesOrder> findAll(int start, int end, OrderByComparator<SalesOrder> orderByComparator, boolean useFinderCache)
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
        List<SalesOrder> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrder>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SALESORDER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SALESORDER;
                sql = sql.concat(SalesOrderModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SalesOrder>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sales orders from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SalesOrder salesOrder : findAll())
        {
            remove(salesOrder);
        }
    }


    /**
     * Returns the number of sales orders.
     *
     * @return the number of sales orders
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
                Query query = session.createQuery(_SQL_COUNT_SALESORDER);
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
        return "SalesOrderIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SALESORDER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SalesOrderModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sales order persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SalesOrderModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySystemUserIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySystemUserIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SystemUserIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySystemUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySystemUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SystemUserIndex", "companyId"}, true);
        _finderPathCountBySystemUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySystemUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SystemUserIndex", "companyId"}, false);
        _finderPathFetchByAffiliateIndexSystemUserIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByAffiliateIndexSystemUserIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"AffiliateIndex", "SystemUserIndex", "dispatched", "companyId"}, true);
        _finderPathCountByAffiliateIndexSystemUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByAffiliateIndexSystemUserIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"AffiliateIndex", "SystemUserIndex", "dispatched", "companyId"}, false);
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
        dummyEntityCache.removeCache(SalesOrderImpl.class.getName());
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
    private static final String _SQL_SELECT_SALESORDER = "SELECT salesOrder FROM SalesOrder salesOrder";
    private static final String _SQL_SELECT_SALESORDER_WHERE = "SELECT salesOrder FROM SalesOrder salesOrder WHERE ";
    private static final String _SQL_COUNT_SALESORDER = "SELECT COUNT(salesOrder) FROM SalesOrder salesOrder";
    private static final String _SQL_COUNT_SALESORDER_WHERE = "SELECT COUNT(salesOrder) FROM SalesOrder salesOrder WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "salesOrder.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SalesOrder exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SalesOrder exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SalesOrderPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"salesOrderIndex", "salesOrderDate", "affiliateIndex", "systemUserIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SalesOrderModelArgumentsResolver implements ArgumentsResolver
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
            SalesOrderModelImpl salesOrderModelImpl = (SalesOrderModelImpl) baseModel;
            long columnBitmask = salesOrderModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(salesOrderModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= salesOrderModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(salesOrderModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SalesOrderImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SalesOrderTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SalesOrderModelImpl salesOrderModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = salesOrderModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = salesOrderModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}