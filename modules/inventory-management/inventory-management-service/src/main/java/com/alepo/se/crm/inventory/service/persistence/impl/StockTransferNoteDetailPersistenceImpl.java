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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferNoteDetailException;
import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;
import com.alepo.se.crm.inventory.model.StockTransferNoteDetailTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferNoteDetailImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferNoteDetailModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferNoteDetailPersistence;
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
 * The persistence implementation for the stock transfer note detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferNoteDetailPersistence.class, BasePersistence.class})
public class StockTransferNoteDetailPersistenceImpl extends BasePersistenceImpl<StockTransferNoteDetail> implements StockTransferNoteDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferNoteDetailUtil</code> to access the stock transfer note detail
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferNoteDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer note details where companyId = &#63;.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of matching stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer note details where companyId =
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<StockTransferNoteDetail> orderByComparator, boolean useFinderCache)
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
        List<StockTransferNoteDetail> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferNoteDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferNoteDetail stockTransferNoteDetail : list)
                {
                    if (companyId != stockTransferNoteDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERNOTEDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferNoteDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferNoteDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    @Override
    public StockTransferNoteDetail findByCompanyId_First(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws NoSuchStockTransferNoteDetailException
    {
        StockTransferNoteDetail stockTransferNoteDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferNoteDetail != null)
        {
            return stockTransferNoteDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNoteDetailException(sb.toString());
    }


    /**
     * Returns the first stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    @Override
    public StockTransferNoteDetail fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        List<StockTransferNoteDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a matching stock transfer note
     *             detail could not be found
     */
    @Override
    public StockTransferNoteDetail findByCompanyId_Last(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
            throws NoSuchStockTransferNoteDetailException
    {
        StockTransferNoteDetail stockTransferNoteDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferNoteDetail != null)
        {
            return stockTransferNoteDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNoteDetailException(sb.toString());
    }


    /**
     * Returns the last stock transfer note detail in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer note detail, or <code>null</code> if a
     *         matching stock transfer note detail could not be found
     */
    @Override
    public StockTransferNoteDetail fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferNoteDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer note details before and after the current stock transfer
     * note detail in the ordered set where companyId = &#63;.
     *
     * @param stockTransferNoteDetailIndex the primary key of the current stock transfer
     *            note detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail[] findByCompanyId_PrevAndNext(long stockTransferNoteDetailIndex, long companyId,
            OrderByComparator<StockTransferNoteDetail> orderByComparator) throws NoSuchStockTransferNoteDetailException
    {
        StockTransferNoteDetail stockTransferNoteDetail = findByPrimaryKey(stockTransferNoteDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferNoteDetail[] array = new StockTransferNoteDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferNoteDetail, companyId, orderByComparator, true);
            array[1] = stockTransferNoteDetail;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferNoteDetail, companyId, orderByComparator, false);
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


    protected StockTransferNoteDetail getByCompanyId_PrevAndNext(Session session, StockTransferNoteDetail stockTransferNoteDetail, long companyId,
            OrderByComparator<StockTransferNoteDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERNOTEDETAIL_WHERE);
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
            sb.append(StockTransferNoteDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferNoteDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferNoteDetail> list = query.list();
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
     * Removes all the stock transfer note details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferNoteDetail stockTransferNoteDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferNoteDetail);
        }
    }


    /**
     * Returns the number of stock transfer note details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer note details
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
            sb.append(_SQL_COUNT_STOCKTRANSFERNOTEDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferNoteDetail.companyId = ?";


    public StockTransferNoteDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("noteIndex", "NoteIndex");
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(StockTransferNoteDetail.class);
        setModelImplClass(StockTransferNoteDetailImpl.class);
        setModelPKClass(long.class);
        setTable(StockTransferNoteDetailTable.INSTANCE);
    }


    /**
     * Caches the stock transfer note detail in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     */
    @Override
    public void cacheResult(StockTransferNoteDetail stockTransferNoteDetail)
    {
        dummyEntityCache.putResult(StockTransferNoteDetailImpl.class, stockTransferNoteDetail.getPrimaryKey(), stockTransferNoteDetail);
    }


    /**
     * Caches the stock transfer note details in the entity cache if it is enabled.
     *
     * @param stockTransferNoteDetails the stock transfer note details
     */
    @Override
    public void cacheResult(List<StockTransferNoteDetail> stockTransferNoteDetails)
    {
        for (StockTransferNoteDetail stockTransferNoteDetail : stockTransferNoteDetails)
        {
            if (dummyEntityCache.getResult(StockTransferNoteDetailImpl.class, stockTransferNoteDetail.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferNoteDetail);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer note details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferNoteDetailImpl.class);
        dummyFinderCache.clearCache(StockTransferNoteDetailImpl.class);
    }


    /**
     * Clears the cache for the stock transfer note detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferNoteDetail stockTransferNoteDetail)
    {
        dummyEntityCache.removeResult(StockTransferNoteDetailImpl.class, stockTransferNoteDetail);
    }


    @Override
    public void clearCache(List<StockTransferNoteDetail> stockTransferNoteDetails)
    {
        for (StockTransferNoteDetail stockTransferNoteDetail : stockTransferNoteDetails)
        {
            dummyEntityCache.removeResult(StockTransferNoteDetailImpl.class, stockTransferNoteDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferNoteDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferNoteDetailImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new stock transfer note detail with the primary key. Does not add the
     * stock transfer note detail to the database.
     *
     * @param stockTransferNoteDetailIndex the primary key for the new stock transfer note
     *            detail
     * @return the new stock transfer note detail
     */
    @Override
    public StockTransferNoteDetail create(long stockTransferNoteDetailIndex)
    {
        StockTransferNoteDetail stockTransferNoteDetail = new StockTransferNoteDetailImpl();
        stockTransferNoteDetail.setNew(true);
        stockTransferNoteDetail.setPrimaryKey(stockTransferNoteDetailIndex);
        stockTransferNoteDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferNoteDetail;
    }


    /**
     * Removes the stock transfer note detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail that was removed
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail remove(long stockTransferNoteDetailIndex) throws NoSuchStockTransferNoteDetailException
    {
        return remove((Serializable) stockTransferNoteDetailIndex);
    }


    /**
     * Removes the stock transfer note detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer note detail
     * @return the stock transfer note detail that was removed
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail remove(Serializable primaryKey) throws NoSuchStockTransferNoteDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferNoteDetail stockTransferNoteDetail = (StockTransferNoteDetail) session.get(StockTransferNoteDetailImpl.class, primaryKey);
            if (stockTransferNoteDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferNoteDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferNoteDetail);
        }
        catch (NoSuchStockTransferNoteDetailException noSuchEntityException)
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
    protected StockTransferNoteDetail removeImpl(StockTransferNoteDetail stockTransferNoteDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferNoteDetail))
            {
                stockTransferNoteDetail = (StockTransferNoteDetail) session.get(StockTransferNoteDetailImpl.class,
                        stockTransferNoteDetail.getPrimaryKeyObj());
            }
            if (stockTransferNoteDetail != null)
            {
                session.delete(stockTransferNoteDetail);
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
        if (stockTransferNoteDetail != null)
        {
            clearCache(stockTransferNoteDetail);
        }
        return stockTransferNoteDetail;
    }


    @Override
    public StockTransferNoteDetail updateImpl(StockTransferNoteDetail stockTransferNoteDetail)
    {
        boolean isNew = stockTransferNoteDetail.isNew();
        if (!(stockTransferNoteDetail instanceof StockTransferNoteDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferNoteDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferNoteDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferNoteDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom StockTransferNoteDetail implementation " + stockTransferNoteDetail.getClass());
        }
        StockTransferNoteDetailModelImpl stockTransferNoteDetailModelImpl = (StockTransferNoteDetailModelImpl) stockTransferNoteDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferNoteDetail);
            }
            else
            {
                stockTransferNoteDetail = (StockTransferNoteDetail) session.merge(stockTransferNoteDetail);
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
        dummyEntityCache.putResult(StockTransferNoteDetailImpl.class, stockTransferNoteDetailModelImpl, false, true);
        if (isNew)
        {
            stockTransferNoteDetail.setNew(false);
        }
        stockTransferNoteDetail.resetOriginalValues();
        return stockTransferNoteDetail;
    }


    /**
     * Returns the stock transfer note detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer note detail
     * @return the stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferNoteDetailException
    {
        StockTransferNoteDetail stockTransferNoteDetail = fetchByPrimaryKey(primaryKey);
        if (stockTransferNoteDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferNoteDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferNoteDetail;
    }


    /**
     * Returns the stock transfer note detail with the primary key or throws a
     * <code>NoSuchStockTransferNoteDetailException</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail
     * @throws NoSuchStockTransferNoteDetailException if a stock transfer note detail with
     *             the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail findByPrimaryKey(long stockTransferNoteDetailIndex) throws NoSuchStockTransferNoteDetailException
    {
        return findByPrimaryKey((Serializable) stockTransferNoteDetailIndex);
    }


    /**
     * Returns the stock transfer note detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail, or <code>null</code> if a stock transfer
     *         note detail with the primary key could not be found
     */
    @Override
    public StockTransferNoteDetail fetchByPrimaryKey(long stockTransferNoteDetailIndex)
    {
        return fetchByPrimaryKey((Serializable) stockTransferNoteDetailIndex);
    }


    /**
     * Returns all the stock transfer note details.
     *
     * @return the stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findAll(int start, int end, OrderByComparator<StockTransferNoteDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer note details.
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
     * <code>StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer note details
     */
    @Override
    public List<StockTransferNoteDetail> findAll(int start, int end, OrderByComparator<StockTransferNoteDetail> orderByComparator,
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
        List<StockTransferNoteDetail> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferNoteDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERNOTEDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERNOTEDETAIL;
                sql = sql.concat(StockTransferNoteDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferNoteDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer note details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferNoteDetail stockTransferNoteDetail : findAll())
        {
            remove(stockTransferNoteDetail);
        }
    }


    /**
     * Returns the number of stock transfer note details.
     *
     * @return the number of stock transfer note details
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERNOTEDETAIL);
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
        return "stockTransferNoteDetailIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERNOTEDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferNoteDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer note detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferNoteDetailModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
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
        dummyEntityCache.removeCache(StockTransferNoteDetailImpl.class.getName());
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
    private static final String _SQL_SELECT_STOCKTRANSFERNOTEDETAIL = "SELECT stockTransferNoteDetail FROM StockTransferNoteDetail stockTransferNoteDetail";
    private static final String _SQL_SELECT_STOCKTRANSFERNOTEDETAIL_WHERE = "SELECT stockTransferNoteDetail FROM StockTransferNoteDetail stockTransferNoteDetail WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERNOTEDETAIL = "SELECT COUNT(stockTransferNoteDetail) FROM StockTransferNoteDetail stockTransferNoteDetail";
    private static final String _SQL_COUNT_STOCKTRANSFERNOTEDETAIL_WHERE = "SELECT COUNT(stockTransferNoteDetail) FROM StockTransferNoteDetail stockTransferNoteDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferNoteDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferNoteDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferNoteDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferNoteDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"noteIndex", "inventoryTypeIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferNoteDetailModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferNoteDetailModelImpl stockTransferNoteDetailModelImpl = (StockTransferNoteDetailModelImpl) baseModel;
            long columnBitmask = stockTransferNoteDetailModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferNoteDetailModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferNoteDetailModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferNoteDetailModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferNoteDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferNoteDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferNoteDetailModelImpl stockTransferNoteDetailModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferNoteDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferNoteDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}