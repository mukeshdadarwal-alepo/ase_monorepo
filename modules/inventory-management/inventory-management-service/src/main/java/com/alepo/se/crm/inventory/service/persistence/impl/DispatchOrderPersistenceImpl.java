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

import com.alepo.se.crm.inventory.exception.NoSuchDispatchOrderException;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderTable;
import com.alepo.se.crm.inventory.model.impl.DispatchOrderImpl;
import com.alepo.se.crm.inventory.model.impl.DispatchOrderModelImpl;
import com.alepo.se.crm.inventory.service.persistence.DispatchOrderPersistence;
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
 * The persistence implementation for the dispatch order service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {DispatchOrderPersistence.class, BasePersistence.class})
public class DispatchOrderPersistenceImpl extends BasePersistenceImpl<DispatchOrder> implements DispatchOrderPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>DispatchOrderUtil</code> to access the dispatch order persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = DispatchOrderImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the dispatch orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dispatch orders
     */
    @Override
    public List<DispatchOrder> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @return the range of matching dispatch orders
     */
    @Override
    public List<DispatchOrder> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dispatch orders
     */
    @Override
    public List<DispatchOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dispatch orders where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dispatch orders
     */
    @Override
    public List<DispatchOrder> findByCompanyId(long companyId, int start, int end, OrderByComparator<DispatchOrder> orderByComparator,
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
        List<DispatchOrder> list = null;
        if (useFinderCache)
        {
            list = (List<DispatchOrder>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (DispatchOrder dispatchOrder : list)
                {
                    if (companyId != dispatchOrder.getCompanyId())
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
            sb.append(_SQL_SELECT_DISPATCHORDER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(DispatchOrderModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<DispatchOrder>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order
     * @throws NoSuchDispatchOrderException if a matching dispatch order could not be
     *             found
     */
    @Override
    public DispatchOrder findByCompanyId_First(long companyId, OrderByComparator<DispatchOrder> orderByComparator) throws NoSuchDispatchOrderException
    {
        DispatchOrder dispatchOrder = fetchByCompanyId_First(companyId, orderByComparator);
        if (dispatchOrder != null)
        {
            return dispatchOrder;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDispatchOrderException(sb.toString());
    }


    /**
     * Returns the first dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dispatch order, or <code>null</code> if a matching
     *         dispatch order could not be found
     */
    @Override
    public DispatchOrder fetchByCompanyId_First(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
    {
        List<DispatchOrder> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order
     * @throws NoSuchDispatchOrderException if a matching dispatch order could not be
     *             found
     */
    @Override
    public DispatchOrder findByCompanyId_Last(long companyId, OrderByComparator<DispatchOrder> orderByComparator) throws NoSuchDispatchOrderException
    {
        DispatchOrder dispatchOrder = fetchByCompanyId_Last(companyId, orderByComparator);
        if (dispatchOrder != null)
        {
            return dispatchOrder;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDispatchOrderException(sb.toString());
    }


    /**
     * Returns the last dispatch order in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dispatch order, or <code>null</code> if a matching
     *         dispatch order could not be found
     */
    @Override
    public DispatchOrder fetchByCompanyId_Last(long companyId, OrderByComparator<DispatchOrder> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<DispatchOrder> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the dispatch orders before and after the current dispatch order in the
     * ordered set where companyId = &#63;.
     *
     * @param dispatchOrderIndex the primary key of the current dispatch order
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dispatch order
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    @Override
    public DispatchOrder[] findByCompanyId_PrevAndNext(long dispatchOrderIndex, long companyId, OrderByComparator<DispatchOrder> orderByComparator)
            throws NoSuchDispatchOrderException
    {
        DispatchOrder dispatchOrder = findByPrimaryKey(dispatchOrderIndex);
        Session session = null;
        try
        {
            session = openSession();
            DispatchOrder[] array = new DispatchOrderImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, dispatchOrder, companyId, orderByComparator, true);
            array[1] = dispatchOrder;
            array[2] = getByCompanyId_PrevAndNext(session, dispatchOrder, companyId, orderByComparator, false);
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


    protected DispatchOrder getByCompanyId_PrevAndNext(Session session, DispatchOrder dispatchOrder, long companyId,
            OrderByComparator<DispatchOrder> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_DISPATCHORDER_WHERE);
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
            sb.append(DispatchOrderModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(dispatchOrder))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<DispatchOrder> list = query.list();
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
     * Removes all the dispatch orders where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (DispatchOrder dispatchOrder : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(dispatchOrder);
        }
    }


    /**
     * Returns the number of dispatch orders where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dispatch orders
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
            sb.append(_SQL_COUNT_DISPATCHORDER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "dispatchOrder.companyId = ?";


    public DispatchOrderPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("dispatchOrderIndex", "DispatchOrderIndex");
        dbColumnNames.put("salesOrderIndex", "SalesOrderIndex");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("taxTotal", "TaxTotal");
        dbColumnNames.put("discountTotal", "DiscountTotal");
        dbColumnNames.put("costTotal", "CostTotal");
        dbColumnNames.put("totalPayable", "TotalPayable");
        setDBColumnNames(dbColumnNames);
        setModelClass(DispatchOrder.class);
        setModelImplClass(DispatchOrderImpl.class);
        setModelPKClass(long.class);
        setTable(DispatchOrderTable.INSTANCE);
    }


    /**
     * Caches the dispatch order in the entity cache if it is enabled.
     *
     * @param dispatchOrder the dispatch order
     */
    @Override
    public void cacheResult(DispatchOrder dispatchOrder)
    {
        dummyEntityCache.putResult(DispatchOrderImpl.class, dispatchOrder.getPrimaryKey(), dispatchOrder);
    }


    /**
     * Caches the dispatch orders in the entity cache if it is enabled.
     *
     * @param dispatchOrders the dispatch orders
     */
    @Override
    public void cacheResult(List<DispatchOrder> dispatchOrders)
    {
        for (DispatchOrder dispatchOrder : dispatchOrders)
        {
            if (dummyEntityCache.getResult(DispatchOrderImpl.class, dispatchOrder.getPrimaryKey()) == null)
            {
                cacheResult(dispatchOrder);
            }
        }
    }


    /**
     * Clears the cache for all dispatch orders.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(DispatchOrderImpl.class);
        dummyFinderCache.clearCache(DispatchOrderImpl.class);
    }


    /**
     * Clears the cache for the dispatch order.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(DispatchOrder dispatchOrder)
    {
        dummyEntityCache.removeResult(DispatchOrderImpl.class, dispatchOrder);
    }


    @Override
    public void clearCache(List<DispatchOrder> dispatchOrders)
    {
        for (DispatchOrder dispatchOrder : dispatchOrders)
        {
            dummyEntityCache.removeResult(DispatchOrderImpl.class, dispatchOrder);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(DispatchOrderImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(DispatchOrderImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new dispatch order with the primary key. Does not add the dispatch order
     * to the database.
     *
     * @param dispatchOrderIndex the primary key for the new dispatch order
     * @return the new dispatch order
     */
    @Override
    public DispatchOrder create(long dispatchOrderIndex)
    {
        DispatchOrder dispatchOrder = new DispatchOrderImpl();
        dispatchOrder.setNew(true);
        dispatchOrder.setPrimaryKey(dispatchOrderIndex);
        dispatchOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dispatchOrder;
    }


    /**
     * Removes the dispatch order with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order that was removed
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    @Override
    public DispatchOrder remove(long dispatchOrderIndex) throws NoSuchDispatchOrderException
    {
        return remove((Serializable) dispatchOrderIndex);
    }


    /**
     * Removes the dispatch order with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the dispatch order
     * @return the dispatch order that was removed
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    @Override
    public DispatchOrder remove(Serializable primaryKey) throws NoSuchDispatchOrderException
    {
        Session session = null;
        try
        {
            session = openSession();
            DispatchOrder dispatchOrder = (DispatchOrder) session.get(DispatchOrderImpl.class, primaryKey);
            if (dispatchOrder == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchDispatchOrderException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(dispatchOrder);
        }
        catch (NoSuchDispatchOrderException noSuchEntityException)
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
    protected DispatchOrder removeImpl(DispatchOrder dispatchOrder)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(dispatchOrder))
            {
                dispatchOrder = (DispatchOrder) session.get(DispatchOrderImpl.class, dispatchOrder.getPrimaryKeyObj());
            }
            if (dispatchOrder != null)
            {
                session.delete(dispatchOrder);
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
        if (dispatchOrder != null)
        {
            clearCache(dispatchOrder);
        }
        return dispatchOrder;
    }


    @Override
    public DispatchOrder updateImpl(DispatchOrder dispatchOrder)
    {
        boolean isNew = dispatchOrder.isNew();
        if (!(dispatchOrder instanceof DispatchOrderModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(dispatchOrder.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(dispatchOrder);
                throw new IllegalArgumentException("Implement ModelWrapper in dispatchOrder proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom DispatchOrder implementation " + dispatchOrder.getClass());
        }
        DispatchOrderModelImpl dispatchOrderModelImpl = (DispatchOrderModelImpl) dispatchOrder;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(dispatchOrder);
            }
            else
            {
                dispatchOrder = (DispatchOrder) session.merge(dispatchOrder);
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
        dummyEntityCache.putResult(DispatchOrderImpl.class, dispatchOrderModelImpl, false, true);
        if (isNew)
        {
            dispatchOrder.setNew(false);
        }
        dispatchOrder.resetOriginalValues();
        return dispatchOrder;
    }


    /**
     * Returns the dispatch order with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the dispatch order
     * @return the dispatch order
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    @Override
    public DispatchOrder findByPrimaryKey(Serializable primaryKey) throws NoSuchDispatchOrderException
    {
        DispatchOrder dispatchOrder = fetchByPrimaryKey(primaryKey);
        if (dispatchOrder == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchDispatchOrderException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return dispatchOrder;
    }


    /**
     * Returns the dispatch order with the primary key or throws a
     * <code>NoSuchDispatchOrderException</code> if it could not be found.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order
     * @throws NoSuchDispatchOrderException if a dispatch order with the primary key could
     *             not be found
     */
    @Override
    public DispatchOrder findByPrimaryKey(long dispatchOrderIndex) throws NoSuchDispatchOrderException
    {
        return findByPrimaryKey((Serializable) dispatchOrderIndex);
    }


    /**
     * Returns the dispatch order with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param dispatchOrderIndex the primary key of the dispatch order
     * @return the dispatch order, or <code>null</code> if a dispatch order with the
     *         primary key could not be found
     */
    @Override
    public DispatchOrder fetchByPrimaryKey(long dispatchOrderIndex)
    {
        return fetchByPrimaryKey((Serializable) dispatchOrderIndex);
    }


    /**
     * Returns all the dispatch orders.
     *
     * @return the dispatch orders
     */
    @Override
    public List<DispatchOrder> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @return the range of dispatch orders
     */
    @Override
    public List<DispatchOrder> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dispatch orders
     */
    @Override
    public List<DispatchOrder> findAll(int start, int end, OrderByComparator<DispatchOrder> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dispatch orders.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DispatchOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch orders
     * @param end the upper bound of the range of dispatch orders (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dispatch orders
     */
    @Override
    public List<DispatchOrder> findAll(int start, int end, OrderByComparator<DispatchOrder> orderByComparator, boolean useFinderCache)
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
        List<DispatchOrder> list = null;
        if (useFinderCache)
        {
            list = (List<DispatchOrder>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_DISPATCHORDER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_DISPATCHORDER;
                sql = sql.concat(DispatchOrderModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<DispatchOrder>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the dispatch orders from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (DispatchOrder dispatchOrder : findAll())
        {
            remove(dispatchOrder);
        }
    }


    /**
     * Returns the number of dispatch orders.
     *
     * @return the number of dispatch orders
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
                Query query = session.createQuery(_SQL_COUNT_DISPATCHORDER);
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
        return "DispatchOrderIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_DISPATCHORDER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return DispatchOrderModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the dispatch order persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new DispatchOrderModelArgumentsResolver(),
                new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(DispatchOrderImpl.class.getName());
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
    private static final String _SQL_SELECT_DISPATCHORDER = "SELECT dispatchOrder FROM DispatchOrder dispatchOrder";
    private static final String _SQL_SELECT_DISPATCHORDER_WHERE = "SELECT dispatchOrder FROM DispatchOrder dispatchOrder WHERE ";
    private static final String _SQL_COUNT_DISPATCHORDER = "SELECT COUNT(dispatchOrder) FROM DispatchOrder dispatchOrder";
    private static final String _SQL_COUNT_DISPATCHORDER_WHERE = "SELECT COUNT(dispatchOrder) FROM DispatchOrder dispatchOrder WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "dispatchOrder.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No DispatchOrder exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No DispatchOrder exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(DispatchOrderPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"dispatchOrderIndex", "salesOrderIndex", "affiliateIndex", "taxTotal", "discountTotal", "costTotal", "totalPayable"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class DispatchOrderModelArgumentsResolver implements ArgumentsResolver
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
            DispatchOrderModelImpl dispatchOrderModelImpl = (DispatchOrderModelImpl) baseModel;
            long columnBitmask = dispatchOrderModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(dispatchOrderModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= dispatchOrderModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(dispatchOrderModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return DispatchOrderImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return DispatchOrderTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(DispatchOrderModelImpl dispatchOrderModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = dispatchOrderModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = dispatchOrderModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}