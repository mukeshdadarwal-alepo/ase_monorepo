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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException;
import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;
import com.alepo.se.crm.subscriber.model.RefillHistoryAllowanceTable;
import com.alepo.se.crm.subscriber.model.impl.RefillHistoryAllowanceImpl;
import com.alepo.se.crm.subscriber.model.impl.RefillHistoryAllowanceModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.RefillHistoryAllowancePersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
 * The persistence implementation for the refill history allowance service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RefillHistoryAllowancePersistence.class, BasePersistence.class})
public class RefillHistoryAllowancePersistenceImpl extends BasePersistenceImpl<RefillHistoryAllowance> implements RefillHistoryAllowancePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RefillHistoryAllowanceUtil</code> to access the refill history allowance
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RefillHistoryAllowanceImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the refill history allowances where companyId = &#63;.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of matching refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RefillHistoryAllowance> orderByComparator, boolean useFinderCache)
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
        List<RefillHistoryAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<RefillHistoryAllowance>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RefillHistoryAllowance refillHistoryAllowance : list)
                {
                    if (companyId != refillHistoryAllowance.getCompanyId())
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
            sb.append(_SQL_SELECT_REFILLHISTORYALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RefillHistoryAllowanceModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RefillHistoryAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    @Override
    public RefillHistoryAllowance findByCompanyId_First(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
            throws NoSuchRefillHistoryAllowanceException
    {
        RefillHistoryAllowance refillHistoryAllowance = fetchByCompanyId_First(companyId, orderByComparator);
        if (refillHistoryAllowance != null)
        {
            return refillHistoryAllowance;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRefillHistoryAllowanceException(sb.toString());
    }


    /**
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    @Override
    public RefillHistoryAllowance fetchByCompanyId_First(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        List<RefillHistoryAllowance> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    @Override
    public RefillHistoryAllowance findByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
            throws NoSuchRefillHistoryAllowanceException
    {
        RefillHistoryAllowance refillHistoryAllowance = fetchByCompanyId_Last(companyId, orderByComparator);
        if (refillHistoryAllowance != null)
        {
            return refillHistoryAllowance;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRefillHistoryAllowanceException(sb.toString());
    }


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    @Override
    public RefillHistoryAllowance fetchByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RefillHistoryAllowance> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the refill history allowances before and after the current refill history
     * allowance in the ordered set where companyId = &#63;.
     *
     * @param refillhistoryallowanceindex the primary key of the current refill history
     *            allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance[] findByCompanyId_PrevAndNext(long refillhistoryallowanceindex, long companyId,
            OrderByComparator<RefillHistoryAllowance> orderByComparator) throws NoSuchRefillHistoryAllowanceException
    {
        RefillHistoryAllowance refillHistoryAllowance = findByPrimaryKey(refillhistoryallowanceindex);
        Session session = null;
        try
        {
            session = openSession();
            RefillHistoryAllowance[] array = new RefillHistoryAllowanceImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, refillHistoryAllowance, companyId, orderByComparator, true);
            array[1] = refillHistoryAllowance;
            array[2] = getByCompanyId_PrevAndNext(session, refillHistoryAllowance, companyId, orderByComparator, false);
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


    protected RefillHistoryAllowance getByCompanyId_PrevAndNext(Session session, RefillHistoryAllowance refillHistoryAllowance, long companyId,
            OrderByComparator<RefillHistoryAllowance> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_REFILLHISTORYALLOWANCE_WHERE);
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
            sb.append(RefillHistoryAllowanceModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(refillHistoryAllowance))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RefillHistoryAllowance> list = query.list();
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
     * Removes all the refill history allowances where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RefillHistoryAllowance refillHistoryAllowance : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(refillHistoryAllowance);
        }
    }


    /**
     * Returns the number of refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history allowances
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
            sb.append(_SQL_COUNT_REFILLHISTORYALLOWANCE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "refillHistoryAllowance.companyId = ?";


    public RefillHistoryAllowancePersistenceImpl()
    {
        setModelClass(RefillHistoryAllowance.class);
        setModelImplClass(RefillHistoryAllowanceImpl.class);
        setModelPKClass(long.class);
        setTable(RefillHistoryAllowanceTable.INSTANCE);
    }


    /**
     * Caches the refill history allowance in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowance the refill history allowance
     */
    @Override
    public void cacheResult(RefillHistoryAllowance refillHistoryAllowance)
    {
        dummyEntityCache.putResult(RefillHistoryAllowanceImpl.class, refillHistoryAllowance.getPrimaryKey(), refillHistoryAllowance);
    }


    /**
     * Caches the refill history allowances in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowances the refill history allowances
     */
    @Override
    public void cacheResult(List<RefillHistoryAllowance> refillHistoryAllowances)
    {
        for (RefillHistoryAllowance refillHistoryAllowance : refillHistoryAllowances)
        {
            if (dummyEntityCache.getResult(RefillHistoryAllowanceImpl.class, refillHistoryAllowance.getPrimaryKey()) == null)
            {
                cacheResult(refillHistoryAllowance);
            }
        }
    }


    /**
     * Clears the cache for all refill history allowances.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RefillHistoryAllowanceImpl.class);
        dummyFinderCache.clearCache(RefillHistoryAllowanceImpl.class);
    }


    /**
     * Clears the cache for the refill history allowance.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RefillHistoryAllowance refillHistoryAllowance)
    {
        dummyEntityCache.removeResult(RefillHistoryAllowanceImpl.class, refillHistoryAllowance);
    }


    @Override
    public void clearCache(List<RefillHistoryAllowance> refillHistoryAllowances)
    {
        for (RefillHistoryAllowance refillHistoryAllowance : refillHistoryAllowances)
        {
            dummyEntityCache.removeResult(RefillHistoryAllowanceImpl.class, refillHistoryAllowance);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RefillHistoryAllowanceImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RefillHistoryAllowanceImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new refill history allowance with the primary key. Does not add the
     * refill history allowance to the database.
     *
     * @param refillhistoryallowanceindex the primary key for the new refill history
     *            allowance
     * @return the new refill history allowance
     */
    @Override
    public RefillHistoryAllowance create(long refillhistoryallowanceindex)
    {
        RefillHistoryAllowance refillHistoryAllowance = new RefillHistoryAllowanceImpl();
        refillHistoryAllowance.setNew(true);
        refillHistoryAllowance.setPrimaryKey(refillhistoryallowanceindex);
        refillHistoryAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        return refillHistoryAllowance;
    }


    /**
     * Removes the refill history allowance with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance that was removed
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance remove(long refillhistoryallowanceindex) throws NoSuchRefillHistoryAllowanceException
    {
        return remove((Serializable) refillhistoryallowanceindex);
    }


    /**
     * Removes the refill history allowance with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the refill history allowance
     * @return the refill history allowance that was removed
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance remove(Serializable primaryKey) throws NoSuchRefillHistoryAllowanceException
    {
        Session session = null;
        try
        {
            session = openSession();
            RefillHistoryAllowance refillHistoryAllowance = (RefillHistoryAllowance) session.get(RefillHistoryAllowanceImpl.class, primaryKey);
            if (refillHistoryAllowance == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRefillHistoryAllowanceException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(refillHistoryAllowance);
        }
        catch (NoSuchRefillHistoryAllowanceException noSuchEntityException)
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
    protected RefillHistoryAllowance removeImpl(RefillHistoryAllowance refillHistoryAllowance)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(refillHistoryAllowance))
            {
                refillHistoryAllowance = (RefillHistoryAllowance) session.get(RefillHistoryAllowanceImpl.class,
                        refillHistoryAllowance.getPrimaryKeyObj());
            }
            if (refillHistoryAllowance != null)
            {
                session.delete(refillHistoryAllowance);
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
        if (refillHistoryAllowance != null)
        {
            clearCache(refillHistoryAllowance);
        }
        return refillHistoryAllowance;
    }


    @Override
    public RefillHistoryAllowance updateImpl(RefillHistoryAllowance refillHistoryAllowance)
    {
        boolean isNew = refillHistoryAllowance.isNew();
        if (!(refillHistoryAllowance instanceof RefillHistoryAllowanceModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(refillHistoryAllowance.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(refillHistoryAllowance);
                throw new IllegalArgumentException("Implement ModelWrapper in refillHistoryAllowance proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom RefillHistoryAllowance implementation " + refillHistoryAllowance.getClass());
        }
        RefillHistoryAllowanceModelImpl refillHistoryAllowanceModelImpl = (RefillHistoryAllowanceModelImpl) refillHistoryAllowance;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(refillHistoryAllowance);
            }
            else
            {
                refillHistoryAllowance = (RefillHistoryAllowance) session.merge(refillHistoryAllowance);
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
        dummyEntityCache.putResult(RefillHistoryAllowanceImpl.class, refillHistoryAllowanceModelImpl, false, true);
        if (isNew)
        {
            refillHistoryAllowance.setNew(false);
        }
        refillHistoryAllowance.resetOriginalValues();
        return refillHistoryAllowance;
    }


    /**
     * Returns the refill history allowance with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the refill history allowance
     * @return the refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance findByPrimaryKey(Serializable primaryKey) throws NoSuchRefillHistoryAllowanceException
    {
        RefillHistoryAllowance refillHistoryAllowance = fetchByPrimaryKey(primaryKey);
        if (refillHistoryAllowance == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRefillHistoryAllowanceException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return refillHistoryAllowance;
    }


    /**
     * Returns the refill history allowance with the primary key or throws a
     * <code>NoSuchRefillHistoryAllowanceException</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance findByPrimaryKey(long refillhistoryallowanceindex) throws NoSuchRefillHistoryAllowanceException
    {
        return findByPrimaryKey((Serializable) refillhistoryallowanceindex);
    }


    /**
     * Returns the refill history allowance with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance, or <code>null</code> if a refill history
     *         allowance with the primary key could not be found
     */
    @Override
    public RefillHistoryAllowance fetchByPrimaryKey(long refillhistoryallowanceindex)
    {
        return fetchByPrimaryKey((Serializable) refillhistoryallowanceindex);
    }


    /**
     * Returns all the refill history allowances.
     *
     * @return the refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findAll(int start, int end, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history allowances
     */
    @Override
    public List<RefillHistoryAllowance> findAll(int start, int end, OrderByComparator<RefillHistoryAllowance> orderByComparator,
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
        List<RefillHistoryAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<RefillHistoryAllowance>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_REFILLHISTORYALLOWANCE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_REFILLHISTORYALLOWANCE;
                sql = sql.concat(RefillHistoryAllowanceModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RefillHistoryAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the refill history allowances from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RefillHistoryAllowance refillHistoryAllowance : findAll())
        {
            remove(refillHistoryAllowance);
        }
    }


    /**
     * Returns the number of refill history allowances.
     *
     * @return the number of refill history allowances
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
                Query query = session.createQuery(_SQL_COUNT_REFILLHISTORYALLOWANCE);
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
        return "refillhistoryallowanceindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_REFILLHISTORYALLOWANCE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RefillHistoryAllowanceModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the refill history allowance persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new RefillHistoryAllowanceModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(RefillHistoryAllowanceImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_REFILLHISTORYALLOWANCE = "SELECT refillHistoryAllowance FROM RefillHistoryAllowance refillHistoryAllowance";
    private static final String _SQL_SELECT_REFILLHISTORYALLOWANCE_WHERE = "SELECT refillHistoryAllowance FROM RefillHistoryAllowance refillHistoryAllowance WHERE ";
    private static final String _SQL_COUNT_REFILLHISTORYALLOWANCE = "SELECT COUNT(refillHistoryAllowance) FROM RefillHistoryAllowance refillHistoryAllowance";
    private static final String _SQL_COUNT_REFILLHISTORYALLOWANCE_WHERE = "SELECT COUNT(refillHistoryAllowance) FROM RefillHistoryAllowance refillHistoryAllowance WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "refillHistoryAllowance.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RefillHistoryAllowance exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RefillHistoryAllowance exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RefillHistoryAllowancePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RefillHistoryAllowanceModelArgumentsResolver implements ArgumentsResolver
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
            RefillHistoryAllowanceModelImpl refillHistoryAllowanceModelImpl = (RefillHistoryAllowanceModelImpl) baseModel;
            long columnBitmask = refillHistoryAllowanceModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(refillHistoryAllowanceModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= refillHistoryAllowanceModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(refillHistoryAllowanceModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RefillHistoryAllowanceImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RefillHistoryAllowanceTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RefillHistoryAllowanceModelImpl refillHistoryAllowanceModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = refillHistoryAllowanceModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = refillHistoryAllowanceModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}