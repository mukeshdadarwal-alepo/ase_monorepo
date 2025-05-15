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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchUsageActivityRangeException;
import com.alepo.se.crm.pc.model.UsageActivityRange;
import com.alepo.se.crm.pc.model.UsageActivityRangeTable;
import com.alepo.se.crm.pc.model.impl.UsageActivityRangeImpl;
import com.alepo.se.crm.pc.model.impl.UsageActivityRangeModelImpl;
import com.alepo.se.crm.pc.service.persistence.UsageActivityRangePersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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
 * The persistence implementation for the usage activity range service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {UsageActivityRangePersistence.class, BasePersistence.class})
public class UsageActivityRangePersistenceImpl extends BasePersistenceImpl<UsageActivityRange> implements UsageActivityRangePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>UsageActivityRangeUtil</code> to access the usage activity range persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = UsageActivityRangeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of matching usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findByCompanyId(long companyId, int start, int end, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the usage activity ranges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findByCompanyId(long companyId, int start, int end, OrderByComparator<UsageActivityRange> orderByComparator,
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
        List<UsageActivityRange> list = null;
        if (useFinderCache)
        {
            list = (List<UsageActivityRange>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (UsageActivityRange usageActivityRange : list)
                {
                    if (companyId != usageActivityRange.getCompanyId())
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
            sb.append(_SQL_SELECT_USAGEACTIVITYRANGE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(UsageActivityRangeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<UsageActivityRange>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    @Override
    public UsageActivityRange findByCompanyId_First(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
            throws NoSuchUsageActivityRangeException
    {
        UsageActivityRange usageActivityRange = fetchByCompanyId_First(companyId, orderByComparator);
        if (usageActivityRange != null)
        {
            return usageActivityRange;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUsageActivityRangeException(sb.toString());
    }


    /**
     * Returns the first usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    @Override
    public UsageActivityRange fetchByCompanyId_First(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        List<UsageActivityRange> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range
     * @throws NoSuchUsageActivityRangeException if a matching usage activity range could
     *             not be found
     */
    @Override
    public UsageActivityRange findByCompanyId_Last(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
            throws NoSuchUsageActivityRangeException
    {
        UsageActivityRange usageActivityRange = fetchByCompanyId_Last(companyId, orderByComparator);
        if (usageActivityRange != null)
        {
            return usageActivityRange;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUsageActivityRangeException(sb.toString());
    }


    /**
     * Returns the last usage activity range in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching usage activity range, or <code>null</code> if a matching
     *         usage activity range could not be found
     */
    @Override
    public UsageActivityRange fetchByCompanyId_Last(long companyId, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<UsageActivityRange> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the usage activity ranges before and after the current usage activity range
     * in the ordered set where companyId = &#63;.
     *
     * @param activityRangeID the primary key of the current usage activity range
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    @Override
    public UsageActivityRange[] findByCompanyId_PrevAndNext(long activityRangeID, long companyId,
            OrderByComparator<UsageActivityRange> orderByComparator) throws NoSuchUsageActivityRangeException
    {
        UsageActivityRange usageActivityRange = findByPrimaryKey(activityRangeID);
        Session session = null;
        try
        {
            session = openSession();
            UsageActivityRange[] array = new UsageActivityRangeImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, usageActivityRange, companyId, orderByComparator, true);
            array[1] = usageActivityRange;
            array[2] = getByCompanyId_PrevAndNext(session, usageActivityRange, companyId, orderByComparator, false);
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


    protected UsageActivityRange getByCompanyId_PrevAndNext(Session session, UsageActivityRange usageActivityRange, long companyId,
            OrderByComparator<UsageActivityRange> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_USAGEACTIVITYRANGE_WHERE);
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
            sb.append(UsageActivityRangeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(usageActivityRange))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<UsageActivityRange> list = query.list();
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
     * Removes all the usage activity ranges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (UsageActivityRange usageActivityRange : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(usageActivityRange);
        }
    }


    /**
     * Returns the number of usage activity ranges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching usage activity ranges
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
            sb.append(_SQL_COUNT_USAGEACTIVITYRANGE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "usageActivityRange.companyId = ?";


    public UsageActivityRangePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("activityRangeID", "ActivityRangeID");
        dbColumnNames.put("activityID", "ActivityID");
        dbColumnNames.put("activityRangePeriod", "ActivityRangePeriod");
        dbColumnNames.put("lowUsageValue", "LowUsageValue");
        dbColumnNames.put("normalUsageValue", "NormalUsageValue");
        dbColumnNames.put("heavyUsageValue", "HeavyUsageValue");
        setDBColumnNames(dbColumnNames);
        setModelClass(UsageActivityRange.class);
        setModelImplClass(UsageActivityRangeImpl.class);
        setModelPKClass(long.class);
        setTable(UsageActivityRangeTable.INSTANCE);
    }


    /**
     * Caches the usage activity range in the entity cache if it is enabled.
     *
     * @param usageActivityRange the usage activity range
     */
    @Override
    public void cacheResult(UsageActivityRange usageActivityRange)
    {
        dummyEntityCache.putResult(UsageActivityRangeImpl.class, usageActivityRange.getPrimaryKey(), usageActivityRange);
    }


    /**
     * Caches the usage activity ranges in the entity cache if it is enabled.
     *
     * @param usageActivityRanges the usage activity ranges
     */
    @Override
    public void cacheResult(List<UsageActivityRange> usageActivityRanges)
    {
        for (UsageActivityRange usageActivityRange : usageActivityRanges)
        {
            if (dummyEntityCache.getResult(UsageActivityRangeImpl.class, usageActivityRange.getPrimaryKey()) == null)
            {
                cacheResult(usageActivityRange);
            }
        }
    }


    /**
     * Clears the cache for all usage activity ranges.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(UsageActivityRangeImpl.class);
        dummyFinderCache.clearCache(UsageActivityRangeImpl.class);
    }


    /**
     * Clears the cache for the usage activity range.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(UsageActivityRange usageActivityRange)
    {
        dummyEntityCache.removeResult(UsageActivityRangeImpl.class, usageActivityRange);
    }


    @Override
    public void clearCache(List<UsageActivityRange> usageActivityRanges)
    {
        for (UsageActivityRange usageActivityRange : usageActivityRanges)
        {
            dummyEntityCache.removeResult(UsageActivityRangeImpl.class, usageActivityRange);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(UsageActivityRangeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(UsageActivityRangeImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new usage activity range with the primary key. Does not add the usage
     * activity range to the database.
     *
     * @param activityRangeID the primary key for the new usage activity range
     * @return the new usage activity range
     */
    @Override
    public UsageActivityRange create(long activityRangeID)
    {
        UsageActivityRange usageActivityRange = new UsageActivityRangeImpl();
        usageActivityRange.setNew(true);
        usageActivityRange.setPrimaryKey(activityRangeID);
        usageActivityRange.setCompanyId(CompanyThreadLocal.getCompanyId());
        return usageActivityRange;
    }


    /**
     * Removes the usage activity range with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range that was removed
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    @Override
    public UsageActivityRange remove(long activityRangeID) throws NoSuchUsageActivityRangeException
    {
        return remove((Serializable) activityRangeID);
    }


    /**
     * Removes the usage activity range with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the usage activity range
     * @return the usage activity range that was removed
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    @Override
    public UsageActivityRange remove(Serializable primaryKey) throws NoSuchUsageActivityRangeException
    {
        Session session = null;
        try
        {
            session = openSession();
            UsageActivityRange usageActivityRange = (UsageActivityRange) session.get(UsageActivityRangeImpl.class, primaryKey);
            if (usageActivityRange == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchUsageActivityRangeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(usageActivityRange);
        }
        catch (NoSuchUsageActivityRangeException noSuchEntityException)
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
    protected UsageActivityRange removeImpl(UsageActivityRange usageActivityRange)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(usageActivityRange))
            {
                usageActivityRange = (UsageActivityRange) session.get(UsageActivityRangeImpl.class, usageActivityRange.getPrimaryKeyObj());
            }
            if (usageActivityRange != null)
            {
                session.delete(usageActivityRange);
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
        if (usageActivityRange != null)
        {
            clearCache(usageActivityRange);
        }
        return usageActivityRange;
    }


    @Override
    public UsageActivityRange updateImpl(UsageActivityRange usageActivityRange)
    {
        boolean isNew = usageActivityRange.isNew();
        if (!(usageActivityRange instanceof UsageActivityRangeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(usageActivityRange.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(usageActivityRange);
                throw new IllegalArgumentException("Implement ModelWrapper in usageActivityRange proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom UsageActivityRange implementation " + usageActivityRange.getClass());
        }
        UsageActivityRangeModelImpl usageActivityRangeModelImpl = (UsageActivityRangeModelImpl) usageActivityRange;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(usageActivityRange);
            }
            else
            {
                usageActivityRange = (UsageActivityRange) session.merge(usageActivityRange);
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
        dummyEntityCache.putResult(UsageActivityRangeImpl.class, usageActivityRangeModelImpl, false, true);
        if (isNew)
        {
            usageActivityRange.setNew(false);
        }
        usageActivityRange.resetOriginalValues();
        return usageActivityRange;
    }


    /**
     * Returns the usage activity range with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the usage activity range
     * @return the usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    @Override
    public UsageActivityRange findByPrimaryKey(Serializable primaryKey) throws NoSuchUsageActivityRangeException
    {
        UsageActivityRange usageActivityRange = fetchByPrimaryKey(primaryKey);
        if (usageActivityRange == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchUsageActivityRangeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return usageActivityRange;
    }


    /**
     * Returns the usage activity range with the primary key or throws a
     * <code>NoSuchUsageActivityRangeException</code> if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range
     * @throws NoSuchUsageActivityRangeException if a usage activity range with the
     *             primary key could not be found
     */
    @Override
    public UsageActivityRange findByPrimaryKey(long activityRangeID) throws NoSuchUsageActivityRangeException
    {
        return findByPrimaryKey((Serializable) activityRangeID);
    }


    /**
     * Returns the usage activity range with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range, or <code>null</code> if a usage activity range
     *         with the primary key could not be found
     */
    @Override
    public UsageActivityRange fetchByPrimaryKey(long activityRangeID)
    {
        return fetchByPrimaryKey((Serializable) activityRangeID);
    }


    /**
     * Returns all the usage activity ranges.
     *
     * @return the usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findAll(int start, int end, OrderByComparator<UsageActivityRange> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the usage activity ranges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of usage activity ranges
     */
    @Override
    public List<UsageActivityRange> findAll(int start, int end, OrderByComparator<UsageActivityRange> orderByComparator, boolean useFinderCache)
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
        List<UsageActivityRange> list = null;
        if (useFinderCache)
        {
            list = (List<UsageActivityRange>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_USAGEACTIVITYRANGE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_USAGEACTIVITYRANGE;
                sql = sql.concat(UsageActivityRangeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<UsageActivityRange>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the usage activity ranges from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (UsageActivityRange usageActivityRange : findAll())
        {
            remove(usageActivityRange);
        }
    }


    /**
     * Returns the number of usage activity ranges.
     *
     * @return the number of usage activity ranges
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
                Query query = session.createQuery(_SQL_COUNT_USAGEACTIVITYRANGE);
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
        return "ActivityRangeID";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_USAGEACTIVITYRANGE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return UsageActivityRangeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the usage activity range persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new UsageActivityRangeModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(UsageActivityRangeImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_USAGEACTIVITYRANGE = "SELECT usageActivityRange FROM UsageActivityRange usageActivityRange";
    private static final String _SQL_SELECT_USAGEACTIVITYRANGE_WHERE = "SELECT usageActivityRange FROM UsageActivityRange usageActivityRange WHERE ";
    private static final String _SQL_COUNT_USAGEACTIVITYRANGE = "SELECT COUNT(usageActivityRange) FROM UsageActivityRange usageActivityRange";
    private static final String _SQL_COUNT_USAGEACTIVITYRANGE_WHERE = "SELECT COUNT(usageActivityRange) FROM UsageActivityRange usageActivityRange WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "usageActivityRange.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No UsageActivityRange exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No UsageActivityRange exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(UsageActivityRangePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"activityRangeID", "activityID", "activityRangePeriod", "lowUsageValue", "normalUsageValue", "heavyUsageValue"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class UsageActivityRangeModelArgumentsResolver implements ArgumentsResolver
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
            UsageActivityRangeModelImpl usageActivityRangeModelImpl = (UsageActivityRangeModelImpl) baseModel;
            long columnBitmask = usageActivityRangeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(usageActivityRangeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= usageActivityRangeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(usageActivityRangeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return UsageActivityRangeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return UsageActivityRangeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(UsageActivityRangeModelImpl usageActivityRangeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = usageActivityRangeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = usageActivityRangeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}