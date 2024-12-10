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

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException;
import com.alepo.se.crm.inventory.model.SalesReturnDetail;
import com.alepo.se.crm.inventory.model.SalesReturnDetailTable;
import com.alepo.se.crm.inventory.model.impl.SalesReturnDetailImpl;
import com.alepo.se.crm.inventory.model.impl.SalesReturnDetailModelImpl;
import com.alepo.se.crm.inventory.service.persistence.SalesReturnDetailPersistence;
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
 * The persistence implementation for the sales return detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SalesReturnDetailPersistence.class, BasePersistence.class})
public class SalesReturnDetailPersistenceImpl extends BasePersistenceImpl<SalesReturnDetail> implements SalesReturnDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SalesReturnDetailUtil</code> to access the sales return detail persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SalesReturnDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByDispatchOrderItemIndex;
    private FinderPath _finderPathCountByDispatchOrderItemIndex;


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchSalesReturnDetailException</code> if it could not
     * be found.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    @Override
    public SalesReturnDetail findByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId) throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = fetchByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
        if (salesReturnDetail == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("dispatchOrderItemIndex=");
            sb.append(dispatchOrderItemIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSalesReturnDetailException(sb.toString());
        }
        return salesReturnDetail;
    }


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    @Override
    public SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
    {
        return fetchByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId, true);
    }


    /**
     * Returns the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching sales return detail, or <code>null</code> if a matching sales
     *         return detail could not be found
     */
    @Override
    public SalesReturnDetail fetchByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{dispatchOrderItemIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByDispatchOrderItemIndex, finderArgs);
        }
        if (result instanceof SalesReturnDetail)
        {
            SalesReturnDetail salesReturnDetail = (SalesReturnDetail) result;
            if ((dispatchOrderItemIndex != salesReturnDetail.getDispatchOrderItemIndex()) || (companyId != salesReturnDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SALESRETURNDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_DISPATCHORDERITEMINDEX_DISPATCHORDERITEMINDEX_2);
            sb.append(_FINDER_COLUMN_DISPATCHORDERITEMINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(dispatchOrderItemIndex);
                queryPos.add(companyId);
                List<SalesReturnDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByDispatchOrderItemIndex, finderArgs, list);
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
                                finderArgs = new Object[]{dispatchOrderItemIndex, companyId};
                            }
                            _log.warn("SalesReturnDetailPersistenceImpl.fetchByDispatchOrderItemIndex(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SalesReturnDetail salesReturnDetail = list.get(0);
                    result = salesReturnDetail;
                    cacheResult(salesReturnDetail);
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
            return (SalesReturnDetail) result;
        }
    }


    /**
     * Removes the sales return detail where dispatchOrderItemIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the sales return detail that was removed
     */
    @Override
    public SalesReturnDetail removeByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId) throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = findByDispatchOrderItemIndex(dispatchOrderItemIndex, companyId);
        return remove(salesReturnDetail);
    }


    /**
     * Returns the number of sales return details where dispatchOrderItemIndex = &#63; and
     * companyId = &#63;.
     *
     * @param dispatchOrderItemIndex the dispatch order item index
     * @param companyId the company ID
     * @return the number of matching sales return details
     */
    @Override
    public int countByDispatchOrderItemIndex(long dispatchOrderItemIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByDispatchOrderItemIndex;
        Object[] finderArgs = new Object[]{dispatchOrderItemIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SALESRETURNDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_DISPATCHORDERITEMINDEX_DISPATCHORDERITEMINDEX_2);
            sb.append(_FINDER_COLUMN_DISPATCHORDERITEMINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(dispatchOrderItemIndex);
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

    private static final String _FINDER_COLUMN_DISPATCHORDERITEMINDEX_DISPATCHORDERITEMINDEX_2 = "salesReturnDetail.dispatchOrderItemIndex = ? AND ";
    private static final String _FINDER_COLUMN_DISPATCHORDERITEMINDEX_COMPANYID_2 = "salesReturnDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales return details
     */
    @Override
    public List<SalesReturnDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of matching sales return details
     */
    @Override
    public List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales return details
     */
    @Override
    public List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales return details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales return details
     */
    @Override
    public List<SalesReturnDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator,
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
        List<SalesReturnDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SalesReturnDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesReturnDetail salesReturnDetail : list)
                {
                    if (companyId != salesReturnDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_SALESRETURNDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesReturnDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SalesReturnDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    @Override
    public SalesReturnDetail findByCompanyId_First(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
            throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (salesReturnDetail != null)
        {
            return salesReturnDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesReturnDetailException(sb.toString());
    }


    /**
     * Returns the first sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    @Override
    public SalesReturnDetail fetchByCompanyId_First(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        List<SalesReturnDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail
     * @throws NoSuchSalesReturnDetailException if a matching sales return detail could
     *             not be found
     */
    @Override
    public SalesReturnDetail findByCompanyId_Last(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
            throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (salesReturnDetail != null)
        {
            return salesReturnDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesReturnDetailException(sb.toString());
    }


    /**
     * Returns the last sales return detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return detail, or <code>null</code> if a matching
     *         sales return detail could not be found
     */
    @Override
    public SalesReturnDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesReturnDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales return details before and after the current sales return detail
     * in the ordered set where companyId = &#63;.
     *
     * @param returnDetailIndex the primary key of the current sales return detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    @Override
    public SalesReturnDetail[] findByCompanyId_PrevAndNext(long returnDetailIndex, long companyId,
            OrderByComparator<SalesReturnDetail> orderByComparator) throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = findByPrimaryKey(returnDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesReturnDetail[] array = new SalesReturnDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, salesReturnDetail, companyId, orderByComparator, true);
            array[1] = salesReturnDetail;
            array[2] = getByCompanyId_PrevAndNext(session, salesReturnDetail, companyId, orderByComparator, false);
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


    protected SalesReturnDetail getByCompanyId_PrevAndNext(Session session, SalesReturnDetail salesReturnDetail, long companyId,
            OrderByComparator<SalesReturnDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESRETURNDETAIL_WHERE);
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
            sb.append(SalesReturnDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesReturnDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesReturnDetail> list = query.list();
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
     * Removes all the sales return details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SalesReturnDetail salesReturnDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesReturnDetail);
        }
    }


    /**
     * Returns the number of sales return details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales return details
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
            sb.append(_SQL_COUNT_SALESRETURNDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "salesReturnDetail.companyId = ?";


    public SalesReturnDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("dispatchOrderItemIndex", "DispatchOrderItemIndex");
        dbColumnNames.put("reason", "Reason");
        dbColumnNames.put("remark", "Remark");
        dbColumnNames.put("refund", "Refund");
        setDBColumnNames(dbColumnNames);
        setModelClass(SalesReturnDetail.class);
        setModelImplClass(SalesReturnDetailImpl.class);
        setModelPKClass(long.class);
        setTable(SalesReturnDetailTable.INSTANCE);
    }


    /**
     * Caches the sales return detail in the entity cache if it is enabled.
     *
     * @param salesReturnDetail the sales return detail
     */
    @Override
    public void cacheResult(SalesReturnDetail salesReturnDetail)
    {
        dummyEntityCache.putResult(SalesReturnDetailImpl.class, salesReturnDetail.getPrimaryKey(), salesReturnDetail);
        dummyFinderCache.putResult(_finderPathFetchByDispatchOrderItemIndex,
                new Object[]{salesReturnDetail.getDispatchOrderItemIndex(), salesReturnDetail.getCompanyId()}, salesReturnDetail);
    }


    /**
     * Caches the sales return details in the entity cache if it is enabled.
     *
     * @param salesReturnDetails the sales return details
     */
    @Override
    public void cacheResult(List<SalesReturnDetail> salesReturnDetails)
    {
        for (SalesReturnDetail salesReturnDetail : salesReturnDetails)
        {
            if (dummyEntityCache.getResult(SalesReturnDetailImpl.class, salesReturnDetail.getPrimaryKey()) == null)
            {
                cacheResult(salesReturnDetail);
            }
        }
    }


    /**
     * Clears the cache for all sales return details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SalesReturnDetailImpl.class);
        dummyFinderCache.clearCache(SalesReturnDetailImpl.class);
    }


    /**
     * Clears the cache for the sales return detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SalesReturnDetail salesReturnDetail)
    {
        dummyEntityCache.removeResult(SalesReturnDetailImpl.class, salesReturnDetail);
    }


    @Override
    public void clearCache(List<SalesReturnDetail> salesReturnDetails)
    {
        for (SalesReturnDetail salesReturnDetail : salesReturnDetails)
        {
            dummyEntityCache.removeResult(SalesReturnDetailImpl.class, salesReturnDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SalesReturnDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SalesReturnDetailImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SalesReturnDetailModelImpl salesReturnDetailModelImpl)
    {
        Object[] args = new Object[]{salesReturnDetailModelImpl.getDispatchOrderItemIndex(), salesReturnDetailModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByDispatchOrderItemIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByDispatchOrderItemIndex, args, salesReturnDetailModelImpl);
    }


    /**
     * Creates a new sales return detail with the primary key. Does not add the sales
     * return detail to the database.
     *
     * @param returnDetailIndex the primary key for the new sales return detail
     * @return the new sales return detail
     */
    @Override
    public SalesReturnDetail create(long returnDetailIndex)
    {
        SalesReturnDetail salesReturnDetail = new SalesReturnDetailImpl();
        salesReturnDetail.setNew(true);
        salesReturnDetail.setPrimaryKey(returnDetailIndex);
        salesReturnDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesReturnDetail;
    }


    /**
     * Removes the sales return detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail that was removed
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    @Override
    public SalesReturnDetail remove(long returnDetailIndex) throws NoSuchSalesReturnDetailException
    {
        return remove((Serializable) returnDetailIndex);
    }


    /**
     * Removes the sales return detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the sales return detail
     * @return the sales return detail that was removed
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    @Override
    public SalesReturnDetail remove(Serializable primaryKey) throws NoSuchSalesReturnDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            SalesReturnDetail salesReturnDetail = (SalesReturnDetail) session.get(SalesReturnDetailImpl.class, primaryKey);
            if (salesReturnDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSalesReturnDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(salesReturnDetail);
        }
        catch (NoSuchSalesReturnDetailException noSuchEntityException)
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
    protected SalesReturnDetail removeImpl(SalesReturnDetail salesReturnDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(salesReturnDetail))
            {
                salesReturnDetail = (SalesReturnDetail) session.get(SalesReturnDetailImpl.class, salesReturnDetail.getPrimaryKeyObj());
            }
            if (salesReturnDetail != null)
            {
                session.delete(salesReturnDetail);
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
        if (salesReturnDetail != null)
        {
            clearCache(salesReturnDetail);
        }
        return salesReturnDetail;
    }


    @Override
    public SalesReturnDetail updateImpl(SalesReturnDetail salesReturnDetail)
    {
        boolean isNew = salesReturnDetail.isNew();
        if (!(salesReturnDetail instanceof SalesReturnDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(salesReturnDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(salesReturnDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in salesReturnDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SalesReturnDetail implementation " + salesReturnDetail.getClass());
        }
        SalesReturnDetailModelImpl salesReturnDetailModelImpl = (SalesReturnDetailModelImpl) salesReturnDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(salesReturnDetail);
            }
            else
            {
                salesReturnDetail = (SalesReturnDetail) session.merge(salesReturnDetail);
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
        dummyEntityCache.putResult(SalesReturnDetailImpl.class, salesReturnDetailModelImpl, false, true);
        cacheUniqueFindersCache(salesReturnDetailModelImpl);
        if (isNew)
        {
            salesReturnDetail.setNew(false);
        }
        salesReturnDetail.resetOriginalValues();
        return salesReturnDetail;
    }


    /**
     * Returns the sales return detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sales return detail
     * @return the sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    @Override
    public SalesReturnDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchSalesReturnDetailException
    {
        SalesReturnDetail salesReturnDetail = fetchByPrimaryKey(primaryKey);
        if (salesReturnDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSalesReturnDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return salesReturnDetail;
    }


    /**
     * Returns the sales return detail with the primary key or throws a
     * <code>NoSuchSalesReturnDetailException</code> if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail
     * @throws NoSuchSalesReturnDetailException if a sales return detail with the primary
     *             key could not be found
     */
    @Override
    public SalesReturnDetail findByPrimaryKey(long returnDetailIndex) throws NoSuchSalesReturnDetailException
    {
        return findByPrimaryKey((Serializable) returnDetailIndex);
    }


    /**
     * Returns the sales return detail with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail, or <code>null</code> if a sales return detail with
     *         the primary key could not be found
     */
    @Override
    public SalesReturnDetail fetchByPrimaryKey(long returnDetailIndex)
    {
        return fetchByPrimaryKey((Serializable) returnDetailIndex);
    }


    /**
     * Returns all the sales return details.
     *
     * @return the sales return details
     */
    @Override
    public List<SalesReturnDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of sales return details
     */
    @Override
    public List<SalesReturnDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales return details
     */
    @Override
    public List<SalesReturnDetail> findAll(int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales return details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales return details
     */
    @Override
    public List<SalesReturnDetail> findAll(int start, int end, OrderByComparator<SalesReturnDetail> orderByComparator, boolean useFinderCache)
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
        List<SalesReturnDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SalesReturnDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SALESRETURNDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SALESRETURNDETAIL;
                sql = sql.concat(SalesReturnDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SalesReturnDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sales return details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SalesReturnDetail salesReturnDetail : findAll())
        {
            remove(salesReturnDetail);
        }
    }


    /**
     * Returns the number of sales return details.
     *
     * @return the number of sales return details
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
                Query query = session.createQuery(_SQL_COUNT_SALESRETURNDETAIL);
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
        return "returnDetailIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SALESRETURNDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SalesReturnDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sales return detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SalesReturnDetailModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByDispatchOrderItemIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByDispatchOrderItemIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"DispatchOrderItemIndex", "companyId"}, true);
        _finderPathCountByDispatchOrderItemIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByDispatchOrderItemIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"DispatchOrderItemIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(SalesReturnDetailImpl.class.getName());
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
    private static final String _SQL_SELECT_SALESRETURNDETAIL = "SELECT salesReturnDetail FROM SalesReturnDetail salesReturnDetail";
    private static final String _SQL_SELECT_SALESRETURNDETAIL_WHERE = "SELECT salesReturnDetail FROM SalesReturnDetail salesReturnDetail WHERE ";
    private static final String _SQL_COUNT_SALESRETURNDETAIL = "SELECT COUNT(salesReturnDetail) FROM SalesReturnDetail salesReturnDetail";
    private static final String _SQL_COUNT_SALESRETURNDETAIL_WHERE = "SELECT COUNT(salesReturnDetail) FROM SalesReturnDetail salesReturnDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "salesReturnDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SalesReturnDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SalesReturnDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SalesReturnDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"dispatchOrderItemIndex", "reason", "remark", "refund"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SalesReturnDetailModelArgumentsResolver implements ArgumentsResolver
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
            SalesReturnDetailModelImpl salesReturnDetailModelImpl = (SalesReturnDetailModelImpl) baseModel;
            long columnBitmask = salesReturnDetailModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(salesReturnDetailModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= salesReturnDetailModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(salesReturnDetailModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SalesReturnDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SalesReturnDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SalesReturnDetailModelImpl salesReturnDetailModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = salesReturnDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = salesReturnDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}