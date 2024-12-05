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

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.model.SalesOrderDetailTable;
import com.alepo.se.crm.inventory.model.impl.SalesOrderDetailImpl;
import com.alepo.se.crm.inventory.model.impl.SalesOrderDetailModelImpl;
import com.alepo.se.crm.inventory.service.persistence.SalesOrderDetailPersistence;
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
 * The persistence implementation for the sales order detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SalesOrderDetailPersistence.class, BasePersistence.class})
public class SalesOrderDetailPersistenceImpl extends BasePersistenceImpl<SalesOrderDetail> implements SalesOrderDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SalesOrderDetailUtil</code> to access the sales order detail persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SalesOrderDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySalesOrderIndex;
    private FinderPath _finderPathWithoutPaginationFindBySalesOrderIndex;
    private FinderPath _finderPathCountBySalesOrderIndex;


    /**
     * Returns all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        return findBySalesOrderIndex(salesOrderIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales order details where salesOrderIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end)
    {
        return findBySalesOrderIndex(salesOrderIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return findBySalesOrderIndex(salesOrderIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales order details where salesOrderIndex =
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
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findBySalesOrderIndex(long salesOrderIndex, long companyId, int start, int end,
            OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySalesOrderIndex;
                finderArgs = new Object[]{salesOrderIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySalesOrderIndex;
            finderArgs = new Object[]{salesOrderIndex, companyId, start, end, orderByComparator};
        }
        List<SalesOrderDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrderDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesOrderDetail salesOrderDetail : list)
                {
                    if ((salesOrderIndex != salesOrderDetail.getSalesOrderIndex()) || (companyId != salesOrderDetail.getCompanyId()))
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
            sb.append(_SQL_SELECT_SALESORDERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_SALESORDERINDEX_SALESORDERINDEX_2);
            sb.append(_FINDER_COLUMN_SALESORDERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesOrderDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(salesOrderIndex);
                queryPos.add(companyId);
                list = (List<SalesOrderDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    @Override
    public SalesOrderDetail findBySalesOrderIndex_First(long salesOrderIndex, long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchBySalesOrderIndex_First(salesOrderIndex, companyId, orderByComparator);
        if (salesOrderDetail != null)
        {
            return salesOrderDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderDetailException(sb.toString());
    }


    /**
     * Returns the first sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchBySalesOrderIndex_First(long salesOrderIndex, long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        List<SalesOrderDetail> list = findBySalesOrderIndex(salesOrderIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    @Override
    public SalesOrderDetail findBySalesOrderIndex_Last(long salesOrderIndex, long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchBySalesOrderIndex_Last(salesOrderIndex, companyId, orderByComparator);
        if (salesOrderDetail != null)
        {
            return salesOrderDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderDetailException(sb.toString());
    }


    /**
     * Returns the last sales order detail in the ordered set where salesOrderIndex =
     * &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchBySalesOrderIndex_Last(long salesOrderIndex, long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        int count = countBySalesOrderIndex(salesOrderIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesOrderDetail> list = findBySalesOrderIndex(salesOrderIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where salesOrderIndex = &#63; and companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail[] findBySalesOrderIndex_PrevAndNext(long salesOrderDetailIndex, long salesOrderIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = findByPrimaryKey(salesOrderDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesOrderDetail[] array = new SalesOrderDetailImpl[3];
            array[0] = getBySalesOrderIndex_PrevAndNext(session, salesOrderDetail, salesOrderIndex, companyId, orderByComparator, true);
            array[1] = salesOrderDetail;
            array[2] = getBySalesOrderIndex_PrevAndNext(session, salesOrderDetail, salesOrderIndex, companyId, orderByComparator, false);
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


    protected SalesOrderDetail getBySalesOrderIndex_PrevAndNext(Session session, SalesOrderDetail salesOrderDetail, long salesOrderIndex,
            long companyId, OrderByComparator<SalesOrderDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESORDERDETAIL_WHERE);
        sb.append(_FINDER_COLUMN_SALESORDERINDEX_SALESORDERINDEX_2);
        sb.append(_FINDER_COLUMN_SALESORDERINDEX_COMPANYID_2);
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
            sb.append(SalesOrderDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(salesOrderIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesOrderDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesOrderDetail> list = query.list();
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
     * Removes all the sales order details where salesOrderIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     */
    @Override
    public void removeBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        for (SalesOrderDetail salesOrderDetail : findBySalesOrderIndex(salesOrderIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesOrderDetail);
        }
    }


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    @Override
    public int countBySalesOrderIndex(long salesOrderIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySalesOrderIndex;
        Object[] finderArgs = new Object[]{salesOrderIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SALESORDERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_SALESORDERINDEX_SALESORDERINDEX_2);
            sb.append(_FINDER_COLUMN_SALESORDERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(salesOrderIndex);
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

    private static final String _FINDER_COLUMN_SALESORDERINDEX_SALESORDERINDEX_2 = "salesOrderDetail.salesOrderIndex = ? AND ";
    private static final String _FINDER_COLUMN_SALESORDERINDEX_COMPANYID_2 = "salesOrderDetail.companyId = ?";
    private FinderPath _finderPathFetchBySalesOrderIndexAndSerialNumber;
    private FinderPath _finderPathCountBySalesOrderIndexAndSerialNumber;


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    @Override
    public SalesOrderDetail findBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
        if (salesOrderDetail == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("salesOrderIndex=");
            sb.append(salesOrderIndex);
            sb.append(", serialNumber=");
            sb.append(serialNumber);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSalesOrderDetailException(sb.toString());
        }
        return salesOrderDetail;
    }


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
    {
        return fetchBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId, true);
    }


    /**
     * Returns the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales order detail, or <code>null</code> if a matching sales
     *         order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId, boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{salesOrderIndex, serialNumber, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySalesOrderIndexAndSerialNumber, finderArgs);
        }
        if (result instanceof SalesOrderDetail)
        {
            SalesOrderDetail salesOrderDetail = (SalesOrderDetail) result;
            if ((salesOrderIndex != salesOrderDetail.getSalesOrderIndex()) || !Objects.equals(serialNumber, salesOrderDetail.getSerialNumber())
                    || (companyId != salesOrderDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SALESORDERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SALESORDERINDEX_2);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(salesOrderIndex);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                queryPos.add(companyId);
                List<SalesOrderDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySalesOrderIndexAndSerialNumber, finderArgs, list);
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
                                finderArgs = new Object[]{salesOrderIndex, serialNumber, companyId};
                            }
                            _log.warn(
                                    "SalesOrderDetailPersistenceImpl.fetchBySalesOrderIndexAndSerialNumber(long, String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SalesOrderDetail salesOrderDetail = list.get(0);
                    result = salesOrderDetail;
                    cacheResult(salesOrderDetail);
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
            return (SalesOrderDetail) result;
        }
    }


    /**
     * Removes the sales order detail where salesOrderIndex = &#63; and serialNumber =
     * &#63; and companyId = &#63; from the database.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the sales order detail that was removed
     */
    @Override
    public SalesOrderDetail removeBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = findBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, companyId);
        return remove(salesOrderDetail);
    }


    /**
     * Returns the number of sales order details where salesOrderIndex = &#63; and
     * serialNumber = &#63; and companyId = &#63;.
     *
     * @param salesOrderIndex the sales order index
     * @param serialNumber the serial number
     * @param companyId the company ID
     * @return the number of matching sales order details
     */
    @Override
    public int countBySalesOrderIndexAndSerialNumber(long salesOrderIndex, String serialNumber, long companyId)
    {
        serialNumber = Objects.toString(serialNumber, "");
        FinderPath finderPath = _finderPathCountBySalesOrderIndexAndSerialNumber;
        Object[] finderArgs = new Object[]{salesOrderIndex, serialNumber, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SALESORDERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SALESORDERINDEX_2);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(salesOrderIndex);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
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

    private static final String _FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SALESORDERINDEX_2 = "salesOrderDetail.salesOrderIndex = ? AND ";
    private static final String _FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_2 = "salesOrderDetail.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_SERIALNUMBER_3 = "(salesOrderDetail.serialNumber IS NULL OR salesOrderDetail.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_SALESORDERINDEXANDSERIALNUMBER_COMPANYID_2 = "salesOrderDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales order details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales order details
     */
    @Override
    public List<SalesOrderDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator,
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
        List<SalesOrderDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrderDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesOrderDetail salesOrderDetail : list)
                {
                    if (companyId != salesOrderDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_SALESORDERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesOrderDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SalesOrderDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    @Override
    public SalesOrderDetail findByCompanyId_First(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (salesOrderDetail != null)
        {
            return salesOrderDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderDetailException(sb.toString());
    }


    /**
     * Returns the first sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchByCompanyId_First(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        List<SalesOrderDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail
     * @throws NoSuchSalesOrderDetailException if a matching sales order detail could not
     *             be found
     */
    @Override
    public SalesOrderDetail findByCompanyId_Last(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
            throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (salesOrderDetail != null)
        {
            return salesOrderDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesOrderDetailException(sb.toString());
    }


    /**
     * Returns the last sales order detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales order detail, or <code>null</code> if a matching
     *         sales order detail could not be found
     */
    @Override
    public SalesOrderDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesOrderDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales order details before and after the current sales order detail in
     * the ordered set where companyId = &#63;.
     *
     * @param salesOrderDetailIndex the primary key of the current sales order detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail[] findByCompanyId_PrevAndNext(long salesOrderDetailIndex, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator) throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = findByPrimaryKey(salesOrderDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesOrderDetail[] array = new SalesOrderDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, salesOrderDetail, companyId, orderByComparator, true);
            array[1] = salesOrderDetail;
            array[2] = getByCompanyId_PrevAndNext(session, salesOrderDetail, companyId, orderByComparator, false);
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


    protected SalesOrderDetail getByCompanyId_PrevAndNext(Session session, SalesOrderDetail salesOrderDetail, long companyId,
            OrderByComparator<SalesOrderDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESORDERDETAIL_WHERE);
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
            sb.append(SalesOrderDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesOrderDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesOrderDetail> list = query.list();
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
     * Removes all the sales order details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SalesOrderDetail salesOrderDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesOrderDetail);
        }
    }


    /**
     * Returns the number of sales order details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales order details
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
            sb.append(_SQL_COUNT_SALESORDERDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "salesOrderDetail.companyId = ?";


    public SalesOrderDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("salesOrderDetailIndex", "SalesOrderDetailIndex");
        dbColumnNames.put("salesOrderIndex", "SalesOrderIndex");
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        dbColumnNames.put("deviceType", "DeviceType");
        dbColumnNames.put("serialNumber", "SerialNumber");
        dbColumnNames.put("discountFlat", "DiscountFlat");
        setDBColumnNames(dbColumnNames);
        setModelClass(SalesOrderDetail.class);
        setModelImplClass(SalesOrderDetailImpl.class);
        setModelPKClass(long.class);
        setTable(SalesOrderDetailTable.INSTANCE);
    }


    /**
     * Caches the sales order detail in the entity cache if it is enabled.
     *
     * @param salesOrderDetail the sales order detail
     */
    @Override
    public void cacheResult(SalesOrderDetail salesOrderDetail)
    {
        dummyEntityCache.putResult(SalesOrderDetailImpl.class, salesOrderDetail.getPrimaryKey(), salesOrderDetail);
        dummyFinderCache.putResult(_finderPathFetchBySalesOrderIndexAndSerialNumber,
                new Object[]{salesOrderDetail.getSalesOrderIndex(), salesOrderDetail.getSerialNumber(), salesOrderDetail.getCompanyId()},
                salesOrderDetail);
    }


    /**
     * Caches the sales order details in the entity cache if it is enabled.
     *
     * @param salesOrderDetails the sales order details
     */
    @Override
    public void cacheResult(List<SalesOrderDetail> salesOrderDetails)
    {
        for (SalesOrderDetail salesOrderDetail : salesOrderDetails)
        {
            if (dummyEntityCache.getResult(SalesOrderDetailImpl.class, salesOrderDetail.getPrimaryKey()) == null)
            {
                cacheResult(salesOrderDetail);
            }
        }
    }


    /**
     * Clears the cache for all sales order details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SalesOrderDetailImpl.class);
        dummyFinderCache.clearCache(SalesOrderDetailImpl.class);
    }


    /**
     * Clears the cache for the sales order detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SalesOrderDetail salesOrderDetail)
    {
        dummyEntityCache.removeResult(SalesOrderDetailImpl.class, salesOrderDetail);
    }


    @Override
    public void clearCache(List<SalesOrderDetail> salesOrderDetails)
    {
        for (SalesOrderDetail salesOrderDetail : salesOrderDetails)
        {
            dummyEntityCache.removeResult(SalesOrderDetailImpl.class, salesOrderDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SalesOrderDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SalesOrderDetailImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SalesOrderDetailModelImpl salesOrderDetailModelImpl)
    {
        Object[] args = new Object[]{salesOrderDetailModelImpl.getSalesOrderIndex(), salesOrderDetailModelImpl.getSerialNumber(),
                salesOrderDetailModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySalesOrderIndexAndSerialNumber, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySalesOrderIndexAndSerialNumber, args, salesOrderDetailModelImpl);
    }


    /**
     * Creates a new sales order detail with the primary key. Does not add the sales order
     * detail to the database.
     *
     * @param salesOrderDetailIndex the primary key for the new sales order detail
     * @return the new sales order detail
     */
    @Override
    public SalesOrderDetail create(long salesOrderDetailIndex)
    {
        SalesOrderDetail salesOrderDetail = new SalesOrderDetailImpl();
        salesOrderDetail.setNew(true);
        salesOrderDetail.setPrimaryKey(salesOrderDetailIndex);
        salesOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesOrderDetail;
    }


    /**
     * Removes the sales order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail that was removed
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail remove(long salesOrderDetailIndex) throws NoSuchSalesOrderDetailException
    {
        return remove((Serializable) salesOrderDetailIndex);
    }


    /**
     * Removes the sales order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the sales order detail
     * @return the sales order detail that was removed
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail remove(Serializable primaryKey) throws NoSuchSalesOrderDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            SalesOrderDetail salesOrderDetail = (SalesOrderDetail) session.get(SalesOrderDetailImpl.class, primaryKey);
            if (salesOrderDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSalesOrderDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(salesOrderDetail);
        }
        catch (NoSuchSalesOrderDetailException noSuchEntityException)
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
    protected SalesOrderDetail removeImpl(SalesOrderDetail salesOrderDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(salesOrderDetail))
            {
                salesOrderDetail = (SalesOrderDetail) session.get(SalesOrderDetailImpl.class, salesOrderDetail.getPrimaryKeyObj());
            }
            if (salesOrderDetail != null)
            {
                session.delete(salesOrderDetail);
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
        if (salesOrderDetail != null)
        {
            clearCache(salesOrderDetail);
        }
        return salesOrderDetail;
    }


    @Override
    public SalesOrderDetail updateImpl(SalesOrderDetail salesOrderDetail)
    {
        boolean isNew = salesOrderDetail.isNew();
        if (!(salesOrderDetail instanceof SalesOrderDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(salesOrderDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(salesOrderDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in salesOrderDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SalesOrderDetail implementation " + salesOrderDetail.getClass());
        }
        SalesOrderDetailModelImpl salesOrderDetailModelImpl = (SalesOrderDetailModelImpl) salesOrderDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(salesOrderDetail);
            }
            else
            {
                salesOrderDetail = (SalesOrderDetail) session.merge(salesOrderDetail);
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
        dummyEntityCache.putResult(SalesOrderDetailImpl.class, salesOrderDetailModelImpl, false, true);
        cacheUniqueFindersCache(salesOrderDetailModelImpl);
        if (isNew)
        {
            salesOrderDetail.setNew(false);
        }
        salesOrderDetail.resetOriginalValues();
        return salesOrderDetail;
    }


    /**
     * Returns the sales order detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sales order detail
     * @return the sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchSalesOrderDetailException
    {
        SalesOrderDetail salesOrderDetail = fetchByPrimaryKey(primaryKey);
        if (salesOrderDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSalesOrderDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return salesOrderDetail;
    }


    /**
     * Returns the sales order detail with the primary key or throws a
     * <code>NoSuchSalesOrderDetailException</code> if it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail
     * @throws NoSuchSalesOrderDetailException if a sales order detail with the primary
     *             key could not be found
     */
    @Override
    public SalesOrderDetail findByPrimaryKey(long salesOrderDetailIndex) throws NoSuchSalesOrderDetailException
    {
        return findByPrimaryKey((Serializable) salesOrderDetailIndex);
    }


    /**
     * Returns the sales order detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail, or <code>null</code> if a sales order detail with
     *         the primary key could not be found
     */
    @Override
    public SalesOrderDetail fetchByPrimaryKey(long salesOrderDetailIndex)
    {
        return fetchByPrimaryKey((Serializable) salesOrderDetailIndex);
    }


    /**
     * Returns all the sales order details.
     *
     * @return the sales order details
     */
    @Override
    public List<SalesOrderDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of sales order details
     */
    @Override
    public List<SalesOrderDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales order details
     */
    @Override
    public List<SalesOrderDetail> findAll(int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales order details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales order details
     */
    @Override
    public List<SalesOrderDetail> findAll(int start, int end, OrderByComparator<SalesOrderDetail> orderByComparator, boolean useFinderCache)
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
        List<SalesOrderDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SalesOrderDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SALESORDERDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SALESORDERDETAIL;
                sql = sql.concat(SalesOrderDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SalesOrderDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sales order details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SalesOrderDetail salesOrderDetail : findAll())
        {
            remove(salesOrderDetail);
        }
    }


    /**
     * Returns the number of sales order details.
     *
     * @return the number of sales order details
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
                Query query = session.createQuery(_SQL_COUNT_SALESORDERDETAIL);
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
        return "SalesOrderDetailIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SALESORDERDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SalesOrderDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sales order detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SalesOrderDetailModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySalesOrderIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySalesOrderIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SalesOrderIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySalesOrderIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySalesOrderIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SalesOrderIndex", "companyId"}, true);
        _finderPathCountBySalesOrderIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySalesOrderIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SalesOrderIndex", "companyId"}, false);
        _finderPathFetchBySalesOrderIndexAndSerialNumber = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySalesOrderIndexAndSerialNumber",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SalesOrderIndex", "SerialNumber", "companyId"}, true);
        _finderPathCountBySalesOrderIndexAndSerialNumber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySalesOrderIndexAndSerialNumber", new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SalesOrderIndex", "SerialNumber", "companyId"}, false);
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
        dummyEntityCache.removeCache(SalesOrderDetailImpl.class.getName());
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
    private static final String _SQL_SELECT_SALESORDERDETAIL = "SELECT salesOrderDetail FROM SalesOrderDetail salesOrderDetail";
    private static final String _SQL_SELECT_SALESORDERDETAIL_WHERE = "SELECT salesOrderDetail FROM SalesOrderDetail salesOrderDetail WHERE ";
    private static final String _SQL_COUNT_SALESORDERDETAIL = "SELECT COUNT(salesOrderDetail) FROM SalesOrderDetail salesOrderDetail";
    private static final String _SQL_COUNT_SALESORDERDETAIL_WHERE = "SELECT COUNT(salesOrderDetail) FROM SalesOrderDetail salesOrderDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "salesOrderDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SalesOrderDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SalesOrderDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SalesOrderDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"salesOrderDetailIndex", "salesOrderIndex", "inventoryTypeIndex", "deviceType", "serialNumber", "discountFlat"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SalesOrderDetailModelArgumentsResolver implements ArgumentsResolver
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
            SalesOrderDetailModelImpl salesOrderDetailModelImpl = (SalesOrderDetailModelImpl) baseModel;
            long columnBitmask = salesOrderDetailModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(salesOrderDetailModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= salesOrderDetailModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(salesOrderDetailModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SalesOrderDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SalesOrderDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SalesOrderDetailModelImpl salesOrderDetailModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = salesOrderDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = salesOrderDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}