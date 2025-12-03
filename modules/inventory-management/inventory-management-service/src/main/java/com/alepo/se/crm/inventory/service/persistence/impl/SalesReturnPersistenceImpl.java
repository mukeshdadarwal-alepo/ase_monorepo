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

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnException;
import com.alepo.se.crm.inventory.model.SalesReturn;
import com.alepo.se.crm.inventory.model.SalesReturnTable;
import com.alepo.se.crm.inventory.model.impl.SalesReturnImpl;
import com.alepo.se.crm.inventory.model.impl.SalesReturnModelImpl;
import com.alepo.se.crm.inventory.service.persistence.SalesReturnPersistence;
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
 * The persistence implementation for the sales return service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SalesReturnPersistence.class, BasePersistence.class})
public class SalesReturnPersistenceImpl extends BasePersistenceImpl<SalesReturn> implements SalesReturnPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SalesReturnUtil</code> to access the sales return persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SalesReturnImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the sales returns where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sales returns
     */
    @Override
    public List<SalesReturn> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of matching sales returns
     */
    @Override
    public List<SalesReturn> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sales returns
     */
    @Override
    public List<SalesReturn> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturn> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales returns where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sales returns
     */
    @Override
    public List<SalesReturn> findByCompanyId(long companyId, int start, int end, OrderByComparator<SalesReturn> orderByComparator,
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
        List<SalesReturn> list = null;
        if (useFinderCache)
        {
            list = (List<SalesReturn>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SalesReturn salesReturn : list)
                {
                    if (companyId != salesReturn.getCompanyId())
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
            sb.append(_SQL_SELECT_SALESRETURN_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SalesReturnModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SalesReturn>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return
     * @throws NoSuchSalesReturnException if a matching sales return could not be found
     */
    @Override
    public SalesReturn findByCompanyId_First(long companyId, OrderByComparator<SalesReturn> orderByComparator) throws NoSuchSalesReturnException
    {
        SalesReturn salesReturn = fetchByCompanyId_First(companyId, orderByComparator);
        if (salesReturn != null)
        {
            return salesReturn;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesReturnException(sb.toString());
    }


    /**
     * Returns the first sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sales return, or <code>null</code> if a matching sales
     *         return could not be found
     */
    @Override
    public SalesReturn fetchByCompanyId_First(long companyId, OrderByComparator<SalesReturn> orderByComparator)
    {
        List<SalesReturn> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return
     * @throws NoSuchSalesReturnException if a matching sales return could not be found
     */
    @Override
    public SalesReturn findByCompanyId_Last(long companyId, OrderByComparator<SalesReturn> orderByComparator) throws NoSuchSalesReturnException
    {
        SalesReturn salesReturn = fetchByCompanyId_Last(companyId, orderByComparator);
        if (salesReturn != null)
        {
            return salesReturn;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSalesReturnException(sb.toString());
    }


    /**
     * Returns the last sales return in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sales return, or <code>null</code> if a matching sales
     *         return could not be found
     */
    @Override
    public SalesReturn fetchByCompanyId_Last(long companyId, OrderByComparator<SalesReturn> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SalesReturn> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the sales returns before and after the current sales return in the ordered
     * set where companyId = &#63;.
     *
     * @param returnIndex the primary key of the current sales return
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    @Override
    public SalesReturn[] findByCompanyId_PrevAndNext(long returnIndex, long companyId, OrderByComparator<SalesReturn> orderByComparator)
            throws NoSuchSalesReturnException
    {
        SalesReturn salesReturn = findByPrimaryKey(returnIndex);
        Session session = null;
        try
        {
            session = openSession();
            SalesReturn[] array = new SalesReturnImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, salesReturn, companyId, orderByComparator, true);
            array[1] = salesReturn;
            array[2] = getByCompanyId_PrevAndNext(session, salesReturn, companyId, orderByComparator, false);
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


    protected SalesReturn getByCompanyId_PrevAndNext(Session session, SalesReturn salesReturn, long companyId,
            OrderByComparator<SalesReturn> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SALESRETURN_WHERE);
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
            sb.append(SalesReturnModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(salesReturn))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SalesReturn> list = query.list();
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
     * Removes all the sales returns where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SalesReturn salesReturn : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(salesReturn);
        }
    }


    /**
     * Returns the number of sales returns where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sales returns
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
            sb.append(_SQL_COUNT_SALESRETURN_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "salesReturn.companyId = ?";


    public SalesReturnPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("dispatchOrderIndex", "DispatchOrderIndex");
        dbColumnNames.put("refundTotal", "RefundTotal");
        dbColumnNames.put("dateOfReturn", "DateOfReturn");
        dbColumnNames.put("performedBy", "PerformedBy");
        setDBColumnNames(dbColumnNames);
        setModelClass(SalesReturn.class);
        setModelImplClass(SalesReturnImpl.class);
        setModelPKClass(long.class);
        setTable(SalesReturnTable.INSTANCE);
    }


    /**
     * Caches the sales return in the entity cache if it is enabled.
     *
     * @param salesReturn the sales return
     */
    @Override
    public void cacheResult(SalesReturn salesReturn)
    {
        dummyEntityCache.putResult(SalesReturnImpl.class, salesReturn.getPrimaryKey(), salesReturn);
    }


    /**
     * Caches the sales returns in the entity cache if it is enabled.
     *
     * @param salesReturns the sales returns
     */
    @Override
    public void cacheResult(List<SalesReturn> salesReturns)
    {
        for (SalesReturn salesReturn : salesReturns)
        {
            if (dummyEntityCache.getResult(SalesReturnImpl.class, salesReturn.getPrimaryKey()) == null)
            {
                cacheResult(salesReturn);
            }
        }
    }


    /**
     * Clears the cache for all sales returns.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SalesReturnImpl.class);
        dummyFinderCache.clearCache(SalesReturnImpl.class);
    }


    /**
     * Clears the cache for the sales return.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SalesReturn salesReturn)
    {
        dummyEntityCache.removeResult(SalesReturnImpl.class, salesReturn);
    }


    @Override
    public void clearCache(List<SalesReturn> salesReturns)
    {
        for (SalesReturn salesReturn : salesReturns)
        {
            dummyEntityCache.removeResult(SalesReturnImpl.class, salesReturn);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SalesReturnImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SalesReturnImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new sales return with the primary key. Does not add the sales return to
     * the database.
     *
     * @param returnIndex the primary key for the new sales return
     * @return the new sales return
     */
    @Override
    public SalesReturn create(long returnIndex)
    {
        SalesReturn salesReturn = new SalesReturnImpl();
        salesReturn.setNew(true);
        salesReturn.setPrimaryKey(returnIndex);
        salesReturn.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesReturn;
    }


    /**
     * Removes the sales return with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return that was removed
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    @Override
    public SalesReturn remove(long returnIndex) throws NoSuchSalesReturnException
    {
        return remove((Serializable) returnIndex);
    }


    /**
     * Removes the sales return with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the sales return
     * @return the sales return that was removed
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    @Override
    public SalesReturn remove(Serializable primaryKey) throws NoSuchSalesReturnException
    {
        Session session = null;
        try
        {
            session = openSession();
            SalesReturn salesReturn = (SalesReturn) session.get(SalesReturnImpl.class, primaryKey);
            if (salesReturn == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSalesReturnException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(salesReturn);
        }
        catch (NoSuchSalesReturnException noSuchEntityException)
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
    protected SalesReturn removeImpl(SalesReturn salesReturn)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(salesReturn))
            {
                salesReturn = (SalesReturn) session.get(SalesReturnImpl.class, salesReturn.getPrimaryKeyObj());
            }
            if (salesReturn != null)
            {
                session.delete(salesReturn);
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
        if (salesReturn != null)
        {
            clearCache(salesReturn);
        }
        return salesReturn;
    }


    @Override
    public SalesReturn updateImpl(SalesReturn salesReturn)
    {
        boolean isNew = salesReturn.isNew();
        if (!(salesReturn instanceof SalesReturnModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(salesReturn.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(salesReturn);
                throw new IllegalArgumentException("Implement ModelWrapper in salesReturn proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SalesReturn implementation " + salesReturn.getClass());
        }
        SalesReturnModelImpl salesReturnModelImpl = (SalesReturnModelImpl) salesReturn;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(salesReturn);
            }
            else
            {
                salesReturn = (SalesReturn) session.merge(salesReturn);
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
        dummyEntityCache.putResult(SalesReturnImpl.class, salesReturnModelImpl, false, true);
        if (isNew)
        {
            salesReturn.setNew(false);
        }
        salesReturn.resetOriginalValues();
        return salesReturn;
    }


    /**
     * Returns the sales return with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the sales return
     * @return the sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    @Override
    public SalesReturn findByPrimaryKey(Serializable primaryKey) throws NoSuchSalesReturnException
    {
        SalesReturn salesReturn = fetchByPrimaryKey(primaryKey);
        if (salesReturn == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSalesReturnException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return salesReturn;
    }


    /**
     * Returns the sales return with the primary key or throws a
     * <code>NoSuchSalesReturnException</code> if it could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return
     * @throws NoSuchSalesReturnException if a sales return with the primary key could not
     *             be found
     */
    @Override
    public SalesReturn findByPrimaryKey(long returnIndex) throws NoSuchSalesReturnException
    {
        return findByPrimaryKey((Serializable) returnIndex);
    }


    /**
     * Returns the sales return with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return, or <code>null</code> if a sales return with the primary
     *         key could not be found
     */
    @Override
    public SalesReturn fetchByPrimaryKey(long returnIndex)
    {
        return fetchByPrimaryKey((Serializable) returnIndex);
    }


    /**
     * Returns all the sales returns.
     *
     * @return the sales returns
     */
    @Override
    public List<SalesReturn> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of sales returns
     */
    @Override
    public List<SalesReturn> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sales returns
     */
    @Override
    public List<SalesReturn> findAll(int start, int end, OrderByComparator<SalesReturn> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the sales returns.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sales returns
     */
    @Override
    public List<SalesReturn> findAll(int start, int end, OrderByComparator<SalesReturn> orderByComparator, boolean useFinderCache)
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
        List<SalesReturn> list = null;
        if (useFinderCache)
        {
            list = (List<SalesReturn>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SALESRETURN);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SALESRETURN;
                sql = sql.concat(SalesReturnModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SalesReturn>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the sales returns from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SalesReturn salesReturn : findAll())
        {
            remove(salesReturn);
        }
    }


    /**
     * Returns the number of sales returns.
     *
     * @return the number of sales returns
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
                Query query = session.createQuery(_SQL_COUNT_SALESRETURN);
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
        return "returnIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SALESRETURN;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SalesReturnModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the sales return persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SalesReturnModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(SalesReturnImpl.class.getName());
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
    private static final String _SQL_SELECT_SALESRETURN = "SELECT salesReturn FROM SalesReturn salesReturn";
    private static final String _SQL_SELECT_SALESRETURN_WHERE = "SELECT salesReturn FROM SalesReturn salesReturn WHERE ";
    private static final String _SQL_COUNT_SALESRETURN = "SELECT COUNT(salesReturn) FROM SalesReturn salesReturn";
    private static final String _SQL_COUNT_SALESRETURN_WHERE = "SELECT COUNT(salesReturn) FROM SalesReturn salesReturn WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "salesReturn.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SalesReturn exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SalesReturn exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SalesReturnPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"dispatchOrderIndex", "refundTotal", "dateOfReturn", "performedBy"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SalesReturnModelArgumentsResolver implements ArgumentsResolver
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
            SalesReturnModelImpl salesReturnModelImpl = (SalesReturnModelImpl) baseModel;
            long columnBitmask = salesReturnModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(salesReturnModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= salesReturnModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(salesReturnModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SalesReturnImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SalesReturnTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SalesReturnModelImpl salesReturnModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = salesReturnModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = salesReturnModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}