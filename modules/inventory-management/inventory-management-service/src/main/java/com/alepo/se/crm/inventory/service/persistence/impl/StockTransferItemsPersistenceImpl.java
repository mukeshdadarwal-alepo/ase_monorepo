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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferItemsException;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.model.StockTransferItemsTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferItemsImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferItemsModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferItemsPersistence;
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
 * The persistence implementation for the stock transfer items service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferItemsPersistence.class, BasePersistence.class})
public class StockTransferItemsPersistenceImpl extends BasePersistenceImpl<StockTransferItems> implements StockTransferItemsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferItemsUtil</code> to access the stock transfer items persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferItemsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByNoteIndex;
    private FinderPath _finderPathWithoutPaginationFindByNoteIndex;
    private FinderPath _finderPathCountByNoteIndex;


    /**
     * Returns all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId)
    {
        return findByNoteIndex(noteIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer itemses where noteIndex = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end)
    {
        return findByNoteIndex(noteIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses where noteIndex = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator)
    {
        return findByNoteIndex(noteIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses where noteIndex = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByNoteIndex(long noteIndex, long companyId, int start, int end,
            OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByNoteIndex;
                finderArgs = new Object[]{noteIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByNoteIndex;
            finderArgs = new Object[]{noteIndex, companyId, start, end, orderByComparator};
        }
        List<StockTransferItems> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferItems>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferItems stockTransferItems : list)
                {
                    if ((noteIndex != stockTransferItems.getNoteIndex()) || (companyId != stockTransferItems.getCompanyId()))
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
            sb.append(_SQL_SELECT_STOCKTRANSFERITEMS_WHERE);
            sb.append(_FINDER_COLUMN_NOTEINDEX_NOTEINDEX_2);
            sb.append(_FINDER_COLUMN_NOTEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferItemsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noteIndex);
                queryPos.add(companyId);
                list = (List<StockTransferItems>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    @Override
    public StockTransferItems findByNoteIndex_First(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = fetchByNoteIndex_First(noteIndex, companyId, orderByComparator);
        if (stockTransferItems != null)
        {
            return stockTransferItems;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("noteIndex=");
        sb.append(noteIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferItemsException(sb.toString());
    }


    /**
     * Returns the first stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    @Override
    public StockTransferItems fetchByNoteIndex_First(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        List<StockTransferItems> list = findByNoteIndex(noteIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    @Override
    public StockTransferItems findByNoteIndex_Last(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = fetchByNoteIndex_Last(noteIndex, companyId, orderByComparator);
        if (stockTransferItems != null)
        {
            return stockTransferItems;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("noteIndex=");
        sb.append(noteIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferItemsException(sb.toString());
    }


    /**
     * Returns the last stock transfer items in the ordered set where noteIndex = &#63;
     * and companyId = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    @Override
    public StockTransferItems fetchByNoteIndex_Last(long noteIndex, long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        int count = countByNoteIndex(noteIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferItems> list = findByNoteIndex(noteIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer itemses before and after the current stock transfer
     * items in the ordered set where noteIndex = &#63; and companyId = &#63;.
     *
     * @param transferItemIndex the primary key of the current stock transfer items
     * @param noteIndex the note index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems[] findByNoteIndex_PrevAndNext(long transferItemIndex, long noteIndex, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = findByPrimaryKey(transferItemIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferItems[] array = new StockTransferItemsImpl[3];
            array[0] = getByNoteIndex_PrevAndNext(session, stockTransferItems, noteIndex, companyId, orderByComparator, true);
            array[1] = stockTransferItems;
            array[2] = getByNoteIndex_PrevAndNext(session, stockTransferItems, noteIndex, companyId, orderByComparator, false);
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


    protected StockTransferItems getByNoteIndex_PrevAndNext(Session session, StockTransferItems stockTransferItems, long noteIndex, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERITEMS_WHERE);
        sb.append(_FINDER_COLUMN_NOTEINDEX_NOTEINDEX_2);
        sb.append(_FINDER_COLUMN_NOTEINDEX_COMPANYID_2);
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
            sb.append(StockTransferItemsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(noteIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferItems))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferItems> list = query.list();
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
     * Removes all the stock transfer itemses where noteIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     */
    @Override
    public void removeByNoteIndex(long noteIndex, long companyId)
    {
        for (StockTransferItems stockTransferItems : findByNoteIndex(noteIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferItems);
        }
    }


    /**
     * Returns the number of stock transfer itemses where noteIndex = &#63; and companyId
     * = &#63;.
     *
     * @param noteIndex the note index
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
     */
    @Override
    public int countByNoteIndex(long noteIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByNoteIndex;
        Object[] finderArgs = new Object[]{noteIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERITEMS_WHERE);
            sb.append(_FINDER_COLUMN_NOTEINDEX_NOTEINDEX_2);
            sb.append(_FINDER_COLUMN_NOTEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noteIndex);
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

    private static final String _FINDER_COLUMN_NOTEINDEX_NOTEINDEX_2 = "stockTransferItems.noteIndex = ? AND ";
    private static final String _FINDER_COLUMN_NOTEINDEX_COMPANYID_2 = "stockTransferItems.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferItems> orderByComparator,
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
        List<StockTransferItems> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferItems>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferItems stockTransferItems : list)
                {
                    if (companyId != stockTransferItems.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERITEMS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferItemsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferItems>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    @Override
    public StockTransferItems findByCompanyId_First(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferItems != null)
        {
            return stockTransferItems;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferItemsException(sb.toString());
    }


    /**
     * Returns the first stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    @Override
    public StockTransferItems fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        List<StockTransferItems> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items
     * @throws NoSuchStockTransferItemsException if a matching stock transfer items could
     *             not be found
     */
    @Override
    public StockTransferItems findByCompanyId_Last(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
            throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferItems != null)
        {
            return stockTransferItems;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferItemsException(sb.toString());
    }


    /**
     * Returns the last stock transfer items in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer items, or <code>null</code> if a matching
     *         stock transfer items could not be found
     */
    @Override
    public StockTransferItems fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferItems> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferItems> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer itemses before and after the current stock transfer
     * items in the ordered set where companyId = &#63;.
     *
     * @param transferItemIndex the primary key of the current stock transfer items
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems[] findByCompanyId_PrevAndNext(long transferItemIndex, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator) throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = findByPrimaryKey(transferItemIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferItems[] array = new StockTransferItemsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferItems, companyId, orderByComparator, true);
            array[1] = stockTransferItems;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferItems, companyId, orderByComparator, false);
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


    protected StockTransferItems getByCompanyId_PrevAndNext(Session session, StockTransferItems stockTransferItems, long companyId,
            OrderByComparator<StockTransferItems> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERITEMS_WHERE);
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
            sb.append(StockTransferItemsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferItems))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferItems> list = query.list();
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
     * Removes all the stock transfer itemses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferItems stockTransferItems : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferItems);
        }
    }


    /**
     * Returns the number of stock transfer itemses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer itemses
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
            sb.append(_SQL_COUNT_STOCKTRANSFERITEMS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferItems.companyId = ?";


    public StockTransferItemsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("transferItemIndex", "TransferItemIndex");
        dbColumnNames.put("itemIndex", "ItemIndex");
        dbColumnNames.put("noteIndex", "NoteIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(StockTransferItems.class);
        setModelImplClass(StockTransferItemsImpl.class);
        setModelPKClass(long.class);
        setTable(StockTransferItemsTable.INSTANCE);
    }


    /**
     * Caches the stock transfer items in the entity cache if it is enabled.
     *
     * @param stockTransferItems the stock transfer items
     */
    @Override
    public void cacheResult(StockTransferItems stockTransferItems)
    {
        dummyEntityCache.putResult(StockTransferItemsImpl.class, stockTransferItems.getPrimaryKey(), stockTransferItems);
    }


    /**
     * Caches the stock transfer itemses in the entity cache if it is enabled.
     *
     * @param stockTransferItemses the stock transfer itemses
     */
    @Override
    public void cacheResult(List<StockTransferItems> stockTransferItemses)
    {
        for (StockTransferItems stockTransferItems : stockTransferItemses)
        {
            if (dummyEntityCache.getResult(StockTransferItemsImpl.class, stockTransferItems.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferItems);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer itemses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferItemsImpl.class);
        dummyFinderCache.clearCache(StockTransferItemsImpl.class);
    }


    /**
     * Clears the cache for the stock transfer items.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferItems stockTransferItems)
    {
        dummyEntityCache.removeResult(StockTransferItemsImpl.class, stockTransferItems);
    }


    @Override
    public void clearCache(List<StockTransferItems> stockTransferItemses)
    {
        for (StockTransferItems stockTransferItems : stockTransferItemses)
        {
            dummyEntityCache.removeResult(StockTransferItemsImpl.class, stockTransferItems);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferItemsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferItemsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new stock transfer items with the primary key. Does not add the stock
     * transfer items to the database.
     *
     * @param transferItemIndex the primary key for the new stock transfer items
     * @return the new stock transfer items
     */
    @Override
    public StockTransferItems create(long transferItemIndex)
    {
        StockTransferItems stockTransferItems = new StockTransferItemsImpl();
        stockTransferItems.setNew(true);
        stockTransferItems.setPrimaryKey(transferItemIndex);
        stockTransferItems.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferItems;
    }


    /**
     * Removes the stock transfer items with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items that was removed
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems remove(long transferItemIndex) throws NoSuchStockTransferItemsException
    {
        return remove((Serializable) transferItemIndex);
    }


    /**
     * Removes the stock transfer items with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer items
     * @return the stock transfer items that was removed
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems remove(Serializable primaryKey) throws NoSuchStockTransferItemsException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferItems stockTransferItems = (StockTransferItems) session.get(StockTransferItemsImpl.class, primaryKey);
            if (stockTransferItems == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferItemsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferItems);
        }
        catch (NoSuchStockTransferItemsException noSuchEntityException)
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
    protected StockTransferItems removeImpl(StockTransferItems stockTransferItems)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferItems))
            {
                stockTransferItems = (StockTransferItems) session.get(StockTransferItemsImpl.class, stockTransferItems.getPrimaryKeyObj());
            }
            if (stockTransferItems != null)
            {
                session.delete(stockTransferItems);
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
        if (stockTransferItems != null)
        {
            clearCache(stockTransferItems);
        }
        return stockTransferItems;
    }


    @Override
    public StockTransferItems updateImpl(StockTransferItems stockTransferItems)
    {
        boolean isNew = stockTransferItems.isNew();
        if (!(stockTransferItems instanceof StockTransferItemsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferItems.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferItems);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferItems proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom StockTransferItems implementation " + stockTransferItems.getClass());
        }
        StockTransferItemsModelImpl stockTransferItemsModelImpl = (StockTransferItemsModelImpl) stockTransferItems;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferItems);
            }
            else
            {
                stockTransferItems = (StockTransferItems) session.merge(stockTransferItems);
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
        dummyEntityCache.putResult(StockTransferItemsImpl.class, stockTransferItemsModelImpl, false, true);
        if (isNew)
        {
            stockTransferItems.setNew(false);
        }
        stockTransferItems.resetOriginalValues();
        return stockTransferItems;
    }


    /**
     * Returns the stock transfer items with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer items
     * @return the stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferItemsException
    {
        StockTransferItems stockTransferItems = fetchByPrimaryKey(primaryKey);
        if (stockTransferItems == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferItemsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferItems;
    }


    /**
     * Returns the stock transfer items with the primary key or throws a
     * <code>NoSuchStockTransferItemsException</code> if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items
     * @throws NoSuchStockTransferItemsException if a stock transfer items with the
     *             primary key could not be found
     */
    @Override
    public StockTransferItems findByPrimaryKey(long transferItemIndex) throws NoSuchStockTransferItemsException
    {
        return findByPrimaryKey((Serializable) transferItemIndex);
    }


    /**
     * Returns the stock transfer items with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items, or <code>null</code> if a stock transfer items
     *         with the primary key could not be found
     */
    @Override
    public StockTransferItems fetchByPrimaryKey(long transferItemIndex)
    {
        return fetchByPrimaryKey((Serializable) transferItemIndex);
    }


    /**
     * Returns all the stock transfer itemses.
     *
     * @return the stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findAll(int start, int end, OrderByComparator<StockTransferItems> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer itemses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer itemses
     */
    @Override
    public List<StockTransferItems> findAll(int start, int end, OrderByComparator<StockTransferItems> orderByComparator, boolean useFinderCache)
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
        List<StockTransferItems> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferItems>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERITEMS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERITEMS;
                sql = sql.concat(StockTransferItemsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferItems>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer itemses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferItems stockTransferItems : findAll())
        {
            remove(stockTransferItems);
        }
    }


    /**
     * Returns the number of stock transfer itemses.
     *
     * @return the number of stock transfer itemses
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERITEMS);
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
        return "TransferItemIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERITEMS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferItemsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer items persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferItemsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByNoteIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByNoteIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"NoteIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByNoteIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByNoteIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"NoteIndex", "companyId"}, true);
        _finderPathCountByNoteIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByNoteIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"NoteIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(StockTransferItemsImpl.class.getName());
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
    private static final String _SQL_SELECT_STOCKTRANSFERITEMS = "SELECT stockTransferItems FROM StockTransferItems stockTransferItems";
    private static final String _SQL_SELECT_STOCKTRANSFERITEMS_WHERE = "SELECT stockTransferItems FROM StockTransferItems stockTransferItems WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERITEMS = "SELECT COUNT(stockTransferItems) FROM StockTransferItems stockTransferItems";
    private static final String _SQL_COUNT_STOCKTRANSFERITEMS_WHERE = "SELECT COUNT(stockTransferItems) FROM StockTransferItems stockTransferItems WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferItems.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferItems exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferItems exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferItemsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"transferItemIndex", "itemIndex", "noteIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferItemsModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferItemsModelImpl stockTransferItemsModelImpl = (StockTransferItemsModelImpl) baseModel;
            long columnBitmask = stockTransferItemsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferItemsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferItemsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferItemsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferItemsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferItemsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferItemsModelImpl stockTransferItemsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferItemsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferItemsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}