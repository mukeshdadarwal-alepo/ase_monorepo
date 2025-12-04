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

import com.alepo.se.crm.pc.exception.NoSuchInternetUsageActivityException;
import com.alepo.se.crm.pc.model.InternetUsageActivity;
import com.alepo.se.crm.pc.model.InternetUsageActivityTable;
import com.alepo.se.crm.pc.model.impl.InternetUsageActivityImpl;
import com.alepo.se.crm.pc.model.impl.InternetUsageActivityModelImpl;
import com.alepo.se.crm.pc.service.persistence.InternetUsageActivityPersistence;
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
 * The persistence implementation for the internet usage activity service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InternetUsageActivityPersistence.class, BasePersistence.class})
public class InternetUsageActivityPersistenceImpl extends BasePersistenceImpl<InternetUsageActivity> implements InternetUsageActivityPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InternetUsageActivityUtil</code> to access the internet usage activity
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InternetUsageActivityImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the internet usage activities where companyId = &#63;.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of matching internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the internet usage activities where companyId =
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findByCompanyId(long companyId, int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator,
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
        List<InternetUsageActivity> list = null;
        if (useFinderCache)
        {
            list = (List<InternetUsageActivity>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InternetUsageActivity internetUsageActivity : list)
                {
                    if (companyId != internetUsageActivity.getCompanyId())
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
            sb.append(_SQL_SELECT_INTERNETUSAGEACTIVITY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InternetUsageActivityModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InternetUsageActivity>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    @Override
    public InternetUsageActivity findByCompanyId_First(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
            throws NoSuchInternetUsageActivityException
    {
        InternetUsageActivity internetUsageActivity = fetchByCompanyId_First(companyId, orderByComparator);
        if (internetUsageActivity != null)
        {
            return internetUsageActivity;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInternetUsageActivityException(sb.toString());
    }


    /**
     * Returns the first internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    @Override
    public InternetUsageActivity fetchByCompanyId_First(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        List<InternetUsageActivity> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity
     * @throws NoSuchInternetUsageActivityException if a matching internet usage activity
     *             could not be found
     */
    @Override
    public InternetUsageActivity findByCompanyId_Last(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
            throws NoSuchInternetUsageActivityException
    {
        InternetUsageActivity internetUsageActivity = fetchByCompanyId_Last(companyId, orderByComparator);
        if (internetUsageActivity != null)
        {
            return internetUsageActivity;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInternetUsageActivityException(sb.toString());
    }


    /**
     * Returns the last internet usage activity in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching internet usage activity, or <code>null</code> if a
     *         matching internet usage activity could not be found
     */
    @Override
    public InternetUsageActivity fetchByCompanyId_Last(long companyId, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InternetUsageActivity> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the internet usage activities before and after the current internet usage
     * activity in the ordered set where companyId = &#63;.
     *
     * @param activityID the primary key of the current internet usage activity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    @Override
    public InternetUsageActivity[] findByCompanyId_PrevAndNext(long activityID, long companyId,
            OrderByComparator<InternetUsageActivity> orderByComparator) throws NoSuchInternetUsageActivityException
    {
        InternetUsageActivity internetUsageActivity = findByPrimaryKey(activityID);
        Session session = null;
        try
        {
            session = openSession();
            InternetUsageActivity[] array = new InternetUsageActivityImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, internetUsageActivity, companyId, orderByComparator, true);
            array[1] = internetUsageActivity;
            array[2] = getByCompanyId_PrevAndNext(session, internetUsageActivity, companyId, orderByComparator, false);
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


    protected InternetUsageActivity getByCompanyId_PrevAndNext(Session session, InternetUsageActivity internetUsageActivity, long companyId,
            OrderByComparator<InternetUsageActivity> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INTERNETUSAGEACTIVITY_WHERE);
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
            sb.append(InternetUsageActivityModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(internetUsageActivity))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InternetUsageActivity> list = query.list();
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
     * Removes all the internet usage activities where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InternetUsageActivity internetUsageActivity : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(internetUsageActivity);
        }
    }


    /**
     * Returns the number of internet usage activities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching internet usage activities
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
            sb.append(_SQL_COUNT_INTERNETUSAGEACTIVITY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "internetUsageActivity.companyId = ?";


    public InternetUsageActivityPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("activityID", "ActivityID");
        dbColumnNames.put("activityGroupID", "ActivityGroup");
        dbColumnNames.put("activityName", "ActivityName");
        dbColumnNames.put("activityUnitName", "ActivityUnitName");
        dbColumnNames.put("activityDescription", "ActivityDescription");
        dbColumnNames.put("usageCalcFactor", "UsageCalcFactor");
        dbColumnNames.put("calcFactorDataUnit", "CalcFactorDataUnit");
        dbColumnNames.put("usageCalcFactorInBytes", "UsageCalcFactorInBytes");
        setDBColumnNames(dbColumnNames);
        setModelClass(InternetUsageActivity.class);
        setModelImplClass(InternetUsageActivityImpl.class);
        setModelPKClass(long.class);
        setTable(InternetUsageActivityTable.INSTANCE);
    }


    /**
     * Caches the internet usage activity in the entity cache if it is enabled.
     *
     * @param internetUsageActivity the internet usage activity
     */
    @Override
    public void cacheResult(InternetUsageActivity internetUsageActivity)
    {
        dummyEntityCache.putResult(InternetUsageActivityImpl.class, internetUsageActivity.getPrimaryKey(), internetUsageActivity);
    }


    /**
     * Caches the internet usage activities in the entity cache if it is enabled.
     *
     * @param internetUsageActivities the internet usage activities
     */
    @Override
    public void cacheResult(List<InternetUsageActivity> internetUsageActivities)
    {
        for (InternetUsageActivity internetUsageActivity : internetUsageActivities)
        {
            if (dummyEntityCache.getResult(InternetUsageActivityImpl.class, internetUsageActivity.getPrimaryKey()) == null)
            {
                cacheResult(internetUsageActivity);
            }
        }
    }


    /**
     * Clears the cache for all internet usage activities.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InternetUsageActivityImpl.class);
        dummyFinderCache.clearCache(InternetUsageActivityImpl.class);
    }


    /**
     * Clears the cache for the internet usage activity.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InternetUsageActivity internetUsageActivity)
    {
        dummyEntityCache.removeResult(InternetUsageActivityImpl.class, internetUsageActivity);
    }


    @Override
    public void clearCache(List<InternetUsageActivity> internetUsageActivities)
    {
        for (InternetUsageActivity internetUsageActivity : internetUsageActivities)
        {
            dummyEntityCache.removeResult(InternetUsageActivityImpl.class, internetUsageActivity);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InternetUsageActivityImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InternetUsageActivityImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new internet usage activity with the primary key. Does not add the
     * internet usage activity to the database.
     *
     * @param activityID the primary key for the new internet usage activity
     * @return the new internet usage activity
     */
    @Override
    public InternetUsageActivity create(long activityID)
    {
        InternetUsageActivity internetUsageActivity = new InternetUsageActivityImpl();
        internetUsageActivity.setNew(true);
        internetUsageActivity.setPrimaryKey(activityID);
        internetUsageActivity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return internetUsageActivity;
    }


    /**
     * Removes the internet usage activity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity that was removed
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    @Override
    public InternetUsageActivity remove(long activityID) throws NoSuchInternetUsageActivityException
    {
        return remove((Serializable) activityID);
    }


    /**
     * Removes the internet usage activity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the internet usage activity
     * @return the internet usage activity that was removed
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    @Override
    public InternetUsageActivity remove(Serializable primaryKey) throws NoSuchInternetUsageActivityException
    {
        Session session = null;
        try
        {
            session = openSession();
            InternetUsageActivity internetUsageActivity = (InternetUsageActivity) session.get(InternetUsageActivityImpl.class, primaryKey);
            if (internetUsageActivity == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInternetUsageActivityException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(internetUsageActivity);
        }
        catch (NoSuchInternetUsageActivityException noSuchEntityException)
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
    protected InternetUsageActivity removeImpl(InternetUsageActivity internetUsageActivity)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(internetUsageActivity))
            {
                internetUsageActivity = (InternetUsageActivity) session.get(InternetUsageActivityImpl.class,
                        internetUsageActivity.getPrimaryKeyObj());
            }
            if (internetUsageActivity != null)
            {
                session.delete(internetUsageActivity);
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
        if (internetUsageActivity != null)
        {
            clearCache(internetUsageActivity);
        }
        return internetUsageActivity;
    }


    @Override
    public InternetUsageActivity updateImpl(InternetUsageActivity internetUsageActivity)
    {
        boolean isNew = internetUsageActivity.isNew();
        if (!(internetUsageActivity instanceof InternetUsageActivityModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(internetUsageActivity.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(internetUsageActivity);
                throw new IllegalArgumentException("Implement ModelWrapper in internetUsageActivity proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom InternetUsageActivity implementation " + internetUsageActivity.getClass());
        }
        InternetUsageActivityModelImpl internetUsageActivityModelImpl = (InternetUsageActivityModelImpl) internetUsageActivity;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(internetUsageActivity);
            }
            else
            {
                internetUsageActivity = (InternetUsageActivity) session.merge(internetUsageActivity);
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
        dummyEntityCache.putResult(InternetUsageActivityImpl.class, internetUsageActivityModelImpl, false, true);
        if (isNew)
        {
            internetUsageActivity.setNew(false);
        }
        internetUsageActivity.resetOriginalValues();
        return internetUsageActivity;
    }


    /**
     * Returns the internet usage activity with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the internet usage activity
     * @return the internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    @Override
    public InternetUsageActivity findByPrimaryKey(Serializable primaryKey) throws NoSuchInternetUsageActivityException
    {
        InternetUsageActivity internetUsageActivity = fetchByPrimaryKey(primaryKey);
        if (internetUsageActivity == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInternetUsageActivityException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return internetUsageActivity;
    }


    /**
     * Returns the internet usage activity with the primary key or throws a
     * <code>NoSuchInternetUsageActivityException</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity
     * @throws NoSuchInternetUsageActivityException if a internet usage activity with the
     *             primary key could not be found
     */
    @Override
    public InternetUsageActivity findByPrimaryKey(long activityID) throws NoSuchInternetUsageActivityException
    {
        return findByPrimaryKey((Serializable) activityID);
    }


    /**
     * Returns the internet usage activity with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity, or <code>null</code> if a internet usage
     *         activity with the primary key could not be found
     */
    @Override
    public InternetUsageActivity fetchByPrimaryKey(long activityID)
    {
        return fetchByPrimaryKey((Serializable) activityID);
    }


    /**
     * Returns all the internet usage activities.
     *
     * @return the internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findAll(int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the internet usage activities.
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
     * <code>InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of internet usage activities
     */
    @Override
    public List<InternetUsageActivity> findAll(int start, int end, OrderByComparator<InternetUsageActivity> orderByComparator, boolean useFinderCache)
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
        List<InternetUsageActivity> list = null;
        if (useFinderCache)
        {
            list = (List<InternetUsageActivity>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INTERNETUSAGEACTIVITY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INTERNETUSAGEACTIVITY;
                sql = sql.concat(InternetUsageActivityModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InternetUsageActivity>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the internet usage activities from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InternetUsageActivity internetUsageActivity : findAll())
        {
            remove(internetUsageActivity);
        }
    }


    /**
     * Returns the number of internet usage activities.
     *
     * @return the number of internet usage activities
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
                Query query = session.createQuery(_SQL_COUNT_INTERNETUSAGEACTIVITY);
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
        return "ActivityID";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INTERNETUSAGEACTIVITY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InternetUsageActivityModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the internet usage activity persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new InternetUsageActivityModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(InternetUsageActivityImpl.class.getName());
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
    private static final String _SQL_SELECT_INTERNETUSAGEACTIVITY = "SELECT internetUsageActivity FROM InternetUsageActivity internetUsageActivity";
    private static final String _SQL_SELECT_INTERNETUSAGEACTIVITY_WHERE = "SELECT internetUsageActivity FROM InternetUsageActivity internetUsageActivity WHERE ";
    private static final String _SQL_COUNT_INTERNETUSAGEACTIVITY = "SELECT COUNT(internetUsageActivity) FROM InternetUsageActivity internetUsageActivity";
    private static final String _SQL_COUNT_INTERNETUSAGEACTIVITY_WHERE = "SELECT COUNT(internetUsageActivity) FROM InternetUsageActivity internetUsageActivity WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "internetUsageActivity.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InternetUsageActivity exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InternetUsageActivity exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InternetUsageActivityPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"activityID", "activityGroupID", "activityName",
            "activityUnitName", "activityDescription", "usageCalcFactor", "calcFactorDataUnit", "usageCalcFactorInBytes"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InternetUsageActivityModelArgumentsResolver implements ArgumentsResolver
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
            InternetUsageActivityModelImpl internetUsageActivityModelImpl = (InternetUsageActivityModelImpl) baseModel;
            long columnBitmask = internetUsageActivityModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(internetUsageActivityModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= internetUsageActivityModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(internetUsageActivityModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InternetUsageActivityImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InternetUsageActivityTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InternetUsageActivityModelImpl internetUsageActivityModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = internetUsageActivityModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = internetUsageActivityModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}