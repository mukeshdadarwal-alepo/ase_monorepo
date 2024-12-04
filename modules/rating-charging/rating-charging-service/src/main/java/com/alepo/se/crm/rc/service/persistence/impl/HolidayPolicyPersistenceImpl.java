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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException;
import com.alepo.se.crm.rc.model.HolidayPolicy;
import com.alepo.se.crm.rc.model.HolidayPolicyTable;
import com.alepo.se.crm.rc.model.impl.HolidayPolicyImpl;
import com.alepo.se.crm.rc.model.impl.HolidayPolicyModelImpl;
import com.alepo.se.crm.rc.service.persistence.HolidayPolicyPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the holiday policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {HolidayPolicyPersistence.class, BasePersistence.class})
public class HolidayPolicyPersistenceImpl extends BasePersistenceImpl<HolidayPolicy> implements HolidayPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>HolidayPolicyUtil</code> to access the holiday policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = HolidayPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching holiday policies
     */
    @Override
    public List<HolidayPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of matching holiday policies
     */
    @Override
    public List<HolidayPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching holiday policies
     */
    @Override
    public List<HolidayPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching holiday policies
     */
    @Override
    public List<HolidayPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<HolidayPolicy> orderByComparator,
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
        List<HolidayPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<HolidayPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (HolidayPolicy holidayPolicy : list)
                {
                    if (companyId != holidayPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_HOLIDAYPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(HolidayPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<HolidayPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    @Override
    public HolidayPolicy findByCompanyId_First(long companyId, OrderByComparator<HolidayPolicy> orderByComparator) throws NoSuchHolidayPolicyException
    {
        HolidayPolicy holidayPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (holidayPolicy != null)
        {
            return holidayPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchHolidayPolicyException(sb.toString());
    }


    /**
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    @Override
    public HolidayPolicy fetchByCompanyId_First(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        List<HolidayPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    @Override
    public HolidayPolicy findByCompanyId_Last(long companyId, OrderByComparator<HolidayPolicy> orderByComparator) throws NoSuchHolidayPolicyException
    {
        HolidayPolicy holidayPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (holidayPolicy != null)
        {
            return holidayPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchHolidayPolicyException(sb.toString());
    }


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    @Override
    public HolidayPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<HolidayPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the holiday policies before and after the current holiday policy in the
     * ordered set where companyId = &#63;.
     *
     * @param holidayPolicyIndex the primary key of the current holiday policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    @Override
    public HolidayPolicy[] findByCompanyId_PrevAndNext(long holidayPolicyIndex, long companyId, OrderByComparator<HolidayPolicy> orderByComparator)
            throws NoSuchHolidayPolicyException
    {
        HolidayPolicy holidayPolicy = findByPrimaryKey(holidayPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            HolidayPolicy[] array = new HolidayPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, holidayPolicy, companyId, orderByComparator, true);
            array[1] = holidayPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, holidayPolicy, companyId, orderByComparator, false);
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


    protected HolidayPolicy getByCompanyId_PrevAndNext(Session session, HolidayPolicy holidayPolicy, long companyId,
            OrderByComparator<HolidayPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_HOLIDAYPOLICY_WHERE);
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
            sb.append(HolidayPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(holidayPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<HolidayPolicy> list = query.list();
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
     * Removes all the holiday policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (HolidayPolicy holidayPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(holidayPolicy);
        }
    }


    /**
     * Returns the number of holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching holiday policies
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
            sb.append(_SQL_COUNT_HOLIDAYPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "holidayPolicy.companyId = ?";


    public HolidayPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("holidayPolicyIndex", "HolidayPolicyIndex");
        dbColumnNames.put("holidayPolicyName", "HolidayPolicyName");
        dbColumnNames.put("description", "Description");
        setDBColumnNames(dbColumnNames);
        setModelClass(HolidayPolicy.class);
        setModelImplClass(HolidayPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(HolidayPolicyTable.INSTANCE);
    }


    /**
     * Caches the holiday policy in the entity cache if it is enabled.
     *
     * @param holidayPolicy the holiday policy
     */
    @Override
    public void cacheResult(HolidayPolicy holidayPolicy)
    {
        dummyEntityCache.putResult(HolidayPolicyImpl.class, holidayPolicy.getPrimaryKey(), holidayPolicy);
    }


    /**
     * Caches the holiday policies in the entity cache if it is enabled.
     *
     * @param holidayPolicies the holiday policies
     */
    @Override
    public void cacheResult(List<HolidayPolicy> holidayPolicies)
    {
        for (HolidayPolicy holidayPolicy : holidayPolicies)
        {
            if (dummyEntityCache.getResult(HolidayPolicyImpl.class, holidayPolicy.getPrimaryKey()) == null)
            {
                cacheResult(holidayPolicy);
            }
        }
    }


    /**
     * Clears the cache for all holiday policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(HolidayPolicyImpl.class);
        dummyFinderCache.clearCache(HolidayPolicyImpl.class);
    }


    /**
     * Clears the cache for the holiday policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(HolidayPolicy holidayPolicy)
    {
        dummyEntityCache.removeResult(HolidayPolicyImpl.class, holidayPolicy);
    }


    @Override
    public void clearCache(List<HolidayPolicy> holidayPolicies)
    {
        for (HolidayPolicy holidayPolicy : holidayPolicies)
        {
            dummyEntityCache.removeResult(HolidayPolicyImpl.class, holidayPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(HolidayPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(HolidayPolicyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new holiday policy with the primary key. Does not add the holiday policy
     * to the database.
     *
     * @param holidayPolicyIndex the primary key for the new holiday policy
     * @return the new holiday policy
     */
    @Override
    public HolidayPolicy create(long holidayPolicyIndex)
    {
        HolidayPolicy holidayPolicy = new HolidayPolicyImpl();
        holidayPolicy.setNew(true);
        holidayPolicy.setPrimaryKey(holidayPolicyIndex);
        holidayPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return holidayPolicy;
    }


    /**
     * Removes the holiday policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy that was removed
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    @Override
    public HolidayPolicy remove(long holidayPolicyIndex) throws NoSuchHolidayPolicyException
    {
        return remove((Serializable) holidayPolicyIndex);
    }


    /**
     * Removes the holiday policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the holiday policy
     * @return the holiday policy that was removed
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    @Override
    public HolidayPolicy remove(Serializable primaryKey) throws NoSuchHolidayPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            HolidayPolicy holidayPolicy = (HolidayPolicy) session.get(HolidayPolicyImpl.class, primaryKey);
            if (holidayPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchHolidayPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(holidayPolicy);
        }
        catch (NoSuchHolidayPolicyException noSuchEntityException)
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
    protected HolidayPolicy removeImpl(HolidayPolicy holidayPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(holidayPolicy))
            {
                holidayPolicy = (HolidayPolicy) session.get(HolidayPolicyImpl.class, holidayPolicy.getPrimaryKeyObj());
            }
            if (holidayPolicy != null)
            {
                session.delete(holidayPolicy);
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
        if (holidayPolicy != null)
        {
            clearCache(holidayPolicy);
        }
        return holidayPolicy;
    }


    @Override
    public HolidayPolicy updateImpl(HolidayPolicy holidayPolicy)
    {
        boolean isNew = holidayPolicy.isNew();
        if (!(holidayPolicy instanceof HolidayPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(holidayPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(holidayPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in holidayPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom HolidayPolicy implementation " + holidayPolicy.getClass());
        }
        HolidayPolicyModelImpl holidayPolicyModelImpl = (HolidayPolicyModelImpl) holidayPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(holidayPolicy);
            }
            else
            {
                holidayPolicy = (HolidayPolicy) session.merge(holidayPolicy);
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
        dummyEntityCache.putResult(HolidayPolicyImpl.class, holidayPolicyModelImpl, false, true);
        if (isNew)
        {
            holidayPolicy.setNew(false);
        }
        holidayPolicy.resetOriginalValues();
        return holidayPolicy;
    }


    /**
     * Returns the holiday policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the holiday policy
     * @return the holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    @Override
    public HolidayPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchHolidayPolicyException
    {
        HolidayPolicy holidayPolicy = fetchByPrimaryKey(primaryKey);
        if (holidayPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchHolidayPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return holidayPolicy;
    }


    /**
     * Returns the holiday policy with the primary key or throws a
     * <code>NoSuchHolidayPolicyException</code> if it could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    @Override
    public HolidayPolicy findByPrimaryKey(long holidayPolicyIndex) throws NoSuchHolidayPolicyException
    {
        return findByPrimaryKey((Serializable) holidayPolicyIndex);
    }


    /**
     * Returns the holiday policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy, or <code>null</code> if a holiday policy with the
     *         primary key could not be found
     */
    @Override
    public HolidayPolicy fetchByPrimaryKey(long holidayPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) holidayPolicyIndex);
    }


    /**
     * Returns all the holiday policies.
     *
     * @return the holiday policies
     */
    @Override
    public List<HolidayPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of holiday policies
     */
    @Override
    public List<HolidayPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of holiday policies
     */
    @Override
    public List<HolidayPolicy> findAll(int start, int end, OrderByComparator<HolidayPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of holiday policies
     */
    @Override
    public List<HolidayPolicy> findAll(int start, int end, OrderByComparator<HolidayPolicy> orderByComparator, boolean useFinderCache)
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
        List<HolidayPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<HolidayPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_HOLIDAYPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_HOLIDAYPOLICY;
                sql = sql.concat(HolidayPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<HolidayPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the holiday policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (HolidayPolicy holidayPolicy : findAll())
        {
            remove(holidayPolicy);
        }
    }


    /**
     * Returns the number of holiday policies.
     *
     * @return the number of holiday policies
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
                Query query = session.createQuery(_SQL_COUNT_HOLIDAYPOLICY);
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
        return "HolidayPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_HOLIDAYPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return HolidayPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the holiday policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new HolidayPolicyModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(HolidayPolicyImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_HOLIDAYPOLICY = "SELECT holidayPolicy FROM HolidayPolicy holidayPolicy";
    private static final String _SQL_SELECT_HOLIDAYPOLICY_WHERE = "SELECT holidayPolicy FROM HolidayPolicy holidayPolicy WHERE ";
    private static final String _SQL_COUNT_HOLIDAYPOLICY = "SELECT COUNT(holidayPolicy) FROM HolidayPolicy holidayPolicy";
    private static final String _SQL_COUNT_HOLIDAYPOLICY_WHERE = "SELECT COUNT(holidayPolicy) FROM HolidayPolicy holidayPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "holidayPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No HolidayPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No HolidayPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(HolidayPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"holidayPolicyIndex", "holidayPolicyName", "description"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class HolidayPolicyModelArgumentsResolver implements ArgumentsResolver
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
            HolidayPolicyModelImpl holidayPolicyModelImpl = (HolidayPolicyModelImpl) baseModel;
            long columnBitmask = holidayPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(holidayPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= holidayPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(holidayPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return HolidayPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return HolidayPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(HolidayPolicyModelImpl holidayPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = holidayPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = holidayPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}