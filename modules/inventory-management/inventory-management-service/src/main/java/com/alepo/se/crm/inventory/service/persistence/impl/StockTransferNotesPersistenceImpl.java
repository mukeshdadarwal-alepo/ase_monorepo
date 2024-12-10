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

import com.alepo.se.crm.inventory.exception.NoSuchStockTransferNotesException;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.model.StockTransferNotesTable;
import com.alepo.se.crm.inventory.model.impl.StockTransferNotesImpl;
import com.alepo.se.crm.inventory.model.impl.StockTransferNotesModelImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferNotesPersistence;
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
 * The persistence implementation for the stock transfer notes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {StockTransferNotesPersistence.class, BasePersistence.class})
public class StockTransferNotesPersistenceImpl extends BasePersistenceImpl<StockTransferNotes> implements StockTransferNotesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>StockTransferNotesUtil</code> to access the stock transfer notes persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = StockTransferNotesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByAffiliateStock;
    private FinderPath _finderPathWithoutPaginationFindByAffiliateStock;
    private FinderPath _finderPathCountByAffiliateStock;


    /**
     * Returns all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId)
    {
        return findByAffiliateStock(transferTo, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer noteses where transferTo = &#63; and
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end)
    {
        return findByAffiliateStock(transferTo, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return findByAffiliateStock(transferTo, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where transferTo = &#63;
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
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByAffiliateStock(String transferTo, long companyId, int start, int end,
            OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache)
    {
        transferTo = Objects.toString(transferTo, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAffiliateStock;
                finderArgs = new Object[]{transferTo, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAffiliateStock;
            finderArgs = new Object[]{transferTo, companyId, start, end, orderByComparator};
        }
        List<StockTransferNotes> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferNotes>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferNotes stockTransferNotes : list)
                {
                    if (!transferTo.equals(stockTransferNotes.getTransferTo()) || (companyId != stockTransferNotes.getCompanyId()))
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
            sb.append(_SQL_SELECT_STOCKTRANSFERNOTES_WHERE);
            boolean bindTransferTo = false;
            if (transferTo.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_3);
            }
            else
            {
                bindTransferTo = true;
                sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_2);
            }
            sb.append(_FINDER_COLUMN_AFFILIATESTOCK_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferNotesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTransferTo)
                {
                    queryPos.add(transferTo);
                }
                queryPos.add(companyId);
                list = (List<StockTransferNotes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    @Override
    public StockTransferNotes findByAffiliateStock_First(String transferTo, long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = fetchByAffiliateStock_First(transferTo, companyId, orderByComparator);
        if (stockTransferNotes != null)
        {
            return stockTransferNotes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("transferTo=");
        sb.append(transferTo);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNotesException(sb.toString());
    }


    /**
     * Returns the first stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    @Override
    public StockTransferNotes fetchByAffiliateStock_First(String transferTo, long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        List<StockTransferNotes> list = findByAffiliateStock(transferTo, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    @Override
    public StockTransferNotes findByAffiliateStock_Last(String transferTo, long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = fetchByAffiliateStock_Last(transferTo, companyId, orderByComparator);
        if (stockTransferNotes != null)
        {
            return stockTransferNotes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("transferTo=");
        sb.append(transferTo);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNotesException(sb.toString());
    }


    /**
     * Returns the last stock transfer notes in the ordered set where transferTo = &#63;
     * and companyId = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    @Override
    public StockTransferNotes fetchByAffiliateStock_Last(String transferTo, long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        int count = countByAffiliateStock(transferTo, companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferNotes> list = findByAffiliateStock(transferTo, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where transferTo = &#63; and companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes[] findByAffiliateStock_PrevAndNext(long noteIndex, String transferTo, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator) throws NoSuchStockTransferNotesException
    {
        transferTo = Objects.toString(transferTo, "");
        StockTransferNotes stockTransferNotes = findByPrimaryKey(noteIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferNotes[] array = new StockTransferNotesImpl[3];
            array[0] = getByAffiliateStock_PrevAndNext(session, stockTransferNotes, transferTo, companyId, orderByComparator, true);
            array[1] = stockTransferNotes;
            array[2] = getByAffiliateStock_PrevAndNext(session, stockTransferNotes, transferTo, companyId, orderByComparator, false);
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


    protected StockTransferNotes getByAffiliateStock_PrevAndNext(Session session, StockTransferNotes stockTransferNotes, String transferTo,
            long companyId, OrderByComparator<StockTransferNotes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERNOTES_WHERE);
        boolean bindTransferTo = false;
        if (transferTo.isEmpty())
        {
            sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_3);
        }
        else
        {
            bindTransferTo = true;
            sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_2);
        }
        sb.append(_FINDER_COLUMN_AFFILIATESTOCK_COMPANYID_2);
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
            sb.append(StockTransferNotesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindTransferTo)
        {
            queryPos.add(transferTo);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferNotes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferNotes> list = query.list();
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
     * Removes all the stock transfer noteses where transferTo = &#63; and companyId =
     * &#63; from the database.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     */
    @Override
    public void removeByAffiliateStock(String transferTo, long companyId)
    {
        for (StockTransferNotes stockTransferNotes : findByAffiliateStock(transferTo, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferNotes);
        }
    }


    /**
     * Returns the number of stock transfer noteses where transferTo = &#63; and companyId
     * = &#63;.
     *
     * @param transferTo the transfer to
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
     */
    @Override
    public int countByAffiliateStock(String transferTo, long companyId)
    {
        transferTo = Objects.toString(transferTo, "");
        FinderPath finderPath = _finderPathCountByAffiliateStock;
        Object[] finderArgs = new Object[]{transferTo, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_STOCKTRANSFERNOTES_WHERE);
            boolean bindTransferTo = false;
            if (transferTo.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_3);
            }
            else
            {
                bindTransferTo = true;
                sb.append(_FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_2);
            }
            sb.append(_FINDER_COLUMN_AFFILIATESTOCK_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTransferTo)
                {
                    queryPos.add(transferTo);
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

    private static final String _FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_2 = "stockTransferNotes.transferTo = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATESTOCK_TRANSFERTO_3 = "(stockTransferNotes.transferTo IS NULL OR stockTransferNotes.transferTo = '') AND ";
    private static final String _FINDER_COLUMN_AFFILIATESTOCK_COMPANYID_2 = "stockTransferNotes.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findByCompanyId(long companyId, int start, int end, OrderByComparator<StockTransferNotes> orderByComparator,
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
        List<StockTransferNotes> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferNotes>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (StockTransferNotes stockTransferNotes : list)
                {
                    if (companyId != stockTransferNotes.getCompanyId())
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
            sb.append(_SQL_SELECT_STOCKTRANSFERNOTES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(StockTransferNotesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<StockTransferNotes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    @Override
    public StockTransferNotes findByCompanyId_First(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = fetchByCompanyId_First(companyId, orderByComparator);
        if (stockTransferNotes != null)
        {
            return stockTransferNotes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNotesException(sb.toString());
    }


    /**
     * Returns the first stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    @Override
    public StockTransferNotes fetchByCompanyId_First(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        List<StockTransferNotes> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes
     * @throws NoSuchStockTransferNotesException if a matching stock transfer notes could
     *             not be found
     */
    @Override
    public StockTransferNotes findByCompanyId_Last(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = fetchByCompanyId_Last(companyId, orderByComparator);
        if (stockTransferNotes != null)
        {
            return stockTransferNotes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchStockTransferNotesException(sb.toString());
    }


    /**
     * Returns the last stock transfer notes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching stock transfer notes, or <code>null</code> if a matching
     *         stock transfer notes could not be found
     */
    @Override
    public StockTransferNotes fetchByCompanyId_Last(long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<StockTransferNotes> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the stock transfer noteses before and after the current stock transfer
     * notes in the ordered set where companyId = &#63;.
     *
     * @param noteIndex the primary key of the current stock transfer notes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes[] findByCompanyId_PrevAndNext(long noteIndex, long companyId, OrderByComparator<StockTransferNotes> orderByComparator)
            throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = findByPrimaryKey(noteIndex);
        Session session = null;
        try
        {
            session = openSession();
            StockTransferNotes[] array = new StockTransferNotesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, stockTransferNotes, companyId, orderByComparator, true);
            array[1] = stockTransferNotes;
            array[2] = getByCompanyId_PrevAndNext(session, stockTransferNotes, companyId, orderByComparator, false);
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


    protected StockTransferNotes getByCompanyId_PrevAndNext(Session session, StockTransferNotes stockTransferNotes, long companyId,
            OrderByComparator<StockTransferNotes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_STOCKTRANSFERNOTES_WHERE);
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
            sb.append(StockTransferNotesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(stockTransferNotes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<StockTransferNotes> list = query.list();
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
     * Removes all the stock transfer noteses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (StockTransferNotes stockTransferNotes : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(stockTransferNotes);
        }
    }


    /**
     * Returns the number of stock transfer noteses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching stock transfer noteses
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
            sb.append(_SQL_COUNT_STOCKTRANSFERNOTES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "stockTransferNotes.companyId = ?";


    public StockTransferNotesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("noteIndex", "NoteIndex");
        dbColumnNames.put("transferType", "TransferType");
        dbColumnNames.put("creationTime", "CreationTime");
        dbColumnNames.put("createdBy", "CreatedBy");
        dbColumnNames.put("issuedWhen", "IssuedWhen");
        dbColumnNames.put("issuedBy", "IssuedBy");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("salesTerm", "SalesTerm");
        dbColumnNames.put("transferFrom", "TransferFrom");
        dbColumnNames.put("transferTo", "TransferTo");
        dbColumnNames.put("comment", "Remark");
        setDBColumnNames(dbColumnNames);
        setModelClass(StockTransferNotes.class);
        setModelImplClass(StockTransferNotesImpl.class);
        setModelPKClass(long.class);
        setTable(StockTransferNotesTable.INSTANCE);
    }


    /**
     * Caches the stock transfer notes in the entity cache if it is enabled.
     *
     * @param stockTransferNotes the stock transfer notes
     */
    @Override
    public void cacheResult(StockTransferNotes stockTransferNotes)
    {
        dummyEntityCache.putResult(StockTransferNotesImpl.class, stockTransferNotes.getPrimaryKey(), stockTransferNotes);
    }


    /**
     * Caches the stock transfer noteses in the entity cache if it is enabled.
     *
     * @param stockTransferNoteses the stock transfer noteses
     */
    @Override
    public void cacheResult(List<StockTransferNotes> stockTransferNoteses)
    {
        for (StockTransferNotes stockTransferNotes : stockTransferNoteses)
        {
            if (dummyEntityCache.getResult(StockTransferNotesImpl.class, stockTransferNotes.getPrimaryKey()) == null)
            {
                cacheResult(stockTransferNotes);
            }
        }
    }


    /**
     * Clears the cache for all stock transfer noteses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(StockTransferNotesImpl.class);
        dummyFinderCache.clearCache(StockTransferNotesImpl.class);
    }


    /**
     * Clears the cache for the stock transfer notes.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(StockTransferNotes stockTransferNotes)
    {
        dummyEntityCache.removeResult(StockTransferNotesImpl.class, stockTransferNotes);
    }


    @Override
    public void clearCache(List<StockTransferNotes> stockTransferNoteses)
    {
        for (StockTransferNotes stockTransferNotes : stockTransferNoteses)
        {
            dummyEntityCache.removeResult(StockTransferNotesImpl.class, stockTransferNotes);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(StockTransferNotesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(StockTransferNotesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new stock transfer notes with the primary key. Does not add the stock
     * transfer notes to the database.
     *
     * @param noteIndex the primary key for the new stock transfer notes
     * @return the new stock transfer notes
     */
    @Override
    public StockTransferNotes create(long noteIndex)
    {
        StockTransferNotes stockTransferNotes = new StockTransferNotesImpl();
        stockTransferNotes.setNew(true);
        stockTransferNotes.setPrimaryKey(noteIndex);
        stockTransferNotes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferNotes;
    }


    /**
     * Removes the stock transfer notes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes that was removed
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes remove(long noteIndex) throws NoSuchStockTransferNotesException
    {
        return remove((Serializable) noteIndex);
    }


    /**
     * Removes the stock transfer notes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the stock transfer notes
     * @return the stock transfer notes that was removed
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes remove(Serializable primaryKey) throws NoSuchStockTransferNotesException
    {
        Session session = null;
        try
        {
            session = openSession();
            StockTransferNotes stockTransferNotes = (StockTransferNotes) session.get(StockTransferNotesImpl.class, primaryKey);
            if (stockTransferNotes == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchStockTransferNotesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(stockTransferNotes);
        }
        catch (NoSuchStockTransferNotesException noSuchEntityException)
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
    protected StockTransferNotes removeImpl(StockTransferNotes stockTransferNotes)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(stockTransferNotes))
            {
                stockTransferNotes = (StockTransferNotes) session.get(StockTransferNotesImpl.class, stockTransferNotes.getPrimaryKeyObj());
            }
            if (stockTransferNotes != null)
            {
                session.delete(stockTransferNotes);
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
        if (stockTransferNotes != null)
        {
            clearCache(stockTransferNotes);
        }
        return stockTransferNotes;
    }


    @Override
    public StockTransferNotes updateImpl(StockTransferNotes stockTransferNotes)
    {
        boolean isNew = stockTransferNotes.isNew();
        if (!(stockTransferNotes instanceof StockTransferNotesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(stockTransferNotes.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(stockTransferNotes);
                throw new IllegalArgumentException("Implement ModelWrapper in stockTransferNotes proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom StockTransferNotes implementation " + stockTransferNotes.getClass());
        }
        StockTransferNotesModelImpl stockTransferNotesModelImpl = (StockTransferNotesModelImpl) stockTransferNotes;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(stockTransferNotes);
            }
            else
            {
                stockTransferNotes = (StockTransferNotes) session.merge(stockTransferNotes);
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
        dummyEntityCache.putResult(StockTransferNotesImpl.class, stockTransferNotesModelImpl, false, true);
        if (isNew)
        {
            stockTransferNotes.setNew(false);
        }
        stockTransferNotes.resetOriginalValues();
        return stockTransferNotes;
    }


    /**
     * Returns the stock transfer notes with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the stock transfer notes
     * @return the stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes findByPrimaryKey(Serializable primaryKey) throws NoSuchStockTransferNotesException
    {
        StockTransferNotes stockTransferNotes = fetchByPrimaryKey(primaryKey);
        if (stockTransferNotes == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchStockTransferNotesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return stockTransferNotes;
    }


    /**
     * Returns the stock transfer notes with the primary key or throws a
     * <code>NoSuchStockTransferNotesException</code> if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes
     * @throws NoSuchStockTransferNotesException if a stock transfer notes with the
     *             primary key could not be found
     */
    @Override
    public StockTransferNotes findByPrimaryKey(long noteIndex) throws NoSuchStockTransferNotesException
    {
        return findByPrimaryKey((Serializable) noteIndex);
    }


    /**
     * Returns the stock transfer notes with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes, or <code>null</code> if a stock transfer notes
     *         with the primary key could not be found
     */
    @Override
    public StockTransferNotes fetchByPrimaryKey(long noteIndex)
    {
        return fetchByPrimaryKey((Serializable) noteIndex);
    }


    /**
     * Returns all the stock transfer noteses.
     *
     * @return the stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findAll(int start, int end, OrderByComparator<StockTransferNotes> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the stock transfer noteses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of stock transfer noteses
     */
    @Override
    public List<StockTransferNotes> findAll(int start, int end, OrderByComparator<StockTransferNotes> orderByComparator, boolean useFinderCache)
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
        List<StockTransferNotes> list = null;
        if (useFinderCache)
        {
            list = (List<StockTransferNotes>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_STOCKTRANSFERNOTES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_STOCKTRANSFERNOTES;
                sql = sql.concat(StockTransferNotesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<StockTransferNotes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the stock transfer noteses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (StockTransferNotes stockTransferNotes : findAll())
        {
            remove(stockTransferNotes);
        }
    }


    /**
     * Returns the number of stock transfer noteses.
     *
     * @return the number of stock transfer noteses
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
                Query query = session.createQuery(_SQL_COUNT_STOCKTRANSFERNOTES);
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
        return "NoteIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_STOCKTRANSFERNOTES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return StockTransferNotesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the stock transfer notes persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new StockTransferNotesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByAffiliateStock = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliateStock", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"TransferTo", "companyId"}, true);
        _finderPathWithoutPaginationFindByAffiliateStock = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAffiliateStock",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"TransferTo", "companyId"}, true);
        _finderPathCountByAffiliateStock = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliateStock",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"TransferTo", "companyId"}, false);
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
        dummyEntityCache.removeCache(StockTransferNotesImpl.class.getName());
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
    private static final String _SQL_SELECT_STOCKTRANSFERNOTES = "SELECT stockTransferNotes FROM StockTransferNotes stockTransferNotes";
    private static final String _SQL_SELECT_STOCKTRANSFERNOTES_WHERE = "SELECT stockTransferNotes FROM StockTransferNotes stockTransferNotes WHERE ";
    private static final String _SQL_COUNT_STOCKTRANSFERNOTES = "SELECT COUNT(stockTransferNotes) FROM StockTransferNotes stockTransferNotes";
    private static final String _SQL_COUNT_STOCKTRANSFERNOTES_WHERE = "SELECT COUNT(stockTransferNotes) FROM StockTransferNotes stockTransferNotes WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "stockTransferNotes.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No StockTransferNotes exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No StockTransferNotes exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(StockTransferNotesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"noteIndex", "transferType", "creationTime", "createdBy",
            "issuedWhen", "issuedBy", "status", "salesTerm", "transferFrom", "transferTo", "comment"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class StockTransferNotesModelArgumentsResolver implements ArgumentsResolver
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
            StockTransferNotesModelImpl stockTransferNotesModelImpl = (StockTransferNotesModelImpl) baseModel;
            long columnBitmask = stockTransferNotesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(stockTransferNotesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= stockTransferNotesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(stockTransferNotesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return StockTransferNotesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return StockTransferNotesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(StockTransferNotesModelImpl stockTransferNotesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = stockTransferNotesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = stockTransferNotesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}