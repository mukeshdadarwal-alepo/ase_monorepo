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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferHistoryException;
import com.alepo.se.crm.inventory.model.StockTransferHistory;
import com.alepo.se.crm.inventory.model.StockTransferHistoryTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferHistoryImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferHistoryModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferHistoryPersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the stock transfer history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferHistoryPersistence.class, BasePersistence.class})
public class StockTransferHistoryPersistenceImpl extends BasePersistenceImpl<StockTransferHistory> implements StockTransferHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferHistoryUtil</code> to access the stock transfer history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByStockTransferHistory;
    private FinderPath _finderPathWithoutPaginationFindByStockTransferHistory;
    private FinderPath _finderPathCountByStockTransferHistory;


    /**
     * Returns all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId)
    {
        return findByStockTransferHistory(stockTransferId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer histories where stockTransferId = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end)
    {
        return findByStockTransferHistory(stockTransferId, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return findByStockTransferHistory(stockTransferId, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where stockTransferId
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByStockTransferHistory(long stockTransferId, long companyId, int start, int end,
            OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByStockTransferHistory;
                finderArgs = new Object[]{stockTransferId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByStockTransferHistory;
            finderArgs = new Object[]{stockTransferId, companyId, start, end, orderByComparator};
        }
        List<StockTransferHistory> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferHistory stockTransferHistory : list)
                {
                    if ((stockTransferId != stockTransferHistory.getStockTransferId()) || (companyId != stockTransferHistory.getCompanyId()))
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
            sb.append(_SQL_SELECT_STOCKTRANSFERHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_STOCKTRANSFERID_2);
            sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(stockTransferId);
                queryPos.add(companyId);
                list = (List<StockTransferHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    @Override
    public StockTransferHistory findByStockTransferHistory_First(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = fetchByStockTransferHistory_First(stockTransferId, companyId, orderByComparator);
        if (stockTransferHistory != null)
        {
            return stockTransferHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("stockTransferId=");
        sb.append(stockTransferId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferHistoryException(sb.toString());
    }


    /**
     * Returns the first stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    @Override
    public StockTransferHistory fetchByStockTransferHistory_First(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        List<StockTransferHistory> list = findByStockTransferHistory(stockTransferId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    @Override
    public StockTransferHistory findByStockTransferHistory_Last(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = fetchByStockTransferHistory_Last(stockTransferId, companyId, orderByComparator);
        if (stockTransferHistory != null)
        {
            return stockTransferHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("stockTransferId=");
        sb.append(stockTransferId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferHistoryException(sb.toString());
    }


    /**
     * Returns the last stock transfer history in the ordered set where stockTransferId =
     * &#63; and companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    @Override
    public StockTransferHistory fetchByStockTransferHistory_Last(long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator)
    {
        int count = countByStockTransferHistory(stockTransferId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferHistory> list = findByStockTransferHistory(stockTransferId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where stockTransferId = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory[] findByStockTransferHistory_PrevAndNext(long id, long stockTransferId, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator) throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferHistory[] array = new StockTransferHistoryImpl[3];
            array[0] = getByStockTransferHistory_PrevAndNext(session, stockTransferHistory, stockTransferId, companyId, orderByComparator, true);
            array[1] = stockTransferHistory;
            array[2] = getByStockTransferHistory_PrevAndNext(session, stockTransferHistory, stockTransferId, companyId, orderByComparator, false);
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


    protected StockTransferHistory getByStockTransferHistory_PrevAndNext(Session session, StockTransferHistory stockTransferHistory,
            long stockTransferId, long companyId, OrderByComparator<StockTransferHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERHISTORY_WHERE);
        sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_STOCKTRANSFERID_2);
        sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_COMPANYID_2);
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
            sb.append(StockTransferHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(stockTransferId);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferHistory> list = query.list();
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
     * Removes all the stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63; from the database.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     */
    @Override
    public void removeByStockTransferHistory(long stockTransferId, long companyId)
    {
        for (StockTransferHistory stockTransferHistory : findByStockTransferHistory(stockTransferId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(stockTransferHistory);
        }
    }


    /**
     * Returns the number of stock transfer histories where stockTransferId = &#63; and
     * companyId = &#63;.
     *
     * @param stockTransferId the stock transfer ID
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
     */
    @Override
    public int countByStockTransferHistory(long stockTransferId, long companyId)
    {
        FinderPath finderPath = _finderPathCountByStockTransferHistory;
        Object[] finderArgs = new Object[]{stockTransferId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_STOCKTRANSFERID_2);
            sb.append(_FINDER_COLUMN_STOCKTRANSFERHISTORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(stockTransferId);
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

    private static final String _FINDER_COLUMN_STOCKTRANSFERHISTORY_STOCKTRANSFERID_2 = "stockTransferHistory.stockTransferId = ? AND ";
    private static final String _FINDER_COLUMN_STOCKTRANSFERHISTORY_COMPANYID_2 = "stockTransferHistory.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer histories where companyId =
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
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferHistory> orderByComparator,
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
        List<StockTransferHistory> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferHistory stockTransferHistory : list)
                {
                    if (companyId != stockTransferHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    @Override
    public StockTransferHistory findByCompanyId_First(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
            throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferHistory != null)
        {
            return stockTransferHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferHistoryException(sb.toString());
    }


    /**
     * Returns the first stock transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    @Override
    public StockTransferHistory fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        List<StockTransferHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history
     * @throws NoSuchStockTransferHistoryException if a matching stock transfer history
     *             could not be found
     */
    @Override
    public StockTransferHistory findByCompanyId_Last(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
            throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferHistory != null)
        {
            return stockTransferHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferHistoryException(sb.toString());
    }


    /**
     * Returns the last stock transfer history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer history, or <code>null</code> if a
     *         matching stock transfer history could not be found
     */
    @Override
    public StockTransferHistory fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer histories before and after the current stock transfer
     * history in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current stock transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory[] findByCompanyId_PrevAndNext(long id, long companyId, OrderByComparator<StockTransferHistory> orderByComparator)
            throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = findByPrimaryKey(id);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferHistory[] array = new StockTransferHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferHistory, companyId, orderByComparator, true);
            array[1] = stockTransferHistory;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferHistory, companyId, orderByComparator, false);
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


    protected StockTransferHistory getByCompanyId_PrevAndNext(Session session, StockTransferHistory stockTransferHistory, long companyId,
            OrderByComparator<StockTransferHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERHISTORY_WHERE);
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
            sb.append(StockTransferHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferHistory> list = query.list();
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
     * Removes all the stock transfer histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferHistory stockTransferHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferHistory);
        }
    }


    /**
     * Returns the number of stock transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer histories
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
            sb.append(_SQL_COUNT_STOCKTRANSFERHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferHistory.companyId = ?";


    public StockTransferHistoryPersistenceImpl()
    {
        setModelClass(StockTransferHistory.class);
        setModelImplClass(StockTransferHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(StockTransferHistoryTable.INSTANCE);
    }


    /**
     * Caches the stock transfer history in the entity cache if it is enabled.
     *
     * @param stockTransferHistory the stock transfer history
     */
    @Override
    public void cacheResult(StockTransferHistory stockTransferHistory)
    {
        dummyEntityCache.putResult(StockTransferHistoryImpl.class, stockTransferHistory.getPrimaryKey(), stockTransferHistory);
    }


    /**
     * Caches the stock transfer histories in the entity cache if it is enabled.
     *
     * @param stockTransferHistories the stock transfer histories
     */
    @Override
    public void cacheResult(List<StockTransferHistory> stockTransferHistories)
    {
        for (StockTransferHistory stockTransferHistory : stockTransferHistories)
        {
            if (dummyEntityCache.getResult(StockTransferHistoryImpl.class, stockTransferHistory.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferHistory);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferHistoryImpl.class);
        dummyFinderCache.clearCache(StockTransferHistoryImpl.class);
    }


    /**
     * Clears the cache for the stock transfer history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferHistory stockTransferHistory)
    {
        dummyEntityCache.removeResult(StockTransferHistoryImpl.class, stockTransferHistory);
    }


    @Override
    public void clearCache(List<StockTransferHistory> stockTransferHistories)
    {
        for (StockTransferHistory stockTransferHistory : stockTransferHistories)
        {
            dummyEntityCache.removeResult(StockTransferHistoryImpl.class, stockTransferHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new stock transfer history with the primary key. Does not add the stock
     * transfer history to the database.
     *
     * @param id the primary key for the new stock transfer history
     * @return the new stock transfer history
     */
    @Override
    public StockTransferHistory create(long id)
    {
        StockTransferHistory stockTransferHistory = new StockTransferHistoryImpl();
        stockTransferHistory.setNew(true);
        stockTransferHistory.setPrimaryKey(id);
        stockTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferHistory;
    }


    /**
     * Removes the stock transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history that was removed
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory remove(long id) throws NoSuchStockTransferHistoryException
    {
        return remove((Serializable) id);
    }


    /**
     * Removes the stock transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer history
     * @return the stock transfer history that was removed
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory remove(Serializable primaryKey) throws NoSuchStockTransferHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferHistory stockTransferHistory = (StockTransferHistory) session.get(StockTransferHistoryImpl.class, primaryKey);
            if (stockTransferHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferHistory);
        }
        catch (NoSuchStockTransferHistoryException noSuchEntityException)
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
    protected StockTransferHistory removeImpl(StockTransferHistory stockTransferHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferHistory))
            {
                stockTransferHistory = (StockTransferHistory) session.get(StockTransferHistoryImpl.class, stockTransferHistory.getPrimaryKeyObj());
            }
            if (stockTransferHistory != null)
            {
                session.delete(stockTransferHistory);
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
        if (stockTransferHistory != null)
        {
            clearCache(stockTransferHistory);
        }
        return stockTransferHistory;
    }


    @Override
    public StockTransferHistory updateImpl(StockTransferHistory stockTransferHistory)
    {
        boolean isNew = stockTransferHistory.isNew();
        if (!(stockTransferHistory instanceof StockTransferHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom StockTransferHistory implementation " + stockTransferHistory.getClass());
        }
        StockTransferHistoryModelImpl stockTransferHistoryModelImpl = (StockTransferHistoryModelImpl) stockTransferHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferHistory);
            }
            else
            {
                stockTransferHistory = (StockTransferHistory) session.merge(stockTransferHistory);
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
        dummyEntityCache.putResult(StockTransferHistoryImpl.class, stockTransferHistoryModelImpl, false, true);
        if (isNew)
        {
            stockTransferHistory.setNew(false);
        }
        stockTransferHistory.resetOriginalValues();
        return stockTransferHistory;
    }


    /**
     * Returns the stock transfer history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer history
     * @return the stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferHistoryException
    {
        StockTransferHistory stockTransferHistory = fetchByPrimaryKey(primaryKey);
        if (stockTransferHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferHistory;
    }


    /**
     * Returns the stock transfer history with the primary key or throws a
     * <code>NoSuchStockTransferHistoryException</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history
     * @throws NoSuchStockTransferHistoryException if a stock transfer history with the
     *             primary key could not be found
     */
    @Override
    public StockTransferHistory findByPrimaryKey(long id) throws NoSuchStockTransferHistoryException
    {
        return findByPrimaryKey((Serializable) id);
    }


    /**
     * Returns the stock transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history, or <code>null</code> if a stock transfer
     *         history with the primary key could not be found
     */
    @Override
    public StockTransferHistory fetchByPrimaryKey(long id)
    {
        return fetchByPrimaryKey((Serializable) id);
    }


    /**
     * Returns all the stock transfer histories.
     *
     * @return the stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findAll(int start, int end, OrderByComparator<StockTransferHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer histories
     */
    @Override
    public List<StockTransferHistory> findAll(int start, int end, OrderByComparator<StockTransferHistory> orderByComparator, boolean useFinderCache)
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
        List<StockTransferHistory> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERHISTORY;
                sql = sql.concat(StockTransferHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferHistory stockTransferHistory : findAll())
        {
            remove(stockTransferHistory);
        }
    }


    /**
     * Returns the number of stock transfer histories.
     *
     * @return the number of stock transfer histories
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERHISTORY);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "id";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferHistoryModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByStockTransferHistory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByStockTransferHistory", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"stockTransferId", "companyId"}, true);
        _finderPathWithoutPaginationFindByStockTransferHistory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByStockTransferHistory", new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"stockTransferId", "companyId"},
                true);
        _finderPathCountByStockTransferHistory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByStockTransferHistory",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"stockTransferId", "companyId"}, false);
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
        dummyEntityCache.removeCache(StockTransferHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_STOCKTRANSFERHISTORY = "SELECT stockTransferHistory FROM StockTransferHistory stockTransferHistory";
    private static final String _SQL_SELECT_STOCKTRANSFERHISTORY_WHERE = "SELECT stockTransferHistory FROM StockTransferHistory stockTransferHistory WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERHISTORY = "SELECT COUNT(stockTransferHistory) FROM StockTransferHistory stockTransferHistory";
    private static final String _SQL_COUNT_STOCKTRANSFERHISTORY_WHERE = "SELECT COUNT(stockTransferHistory) FROM StockTransferHistory stockTransferHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferHistoryPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferHistoryModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferHistoryModelImpl stockTransferHistoryModelImpl = (StockTransferHistoryModelImpl) baseModel;
            long columnBitmask = stockTransferHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferHistoryModelImpl stockTransferHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}